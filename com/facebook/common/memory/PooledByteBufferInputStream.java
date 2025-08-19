package com.facebook.common.memory;

import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.internal.Preconditions;
import java.io.InputStream;

/* loaded from: classes32.dex */
public class PooledByteBufferInputStream extends InputStream {
    public int mMark;
    public int mOffset;
    public final PooledByteBuffer mPooledByteBuffer;

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public void reset() {
        this.mOffset = this.mMark;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.mPooledByteBuffer.size() - this.mOffset;
    }

    @Override // java.io.InputStream
    public int read() {
        if (available() <= 0) {
            return -1;
        }
        PooledByteBuffer pooledByteBuffer = this.mPooledByteBuffer;
        int i = this.mOffset;
        this.mOffset = i + 1;
        return pooledByteBuffer.read(i) & 255;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.mMark = this.mOffset;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public PooledByteBufferInputStream(PooledByteBuffer pooledByteBuffer) {
        Preconditions.checkArgument(!pooledByteBuffer.isClosed());
        Preconditions.checkNotNull(pooledByteBuffer);
        this.mPooledByteBuffer = pooledByteBuffer;
        this.mOffset = 0;
        this.mMark = 0;
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        boolean z;
        if (j >= 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        int iMin = Math.min((int) j, available());
        this.mOffset += iMin;
        return iMin;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        if (i >= 0 && i2 >= 0 && i + i2 <= bArr.length) {
            int iAvailable = available();
            if (iAvailable <= 0) {
                return -1;
            }
            if (i2 <= 0) {
                return 0;
            }
            int iMin = Math.min(iAvailable, i2);
            this.mPooledByteBuffer.read(this.mOffset, bArr, i, iMin);
            this.mOffset += iMin;
            return iMin;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("length=");
        sb.append(bArr.length);
        sb.append("; regionStart=");
        sb.append(i);
        sb.append("; regionLength=");
        sb.append(i2);
        throw new ArrayIndexOutOfBoundsException(StringBuilderCache.release(sb));
    }
}
