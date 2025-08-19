package com.bytedance.starkcontainer.xz;

import com.he.Library;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes4.dex */
public class XzNativeInputStream extends InputStream {
    public int clientOutPos;
    public InputStream inFile;
    public int inPos;
    public int inSize;
    public int outPos;
    public int threadId;
    public byte[] inBuf = new byte[32768];
    public byte[] outBuf = new byte[32768];
    public long state = 1;

    public static native void closeContext(int i);

    public static native int initContext();

    public native long decompressByXZ(int i, byte[] bArr, int i2, int i3, byte[] bArr2, int i4);

    static {
        Library.load("xz");
        Library.load("xz-main-stark");
    }

    private void register() {
        synchronized (XzNativeInputStream.class) {
            this.threadId = initContext();
        }
    }

    private void decodeMoreBytes() {
        int i = this.threadId;
        byte[] bArr = this.inBuf;
        int i2 = this.inPos;
        int i3 = this.inSize;
        byte[] bArr2 = this.outBuf;
        long jDecompressByXZ = decompressByXZ(i, bArr, i2, i3, bArr2, bArr2.length);
        this.inPos = (int) (jDecompressByXZ >>> 32);
        this.outPos = (int) jDecompressByXZ;
        this.clientOutPos = 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.inFile.close();
        if (this.state != 0) {
            synchronized (XzNativeInputStream.class) {
                closeContext(this.threadId);
            }
            this.state = 0L;
        }
    }

    private boolean readMoreInput() throws IOException {
        this.inSize = 0;
        this.inPos = 0;
        while (true) {
            int i = this.inSize;
            if (i >= 32768) {
                return true;
            }
            InputStream inputStream = this.inFile;
            byte[] bArr = this.inBuf;
            int i2 = inputStream.read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                if (this.inSize <= 0) {
                    return false;
                }
                return true;
            }
            this.inSize = i2 + this.inSize;
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.state != 0) {
            if (this.clientOutPos == this.outPos) {
                if (this.inPos == this.inSize && !readMoreInput()) {
                    return -1;
                }
                decodeMoreBytes();
            }
            byte[] bArr = this.outBuf;
            int i = this.clientOutPos;
            this.clientOutPos = i + 1;
            return bArr[i];
        }
        throw new IOException("Stream closed");
    }

    public XzNativeInputStream(InputStream inputStream) {
        this.inFile = inputStream;
        register();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        if (i2 >= 0 && i >= 0 && i + i2 <= bArr.length) {
            if (this.state != 0) {
                int i4 = i2;
                while (i3 < i2) {
                    int i5 = this.clientOutPos;
                    int i6 = this.outPos;
                    if (i5 < i6) {
                        int iMin = Math.min(i4, i6 - i5);
                        System.arraycopy(this.outBuf, this.clientOutPos, bArr, i, iMin);
                        this.clientOutPos += iMin;
                        i4 -= iMin;
                        i += iMin;
                        i3 += iMin;
                    } else {
                        if (this.inPos == this.inSize && !readMoreInput()) {
                            if (i3 == 0) {
                                return -1;
                            }
                            return i3;
                        }
                        decodeMoreBytes();
                    }
                }
                return i3;
            }
            throw new IOException("Stream closed");
        }
        throw new IndexOutOfBoundsException(String.format("buf.length = %d, off = %d, len = %d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
    }
}
