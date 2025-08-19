package com.bytedance.gkfs.storage.io;

import X.AbstractC2221171Bpo;
import X.C1561060qcH;
import X.C2221131Bpk;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GkFSBlockMMapBuffer extends AbstractC2221171Bpo {
    public long n;
    public final ReentrantReadWriteLock o;
    public long p;

    private final native long nCreate(String str, long j);

    private final native long nExtend(long j, String str, long j2, long j3);

    private final native int nFlush(long j, long j2);

    private final native void nRead(long j, long j2, byte[] bArr, int i, int i2);

    private final native int nRelease(long j, long j2);

    private final native void nWrite(long j, long j2, byte[] bArr, int i, int i2);

    @Override // X.AbstractC2221171Bpo
    public final int LIZ() {
        return (int) this.a;
    }

    static {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("gkfs");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gkfs.sto1.io.GkFSBlockMMapBuffer", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void finalize() {
        long j = this.n;
        if (j == 0) {
            return;
        }
        nRelease(j, this.a);
        this.n = 0L;
    }

    @Override // java.io.Flushable
    public final void flush() {
        synchronized (this.o) {
            ReentrantReadWriteLock.ReadLock lock = this.o.readLock();
            lock.lock();
            try {
                nFlush(this.n, this.p);
            } finally {
                lock.unlock();
            }
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GkFSBlockMMapBuffer@");
        sb.append(hashCode());
        sb.append("(id=");
        sb.append(this.e.LIZ);
        sb.append(", cacheSize=");
        sb.append(LIZIZ());
        sb.append(", backingFile=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2221171Bpo
    public final void LIZJ() {
        int readHoldCount;
        ReentrantReadWriteLock reentrantReadWriteLock = this.o;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            nRelease(this.n, this.p);
            this.n = 0L;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // X.AbstractC2221171Bpo
    public final void LIZLLL(long j) {
        int readHoldCount;
        ReentrantReadWriteLock reentrantReadWriteLock = this.o;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            long j2 = this.n;
            if (j2 != 0) {
                if (j > this.p) {
                    String absolutePath = this.f.getAbsolutePath();
                    Intrinsics.checkExpressionValueIsNotNull(absolutePath, "backingFile.absolutePath");
                    this.n = nExtend(j2, absolutePath, this.p, j);
                    C1561060qcH c1561060qcH = this.d;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("extend block ");
                    sb.append(this.e.LIZ);
                    sb.append(" from ");
                    sb.append(this.p);
                    sb.append(" to ");
                    sb.append(j);
                    sb.append(", new ptr=");
                    sb.append(this.n);
                    C1561060qcH.LIZ(c1561060qcH, "GkFSBlockMMapBuffer", StringBuilderCache.release(sb), 0, false, 12);
                    this.p = j;
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("can not read bytes from buffer ");
            sb2.append(this.e.LIZ);
            sb2.append(", ptr=0");
            throw new IOException(StringBuilderCache.release(sb2));
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public GkFSBlockMMapBuffer(C2221131Bpk c2221131Bpk, File file, long j) throws IOException {
        Object objCreateFailure;
        super(c2221131Bpk, file);
        try {
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkExpressionValueIsNotNull(absolutePath, "backingFile.absolutePath");
            objCreateFailure = Long.valueOf(nCreate(absolutePath, j));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gkfs.sto1.io.GkFSBlockMMapBuffer", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
            ResultKt.throwOnFailure(objCreateFailure);
            this.n = ((Number) objCreateFailure).longValue();
            this.o = new ReentrantReadWriteLock();
            this.p = j;
            C1561060qcH.LIZ(this.d, "GkFSBlockMMapBuffer", "create mmap buffer:[blockId:" + c2221131Bpk + ", initSize:" + j + ", backingFile=" + file + ']', 0, false, 12);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mmap failed:[blockId:");
        sb.append(c2221131Bpk);
        sb.append(", initSize:");
        sb.append(j);
        sb.append(", backingFile=");
        sb.append(file);
        sb.append(']');
        throw new IOException(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC2221171Bpo
    public final void LJFF(int i, long j, byte[] bArr, int i2) {
        nWrite(this.n, j, bArr, i, i2);
    }

    @Override // X.AbstractC2221171Bpo
    public final void LJ(int i, long j, byte[] bArr, int i2) {
        ReentrantReadWriteLock.ReadLock lock = this.o.readLock();
        lock.lock();
        try {
            long j2 = this.n;
            if (j2 != 0) {
                nRead(j2, j, bArr, i, i2);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can not read bytes from buffer ");
            sb.append(this.e.LIZ);
            sb.append(", ptr=0");
            throw new IOException(StringBuilderCache.release(sb));
        } finally {
            lock.unlock();
        }
    }
}
