package com.bytedance.vmsdk.inspector_new.server.websocket;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes40.dex */
public class WebSocketSession implements SimpleSession {
    public final SimpleEndpoint mEndpoint;
    public final ReadHandler mReadHandler;
    public volatile boolean mSentClose;
    public final WriteHandler mWriteHandler;
    public AtomicBoolean mIsOpen = new AtomicBoolean(false);
    public final ReadCallback mReadCallback = new ReadCallback() { // from class: com.bytedance.vmsdk.inspector_new.server.websocket.WebSocketSession.1
        private void handlePong(byte[] bArr, int i) {
        }

        private void handleBinaryFrame(byte[] bArr, int i) {
            WebSocketSession webSocketSession = WebSocketSession.this;
            webSocketSession.mEndpoint.onMessage(webSocketSession, bArr, i);
        }

        private void handlePing(byte[] bArr, int i) {
            WebSocketSession.this.doWrite(FrameHelper.createPongFrame(bArr, i));
        }

        private void handleTextFrame(byte[] bArr, int i) {
            WebSocketSession webSocketSession = WebSocketSession.this;
            webSocketSession.mEndpoint.onMessage(webSocketSession, new String(bArr, 0, i));
        }

        private void handleClose(byte[] bArr, int i) {
            int i2;
            String str;
            if (i >= 2) {
                i2 = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
                if (i > 2) {
                    str = new String(bArr, 2, i - 2);
                } else {
                    str = null;
                }
            } else {
                i2 = 1006;
                str = "Unparseable close frame";
            }
            if (!WebSocketSession.this.mSentClose) {
                WebSocketSession.this.sendClose(1000, "Received close frame");
            }
            WebSocketSession.this.markAndSignalClosed(i2, str);
        }

        @Override // com.bytedance.vmsdk.inspector_new.server.websocket.ReadCallback
        public void onCompleteFrame(byte b, byte[] bArr, int i) {
            if (b != 1) {
                if (b != 2) {
                    switch (b) {
                        case 8:
                            handleClose(bArr, i);
                            break;
                        case 9:
                            handlePing(bArr, i);
                            break;
                        case 10:
                            handlePong(bArr, i);
                            break;
                        default:
                            WebSocketSession webSocketSession = WebSocketSession.this;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Unsupported frame opcode=");
                            sb.append((int) b);
                            webSocketSession.signalError(new IOException(StringBuilderCache.release(sb)));
                            break;
                    }
                    return;
                }
                handleBinaryFrame(bArr, i);
                return;
            }
            handleTextFrame(bArr, i);
        }
    };
    public final WriteCallback mErrorForwardingWriteCallback = new WriteCallback() { // from class: com.bytedance.vmsdk.inspector_new.server.websocket.WebSocketSession.2
        @Override // com.bytedance.vmsdk.inspector_new.server.websocket.WriteCallback
        public void onSuccess() {
        }

        @Override // com.bytedance.vmsdk.inspector_new.server.websocket.WriteCallback
        public void onFailure(IOException iOException) {
            WebSocketSession.this.signalError(iOException);
        }
    };

    public void markSentClose() {
        this.mSentClose = true;
    }

    @Override // com.bytedance.vmsdk.inspector_new.server.websocket.SimpleSession
    public boolean isOpen() {
        return this.mIsOpen.get();
    }

    public void markAndSignalOpen() {
        if (!this.mIsOpen.getAndSet(true)) {
            this.mEndpoint.onOpen(this);
        }
    }

    private boolean signalErrorIfNotOpen() {
        if (!isOpen()) {
            signalError(new IOException("Session is closed"));
            return true;
        }
        return false;
    }

    public void handle() throws IOException {
        markAndSignalOpen();
        try {
            this.mReadHandler.readLoop(this.mReadCallback);
        } catch (EOFException e) {
            CatcherTrace.reportThrowable(e, "c.b.vms.ins15.ser4.web3.web31", "h", "java/io/EOFException", ProfileManager.VERSION);
            markAndSignalClosed(1011, "EOF while reading");
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.vms.ins15.ser4.web3.web31", "h", "java/io/IOException", ProfileManager.VERSION);
            markAndSignalClosed(1006, null);
            throw e2;
        }
    }

    @Override // com.bytedance.vmsdk.inspector_new.server.websocket.SimpleSession
    public void sendBinary(byte[] bArr) {
        doWrite(FrameHelper.createBinaryFrame(bArr));
    }

    @Override // com.bytedance.vmsdk.inspector_new.server.websocket.SimpleSession
    public void sendText(String str) {
        doWrite(FrameHelper.createTextFrame(str));
    }

    public void signalError(IOException iOException) {
        this.mEndpoint.onError(this, iOException);
    }

    public void doWrite(Frame frame) {
        if (signalErrorIfNotOpen()) {
            return;
        }
        this.mWriteHandler.write(frame, this.mErrorForwardingWriteCallback);
    }

    @Override // com.bytedance.vmsdk.inspector_new.server.websocket.SimpleSession
    public void close(int i, String str) {
        sendClose(i, str);
        markAndSignalClosed(i, str);
    }

    public void markAndSignalClosed(int i, String str) {
        if (this.mIsOpen.getAndSet(false)) {
            this.mEndpoint.onClose(this, i, str);
        }
    }

    public void sendClose(int i, String str) {
        doWrite(FrameHelper.createCloseFrame(i, str));
        markSentClose();
    }

    public WebSocketSession(InputStream inputStream, OutputStream outputStream, SimpleEndpoint simpleEndpoint) {
        this.mReadHandler = new ReadHandler(inputStream, simpleEndpoint);
        this.mWriteHandler = new WriteHandler(outputStream);
        this.mEndpoint = simpleEndpoint;
    }
}
