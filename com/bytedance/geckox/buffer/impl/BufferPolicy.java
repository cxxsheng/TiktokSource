package com.bytedance.geckox.buffer.impl;

import X.InterfaceC1560510qbO;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.utils.CloseableUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BufferPolicy {
    public static final BufferPolicy LIZ = new BufferPolicy();

    public final InterfaceC1560510qbO create(File file, long j) {
        return innerCreate(file, j);
    }

    public final InterfaceC1560510qbO innerCreate(final File file, final long j) throws IOException {
        if (j <= 0) {
            try {
                return new InterfaceC1560510qbO(file) { // from class: X.0qce
                    public final RandomAccessFile LIZ;
                    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
                    public final File LIZJ;

                    @Override // X.InterfaceC1560510qbO
                    public final void finish() {
                    }

                    @Override // X.InterfaceC1560510qbO
                    public final File LIZJ() {
                        return this.LIZJ;
                    }

                    @Override // X.InterfaceC1560510qbO
                    public final void LIZLLL() throws IOException {
                        release();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(LIZJ());
                    }

                    @Override // X.InterfaceC1560510qbO
                    public final long length() {
                        RandomAccessFile randomAccessFile = this.LIZ;
                        if (randomAccessFile == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mRandomAccessFile");
                        }
                        return randomAccessFile.length();
                    }

                    @Override // X.InterfaceC1560510qbO
                    public final int read() {
                        byte[] bArr = new byte[1];
                        if (read(bArr, 0, 1) <= 0) {
                            return -1;
                        }
                        return bArr[0];
                    }

                    @Override // X.InterfaceC1560510qbO
                    public final void LIZIZ() throws IOException {
                        if (!this.LIZIZ.get()) {
                        } else {
                            throw new IOException("released!");
                        }
                    }

                    @Override // X.InterfaceC1560510qbO
                    public final long position() throws IOException {
                        if (!this.LIZIZ.get()) {
                            RandomAccessFile randomAccessFile = this.LIZ;
                            if (randomAccessFile == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mRandomAccessFile");
                            }
                            return randomAccessFile.getFilePointer();
                        }
                        throw new IOException("released!");
                    }

                    @Override // X.InterfaceC1560510qbO
                    public final void release() throws IOException {
                        if (this.LIZIZ.getAndSet(true)) {
                            return;
                        }
                        RandomAccessFile randomAccessFile = this.LIZ;
                        if (randomAccessFile == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mRandomAccessFile");
                        }
                        CloseableUtils.close(randomAccessFile);
                    }

                    @Override // X.InterfaceC1560510qbO
                    public final int read(byte[] bArr) {
                        return read(bArr, 0, bArr.length);
                    }

                    @Override // X.InterfaceC1560510qbO
                    public final void write(byte[] bArr) throws IOException {
                        LIZ(0, bArr.length, bArr);
                    }

                    @Override // X.InterfaceC1560510qbO
                    public final void write(int i) throws IOException {
                        LIZ(0, 1, new byte[]{(byte) i});
                    }

                    @Override // X.InterfaceC1560510qbO
                    public final void position(long j2) throws IOException {
                        if (!this.LIZIZ.get()) {
                            if (j2 < 0) {
                                j2 = 0;
                            }
                            RandomAccessFile randomAccessFile = this.LIZ;
                            if (randomAccessFile == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mRandomAccessFile");
                            }
                            randomAccessFile.seek(j2);
                            return;
                        }
                        throw new IOException("released!");
                    }

                    @Override // X.InterfaceC1560510qbO
                    public final synchronized long skip(long j2) {
                        if (!this.LIZIZ.get()) {
                            if (((int) j2) == j2) {
                                if (this.LIZ == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mRandomAccessFile");
                                }
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("too large:");
                                sb.append(j2);
                                throw new IOException(StringBuilderCache.release(sb));
                            }
                        } else {
                            throw new IOException("released!");
                        }
                        return r1.skipBytes(r3);
                    }

                    {
                        RandomAccessFile randomAccessFile;
                        this.LIZJ = file;
                        boolean zMkdirs = file.getParentFile().mkdirs();
                        try {
                            randomAccessFile = new RandomAccessFile(file, "rw");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.gec5.buf.im.FileBuffer", "<i", "java/lang/Exception", ProfileManager.VERSION);
                            boolean zExists = this.LIZJ.getParentFile().exists();
                            RandomAccessFile randomAccessFile2 = this.LIZ;
                            if (randomAccessFile2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mRandomAccessFile");
                            }
                            CloseableUtils.close(randomAccessFile2);
                            if (e instanceof FileNotFoundException) {
                                boolean zMkdirs2 = this.LIZJ.getParentFile().mkdirs();
                                boolean zExists2 = this.LIZJ.getParentFile().exists();
                                try {
                                    try {
                                        randomAccessFile = new RandomAccessFile(this.LIZJ, "rw");
                                    } catch (Exception e2) {
                                        e = e2;
                                        CatcherTrace.reportThrowable(e, "c.b.gec5.buf.im.FileBuffer", "<i", "java/lang/Exception", ProfileManager.VERSION);
                                        RandomAccessFile randomAccessFile3 = this.LIZ;
                                        if (randomAccessFile3 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("mRandomAccessFile");
                                        }
                                        CloseableUtils.close(randomAccessFile3);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("create raf mSwap failed![2 dir mk:");
                                        sb.append(zMkdirs2);
                                        sb.append(",dir exist:+");
                                        sb.append(zExists2);
                                        sb.append(", dir mk:");
                                        sb.append(zMkdirs);
                                        sb.append(",dir exist:+");
                                        sb.append(zExists);
                                        sb.append("] path: ");
                                        sb.append(this.LIZJ.getAbsolutePath());
                                        sb.append(" caused by: ");
                                        sb.append(e.getMessage());
                                        throw new IOException(StringBuilderCache.release(sb), e);
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                }
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("create raf mSwap failed![1 dir mk:");
                                sb2.append(zMkdirs);
                                sb2.append(",dir exist:+");
                                sb2.append(zExists);
                                sb2.append("] path: ");
                                sb2.append(this.LIZJ.getAbsolutePath());
                                sb2.append(" caused by: ");
                                sb2.append(e.getMessage());
                                throw new IOException(StringBuilderCache.release(sb2), e);
                            }
                        }
                        this.LIZ = randomAccessFile;
                    }

                    @Override // X.InterfaceC1560510qbO
                    public final int LIZ(int i, int i2, byte[] bArr) throws IOException {
                        if (!this.LIZIZ.get()) {
                            if (bArr.length == 0 || i2 < 1 || i < 0 || i >= bArr.length) {
                                return 0;
                            }
                            if (i + i2 > bArr.length) {
                                i2 = bArr.length - i;
                            }
                            synchronized (this) {
                                RandomAccessFile randomAccessFile = this.LIZ;
                                if (randomAccessFile == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mRandomAccessFile");
                                }
                                randomAccessFile.write(bArr, i, i2);
                            }
                            return i2;
                        }
                        throw new IOException("released!");
                    }

                    @Override // X.InterfaceC1560510qbO
                    public final int read(byte[] bArr, int i, int i2) throws IOException {
                        int i3;
                        if (!this.LIZIZ.get()) {
                            if (i2 >= 1 && i >= 0 && i < bArr.length) {
                                if (i + i2 > bArr.length) {
                                    i2 = bArr.length - i;
                                }
                                synchronized (this) {
                                    RandomAccessFile randomAccessFile = this.LIZ;
                                    if (randomAccessFile == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mRandomAccessFile");
                                    }
                                    i3 = randomAccessFile.read(bArr, i, i2);
                                }
                                return i3;
                            }
                            return 0;
                        }
                        throw new IOException("released!");
                    }
                };
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gec5.buf.im.BufferPolicy", "innerCreate", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create FileBuffer failed! file:");
                sb.append(file.getAbsolutePath());
                sb.append(" caused by:");
                sb.append(e.getMessage());
                throw new IOException(StringBuilderCache.release(sb), e);
            }
        }
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        GeckoGlobalConfig globalConfig = geckoGlobalManagerInst.getGlobalConfig();
        if (globalConfig == null || globalConfig.isUseMMap()) {
            try {
                return new MMapBuffer(file, j);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.gec5.buf.im.BufferPolicy", "innerCreate", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mmap failed: ");
                sb2.append(file.exists());
                sb2.append('-');
                sb2.append(file.length());
                sb2.append('-');
                sb2.append(j);
                sb2.append('-');
                sb2.append(e2.getMessage());
                GeckoLogger.LJFF(StringBuilderCache.release(sb2));
            }
        }
        try {
            return new InterfaceC1560510qbO(file, j) { // from class: X.0qcf
                public long LIZ;
                public final RandomAccessFile LIZIZ;
                public final AtomicBoolean LIZJ = new AtomicBoolean(false);
                public final long LIZLLL;
                public final File LJ;

                @Override // X.InterfaceC1560510qbO
                public final void finish() {
                }

                @Override // X.InterfaceC1560510qbO
                public final File LIZJ() {
                    return this.LJ;
                }

                @Override // X.InterfaceC1560510qbO
                public final long length() {
                    return this.LIZLLL;
                }

                @Override // X.InterfaceC1560510qbO
                public final void LIZLLL() throws IOException {
                    release();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(LIZJ());
                }

                @Override // X.InterfaceC1560510qbO
                public final int read() {
                    byte[] bArr = new byte[1];
                    if (read(bArr, 0, 1) == 0) {
                        return -1;
                    }
                    return bArr[0];
                }

                @Override // X.InterfaceC1560510qbO
                public final void release() throws IOException {
                    if (this.LIZJ.getAndSet(true)) {
                        return;
                    }
                    CloseableUtils.close(this.LIZIZ);
                }

                @Override // X.InterfaceC1560510qbO
                public final void LIZIZ() throws IOException {
                    if (!this.LIZJ.get()) {
                    } else {
                        throw new IOException("released!");
                    }
                }

                @Override // X.InterfaceC1560510qbO
                public final long position() throws IOException {
                    if (!this.LIZJ.get()) {
                        return this.LIZ;
                    }
                    throw new IOException("released!");
                }

                @Override // X.InterfaceC1560510qbO
                public final int read(byte[] bArr) {
                    return read(bArr, 0, bArr.length);
                }

                @Override // X.InterfaceC1560510qbO
                public final void write(byte[] bArr) throws IOException {
                    LIZ(0, bArr.length, bArr);
                }

                @Override // X.InterfaceC1560510qbO
                public final void write(int i) throws IOException {
                    LIZ(0, 1, new byte[]{(byte) i});
                }

                /* JADX WARN: Removed duplicated region for block: B:8:0x0014 A[PHI: r1
                  0x0014: PHI (r1v2 long) = (r1v1 long), (r1v3 long) binds: [B:5:0x000c, B:7:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.InterfaceC1560510qbO
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void position(long r4) throws java.io.IOException {
                    /*
                        r3 = this;
                        java.util.concurrent.atomic.AtomicBoolean r0 = r3.LIZJ
                        boolean r0 = r0.get()
                        if (r0 != 0) goto L24
                        r1 = 0
                        int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                        if (r0 < 0) goto L14
                        long r1 = r3.LIZLLL
                        int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                        if (r0 <= 0) goto L15
                    L14:
                        r4 = r1
                    L15:
                        r3.LIZ = r4
                        java.io.RandomAccessFile r2 = r3.LIZIZ
                        if (r2 != 0) goto L1e
                        kotlin.jvm.internal.Intrinsics.throwNpe()
                    L1e:
                        long r0 = r3.LIZ
                        r2.seek(r0)
                        return
                    L24:
                        java.io.IOException r1 = new java.io.IOException
                        java.lang.String r0 = "released!"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1561300qcf.position(long):void");
                }

                @Override // X.InterfaceC1560510qbO
                public final synchronized long skip(long j2) {
                    int iSkipBytes;
                    if (!this.LIZJ.get()) {
                        int i = (int) j2;
                        if (i == j2) {
                            RandomAccessFile randomAccessFile = this.LIZIZ;
                            if (randomAccessFile == null) {
                                Intrinsics.throwNpe();
                            }
                            iSkipBytes = randomAccessFile.skipBytes(i);
                            RandomAccessFile randomAccessFile2 = this.LIZIZ;
                            if (randomAccessFile2 == null) {
                                Intrinsics.throwNpe();
                            }
                            this.LIZ = randomAccessFile2.getFilePointer();
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("too large:");
                            sb3.append(j2);
                            throw new IOException(StringBuilderCache.release(sb3));
                        }
                    } else {
                        throw new IOException("released!");
                    }
                    return iSkipBytes;
                }

                {
                    this.LIZLLL = j;
                    this.LJ = file;
                    boolean zMkdirs = file.getParentFile().mkdirs();
                    try {
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                        randomAccessFile.setLength(j);
                        this.LIZIZ = randomAccessFile;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.gec5.buf.im.RAFBuffer", "<i", "java/lang/Exception", ProfileManager.VERSION);
                        boolean zExists = this.LJ.getParentFile().exists();
                        if (e3 instanceof FileNotFoundException) {
                            boolean zMkdirs2 = this.LJ.getParentFile().mkdirs();
                            boolean zExists2 = this.LJ.getParentFile().exists();
                            try {
                                RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.LJ, "rw");
                                try {
                                    randomAccessFile2.setLength(this.LIZLLL);
                                    this.LIZIZ = randomAccessFile2;
                                } catch (Exception e4) {
                                    e = e4;
                                    CatcherTrace.reportThrowable(e, "c.b.gec5.buf.im.RAFBuffer", "<i", "java/lang/Exception", ProfileManager.VERSION);
                                    CloseableUtils.close(this.LIZIZ);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("create raf swap failed[2 dir mk:");
                                    sb3.append(zMkdirs2);
                                    sb3.append(",dir exist:+");
                                    sb3.append(zExists2);
                                    sb3.append(", dir mk:");
                                    sb3.append(zMkdirs);
                                    sb3.append(",dir exist:+");
                                    sb3.append(zExists);
                                    sb3.append("]! path: ");
                                    sb3.append(this.LJ.getAbsolutePath());
                                    sb3.append(" caused by: ");
                                    sb3.append(e3.getMessage());
                                    throw new IOException(StringBuilderCache.release(sb3), e3);
                                }
                            } catch (Exception e5) {
                                e = e5;
                            }
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("create raf swap failed[1 dir mk:");
                            sb4.append(zMkdirs);
                            sb4.append(",dir exist:+");
                            sb4.append(zExists);
                            sb4.append("]! path: ");
                            sb4.append(this.LJ.getAbsolutePath());
                            sb4.append(" caused by: ");
                            sb4.append(e3.getMessage());
                            throw new IOException(StringBuilderCache.release(sb4), e3);
                        }
                    }
                }

                @Override // X.InterfaceC1560510qbO
                public final int LIZ(int i, int i2, byte[] bArr) throws IOException {
                    if (!this.LIZJ.get()) {
                        if (bArr.length == 0 || i2 < 1 || i < 0 || i >= bArr.length) {
                            return 0;
                        }
                        if (i + i2 > bArr.length) {
                            i2 = bArr.length - i;
                        }
                        synchronized (this) {
                            long j2 = this.LIZ;
                            long j3 = this.LIZLLL;
                            if (j2 == j3) {
                                return 0;
                            }
                            if (i2 + j2 > j3) {
                                i2 = (int) (j3 - j2);
                            }
                            RandomAccessFile randomAccessFile = this.LIZIZ;
                            if (randomAccessFile == null) {
                                Intrinsics.throwNpe();
                            }
                            randomAccessFile.write(bArr, i, i2);
                            this.LIZ += i2;
                            return i2;
                        }
                    }
                    throw new IOException("released!");
                }

                @Override // X.InterfaceC1560510qbO
                public final int read(byte[] bArr, int i, int i2) throws IOException {
                    if (!this.LIZJ.get()) {
                        if (i2 >= 1 && i >= 0 && i < bArr.length) {
                            if (i + i2 > bArr.length) {
                                i2 = bArr.length - i;
                            }
                            synchronized (this) {
                                long j2 = this.LIZ;
                                long j3 = this.LIZLLL;
                                if (j2 == j3) {
                                    return -1;
                                }
                                if (i2 + j2 > j3) {
                                    i2 = (int) (j3 - j2);
                                }
                                RandomAccessFile randomAccessFile = this.LIZIZ;
                                if (randomAccessFile == null) {
                                    Intrinsics.throwNpe();
                                }
                                int i3 = randomAccessFile.read(bArr, i, i2);
                                if (i3 == -1) {
                                    return -1;
                                }
                                this.LIZ += i3;
                                return i3;
                            }
                        }
                        return 0;
                    }
                    throw new IOException("released!");
                }
            };
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.gec5.buf.im.BufferPolicy", "innerCreate", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("RAFBuffer failed! file: ");
            sb3.append(file.getAbsolutePath());
            sb3.append('-');
            sb3.append(e3.getMessage());
            throw new RuntimeException(StringBuilderCache.release(sb3), e3);
        }
    }
}
