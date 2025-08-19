package org.eclipse.mat.parser.io;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.OutputStream;
import org.eclipse.mat.parser.internal.Messages;

/* loaded from: classes49.dex */
public class BitOutputStream implements Flushable, Closeable {
    public int current;
    public OutputStream os;
    public int pos;
    public byte[] tempBuffer = new byte[128];
    public byte[] buffer = new byte[16384];
    public int avail = 16384;
    public int free = 8;

    private int align() throws IOException {
        int i = this.free;
        if (i == 8) {
            return 0;
        }
        writeInCurrent(0, i);
        return i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        flush();
        this.os.close();
        this.os = null;
        this.buffer = null;
        this.tempBuffer = null;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        align();
        this.os.write(this.buffer, 0, this.pos);
        this.pos = 0;
        this.avail = this.buffer.length;
        this.os.flush();
    }

    public int writeBit(int i) throws IOException {
        writeInCurrent(i, 1);
        return 1;
    }

    public BitOutputStream(OutputStream outputStream) {
        this.os = outputStream;
    }

    private void write(int i) throws IOException {
        int i2 = this.avail;
        this.avail = i2 - 1;
        if (i2 == 0) {
            OutputStream outputStream = this.os;
            if (outputStream != null) {
                byte[] bArr = this.buffer;
                if (bArr == null) {
                    outputStream.write(i);
                    this.avail = 0;
                    return;
                } else {
                    outputStream.write(bArr);
                    this.avail = this.buffer.length - 1;
                    this.pos = 0;
                }
            } else {
                this.avail = 0;
                throw new IOException(Messages.BitOutputStream_Error_ArrayFull);
            }
        }
        byte[] bArr2 = this.buffer;
        int i3 = this.pos;
        this.pos = i3 + 1;
        bArr2[i3] = (byte) i;
    }

    private int writeInCurrent(int i, int i2) throws IOException {
        int i3 = this.free - i2;
        this.free = i3;
        int i4 = ((i & ((1 << i2) - 1)) << i3) | this.current;
        this.current = i4;
        if (i3 == 0) {
            write(i4);
            this.free = 8;
            this.current = 0;
        }
        return i2;
    }

    public int writeInt(int i, int i2) throws IOException {
        int i3 = this.free;
        if (i2 <= i3) {
            writeInCurrent(i, i2);
            return i2;
        }
        int i4 = (i2 - i3) & 7;
        int i5 = (i2 - i3) >> 3;
        if (i4 != 0) {
            this.tempBuffer[i5] = (byte) i;
            i >>= i4;
        }
        int i6 = i5;
        while (true) {
            int i7 = i6 - 1;
            if (i6 == 0) {
                break;
            }
            this.tempBuffer[i7] = (byte) i;
            i >>>= 8;
            i6 = i7;
        }
        writeInCurrent(i, this.free);
        for (int i8 = 0; i8 < i5; i8++) {
            write(this.tempBuffer[i8]);
        }
        if (i4 != 0) {
            writeInCurrent(this.tempBuffer[i5], i4);
        }
        return i2;
    }
}
