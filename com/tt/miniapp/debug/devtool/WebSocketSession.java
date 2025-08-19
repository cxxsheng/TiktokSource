package com.tt.miniapp.debug.devtool;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes40.dex */
public final class WebSocketSession {
    public final int CLOSED_ABNORMALLY;
    public final int NORMAL_CLOSURE;
    public final int PROTOCOL_ERROR;
    public final String TAG;
    public final int UNEXPECTED_CONDITION;
    public final BufferedInputStream bufferInput;
    public final BufferedOutputStream bufferOutput;
    public final Callback callback;
    public final AtomicBoolean mIsOpen;
    public volatile boolean mSentClose;
    public final TechType techType;
    public final String uniqueId;

    public interface Callback {
        void onClose(WebSocketSession webSocketSession, int i, String str);

        void onError(WebSocketSession webSocketSession, Throwable th);

        void onMessage(WebSocketSession webSocketSession, String str);

        void onMessage(WebSocketSession webSocketSession, byte[] bArr, int i);

        void onOpen(WebSocketSession webSocketSession);
    }

    private final void markSentClose() {
        this.mSentClose = true;
    }

    private final boolean isOpen() {
        return this.mIsOpen.get();
    }

    private final void markAndSignalOpen() {
        if (!this.mIsOpen.getAndSet(true)) {
            this.callback.onOpen(this);
        }
    }

    private final boolean signalErrorIfNotOpen() {
        if (!isOpen()) {
            signalError(new IOException("Session is closed"));
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebSocketSession(id='");
        sb.append(this.uniqueId);
        sb.append("', callback=");
        sb.append(this.callback);
        sb.append(", mIsOpen=");
        sb.append(this.mIsOpen);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void handle() {
        markAndSignalOpen();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            WebSocketFrame webSocketFrame = new WebSocketFrame();
            do {
                webSocketFrame.readFrom(this.bufferInput);
                byteArrayOutputStream.write(webSocketFrame.payloadData, 0, (int) webSocketFrame.payloadLen);
                if (webSocketFrame.fin) {
                    byte[] completePayload = byteArrayOutputStream.toByteArray();
                    byte b = webSocketFrame.opcode;
                    Intrinsics.checkNotNullExpressionValue(completePayload, "completePayload");
                    onCompleteFrame(b, completePayload, completePayload.length);
                    byteArrayOutputStream.reset();
                }
            } while (webSocketFrame.opcode != 8);
        } catch (EOFException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.deb.dev3.web31", "h", "java/io/EOFException", ProfileManager.VERSION);
            markAndSignalClosed(this.UNEXPECTED_CONDITION, "EOF while reading");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.m.deb.dev3.web31", "h", "java/lang/Exception", ProfileManager.VERSION);
            markAndSignalClosed(this.CLOSED_ABNORMALLY, e2.toString());
        }
    }

    private final void signalError(IOException iOException) {
        this.callback.onError(this, iOException);
    }

    public final void sendBinary(byte[] payload) throws IOException {
        Intrinsics.checkNotNullParameter(payload, "payload");
        doWrite(WebSocketFrameHelper.INSTANCE.createBinaryFrame(payload));
    }

    public final void sendText(String payload) throws IOException {
        Intrinsics.checkNotNullParameter(payload, "payload");
        doWrite(WebSocketFrameHelper.INSTANCE.createTextFrame(payload));
    }

    private final void doWrite(WebSocketFrame webSocketFrame) throws IOException {
        try {
            if (signalErrorIfNotOpen()) {
                return;
            }
            webSocketFrame.writeTo(this.bufferOutput);
            this.bufferOutput.flush();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.deb.dev3.web31", "dowr", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.TAG, e);
        }
    }

    private final void markAndSignalClosed(int i, String str) {
        if (this.mIsOpen.getAndSet(false)) {
            this.callback.onClose(this, i, str);
        }
    }

    private final void sendClose(int i, String str) throws IOException {
        doWrite(WebSocketFrameHelper.INSTANCE.createCloseFrame(i, str));
        markSentClose();
    }

    public final void close(int i, String reasonPhrase) throws IOException {
        Intrinsics.checkNotNullParameter(reasonPhrase, "reasonPhrase");
        sendClose(i, reasonPhrase);
        markAndSignalClosed(i, reasonPhrase);
    }

    private final void onCompleteFrame(byte b, byte[] bArr, int i) throws IOException {
        int i2;
        String str;
        if (b == 8) {
            if (i >= 2) {
                i2 = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
                if (i > 2) {
                    str = new String(bArr, 2, i - 2, Charsets.UTF_8);
                } else {
                    str = "unknown";
                }
            } else {
                i2 = this.CLOSED_ABNORMALLY;
                str = "Unparseable close frame";
            }
            if (!this.mSentClose) {
                sendClose(this.NORMAL_CLOSURE, "Received close frame");
            }
            markAndSignalClosed(i2, str);
            return;
        }
        if (b == 9) {
            doWrite(WebSocketFrameHelper.INSTANCE.createPongFrame(bArr, i));
            return;
        }
        if (b == 10) {
            return;
        }
        if (b == 1) {
            this.callback.onMessage(this, new String(bArr, 0, i, Charsets.UTF_8));
            return;
        }
        if (b == 2) {
            this.callback.onMessage(this, bArr, i);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unsupported frame opcode=");
        sb.append((int) b);
        signalError(new IOException(StringBuilderCache.release(sb)));
    }

    public WebSocketSession(TechType techType, String uniqueId, BufferedInputStream bufferInput, BufferedOutputStream bufferOutput, Callback callback) {
        Intrinsics.checkNotNullParameter(techType, "techType");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(bufferInput, "bufferInput");
        Intrinsics.checkNotNullParameter(bufferOutput, "bufferOutput");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.techType = techType;
        this.uniqueId = uniqueId;
        this.bufferInput = bufferInput;
        this.bufferOutput = bufferOutput;
        this.callback = callback;
        this.TAG = "WebSocketSession";
        this.NORMAL_CLOSURE = 1000;
        this.PROTOCOL_ERROR = 1002;
        this.CLOSED_ABNORMALLY = 1006;
        this.UNEXPECTED_CONDITION = 1011;
        this.mIsOpen = new AtomicBoolean(false);
    }
}
