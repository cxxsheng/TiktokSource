package com.bytedance.compression.zstd;

import X.C1ISS;
import X.C1ISU;
import X.C1ISW;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes49.dex */
public class ZstdInputStreamNoFinalizer extends FilterInputStream {
    public static final int srcBuffSize;
    public final C1ISW bufferPool;
    public long dstPos;
    public boolean frameFinished;
    public boolean isClosed;
    public boolean isContinuous;
    public boolean needRead;
    public final byte[] src;
    public final ByteBuffer srcByteBuffer;
    public long srcPos;
    public long srcSize;
    public final long stream;

    public static native long createDStream();

    private native int decompressStream(long j, byte[] bArr, int i, byte[] bArr2, int i2);

    public static native int freeDStream(long j);

    private native int initDStream(long j);

    public static native long recommendedDInSize();

    public static native long recommendedDOutSize();

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    public synchronized boolean getContinuous() {
        return this.isContinuous;
    }

    static {
        C1ISS.LIZ();
        srcBuffSize = (int) recommendedDInSize();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        if (!this.isClosed) {
            if (!this.needRead) {
                return 1;
            }
            return ((FilterInputStream) this).in.available();
        }
        throw new IOException("Stream closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.isClosed) {
            return;
        }
        this.isClosed = true;
        this.bufferPool.getClass();
        freeDStream(this.stream);
        ((FilterInputStream) this).in.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int internal;
        byte[] bArr = new byte[1];
        do {
            internal = readInternal(bArr, 0, 1);
        } while (internal == 0);
        if (internal == 1) {
            return bArr[0] & 255;
        }
        return -1;
    }

    public ZstdInputStreamNoFinalizer(InputStream inputStream) {
        this(inputStream, C1ISU.LIZ);
    }

    public synchronized ZstdInputStreamNoFinalizer setContinuous(boolean z) {
        this.isContinuous = z;
        return this;
    }

    public synchronized ZstdInputStreamNoFinalizer setDict(ZstdDictDecompress zstdDictDecompress) {
        zstdDictDecompress.acquireSharedLock();
        try {
            long jLoadFastDictDecompress = ZstdDecompress.loadFastDictDecompress(this.stream, zstdDictDecompress);
            if (Zstd.isError(jLoadFastDictDecompress)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Decompression error: ");
                sb.append(Zstd.getErrorName(jLoadFastDictDecompress));
                throw new IOException(StringBuilderCache.release(sb));
            }
        } finally {
            zstdDictDecompress.releaseSharedLock();
        }
        return this;
    }

    public synchronized ZstdInputStreamNoFinalizer setDict(byte[] bArr) {
        long jLoadDictDecompress = ZstdDecompress.loadDictDecompress(this.stream, bArr, bArr.length);
        if (Zstd.isError(jLoadDictDecompress)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Decompression error: ");
            sb.append(Zstd.getErrorName(jLoadDictDecompress));
            throw new IOException(StringBuilderCache.release(sb));
        }
        return this;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) {
        if (!this.isClosed) {
            if (j <= 0) {
                return 0L;
            }
            int iRecommendedDOutSize = (int) recommendedDOutSize();
            if (iRecommendedDOutSize > j) {
                iRecommendedDOutSize = (int) j;
            }
            ((C1ISU) this.bufferPool).getClass();
            try {
                byte[] bArrExtractArray = Zstd.extractArray(ByteBuffer.allocate(iRecommendedDOutSize));
                long j2 = j;
                while (j2 > 0) {
                    int i = read(bArrExtractArray, 0, (int) Math.min(iRecommendedDOutSize, j2));
                    if (i < 0) {
                        break;
                    }
                    j2 -= i;
                }
                return j - j2;
            } finally {
                this.bufferPool.getClass();
            }
        }
        throw new IOException("Stream closed");
    }

    public ZstdInputStreamNoFinalizer(InputStream inputStream, C1ISW c1isw) throws IOException {
        super(inputStream);
        this.needRead = true;
        this.frameFinished = true;
        this.bufferPool = c1isw;
        int i = srcBuffSize;
        c1isw.getClass();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        this.srcByteBuffer = byteBufferAllocate;
        if (byteBufferAllocate != null) {
            this.src = Zstd.extractArray(byteBufferAllocate);
            synchronized (this) {
                long jCreateDStream = createDStream();
                this.stream = jCreateDStream;
                initDStream(jCreateDStream);
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot get ByteBuffer of size ");
        sb.append(i);
        sb.append(" from the BufferPool");
        throw new IOException(StringBuilderCache.release(sb));
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        int internal;
        if (i >= 0) {
            if (i2 <= bArr.length - i) {
                if (i2 == 0) {
                    return 0;
                }
                do {
                    internal = readInternal(bArr, i, i2);
                } while (internal == 0);
                return internal;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requested length ");
        sb.append(i2);
        sb.append(" from offset ");
        sb.append(i);
        sb.append(" in buffer of size ");
        sb.append(bArr.length);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c3, code lost:
    
        return (int) (r4 - r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int readInternal(byte[] r19, int r20, int r21) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.compression.zstd.ZstdInputStreamNoFinalizer.readInternal(byte[], int, int):int");
    }
}
