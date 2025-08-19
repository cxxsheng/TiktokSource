package com.ss.android.socialbase.downloader.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.SyncFailedException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* loaded from: classes35.dex */
public class RandomAccessOutputStream implements Closeable {
    public RandomOutputStream randomAccess;

    public interface RandomOutputStream {
        void close();

        void flush();

        void flushAndSync();

        void seek(long j);

        void setLength(long j);

        void sync();

        void write(byte[] bArr, int i, int i2);
    }

    public class ChannelRandomAccessOutputStream implements RandomOutputStream {
        public ByteBuffer byteBuffer;
        public FileChannel fileChannel;
        public RandomAccessFile randomAccess;

        @Override // com.ss.android.socialbase.downloader.model.RandomAccessOutputStream.RandomOutputStream
        public void sync() {
        }

        @Override // com.ss.android.socialbase.downloader.model.RandomAccessOutputStream.RandomOutputStream
        public void flushAndSync() throws IOException {
            flush();
        }

        @Override // com.ss.android.socialbase.downloader.model.RandomAccessOutputStream.RandomOutputStream
        public void flush() throws IOException {
            this.fileChannel.force(true);
        }

        @Override // com.ss.android.socialbase.downloader.model.RandomAccessOutputStream.RandomOutputStream
        public void close() {
            DownloadUtils.safeClose(this.fileChannel, this.randomAccess);
        }

        @Override // com.ss.android.socialbase.downloader.model.RandomAccessOutputStream.RandomOutputStream
        public void seek(long j) throws IOException {
            this.fileChannel.position(j);
        }

        @Override // com.ss.android.socialbase.downloader.model.RandomAccessOutputStream.RandomOutputStream
        public void setLength(long j) throws IOException {
            this.randomAccess.setLength(j);
        }

        public ChannelRandomAccessOutputStream(File file) throws BaseException {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                this.randomAccess = randomAccessFile;
                this.fileChannel = randomAccessFile.getChannel();
                this.byteBuffer = ByteBuffer.allocateDirect(DownloadConstants.TTNET_DEFAULT_BUFFER_SIZE);
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mo.RandomAccessOutputStream$ChannelRandomAccessOutputStream", "<i", "java/io/IOException", ProfileManager.VERSION);
                throw new BaseException(1039, e);
            }
        }

