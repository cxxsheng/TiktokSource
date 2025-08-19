package org.apache.commons.imaging.common.bytesource;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.imaging.common.BinaryFunctions;

/* loaded from: classes41.dex */
public class ByteSourceInputStream extends ByteSource {
    public CacheBlock cacheHead;
    public final InputStream is;
    public byte[] readBuffer;
    public long streamLength;

    @Override // org.apache.commons.imaging.common.bytesource.ByteSource
    public InputStream getInputStream() {
        return new CacheReadingInputStream();
    }

    public CacheBlock getFirstBlock() {
        if (this.cacheHead == null) {
            this.cacheHead = readBlock();
        }
        return this.cacheHead;
    }

    public class CacheBlock {
        public final byte[] bytes;
        public CacheBlock next;
        public boolean triedNext;

        public CacheBlock getNext() throws IOException {
            CacheBlock cacheBlock = this.next;
            if (cacheBlock != null) {
                return cacheBlock;
            }
            if (this.triedNext) {
                return null;
            }
            this.triedNext = true;
            CacheBlock block = ByteSourceInputStream.this.readBlock();
            this.next = block;
            return block;
        }

        public CacheBlock(byte[] bArr) {
            this.bytes = bArr;
        }
    }

    @Override // org.apache.commons.imaging.common.bytesource.ByteSource
    public long getLength() throws IOException {
        long j = this.streamLength;
        if (j >= 0) {
            return j;
        }
        InputStream inputStream = getInputStream();
        long j2 = 0;
        while (true) {
            long jSkip = inputStream.skip(1024L);
            if (jSkip > 0) {
                j2 += jSkip;
            } else {
                this.streamLength = j2;
                return j2;
            }
        }
    }

    public class CacheReadingInputStream extends InputStream {
        public CacheBlock block;
        public int blockIndex;
        public boolean readFirst;

        @Override // java.io.InputStream
        public int read() {
            if (this.block == null) {
                if (this.readFirst) {
                    return -1;
                }
                this.block = ByteSourceInputStream.this.getFirstBlock();
                this.readFirst = true;
            }
            CacheBlock cacheBlock = this.block;
            if (cacheBlock != null && this.blockIndex >= cacheBlock.bytes.length) {
                this.block = cacheBlock.getNext();
                this.blockIndex = 0;
            }
            CacheBlock cacheBlock2 = this.block;
            if (cacheBlock2 == null) {
                return -1;
            }
            int i = this.blockIndex;
            byte[] bArr = cacheBlock2.bytes;
            if (i >= bArr.length) {
                return -1;
            }
            this.blockIndex = i + 1;
            return bArr[i] & 255;
        }

        public CacheReadingInputStream() {
        }

        @Override // java.io.InputStream
        public long skip(long j) {
            if (j <= 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                if (this.block == null) {
                    if (this.readFirst) {
                        return -1L;
                    }
                    this.block = ByteSourceInputStream.this.getFirstBlock();
                    this.readFirst = true;
                }
                CacheBlock cacheBlock = this.block;
                if (cacheBlock != null && this.blockIndex >= cacheBlock.bytes.length) {
                    this.block = cacheBlock.getNext();
                    this.blockIndex = 0;
                }
                CacheBlock cacheBlock2 = this.block;
                if (cacheBlock2 == null || this.blockIndex >= cacheBlock2.bytes.length) {
                    break;
                }
                int iMin = Math.min((int) Math.min(1024L, j2), this.block.bytes.length - this.blockIndex);
                this.blockIndex += iMin;
                j2 -= iMin;
            }
            return j - j2;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            int i3;
            if (bArr != null) {
                if (i >= 0 && i <= bArr.length && i2 >= 0 && (i3 = i + i2) <= bArr.length && i3 >= 0) {
                    if (i2 == 0) {
                        return 0;
                    }
                    if (this.block == null) {
                        if (this.readFirst) {
                            return -1;
                        }
                        this.block = ByteSourceInputStream.this.getFirstBlock();
                        this.readFirst = true;
                    }
                    CacheBlock cacheBlock = this.block;
                    if (cacheBlock != null && this.blockIndex >= cacheBlock.bytes.length) {
                        this.block = cacheBlock.getNext();
                        this.blockIndex = 0;
                    }
                    CacheBlock cacheBlock2 = this.block;
                    if (cacheBlock2 == null) {
                        return -1;
                    }
                    int i4 = this.blockIndex;
                    byte[] bArr2 = cacheBlock2.bytes;
                    if (i4 >= bArr2.length) {
                        return -1;
                    }
                    int iMin = Math.min(i2, bArr2.length - i4);
                    System.arraycopy(this.block.bytes, this.blockIndex, bArr, i, iMin);
                    this.blockIndex += iMin;
                    return iMin;
                }
                throw new IndexOutOfBoundsException();
            }
            throw null;
        }
    }

    public CacheBlock readBlock() throws IOException {
        if (this.readBuffer == null) {
            this.readBuffer = new byte[1024];
        }
        int i = this.is.read(this.readBuffer);
        if (i < 1) {
            return null;
        }
        if (i < 1024) {
            byte[] bArr = new byte[i];
            System.arraycopy(this.readBuffer, 0, bArr, 0, i);
            return new CacheBlock(bArr);
        }
        byte[] bArr2 = this.readBuffer;
        this.readBuffer = null;
        return new CacheBlock(bArr2);
    }

    public ByteSourceInputStream(InputStream inputStream, String str) {
        super(str);
        this.streamLength = -1L;
        this.is = new BufferedInputStream(inputStream);
    }

    @Override // org.apache.commons.imaging.common.bytesource.ByteSource
    public byte[] getBlock(long j, int i) throws IOException {
        if (j >= 0 && i >= 0) {
            long j2 = i + j;
            if (j2 >= 0 && j2 <= this.streamLength) {
                InputStream inputStream = getInputStream();
                BinaryFunctions.skipBytes(inputStream, j);
                byte[] bArr = new byte[i];
                int i2 = 0;
                do {
                    int i3 = inputStream.read(bArr, i2, i - i2);
                    if (i3 >= 1) {
                        i2 += i3;
                    } else {
                        throw new IOException("Could not read block.");
                    }
                } while (i2 < i);
                return bArr;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Could not read block (block start: ");
        sb.append(j);
        sb.append(", block length: ");
        sb.append(i);
        sb.append(", data length: ");
        sb.append(this.streamLength);
        sb.append(").");
        throw new IOException(StringBuilderCache.release(sb));
    }
}
