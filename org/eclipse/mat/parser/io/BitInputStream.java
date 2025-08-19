package org.eclipse.mat.parser.io;

import java.io.Closeable;
import java.io.EOFException;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes49.dex */
public class BitInputStream implements Flushable, Closeable {
    public int avail;
    public byte[] buffer = new byte[16384];
    public int current;
    public int fill;
    public InputStream is;
    public int pos;

    @Override // java.io.Flushable
    public void flush() {
        this.avail = 0;
        this.pos = 0;
        this.fill = 0;
    }

    public int readBit() {
        return readFromCurrent(1);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.is.close();
        this.is = null;
        this.buffer = null;
    }

    private int read() throws IOException {
        if (this.avail == 0) {
            int i = this.is.read(this.buffer);
            this.avail = i;
            if (i != -1) {
                this.pos = 0;
            } else {
                this.avail = 0;
                throw new EOFException();
            }
        }
        this.avail--;
        byte[] bArr = this.buffer;
        int i2 = this.pos;
        this.pos = i2 + 1;
        return bArr[i2] & 255;
    }

    public BitInputStream(InputStream inputStream) {
        this.is = inputStream;
    }

    private int readFromCurrent(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.fill == 0) {
            this.current = read();
            this.fill = 8;
        }
        int i2 = this.current;
        int i3 = this.fill - i;
        this.fill = i3;
        return ((1 << i) - 1) & (i2 >>> i3);
    }

    public int readInt(int i) {
        int i2 = this.fill;
        if (i <= i2) {
            return readFromCurrent(i);
        }
        int i3 = i - i2;
        int fromCurrent = readFromCurrent(i2);
        int i4 = i3 >> 3;
        while (true) {
            int i5 = i4 - 1;
            if (i4 != 0) {
                fromCurrent = (fromCurrent << 8) | read();
                i4 = i5;
            } else {
                int i6 = i3 & 7;
                return readFromCurrent(i6) | (fromCurrent << i6);
            }
        }
    }
}
