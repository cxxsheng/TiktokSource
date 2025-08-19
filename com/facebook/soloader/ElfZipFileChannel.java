package com.facebook.soloader;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes30.dex */
public class ElfZipFileChannel implements ElfByteChannel {
    public InputStream mIs;
    public final long mLength;
    public boolean mOpened = true;
    public long mPos;
    public final ZipEntry mZipEntry;
    public final ZipFile mZipFile;

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.mOpened;
    }

    @Override // com.facebook.soloader.ElfByteChannel
    public long position() {
        return this.mPos;
    }

    @Override // com.facebook.soloader.ElfByteChannel
    public long size() {
        return this.mLength;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.mIs;
        if (inputStream != null) {
            inputStream.close();
            this.mOpened = false;
        }
    }

    @Override // com.facebook.soloader.ElfByteChannel, java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return read(byteBuffer, this.mPos);
    }

    @Override // com.facebook.soloader.ElfByteChannel
    public ElfByteChannel truncate(long j) {
        throw new UnsupportedOperationException("ElfZipFileChannel doesn't support truncate");
    }

    @Override // com.facebook.soloader.ElfByteChannel, java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException("ElfZipFileChannel doesn't support write");
    }

    @Override // com.facebook.soloader.ElfByteChannel
    public ElfByteChannel position(long j) throws IOException {
        InputStream inputStream = this.mIs;
        if (inputStream != null) {
            long j2 = this.mPos;
            if (j == j2) {
                return this;
            }
            long j3 = this.mLength;
            if (j > j3) {
                j = j3;
            }
            if (j >= j2) {
                inputStream.skip(j - j2);
            } else {
                inputStream.close();
                InputStream inputStream2 = this.mZipFile.getInputStream(this.mZipEntry);
                this.mIs = inputStream2;
                if (inputStream2 != null) {
                    inputStream2.skip(j);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.mZipEntry.getName());
                    sb.append("'s InputStream is null");
                    throw new IOException(StringBuilderCache.release(sb));
                }
            }
            this.mPos = j;
            return this;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.mZipEntry.getName());
        sb2.append("'s InputStream is null");
        throw new IOException(StringBuilderCache.release(sb2));
    }

    public ElfZipFileChannel(ZipFile zipFile, ZipEntry zipEntry) throws IOException {
        this.mZipFile = zipFile;
        this.mZipEntry = zipEntry;
        this.mLength = zipEntry.getSize();
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        this.mIs = inputStream;
        if (inputStream != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(zipEntry.getName());
        sb.append("'s InputStream is null");
        throw new IOException(StringBuilderCache.release(sb));
    }

    @Override // com.facebook.soloader.ElfByteChannel
    public int read(ByteBuffer byteBuffer, long j) throws IOException {
        if (this.mIs != null) {
            int iRemaining = byteBuffer.remaining();
            long j2 = this.mLength - j;
            if (j2 <= 0) {
                return -1;
            }
            int i = (int) j2;
            if (iRemaining > i) {
                iRemaining = i;
            }
            position(j);
            if (byteBuffer.hasArray()) {
                this.mIs.read(byteBuffer.array(), 0, iRemaining);
                byteBuffer.position(byteBuffer.position() + iRemaining);
            } else {
                byte[] bArr = new byte[iRemaining];
                this.mIs.read(bArr, 0, iRemaining);
                byteBuffer.put(bArr, 0, iRemaining);
            }
            this.mPos += iRemaining;
            return iRemaining;
        }
        throw new IOException("InputStream is null");
    }
}
