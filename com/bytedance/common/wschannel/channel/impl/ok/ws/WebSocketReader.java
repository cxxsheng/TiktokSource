package com.bytedance.common.wschannel.channel.impl.ok.ws;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* loaded from: classes47.dex */
public final class WebSocketReader {
    public boolean closed;
    public final FrameCallback frameCallback;
    public long frameLength;
    public final boolean isClient;
    public boolean isControlFrame;
    public boolean isFinalFrame;
    public final Buffer.UnsafeCursor maskCursor;
    public final byte[] maskKey;
    public int opcode;
    public final long readLimitLength;
    public final BufferedSource source;
    public final Buffer controlFrameBuffer = new Buffer();
    public final Buffer messageFrameBuffer = new Buffer();

    public interface FrameCallback {
        void onReadClose(int i, String str);

        void onReadMessage(String str);

        void onReadMessage(ByteString byteString);

        void onReadPing(ByteString byteString);

        void onReadPong(ByteString byteString);
    }

    private void readUntilNonControlFrame() throws IOException {
        while (!this.closed) {
            readHeader();
            long j = this.frameLength;
            if (j > this.readLimitLength) {
                throwFrame(j);
                return;
            } else if (this.isControlFrame) {
                readControlFrame();
            } else {
                return;
            }
        }
    }

    public void processNextFrame() throws IOException {
        readHeader();
        long j = this.frameLength;
        if (j > this.readLimitLength) {
            throwFrame(j);
        } else if (this.isControlFrame) {
            readControlFrame();
        } else {
            readMessageFrame();
        }
    }

    private void readMessageFrame() throws IOException {
        int i = this.opcode;
        if (i != 1 && i != 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknown opcode: ");
            sb.append(Integer.toHexString(i));
            throw new ProtocolException(StringBuilderCache.release(sb));
        }
        readMessage();
        if (i == 1) {
            this.frameCallback.onReadMessage(this.messageFrameBuffer.readUtf8());
        } else {
            this.frameCallback.onReadMessage(this.messageFrameBuffer.readByteString());
        }
    }

    private void readMessage() throws IOException {
        while (!this.closed) {
            long j = this.frameLength;
            if (j > 0) {
                this.source.readFully(this.messageFrameBuffer, j);
                if (!this.isClient) {
                    this.messageFrameBuffer.readAndWriteUnsafe(this.maskCursor);
                    this.maskCursor.seek(this.messageFrameBuffer.size() - this.frameLength);
                    WebSocketProtocol.toggleMask(this.maskCursor, this.maskKey);
                    this.maskCursor.close();
                }
            }
            if (this.isFinalFrame) {
                return;
            }
            readUntilNonControlFrame();
            if (this.opcode != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Expected continuation opcode. Got: ");
                sb.append(Integer.toHexString(this.opcode));
                throw new ProtocolException(StringBuilderCache.release(sb));
            }
        }
        throw new IOException("closed");
    }

    private void readControlFrame() throws ProtocolException, EOFException {
        short s;
        String utf8;
        long j = this.frameLength;
        if (j > 0) {
            this.source.readFully(this.controlFrameBuffer, j);
            if (!this.isClient) {
                this.controlFrameBuffer.readAndWriteUnsafe(this.maskCursor);
                this.maskCursor.seek(0L);
                WebSocketProtocol.toggleMask(this.maskCursor, this.maskKey);
                this.maskCursor.close();
            }
        }
        int i = this.opcode;
        if (i == 9) {
            this.frameCallback.onReadPing(this.controlFrameBuffer.readByteString());
            return;
        }
        if (i == 10) {
            this.frameCallback.onReadPong(this.controlFrameBuffer.readByteString());
            return;
        }
        if (i == 8) {
            long size = this.controlFrameBuffer.size();
            if (size != 1) {
                if (size != 0) {
                    s = this.controlFrameBuffer.readShort();
                    utf8 = this.controlFrameBuffer.readUtf8();
                    String strCloseCodeExceptionMessage = WebSocketProtocol.closeCodeExceptionMessage(s);
                    if (strCloseCodeExceptionMessage != null) {
                        throw new ProtocolException(strCloseCodeExceptionMessage);
                    }
                } else {
                    s = 1005;
                    utf8 = "";
                }
                this.frameCallback.onReadClose(s, utf8);
                this.closed = true;
                return;
            }
            throw new ProtocolException("Malformed close payload length of 1.");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unknown control opcode: ");
        sb.append(Integer.toHexString(this.opcode));
        throw new ProtocolException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Finally extract failed */
    private void readHeader() throws IOException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String str;
        if (!this.closed) {
            long jTimeoutNanos = this.source.timeout().timeoutNanos();
            this.source.timeout().clearTimeout();
            try {
                int i = this.source.readByte() & 255;
                this.source.timeout().timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                this.opcode = i & 15;
                boolean z6 = true;
                if ((i & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.isFinalFrame = z;
                if ((i & 8) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.isControlFrame = z2;
                if (z2 && !z) {
                    throw new ProtocolException("Control frames must be final.");
                }
                if ((i & 64) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((i & 32) != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((i & 16) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z3 && !z4 && !z5) {
                    int i2 = this.source.readByte() & 255;
                    if ((i2 & 128) == 0) {
                        z6 = false;
                    }
                    if (z6 == this.isClient) {
                        if (this.isClient) {
                            str = "Server-sent frames must not be masked.";
                        } else {
                            str = "Client-sent frames must be masked.";
                        }
                        throw new ProtocolException(str);
                    }
                    long j = i2 & NitaOptAB.OPEN_ALL;
                    this.frameLength = j;
                    if (j == 126) {
                        this.frameLength = this.source.readShort() & EnvExperiment.INTERVAL_MASK;
                    } else if (j == 127) {
                        long j2 = this.source.readLong();
                        this.frameLength = j2;
                        if (j2 < 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Frame length 0x");
                            sb.append(Long.toHexString(this.frameLength));
                            sb.append(" > 0x7FFFFFFFFFFFFFFF");
                            throw new ProtocolException(StringBuilderCache.release(sb));
                        }
                    }
                    if (this.isControlFrame && this.frameLength > 125) {
                        throw new ProtocolException("Control frame must be less than 125B.");
                    }
                    if (z6) {
                        this.source.readFully(this.maskKey);
                        return;
                    }
                    return;
                }
                throw new ProtocolException("Reserved flags are unsupported.");
            } catch (Throwable th) {
                this.source.timeout().timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                throw th;
            }
        }
        throw new IOException("closed");
    }

    private void throwFrame(long j) {
        try {
            this.source.skip(j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.cha1.im.ok.ws.WebSocketReader", "throwFrame", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public WebSocketReader(boolean z, BufferedSource bufferedSource, FrameCallback frameCallback, long j) {
        byte[] bArr;
        if (bufferedSource != null) {
            if (frameCallback != null) {
                this.isClient = z;
                this.source = bufferedSource;
                this.frameCallback = frameCallback;
                this.readLimitLength = j;
                if (z) {
                    bArr = null;
                } else {
                    bArr = new byte[4];
                }
                this.maskKey = bArr;
                this.maskCursor = z ? null : new Buffer.UnsafeCursor();
                return;
            }
            throw new NullPointerException("frameCallback == null");
        }
        throw new NullPointerException("source == null");
    }
}
