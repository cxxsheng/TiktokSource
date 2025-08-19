package com.googlecode.mp4parser;

import com.googlecode.mp4parser.util.CastUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* loaded from: classes30.dex */
public class DirectFileReadDataSource implements DataSource {
    public String filename;
    public RandomAccessFile raf;

    public String toString() {
        return this.filename;
    }

    @Override // com.googlecode.mp4parser.DataSource, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.raf.close();
    }

    @Override // com.googlecode.mp4parser.DataSource
    public long position() {
        return this.raf.getFilePointer();
    }

    @Override // com.googlecode.mp4parser.DataSource
    public long size() {
        return this.raf.length();
    }

    @Override // com.googlecode.mp4parser.DataSource
    public void position(long j) throws IOException {
        this.raf.seek(j);
    }

    public DirectFileReadDataSource(File file) {
        this.raf = new RandomAccessFile(file, "r");
        this.filename = file.getName();
    }

    public int readAllInOnce(ByteBuffer byteBuffer) throws IOException {
        byte[] bArr = new byte[byteBuffer.remaining()];
        int i = this.raf.read(bArr);
        byteBuffer.put(bArr, 0, i);
        return i;
    }

    @Override // com.googlecode.mp4parser.DataSource
    public int read(ByteBuffer byteBuffer) throws IOException {
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[8192];
        int i = 0;
        while (i < iRemaining) {
            int i2 = this.raf.read(bArr, 0, Math.min(iRemaining - i, 8192));
            if (i2 < 0) {
                if (i == 0) {
                    return -1;
                }
                return i;
            }
            i += i2;
            byteBuffer.put(bArr, 0, i2);
        }
        return i;
    }

    @Override // com.googlecode.mp4parser.DataSource
    public ByteBuffer map(long j, long j2) throws IOException {
        this.raf.seek(j);
        byte[] bArr = new byte[CastUtils.l2i(j2)];
        this.raf.readFully(bArr);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.googlecode.mp4parser.DataSource
    public long transferTo(long j, long j2, WritableByteChannel writableByteChannel) {
        return writableByteChannel.write(map(j, j2));
    }
}
