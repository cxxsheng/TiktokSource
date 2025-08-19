package com.facebook.common.statfs;

import X.C1785210wRo;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.facebook.common.logging.FLog;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes3.dex */
public class StatFsHelper {
    public static StatFsHelper LJII;
    public static final long LJIIIIZZ = TimeUnit.MINUTES.toMillis(2);
    public volatile StatFs LIZ;
    public volatile File LIZIZ;
    public volatile StatFs LIZJ;
    public volatile File LIZLLL;
    public long LJ;
    public final Lock LJFF = new ReentrantLock();
    public volatile boolean LJI;

    public enum StorageType {
        INTERNAL,
        EXTERNAL
    }

    public static synchronized StatFsHelper getInstance() {
        if (LJII == null) {
            LJII = new StatFsHelper();
        }
        return LJII;
    }

    public final void LIZ() {
        if (!this.LJI || this.LIZLLL == null) {
            ((ReentrantLock) this.LJFF).lock();
            try {
                if (!this.LJI || this.LIZLLL == null) {
                    this.LIZIZ = Environment.getDataDirectory();
                    try {
                        this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory();
                    } catch (ArrayIndexOutOfBoundsException unused) {
                        FLog.e("StatFsHelper", "getExternalStorageDirectory return null");
                    }
                    this.LIZ = LIZLLL(this.LIZ, this.LIZIZ);
                    this.LIZJ = LIZLLL(this.LIZJ, this.LIZLLL);
                    this.LJ = SystemClock.uptimeMillis();
                    this.LJI = true;
                }
            } finally {
                ((ReentrantLock) this.LJFF).unlock();
            }
        }
    }

    public final void LIZJ() {
        if (((ReentrantLock) this.LJFF).tryLock()) {
            try {
                if (SystemClock.uptimeMillis() - this.LJ > LJIIIIZZ) {
                    this.LIZ = LIZLLL(this.LIZ, this.LIZIZ);
                    this.LIZJ = LIZLLL(this.LIZJ, this.LIZLLL);
                    this.LJ = SystemClock.uptimeMillis();
                }
            } finally {
                ((ReentrantLock) this.LJFF).unlock();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LIZIZ(com.facebook.common.statfs.StatFsHelper.StorageType r15) {
        /*
            r14 = this;
            r14.LIZ()
            r14.LIZJ()
            com.facebook.common.statfs.StatFsHelper$StorageType r0 = com.facebook.common.statfs.StatFsHelper.StorageType.INTERNAL
            if (r15 != r0) goto L7a
            android.os.StatFs r9 = r14.LIZ
        Lc:
            if (r9 == 0) goto L7d
            long r3 = r9.getBlockSizeLong()
            r2 = 104015(0x1964f, float:1.45756E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r9)
            if (r0 != 0) goto L75
            r1 = 0
            java.lang.Object[] r10 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r9, r10)
            if (r0 != 0) goto L75
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()J"
            r12.<init>(r1, r0)
            r0 = 50681640(0x3055728, float:3.9185238E-37)
            r12.setHashTokenValue(r0)
            r0 = 1
            r12.psm = r0
            r6 = 104015(0x1964f, float:1.45756E-40)
            java.lang.String r7 = "android/os/StatFs"
            java.lang.String r8 = "getBlockCountLong"
            java.lang.String r11 = "long"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L64
            java.lang.String r7 = "android/os/StatFs"
            java.lang.String r8 = "getBlockCountLong"
            java.lang.Object r11 = r1.getReturnValue()
            r13 = 0
            r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
        L62:
            long r3 = r3 * r0
            return r3
        L64:
            long r0 = r9.getBlockCountLong()
            java.lang.String r7 = "android/os/StatFs"
            java.lang.String r8 = "getBlockCountLong"
            java.lang.Long r11 = java.lang.Long.valueOf(r0)
            r13 = 1
            r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
            goto L62
        L75:
            long r0 = r9.getBlockCountLong()
            goto L62
        L7a:
            android.os.StatFs r9 = r14.LIZJ
            goto Lc
        L7d:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.common.statfs.StatFsHelper.LIZIZ(com.facebook.common.statfs.StatFsHelper$StorageType):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long getAvailableStorageSpace(com.facebook.common.statfs.StatFsHelper.StorageType r15) {
        /*
            r14 = this;
            r14.LIZ()
            r14.LIZJ()
            com.facebook.common.statfs.StatFsHelper$StorageType r0 = com.facebook.common.statfs.StatFsHelper.StorageType.INTERNAL
            if (r15 != r0) goto L7a
            android.os.StatFs r9 = r14.LIZ
        Lc:
            if (r9 == 0) goto L7d
            long r3 = r9.getBlockSizeLong()
            r2 = 104012(0x1964c, float:1.45752E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r9)
            if (r0 != 0) goto L75
            r1 = 0
            java.lang.Object[] r10 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r9, r10)
            if (r0 != 0) goto L75
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()J"
            r12.<init>(r1, r0)
            r0 = -710200787(0xffffffffd5ab322d, float:-2.3528999E13)
            r12.setHashTokenValue(r0)
            r0 = 1
            r12.psm = r0
            r6 = 104012(0x1964c, float:1.45752E-40)
            java.lang.String r7 = "android/os/StatFs"
            java.lang.String r8 = "getAvailableBlocksLong"
            java.lang.String r11 = "long"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L64
            java.lang.String r7 = "android/os/StatFs"
            java.lang.String r8 = "getAvailableBlocksLong"
            java.lang.Object r11 = r1.getReturnValue()
            r13 = 0
            r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
        L62:
            long r3 = r3 * r0
            return r3
        L64:
            long r0 = r9.getAvailableBlocksLong()
            java.lang.String r7 = "android/os/StatFs"
            java.lang.String r8 = "getAvailableBlocksLong"
            java.lang.Long r11 = java.lang.Long.valueOf(r0)
            r13 = 1
            r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
            goto L62
        L75:
            long r0 = r9.getAvailableBlocksLong()
            goto L62
        L7a:
            android.os.StatFs r9 = r14.LIZJ
            goto Lc
        L7d:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.common.statfs.StatFsHelper.getAvailableStorageSpace(com.facebook.common.statfs.StatFsHelper$StorageType):long");
    }

    public static StatFs LIZLLL(StatFs statFs, File file) throws Throwable {
        if (file != null && file.exists()) {
            try {
                if (statFs == null) {
                    return new StatFs(file.getAbsolutePath());
                }
                statFs.restat(file.getAbsolutePath());
                return statFs;
            } catch (IllegalArgumentException unused) {
            } catch (Throwable th) {
                C1785210wRo.LIZIZ(th);
                throw null;
            }
        }
        return null;
    }
}
