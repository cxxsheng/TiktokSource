package com.ss.android.ugc.aweme.specact.common;

import X.C14YH;
import X.C14YI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CampaignPageReleaseMemoryMonitor {
    public static int LIZJ;
    public static ScheduledFuture<?> LJFF;
    public static final CampaignPageReleaseMemoryMonitor LIZ = new CampaignPageReleaseMemoryMonitor();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(644));
    public static final ArrayList<C14YI> LIZLLL = new ArrayList<>(2);
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(645));

    public static C14YH LIZJ() {
        Runtime runtime = Runtime.getRuntime();
        int iLIZIZ = LIZIZ(runtime.maxMemory());
        int iLIZIZ2 = iLIZIZ - (LIZIZ(runtime.totalMemory()) - LIZIZ(runtime.freeMemory()));
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        return new C14YH(iLIZIZ, iLIZIZ2, LIZIZ(DeviceInfo.LJIJ(appContextManager.getApplicationContext())), LIZIZ(DeviceInfo.LJII(appContextManager.getApplicationContext())));
    }

    public final synchronized void LJI() {
        Object objCreateFailure;
        boolean z;
        if (LJFF != null) {
            return;
        }
        try {
            Object value = LJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = ((ScheduledExecutorService) value).scheduleAtFixedRate(new Runnable() { // from class: X.14YK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CampaignPageReleaseMemoryMonitor campaignPageReleaseMemoryMonitor = CampaignPageReleaseMemoryMonitor.LIZ;
                    CampaignPageReleaseMemoryMonitor.LJ(true);
                }
            }, 0L, ((Number) LIZIZ.getValue()).longValue(), TimeUnit.MILLISECONDS);
            LJFF = scheduledFutureScheduleAtFixedRate;
            if (scheduledFutureScheduleAtFixedRate != null) {
                z = true;
            } else {
                z = false;
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.com.cam11", "stobsmem2i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startObserveMemoryInfo ret=");
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        sb.append(objCreateFailure);
        campaignLogger.i("Campaign_PR_MemMonitor", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJII() {
        /*
            r7 = this;
            java.lang.String r6 = "stopObserveMemoryInfo ret="
            monitor-enter(r7)
            r5 = 0
            java.util.concurrent.ScheduledFuture<?> r1 = com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor.LJFF     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L17
            r0 = 1
            boolean r0 = r1.cancel(r0)     // Catch: java.lang.Throwable -> L19
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L19
        L11:
            com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor.LJFF = r5     // Catch: java.lang.Throwable -> L19
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L19
            goto L2c
        L17:
            r4 = r5
            goto L11
        L19:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.spe.com.cam11"
            java.lang.String r2 = "stoobsmem2i"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)     // Catch: java.lang.Throwable -> L48
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L48
        L2c:
            com.ss.android.ugc.campaign.log.CampaignLogger r3 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE     // Catch: java.lang.Throwable -> L48
            java.lang.String r2 = "Campaign_PR_MemMonitor"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L48
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L48
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)     // Catch: java.lang.Throwable -> L48
            if (r0 != 0) goto L3c
            r5 = r4
        L3c:
            r1.append(r5)     // Catch: java.lang.Throwable -> L48
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L48
            r3.i(r2, r0)     // Catch: java.lang.Throwable -> L48
            monitor-exit(r7)
            return
        L48:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor.LJII():void");
    }

    public static int LIZIZ(long j) {
        long j2 = 1024;
        return (int) ((j / j2) / j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C14YI r3) {
        /*
            java.lang.String r0 = "listenerSize"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.ArrayList<X.14YI> r2 = com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor.LIZLLL
            monitor-enter(r2)
            int r1 = r2.size()     // Catch: java.lang.Throwable -> L2b
            boolean r0 = r2.contains(r3)     // Catch: java.lang.Throwable -> L2b
            if (r0 != 0) goto L15
            r2.add(r3)     // Catch: java.lang.Throwable -> L2b
        L15:
            if (r1 != 0) goto L21
            boolean r0 = r2.isEmpty()     // Catch: java.lang.Throwable -> L2b
            r1 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L21
            goto L22
        L21:
            r1 = 0
        L22:
            monitor-exit(r2)
            if (r1 == 0) goto L2a
            com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor r0 = com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor.LIZ
            r0.LJI()
        L2a:
            return
        L2b:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor.LIZ(X.14YI):void");
    }

    public static boolean LIZLLL(String level) {
        Intrinsics.checkNotNullParameter(level, "level");
        int iLIZIZ = LIZIZ(DeviceInfo.LJII(AppContextManager.INSTANCE.getApplicationContext()));
        Integer numLIZIZ = CampaignPageReleaseStrategy.LIZIZ(level);
        if (numLIZIZ != null && iLIZIZ <= numLIZIZ.intValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(X.C14YI r2) {
        /*
            java.lang.String r0 = "listenerSize"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.ArrayList<X.14YI> r1 = com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor.LIZLLL
            monitor-enter(r1)
            int r0 = r1.size()     // Catch: java.lang.Throwable -> L24
            r1.remove(r2)     // Catch: java.lang.Throwable -> L24
            if (r0 <= 0) goto L18
            boolean r0 = r1.isEmpty()     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L18
            goto L1a
        L18:
            r0 = 0
            goto L1b
        L1a:
            r0 = 1
        L1b:
            monitor-exit(r1)
            if (r0 == 0) goto L23
            com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor r0 = com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor.LIZ
            r0.LJII()
        L23:
            return
        L24:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor.LJFF(X.14YI):void");
    }

    public static int LJ(boolean z) {
        final C14YI[] c14yiArr;
        Runtime runtime = Runtime.getRuntime();
        int iLIZIZ = LIZIZ(runtime.maxMemory());
        final int iLIZIZ2 = iLIZIZ - (LIZIZ(runtime.totalMemory()) - LIZIZ(runtime.freeMemory()));
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realJavaFreeMemory=");
        sb.append(iLIZIZ2);
        sb.append("M, javaMaxMemory=");
        sb.append(iLIZIZ);
        sb.append('M');
        campaignLogger.i("Campaign_PR_MemMonitor", StringBuilderCache.release(sb));
        if (z) {
            final int i = LIZJ;
            if (i != iLIZIZ2) {
                LIZJ = iLIZIZ2;
                ArrayList<C14YI> arrayList = LIZLLL;
                synchronized (arrayList) {
                    c14yiArr = (C14YI[]) arrayList.toArray(new C14YI[0]);
                }
                ThreadUtils.runOnUiThread(new Runnable(c14yiArr, i, iLIZIZ2) { // from class: X.14YJ
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ C14YI[] a;
                    public final /* synthetic */ int b;

                    {
                        this.b = iLIZIZ2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C14YI[] c14yiArr2 = this.a;
                        int i2 = this.b;
                        for (C14YI c14yi : c14yiArr2) {
                            c14yi.LIZ(i2);
                        }
                    }
                });
            }
            return iLIZIZ2;
        }
        LIZJ = iLIZIZ2;
        return iLIZIZ2;
    }
}
