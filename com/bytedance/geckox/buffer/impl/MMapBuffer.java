package com.bytedance.geckox.buffer.impl;

import X.C1560430qbG;
import X.C1560530qbQ;
import X.InterfaceC1560510qbO;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.iesgurd.core.EventSubType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class MMapBuffer implements InterfaceC1560510qbO {
    public long LIZ;
    public long LIZIZ;
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public final long LJ;
    public final File LJFF;

    private final native long nCreate(String str, long j);

    private final native int nFlush(long j, long j2);

    private final native void nRead(long j, long j2, byte[] bArr, int i, int i2);

    private final native int nRelease(long j, long j2);

    private final native void nWrite(long j, long j2, byte[] bArr, int i, int i2);

    @Override // X.InterfaceC1560510qbO
    public final File LIZJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1560510qbO
    public final long length() {
        return this.LJ;
    }

    @Override // X.InterfaceC1560510qbO
    public final void finish() {
        this.LIZLLL.set(true);
    }

    static {
        C1560530qbQ.LIZ.getClass();
        C1560530qbQ.LIZ("buffer");
    }

    @Override // X.InterfaceC1560510qbO
    public final void LIZLLL() {
        release();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(LIZJ());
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
        if (!this.LIZJ.get()) {
            nFlush(this.LIZ, this.LJ);
            return;
        }
        throw new IOException("released!");
    }

    public final void finalize() {
        try {
            release();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gec5.buf.im.MMapBuffer", "fin10", "java/lang/Exception", ProfileManager.VERSION);
            GeckoLogger.LJII("finalize:", e);
        }
    }

    @Override // X.InterfaceC1560510qbO
    public final long position() throws IOException {
        if (!this.LIZJ.get()) {
            return this.LIZIZ;
        }
        throw new IOException("released!");
    }

    @Override // X.InterfaceC1560510qbO
    public final void release() {
        if (this.LIZJ.getAndSet(true)) {
            return;
        }
        nRelease(this.LIZ, this.LJ);
        this.LIZ = 0L;
    }

    @Override // X.InterfaceC1560510qbO
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // X.InterfaceC1560510qbO
    public final void write(byte[] bArr) {
        LIZ(0, bArr.length, bArr);
    }

    @Override // X.InterfaceC1560510qbO
    public final void write(int i) {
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
            if (r0 != 0) goto L18
            r1 = 0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 < 0) goto L14
            long r1 = r3.LJ
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L15
        L14:
            r4 = r1
        L15:
            r3.LIZIZ = r4
            return
        L18:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r0 = "released!"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.geckox.buffer.impl.MMapBuffer.position(long):void");
    }

    @Override // X.InterfaceC1560510qbO
    public final synchronized long skip(long j) {
        if (!this.LIZJ.get()) {
            if (j <= 0) {
                return 0L;
            }
            long j2 = this.LIZIZ;
            long j3 = j + j2;
            this.LIZIZ = j3;
            if (j3 < 0) {
                this.LIZIZ = 0L;
            } else {
                long j4 = this.LJ;
                if (j3 > j4) {
                    this.LIZIZ = j4;
                }
            }
            return this.LIZIZ - j2;
        }
        throw new IOException("released!");
    }

    public MMapBuffer(File file, long j) {
        this.LJ = j;
        this.LJFF = file;
        file.getParentFile().mkdirs();
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(absolutePath, "swap.absolutePath");
        this.LIZ = nCreate(absolutePath, j);
    }

    @Override // X.InterfaceC1560510qbO
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int length = i2;
        if (!this.LIZJ.get()) {
            if (length >= 1 && i >= 0 && i < bArr.length) {
                if (i + length > bArr.length) {
                    length = bArr.length - i;
                }
                synchronized (this) {
                    long j = this.LIZIZ;
                    long j2 = this.LJ;
                    if (j == j2) {
                        return -1;
                    }
                    if (length + j > j2) {
                        length = (int) (j2 - j);
                    }
                    nRead(this.LIZ, j, bArr, i, length);
                    this.LIZIZ += length;
                    return length;
                }
            }
            return 0;
        }
        throw new IOException("released!");
    }

    @Override // X.InterfaceC1560510qbO
    public final int LIZ(int i, int i2, byte[] bArr) {
        int length = i2;
        if (bArr.length == 0 || length < 1 || i < 0 || i >= bArr.length) {
            return 0;
        }
        if (i + length > bArr.length) {
            length = bArr.length - i;
        }
        synchronized (this) {
            long j = this.LIZIZ;
            long j2 = this.LJ;
            if (j == j2) {
                return 0;
            }
            if (length + j > j2) {
                length = (int) (j2 - j);
            }
            if (this.LIZJ.get()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MMapBuffer write after release: ");
                sb.append(this);
                sb.append('-');
                sb.append(this.LJ);
                sb.append('-');
                sb.append(this.LJFF.getAbsolutePath());
                String strRelease = StringBuilderCache.release(sb);
                GeckoLogger.LJFF(strRelease);
                new C1560430qbG(EventSubType.WRITE_AFTER_RELEASE, (String) null, (String) null, strRelease, (String) null, 54).LIZIZ();
                return 0;
            }
            if (this.LIZLLL.get()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MMapBuffer write after finish: ");
                sb2.append(this);
                sb2.append('-');
                sb2.append(this.LJ);
                sb2.append('-');
                sb2.append(this.LJFF.getAbsolutePath());
                String strRelease2 = StringBuilderCache.release(sb2);
                GeckoLogger.LJFF(strRelease2);
                new C1560430qbG(EventSubType.WRITE_AFTER_FINISH, (String) null, (String) null, strRelease2, (String) null, 54).LIZIZ();
                return 0;
            }
            nWrite(this.LIZ, this.LIZIZ, bArr, i, length);
            this.LIZIZ += length;
            return length;
        }
    }
}
