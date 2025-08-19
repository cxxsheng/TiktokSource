package org.eclipse.mat.parser.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.ref.SoftReference;
import org.eclipse.mat.collect.HashMapLongObject;

/* loaded from: classes49.dex */
public class BufferedRandomAccessInputStream extends InputStream {
    public int bufsize;
    public Page current;
    public long fileLength;
    public HashMapLongObject<SoftReference<Page>> pages;
    public RandomAccessFile raf;
    public long real_pos;
    public long reported_pos;

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    public long getFilePointer() {
        return this.reported_pos;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.raf.close();
    }

    @Override // java.io.InputStream
    public final int read() {
        long j = this.reported_pos;
        if (j == this.fileLength) {
            return -1;
        }
        Page page = this.current;
        if (page == null || j - page.real_pos_start >= page.buf_end) {
            this.current = getPage(j);
        }
        Page page2 = this.current;
        byte[] bArr = page2.buffer;
        long j2 = this.reported_pos;
        this.reported_pos = 1 + j2;
        return bArr[(int) (j2 - page2.real_pos_start)] & 255;
    }

    public BufferedRandomAccessInputStream(RandomAccessFile randomAccessFile) {
        this(randomAccessFile, 1024);
    }

    public void seek(long j) {
        this.reported_pos = j;
        this.current = null;
    }

    public class Page {
        public int buf_end;
        public byte[] buffer;
        public long real_pos_start;

        public Page() {
            this.buffer = new byte[BufferedRandomAccessInputStream.this.bufsize];
        }
    }

    private Page getPage(long j) throws IOException {
        Page page;
        long j2 = j / this.bufsize;
        SoftReference<Page> softReference = this.pages.get(j2);
        if (softReference != null && (page = softReference.get()) != null) {
            return page;
        }
        long j3 = this.bufsize * j2;
        if (j3 != this.real_pos) {
            this.raf.seek(j3);
            this.real_pos = j3;
        }
        Page page2 = new Page();
        int i = this.raf.read(page2.buffer);
        if (i >= 0) {
            long j4 = this.real_pos;
            page2.real_pos_start = j4;
            page2.buf_end = i;
            this.real_pos = j4 + i;
        }
        this.pages.put(j2, new SoftReference<>(page2));
        return page2;
    }

    public BufferedRandomAccessInputStream(RandomAccessFile randomAccessFile, int i) {
        this.pages = new HashMapLongObject<>();
        this.bufsize = i;
        this.raf = randomAccessFile;
        this.fileLength = randomAccessFile.length();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int i3;
        if (bArr != null) {
            if (i >= 0 && i <= bArr.length && i2 >= 0 && (i3 = i + i2) <= bArr.length && i3 >= 0) {
                int i4 = 0;
                if (i2 == 0) {
                    return 0;
                }
                if (this.reported_pos == this.fileLength) {
                    return -1;
                }
                do {
                    long j = this.reported_pos;
                    if (j == this.fileLength) {
                        return i4;
                    }
                    Page page = this.current;
                    if (page == null || j - page.real_pos_start >= page.buf_end) {
                        this.current = getPage(j);
                    }
                    long j2 = this.reported_pos;
                    Page page2 = this.current;
                    int i5 = (int) (j2 - page2.real_pos_start);
                    int iMin = Math.min(i2 - i4, page2.buf_end - i5);
                    System.arraycopy(this.current.buffer, i5, bArr, i + i4, iMin);
                    this.reported_pos += iMin;
                    i4 += iMin;
                } while (i4 < i2);
                return i4;
            }
            throw new IndexOutOfBoundsException();
        }
        throw null;
    }
}
