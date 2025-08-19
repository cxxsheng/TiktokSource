package kotlin.io.encoding;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class EncodeOutputStream extends OutputStream {
    public final Base64 base64;
    public final byte[] byteBuffer;
    public int byteBufferLength;
    public boolean isClosed;
    public int lineLength;
    public final OutputStream output;
    public final byte[] symbolBuffer;

    private final void checkOpen() throws IOException {
        if (!this.isClosed) {
        } else {
            throw new IOException("The output stream is closed.");
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        checkOpen();
        this.output.flush();
    }

    private final void encodeByteBufferIntoOutput() {
        if (encodeIntoOutput(this.byteBuffer, 0, this.byteBufferLength) == 4) {
            this.byteBufferLength = 0;
        } else {
            "Check failed.".toString();
            throw new IllegalStateException("Check failed.");
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.isClosed) {
            this.isClosed = true;
            if (this.byteBufferLength != 0) {
                encodeByteBufferIntoOutput();
            }
            this.output.close();
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        checkOpen();
        byte[] bArr = this.byteBuffer;
        int i2 = this.byteBufferLength;
        int i3 = i2 + 1;
        this.byteBufferLength = i3;
        bArr[i2] = (byte) i;
        if (i3 == 3) {
            encodeByteBufferIntoOutput();
        }
    }

    public EncodeOutputStream(OutputStream output, Base64 base64) {
        int i;
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(base64, "base64");
        this.output = output;
        this.base64 = base64;
        if (base64.isMimeScheme$kotlin_stdlib()) {
            i = 76;
        } else {
            i = -1;
        }
        this.lineLength = i;
        this.symbolBuffer = new byte[1024];
        this.byteBuffer = new byte[3];
    }

    private final int copyIntoByteBuffer(byte[] bArr, int i, int i2) {
        int iMin = Math.min(3 - this.byteBufferLength, i2 - i);
        ArraysKt.copyInto(bArr, this.byteBuffer, this.byteBufferLength, i, i + iMin);
        int i3 = this.byteBufferLength + iMin;
        this.byteBufferLength = i3;
        if (i3 == 3) {
            encodeByteBufferIntoOutput();
        }
        return iMin;
    }

    private final int encodeIntoOutput(byte[] bArr, int i, int i2) throws IOException {
        int iEncodeIntoByteArray = this.base64.encodeIntoByteArray(bArr, this.symbolBuffer, 0, i, i2);
        if (this.lineLength == 0) {
            this.output.write(Base64.Default.getMimeLineSeparatorSymbols$kotlin_stdlib());
            this.lineLength = 76;
            if (iEncodeIntoByteArray > 76) {
                "Check failed.".toString();
                throw new IllegalStateException("Check failed.");
            }
        }
        this.output.write(this.symbolBuffer, 0, iEncodeIntoByteArray);
        this.lineLength -= iEncodeIntoByteArray;
        return iEncodeIntoByteArray;
    }

    @Override // java.io.OutputStream
    public void write(byte[] source, int i, int i2) throws IOException {
        int i3;
        boolean z;
        int length;
        Intrinsics.checkNotNullParameter(source, "source");
        checkOpen();
        if (i >= 0 && i2 >= 0 && (i3 = i + i2) <= source.length) {
            if (i2 == 0) {
                return;
            }
            int i4 = this.byteBufferLength;
            if (i4 < 3) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (i4 != 0) {
                    i += copyIntoByteBuffer(source, i, i3);
                    if (this.byteBufferLength != 0) {
                        return;
                    }
                }
                while (i + 3 <= i3) {
                    if (this.base64.isMimeScheme$kotlin_stdlib()) {
                        length = this.lineLength;
                    } else {
                        length = this.symbolBuffer.length;
                    }
                    int iMin = Math.min(length / 4, (i3 - i) / 3);
                    int i5 = (iMin * 3) + i;
                    if (encodeIntoOutput(source, i, i5) == iMin * 4) {
                        i = i5;
                    } else {
                        "Check failed.".toString();
                        throw new IllegalStateException("Check failed.");
                    }
                }
                ArraysKt.copyInto(source, this.byteBuffer, 0, i, i3);
                this.byteBufferLength = i3 - i;
                return;
            }
            "Check failed.".toString();
            throw new IllegalStateException("Check failed.");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("offset: ");
        sb.append(i);
        sb.append(", length: ");
        sb.append(i2);
        sb.append(", source size: ");
        sb.append(source.length);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }
}
