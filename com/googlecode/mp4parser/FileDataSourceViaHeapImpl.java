package com.googlecode.mp4parser;

import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;

/* loaded from: classes30.dex */
public class FileDataSourceViaHeapImpl implements DataSource {
    public static Logger LOG = Logger.getLogger(FileDataSourceViaHeapImpl.class);
    public FileChannel fc;
    public String filename;

    public String toString() {
        return this.filename;
    }

    @Override // com.googlecode.mp4parser.DataSource, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.fc.close();
    }

    @Override // com.googlecode.mp4parser.DataSource
    public synchronized long size() {
        return this.fc.size();
    }

    @Override // com.googlecode.mp4parser.DataSource
    public synchronized long position() {
        return this.fc.position();
    }

    public FileDataSourceViaHeapImpl(FileChannel fileChannel) {
        this.fc = fileChannel;
        this.filename = "unknown";
    }

    @Override // com.googlecode.mp4parser.DataSource
    public synchronized void position(long j) {
        this.fc.position(j);
    }

    @Override // com.googlecode.mp4parser.DataSource
    public synchronized int read(ByteBuffer byteBuffer) {
        return this.fc.read(byteBuffer);
    }

    public FileDataSourceViaHeapImpl(File file) {
        this.fc = new FileInputStream(file).getChannel();
        this.filename = file.getName();
    }

    public FileDataSourceViaHeapImpl(String str) {
        File file = new File(str);
        this.fc = new FileInputStream(file).getChannel();
        this.filename = file.getName();
    }

    public FileDataSourceViaHeapImpl(FileChannel fileChannel, String str) {
        this.fc = fileChannel;
        this.filename = str;
    }

    @Override // com.googlecode.mp4parser.DataSource
    public synchronized ByteBuffer map(long j, long j2) {
        ByteBuffer byteBufferAllocate;
        byteBufferAllocate = ByteBuffer.allocate(CastUtils.l2i(j2));
        this.fc.read(byteBufferAllocate, j);
        return (ByteBuffer) byteBufferAllocate.rewind();
    }

    @Override // com.googlecode.mp4parser.DataSource
    public synchronized long transferTo(long j, long j2, WritableByteChannel writableByteChannel) {
        return this.fc.transferTo(j, j2, writableByteChannel);
    }
}
