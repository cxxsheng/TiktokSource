package kotlin.io.encoding;

import java.io.IOException;
import java.io.InputStream;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DecodeInputStream extends InputStream {
    public final Base64 base64;
    public final byte[] byteBuffer;
    public int byteBufferEndIndex;
    public int byteBufferStartIndex;
    public final InputStream input;
    public boolean isClosed;
    public boolean isEOF;
    public final byte[] singleByteBuffer;
    public final byte[] symbolBuffer;

    private final int getByteBufferLength() {
        return this.byteBufferEndIndex - this.byteBufferStartIndex;
    }

    private final void resetByteBufferIfEmpty() {
        if (this.byteBufferStartIndex == this.byteBufferEndIndex) {
            this.byteBufferStartIndex = 0;
            this.byteBufferEndIndex = 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.isClosed) {
            this.isClosed = true;
            this.input.close();
        }
    }

    private final int readNextSymbol() throws IOException {
        int i;
        if (!this.base64.isMimeScheme$kotlin_stdlib()) {
            return this.input.read();
        }
        do {
            i = this.input.read();
            if (i == -1) {
                break;
            }
        } while (!Base64Kt.isInMimeAlphabet(i));
        return i;
    }

    private final void shiftByteBufferToStartIfNeeded() {
        byte[] bArr = this.byteBuffer;
        int length = bArr.length;
        int i = this.byteBufferEndIndex;
        if ((this.symbolBuffer.length / 4) * 3 > length - i) {
            ArraysKt.copyInto(bArr, bArr, 0, this.byteBufferStartIndex, i);
            this.byteBufferEndIndex -= this.byteBufferStartIndex;
            this.byteBufferStartIndex = 0;
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i = this.byteBufferStartIndex;
        if (i < this.byteBufferEndIndex) {
            int i2 = this.byteBuffer[i] & 255;
            this.byteBufferStartIndex = i + 1;
            resetByteBufferIfEmpty();
            return i2;
        }
        int i3 = read(this.singleByteBuffer, 0, 1);
        if (i3 == -1) {
            return -1;
        }
        if (i3 == 1) {
            return this.singleByteBuffer[0] & 255;
        }
        "Unreachable".toString();
        throw new IllegalStateException("Unreachable");
    }

    private final int handlePaddingSymbol(int i) throws IOException {
        this.symbolBuffer[i] = 61;
        if ((i & 3) == 2) {
            int nextSymbol = readNextSymbol();
            if (nextSymbol >= 0) {
                this.symbolBuffer[i + 1] = (byte) nextSymbol;
            }
            return i + 2;
        }
        return i + 1;
    }

    public DecodeInputStream(InputStream input, Base64 base64) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(base64, "base64");
        this.input = input;
        this.base64 = base64;
        this.singleByteBuffer = new byte[1];
        this.symbolBuffer = new byte[1024];
        this.byteBuffer = new byte[1024];
    }

    private final void copyByteBufferInto(byte[] bArr, int i, int i2) {
        byte[] bArr2 = this.byteBuffer;
        int i3 = this.byteBufferStartIndex;
        ArraysKt.copyInto(bArr2, bArr, i, i3, i3 + i2);
        this.byteBufferStartIndex += i2;
        resetByteBufferIfEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0078, code lost:
    
        if (r5 != r12) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007a, code lost:
    
        if (r0 == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007f, code lost:
    
        return r5 - r12;
     */
    @Override // java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int read(byte[] r11, int r12, int r13) throws java.io.IOException {
        /*
            r10 = this;
            java.lang.String r0 = "destination"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            if (r12 < 0) goto L88
            if (r13 < 0) goto L88
            int r8 = r12 + r13
            int r0 = r11.length
            if (r8 > r0) goto L88
            boolean r0 = r10.isClosed
            if (r0 != 0) goto L80
            boolean r0 = r10.isEOF
            r7 = -1
            if (r0 == 0) goto L18
            return r7
        L18:
            r0 = 0
            if (r13 != 0) goto L1c
            return r0
        L1c:
            int r0 = r10.getByteBufferLength()
            if (r0 < r13) goto L26
            r10.copyByteBufferInto(r11, r12, r13)
            return r13
        L26:
            int r0 = r10.getByteBufferLength()
            int r13 = r13 - r0
            int r0 = r13 + 3
            r9 = 1
            int r0 = r0 - r9
            int r0 = r0 / 3
            int r6 = r0 * 4
            r5 = r12
        L34:
            boolean r0 = r10.isEOF
            if (r0 != 0) goto L78
            if (r6 <= 0) goto L78
            byte[] r0 = r10.symbolBuffer
            int r0 = r0.length
            int r4 = java.lang.Math.min(r0, r6)
            r3 = 0
        L42:
            boolean r0 = r10.isEOF
            if (r0 != 0) goto L71
            if (r3 >= r4) goto L64
            int r2 = r10.readNextSymbol()
            if (r2 == r7) goto L61
            r0 = 61
            if (r2 == r0) goto L5a
            byte[] r1 = r10.symbolBuffer
            byte r0 = (byte) r2
            r1[r3] = r0
            int r3 = r3 + 1
            goto L42
        L5a:
            int r3 = r10.handlePaddingSymbol(r3)
            r10.isEOF = r9
            goto L42
        L61:
            r10.isEOF = r9
            goto L42
        L64:
            if (r3 == r4) goto L71
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            r0.toString()
            r1.<init>(r0)
            throw r1
        L71:
            int r6 = r6 - r3
            int r0 = r10.decodeSymbolBufferInto(r11, r5, r8, r3)
            int r5 = r5 + r0
            goto L34
        L78:
            if (r5 != r12) goto L7d
            if (r0 == 0) goto L7d
            return r7
        L7d:
            int r7 = r5 - r12
            return r7
        L80:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r0 = "The input stream is closed."
            r1.<init>(r0)
            throw r1
        L88:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "offset: "
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = ", length: "
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = ", buffer size: "
            r1.append(r0)
            int r0 = r11.length
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.encoding.DecodeInputStream.read(byte[], int, int):int");
    }

    private final int decodeSymbolBufferInto(byte[] bArr, int i, int i2, int i3) {
        int i4 = this.byteBufferEndIndex;
        this.byteBufferEndIndex = i4 + this.base64.decodeIntoByteArray(this.symbolBuffer, this.byteBuffer, i4, 0, i3);
        int iMin = Math.min(getByteBufferLength(), i2 - i);
        copyByteBufferInto(bArr, i, iMin);
        shiftByteBufferToStartIfNeeded();
        return iMin;
    }
}
