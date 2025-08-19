package org.eclipse.mat.parser.io;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* loaded from: classes49.dex */
public class SimpleBufferedRandomAccessInputStream extends InputStream {
    public int buf_end;
    public int buf_pos;
    public byte[] buffer;
    public RandomAccessFile raf;
    public byte[] readBuffer;
    public long real_pos;

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    private void invalidate() {
        this.buf_end = 0;
        this.buf_pos = 0;
        this.real_pos = this.raf.getFilePointer();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.raf.close();
        this.buffer = null;
    }

    public long getFilePointer() {
        return (this.real_pos - this.buf_end) + this.buf_pos;
    }

    private int fillBuffer() throws IOException {
        int i = this.raf.read(this.buffer);
        if (i >= 0) {
            this.real_pos += i;
            this.buf_end = i;
            this.buf_pos = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final int read() {
        if ((this.buf_pos >= this.buf_end && fillBuffer() < 0) || this.buf_end == 0) {
            return -1;
        }
        byte[] bArr = this.buffer;
        int i = this.buf_pos;
        this.buf_pos = i + 1;
        return bArr[i] & 255;
    }

    public final int readInt() throws IOException {
        int i = this.buf_pos;
        if (i + 4 < this.buf_end) {
            int i2 = readInt(this.buffer, i);
            this.buf_pos += 4;
            return i2;
        }
        if (read(this.readBuffer, 0, 4) == 4) {
            return readInt(this.readBuffer, 0);
        }
        throw new IOException();
    }

    public final long readLong() throws IOException {
        int i = this.buf_pos;
        if (i + 8 < this.buf_end) {
            long j = readLong(this.buffer, i);
            this.buf_pos += 8;
            return j;
        }
        if (read(this.readBuffer, 0, 8) == 8) {
            return readLong(this.readBuffer, 0);
        }
        throw new IOException();
    }

    public SimpleBufferedRandomAccessInputStream(RandomAccessFile randomAccessFile) {
        this(randomAccessFile, 8192);
    }

    public void seek(long j) throws IOException {
        int i;
        int i2 = (int) (this.real_pos - j);
        if (i2 >= 0 && i2 <= (i = this.buf_end)) {
            this.buf_pos = i - i2;
        } else {
            this.raf.seek(j);
            invalidate();
        }
    }

    public int readIntArray(int[] iArr) throws IOException {
        byte[] bArr;
        int length = iArr.length * 4;
        int i = this.buf_pos;
        if (i + length < this.buf_end) {
            bArr = this.buffer;
            this.buf_pos = length + i;
        } else {
            bArr = this.readBuffer;
            if (length > bArr.length) {
                bArr = new byte[length];
            }
            if (read(bArr, 0, length) == length) {
                i = 0;
            } else {
                throw new IOException();
            }
        }
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr[i2] = readInt(bArr, (i2 * 4) + i);
        }
        return iArr.length;
    }

    public int readLongArray(long[] jArr) throws IOException {
        byte[] bArr;
        int length = jArr.length * 8;
        int i = this.buf_pos;
        if (i + length < this.buf_end) {
            bArr = this.buffer;
            this.buf_pos = length + i;
        } else {
            bArr = this.readBuffer;
            if (length > bArr.length) {
                bArr = new byte[length];
            }
            if (read(bArr, 0, length) == length) {
                i = 0;
            } else {
                throw new IOException();
            }
        }
        for (int i2 = 0; i2 < jArr.length; i2++) {
            jArr[i2] = readLong(bArr, (i2 * 8) + i);
        }
        return jArr.length;
    }

    public SimpleBufferedRandomAccessInputStream(RandomAccessFile randomAccessFile, int i) {
        this.readBuffer = new byte[32];
        this.raf = randomAccessFile;
        invalidate();
        this.buffer = new byte[i];
    }

    public static final int readInt(byte[] bArr, int i) throws EOFException {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        int i5 = bArr[i + 3] & 255;
        if ((i2 | i3 | i4 | i5) >= 0) {
            return (i2 << 24) + (i3 << 16) + (i4 << 8) + (i5 << 0);
        }
        throw new EOFException();
    }

    public static final long readLong(byte[] bArr, int i) {
        return (bArr[i] << 56) + ((bArr[i + 1] & 255) << 48) + ((bArr[i + 2] & 255) << 40) + ((bArr[i + 3] & 255) << 32) + ((bArr[i + 4] & 255) << 24) + ((bArr[i + 5] & 255) << 16) + ((bArr[i + 6] & 255) << 8) + ((bArr[i + 7] & 255) << 0);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int i3 = 0;
        if (i2 == 0) {
            return 0;
        }
        if ((this.buf_pos >= this.buf_end && fillBuffer() < 0) || this.buf_end == 0) {
            return -1;
        }
        while (i3 < i2) {
            if (this.buf_pos >= this.buf_end && fillBuffer() < 0) {
                return i3;
            }
            int iMin = Math.min(i2 - i3, this.buf_end - this.buf_pos);
            System.arraycopy(this.buffer, this.buf_pos, bArr, i + i3, iMin);
            this.buf_pos += iMin;
            i3 += iMin;
        }
        return i3;
    }
}