        @Override // com.ss.android.socialbase.downloader.model.RandomAccessOutputStream.RandomOutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.byteBuffer.clear();
            this.byteBuffer.put(bArr, i, i2);
            this.byteBuffer.flip();
            while (this.byteBuffer.hasRemaining()) {
                this.fileChannel.write(this.byteBuffer);
            }
        }
    }

    public class BufferRandomAccessOutputStream implements RandomOutputStream {
        public FileDescriptor fd;
        public BufferedOutputStream outputStream;
        public RandomAccessFile randomAccess;

        @Override // com.ss.android.socialbase.downloader.model.RandomAccessOutputStream.RandomOutputStream
        public void flush() throws IOException {
            BufferedOutputStream bufferedOutputStream = this.outputStream;
            if (bufferedOutputStream != null) {
                bufferedOutputStream.flush();
            }
        }

        @Override // com.ss.android.socialbase.downloader.model.RandomAccessOutputStream.RandomOutputStream
        public void sync() throws SyncFailedException {
            FileDescriptor fileDescriptor = this.fd;
            if (fileDescriptor != null) {
                fileDescriptor.sync();
            }
        }

        @Override // com.ss.android.socialbase.downloader.model.RandomAccessOutputStream.RandomOutputStream
        public void flushAndSync() throws IOException {
            BufferedOutputStream bufferedOutputStream = this.outputStream;
            if (bufferedOutputStream != null) {
                bufferedOutputStream.flush();
            }
            FileDescriptor fileDescriptor = this.fd;
            if (fileDescriptor != null) {
                fileDescriptor.sync();
            }
        }

        @Override // com.ss.android.socialbase.downloader.model.RandomAccessOutputStream.RandomOutputStream
        public void close() {
            DownloadUtils.safeClose(this.outputStream, this.randomAccess);
        }

        @Override // com.ss.android.socialbase.downloader.model.RandomAccessOutputStream.RandomOutputStream
        public void seek(long j) throws IOException {
            this.randomAccess.seek(j);
        }

        @Override // com.ss.android.socialbase.downloader.model.RandomAccessOutputStream.RandomOutputStream
        public void setLength(long j) throws IOException {
            this.randomAccess.setLength(j);
        }

        @Override // com.ss.android.socialbase.downloader.model.RandomAccessOutputStream.RandomOutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.outputStream.write(bArr, i, i2);
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001e A[PHI: r0
          0x001e: PHI (r0v7 int) = (r0v6 int), (r0v10 int) binds: [B:6:0x0018, B:8:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public BufferRandomAccessOutputStream(java.io.File r7, int r8) throws com.ss.android.socialbase.downloader.exception.BaseException {
            /*
                r5 = this;
                com.ss.android.socialbase.downloader.model.RandomAccessOutputStream.this = r6
                r5.<init>()
                java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.io.IOException -> L45
                java.lang.String r0 = "rw"
                r1.<init>(r7, r0)     // Catch: java.io.IOException -> L45
                r5.randomAccess = r1     // Catch: java.io.IOException -> L45
                java.io.FileDescriptor r0 = r1.getFD()     // Catch: java.io.IOException -> L45
                r5.fd = r0     // Catch: java.io.IOException -> L45
                if (r8 <= 0) goto L32
                r0 = 8192(0x2000, float:1.14794E-41)
                if (r8 < r0) goto L1e
                r0 = 131072(0x20000, float:1.83671E-40)
                if (r8 <= r0) goto L1f
            L1e:
                r8 = r0
            L1f:
                java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch: java.io.IOException -> L45
                java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L45
                java.io.RandomAccessFile r0 = r5.randomAccess     // Catch: java.io.IOException -> L45
                java.io.FileDescriptor r0 = r0.getFD()     // Catch: java.io.IOException -> L45
                r1.<init>(r0)     // Catch: java.io.IOException -> L45
                r2.<init>(r1, r8)     // Catch: java.io.IOException -> L45
                r5.outputStream = r2     // Catch: java.io.IOException -> L45
                return
            L32:
                java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch: java.io.IOException -> L45
                java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L45
                java.io.RandomAccessFile r0 = r5.randomAccess     // Catch: java.io.IOException -> L45
                java.io.FileDescriptor r0 = r0.getFD()     // Catch: java.io.IOException -> L45
                r1.<init>(r0)     // Catch: java.io.IOException -> L45
                r2.<init>(r1)     // Catch: java.io.IOException -> L45
                r5.outputStream = r2     // Catch: java.io.IOException -> L45
                return
            L45:
                r4 = move-exception
                java.lang.String r3 = "java/io/IOException"
                java.lang.String r2 = "1"
                java.lang.String r1 = "c.s.a.soc26.dow.mo.RandomAccessOutputStream$BufferRandomAccessOutputStream"
                java.lang.String r0 = "<i"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                com.ss.android.socialbase.downloader.exception.BaseException r1 = new com.ss.android.socialbase.downloader.exception.BaseException
                r0 = 1039(0x40f, float:1.456E-42)
                r1.<init>(r0, r4)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.model.RandomAccessOutputStream.BufferRandomAccessOutputStream.<init>(com.ss.android.socialbase.downloader.model.RandomAccessOutputStream, java.io.File, int):void");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.randomAccess.close();
    }

    public void flush() {
        this.randomAccess.flush();
    }

    public void flushAndSync() {
        this.randomAccess.flushAndSync();
    }

    public void sync() {
        this.randomAccess.sync();
    }

    public void seek(long j) {
        this.randomAccess.seek(j);
    }

    public void setLength(long j) {
        this.randomAccess.setLength(j);
    }

    public RandomAccessOutputStream(File file, int i) {
        this(file, i, false);
    }

    public void write(byte[] bArr, int i, int i2) {
        this.randomAccess.write(bArr, i, i2);
    }

    public RandomAccessOutputStream(File file, int i, boolean z) {
        if (z) {
            this.randomAccess = new ChannelRandomAccessOutputStream(file);
        } else {
            this.randomAccess = new BufferRandomAccessOutputStream(this, file, i);
        }
    }
}
