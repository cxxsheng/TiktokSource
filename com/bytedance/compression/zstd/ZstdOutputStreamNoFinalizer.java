package com.bytedance.compression.zstd;

import X.C1ISS;
import X.C1ISU;
import X.C1ISW;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* loaded from: classes49.dex */
public class ZstdOutputStreamNoFinalizer extends FilterOutputStream {
    public static final int dstSize;
    public final C1ISW bufferPool;
    public boolean closeFrameOnFlush;
    public final byte[] dst;
    public final ByteBuffer dstByteBuffer;
    public long dstPos;
    public boolean frameClosed;
    public boolean isClosed;
    public long srcPos;
    public final long stream;

    private native int compressStream(long j, byte[] bArr, int i, byte[] bArr2, int i2);

    public static native long createCStream();

    private native int endStream(long j, byte[] bArr, int i);

    private native int flushStream(long j, byte[] bArr, int i);

    public static native int freeCStream(long j);

    public static native long recommendedCOutSize();

    private native int resetCStream(long j);

    static {
        C1ISS.LIZ();
        dstSize = (int) recommendedCOutSize();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        close(true);
    }

    public synchronized void closeWithoutClosingParentStream() {
        close(false);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public synchronized void flush() {
        int iFlushStream;
        int iEndStream;
        if (!this.isClosed) {
            if (!this.frameClosed) {
                if (this.closeFrameOnFlush) {
                    do {
                        iEndStream = endStream(this.stream, this.dst, dstSize);
                        long j = iEndStream;
                        if (!Zstd.isError(j)) {
                            ((FilterOutputStream) this).out.write(this.dst, 0, (int) this.dstPos);
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Compression error: ");
                            sb.append(Zstd.getErrorName(j));
                            throw new IOException(StringBuilderCache.release(sb));
                        }
                    } while (iEndStream > 0);
                    this.frameClosed = true;
                } else {
                    do {
                        iFlushStream = flushStream(this.stream, this.dst, dstSize);
                        long j2 = iFlushStream;
                        if (!Zstd.isError(j2)) {
                            ((FilterOutputStream) this).out.write(this.dst, 0, (int) this.dstPos);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Compression error: ");
                            sb2.append(Zstd.getErrorName(j2));
                            throw new IOException(StringBuilderCache.release(sb2));
                        }
                    } while (iFlushStream > 0);
                }
                ((FilterOutputStream) this).out.flush();
            }
        } else {
            throw new IOException("Stream closed");
        }
    }

    public ZstdOutputStreamNoFinalizer(OutputStream outputStream) {
        this(outputStream, C1ISU.LIZ);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) {
        write(new byte[]{(byte) i}, 0, 1);
    }

    public synchronized ZstdOutputStreamNoFinalizer setCloseFrameOnFlush(boolean z) {
        if (this.frameClosed) {
            this.closeFrameOnFlush = z;
        } else {
            throw new IOException("Change of parameter on initialized stream");
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setChecksum(boolean z) {
        if (this.frameClosed) {
            long compressionChecksums = ZstdCompress.setCompressionChecksums(this.stream, z);
            if (Zstd.isError(compressionChecksums)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Compression param: ");
                sb.append(Zstd.getErrorName(compressionChecksums));
                throw new IOException(StringBuilderCache.release(sb));
            }
        } else {
            throw new IOException("Change of parameter on initialized stream");
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setDict(ZstdDictCompress zstdDictCompress) {
        if (this.frameClosed) {
            long jLoadFastDictCompress = ZstdCompress.loadFastDictCompress(this.stream, zstdDictCompress);
            if (Zstd.isError(jLoadFastDictCompress)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Compression param: ");
                sb.append(Zstd.getErrorName(jLoadFastDictCompress));
                throw new IOException(StringBuilderCache.release(sb));
            }
        } else {
            throw new IOException("Change of parameter on initialized stream");
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setLevel(int i) {
        if (this.frameClosed) {
            long compressionLevel = ZstdCompress.setCompressionLevel(this.stream, i);
            if (Zstd.isError(compressionLevel)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Compression param: ");
                sb.append(Zstd.getErrorName(compressionLevel));
                throw new IOException(StringBuilderCache.release(sb));
            }
        } else {
            throw new IOException("Change of parameter on initialized stream");
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setLong(int i) {
        if (this.frameClosed) {
            long compressionLong = ZstdCompress.setCompressionLong(this.stream, i);
            if (Zstd.isError(compressionLong)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Compression param: ");
                sb.append(Zstd.getErrorName(compressionLong));
                throw new IOException(StringBuilderCache.release(sb));
            }
        } else {
            throw new IOException("Change of parameter on initialized stream");
        }
        return this;
    }

    public synchronized ZstdOutputStreamNoFinalizer setWorkers(int i) {
        if (this.frameClosed) {
            long compressionWorkers = ZstdCompress.setCompressionWorkers(this.stream, i);
            if (Zstd.isError(compressionWorkers)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Compression param: ");
                sb.append(Zstd.getErrorName(compressionWorkers));
                throw new IOException(StringBuilderCache.release(sb));
            }
        } else {
            throw new IOException("Change of parameter on initialized stream");
        }
        return this;
    }

    private void close(boolean z) {
        int iEndStream;
        if (this.isClosed) {
            return;
        }
        try {
            if (!this.frameClosed) {
                do {
                    iEndStream = endStream(this.stream, this.dst, dstSize);
                    long j = iEndStream;
                    if (!Zstd.isError(j)) {
                        ((FilterOutputStream) this).out.write(this.dst, 0, (int) this.dstPos);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Compression error: ");
                        sb.append(Zstd.getErrorName(j));
                        throw new IOException(StringBuilderCache.release(sb));
                    }
                } while (iEndStream > 0);
            }
            if (z) {
                ((FilterOutputStream) this).out.close();
            }
        } finally {
            this.isClosed = true;
            this.bufferPool.getClass();
            freeCStream(this.stream);
        }
    }

    public synchronized ZstdOutputStreamNoFinalizer setDict(byte[] bArr) {
        if (this.frameClosed) {
            long jLoadDictCompress = ZstdCompress.loadDictCompress(this.stream, bArr, bArr.length);
            if (Zstd.isError(jLoadDictCompress)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Compression param: ");
                sb.append(Zstd.getErrorName(jLoadDictCompress));
                throw new IOException(StringBuilderCache.release(sb));
            }
        } else {
            throw new IOException("Change of parameter on initialized stream");
        }
        return this;
    }

    public ZstdOutputStreamNoFinalizer(OutputStream outputStream, int i) {
        this(outputStream, C1ISU.LIZ);
        ZstdCompress.setCompressionLevel(this.stream, i);
    }

    public ZstdOutputStreamNoFinalizer(OutputStream outputStream, C1ISW c1isw) throws IOException {
        super(outputStream);
        this.frameClosed = true;
        this.stream = createCStream();
        this.bufferPool = c1isw;
        int i = dstSize;
        c1isw.getClass();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        this.dstByteBuffer = byteBufferAllocate;
        if (byteBufferAllocate != null) {
            this.dst = Zstd.extractArray(byteBufferAllocate);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot get ByteBuffer of size ");
        sb.append(i);
        sb.append(" from the BufferPool");
        throw new IOException(StringBuilderCache.release(sb));
    }

    public ZstdOutputStreamNoFinalizer(OutputStream outputStream, C1ISW c1isw, int i) {
        this(outputStream, c1isw);
        ZstdCompress.setCompressionLevel(this.stream, i);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i, int i2) {
        if (!this.isClosed) {
            if (this.frameClosed) {
                long jResetCStream = resetCStream(this.stream);
                if (!Zstd.isError(jResetCStream)) {
                    this.frameClosed = false;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Compression error: cannot create header: ");
                    sb.append(Zstd.getErrorName(jResetCStream));
                    throw new IOException(StringBuilderCache.release(sb));
                }
            }
            int i3 = i2 + i;
            this.srcPos = i;
            while (this.srcPos < i3) {
                long jCompressStream = compressStream(this.stream, this.dst, dstSize, bArr, i3);
                if (!Zstd.isError(jCompressStream)) {
                    long j = this.dstPos;
                    if (j > 0) {
                        ((FilterOutputStream) this).out.write(this.dst, 0, (int) j);
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Compression error: ");
                    sb2.append(Zstd.getErrorName(jCompressStream));
                    throw new IOException(StringBuilderCache.release(sb2));
                }
            }
        } else {
            throw new IOException("Stream closed");
        }
    }
}
