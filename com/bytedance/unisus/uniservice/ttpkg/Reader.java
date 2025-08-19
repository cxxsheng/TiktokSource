package com.bytedance.unisus.uniservice.ttpkg;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.InputStream;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes4.dex */
public final class Reader extends InputStream {
    public int length;
    public long ptr;
    public int start;

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.ptr;
        if (j != 0) {
            this.ptr = 0L;
            PackageManager.closeHandle(j);
        }
    }

    @Override // java.io.InputStream
    public int available() {
        int iMaxBytes = PackageManager.maxBytes(this.ptr);
        int i = this.start;
        int i2 = this.length;
        if (iMaxBytes <= i + i2) {
            if (iMaxBytes > i) {
                return iMaxBytes - i;
            }
            return 0;
        }
        return i2;
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.length == 0) {
            return -1;
        }
        byte b = PackageManager.readerReadOneByte(this.ptr, this.start);
        this.start++;
        this.length--;
        return b & 255;
    }

    public Reader(long j, long j2) {
        this.ptr = j;
        this.start = (int) j2;
        this.length = (int) (j2 >> 32);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int i3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("read ");
        sb.append(i2);
        sb.append(" remains ");
        sb.append(this.length);
        System.out.println((Object) StringBuilderCache.release(sb));
        if (i2 != 0 && (i3 = this.length) != 0) {
            int i4 = PackageManager.readerFill(this.ptr, bArr, this.start, i, RangesKt___RangesKt.coerceAtMost(i2, i3));
            this.start += i4;
            this.length -= i4;
            return i4;
        }
        return -1;
    }
}
