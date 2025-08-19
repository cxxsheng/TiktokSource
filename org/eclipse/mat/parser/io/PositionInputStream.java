package org.eclipse.mat.parser.io;

import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.eclipse.mat.parser.internal.Messages;

/* loaded from: classes49.dex */
public class PositionInputStream extends FilterInputStream implements DataInput {
    public long position;
    public final byte[] readBuffer;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    public long position() {
        return this.position;
    }

    @Override // java.io.DataInput
    public String readLine() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.DataInput
    public String readUTF() {
        return DataInputStream.readUTF(this);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException(Messages.PositionInputStream_reset);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i = super.read();
        if (i != -1) {
            this.position++;
        }
        return i;
    }

    @Override // java.io.DataInput
    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        readFully(this.readBuffer, 0, 4);
        return readInt(this.readBuffer, 0);
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        readFully(this.readBuffer, 0, 8);
        return readLong(this.readBuffer, 0);
    }

    @Override // java.io.DataInput
    public boolean readBoolean() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        if (i >= 0) {
            this.position++;
            if (i != 0) {
                return true;
            }
            return false;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public byte readByte() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        if (i >= 0) {
            this.position++;
            return (byte) i;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        if (i >= 0) {
            this.position++;
            return i;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public char readChar() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        int i2 = ((FilterInputStream) this).in.read();
        if ((i | i2) >= 0) {
            this.position += 2;
            return (char) ((i << 8) + (i2 << 0));
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public short readShort() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        int i2 = ((FilterInputStream) this).in.read();
        if ((i | i2) >= 0) {
            this.position += 2;
            return (short) ((i << 8) + (i2 << 0));
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        int i2 = ((FilterInputStream) this).in.read();
        if ((i | i2) >= 0) {
            this.position += 2;
            return (i << 8) + (i2 << 0);
        }
        throw new EOFException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        throw new UnsupportedOperationException(Messages.PositionInputStream_mark);
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        readFully(bArr, 0, bArr.length);
    }

    public PositionInputStream(InputStream inputStream) {
        super(inputStream);
        this.readBuffer = new byte[32];
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long jSkip = super.skip(j);
        this.position += jSkip;
        return jSkip;
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i) {
        int i2 = 0;
        while (i2 < i) {
            int iSkip = (int) skip(i - i2);
            if (iSkip <= 0) {
                break;
            }
            i2 += iSkip;
        }
        return i2;
    }

    public final int skipBytes(long j) {
        int iSkip;
        int i = 0;
        while (true) {
            long j2 = i;
            if (j2 >= j || (iSkip = (int) skip(j - j2)) <= 0) {
                break;
            }
            i += iSkip;
        }
        return i;
    }

    public int readIntArray(int[] iArr) throws IOException {
        int length = iArr.length * 4;
        byte[] bArr = this.readBuffer;
        if (length > bArr.length) {
            bArr = new byte[length];
        }
        if (read(bArr, 0, length) != length) {
            throw new IOException();
        }
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = readInt(bArr, i * 4);
        }
        return iArr.length;
    }

    public int readLongArray(long[] jArr) throws IOException {
        int length = jArr.length * 8;
        byte[] bArr = this.readBuffer;
        if (length > bArr.length) {
            bArr = new byte[length];
        }
        if (read(bArr, 0, length) != length) {
            throw new IOException();
        }
        for (int i = 0; i < jArr.length; i++) {
            jArr[i] = readLong(bArr, i * 8);
        }
        return jArr.length;
    }

    public void seek(long j) throws IOException {
        if (((FilterInputStream) this).in instanceof BufferedRandomAccessInputStream) {
            this.position = j;
            ((BufferedRandomAccessInputStream) ((FilterInputStream) this).in).seek(j);
        } else {
            if (((FilterInputStream) this).in instanceof SimpleBufferedRandomAccessInputStream) {
                this.position = j;
                ((SimpleBufferedRandomAccessInputStream) ((FilterInputStream) this).in).seek(j);
                return;
            }
            throw new UnsupportedOperationException(Messages.PositionInputStream_seek);
        }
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

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = super.read(bArr, i, i2);
        if (i3 != -1) {
            this.position += i3;
        }
        return i3;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        while (i3 < i2) {
            int i4 = read(bArr, i + i3, i2 - i3);
            if (i4 >= 0) {
                i3 += i4;
            } else {
                throw new EOFException();
            }
        }
    }
}
