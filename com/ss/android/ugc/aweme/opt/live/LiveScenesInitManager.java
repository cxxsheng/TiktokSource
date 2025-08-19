package com.ss.android.ugc.aweme.opt.live;

import X.C1238030iDG;
import X.InterfaceC1238350iDm;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.LiveInitOptNewAB;
import com.ss.android.ugc.aweme.opt.live.LiveScenesInitManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes21.dex */
public final class LiveScenesInitManager {
    public static InterfaceC1238350iDm LIZIZ;
    public static volatile float LIZJ;
    public static final AtomicInteger LIZ = new AtomicInteger(0);
    public static final Object LIZLLL = new Object();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(503));

    public static ScheduledExecutorService LIZ() {
        return (ScheduledExecutorService) LJ.getValue();
    }

    public static void LIZLLL(float f, long j) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        while (LIZJ < f) {
            Object obj = LIZLLL;
            synchronized (obj) {
                if (LIZJ < f) {
                    long jUptimeMillis2 = j - (SystemClock.uptimeMillis() - jUptimeMillis);
                    if (jUptimeMillis2 > 0) {
                        try {
                            obj.wait(jUptimeMillis2);
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.op.l.liv664", "walivin", "java/lang/InterruptedException", ProfileManager.VERSION);
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public static void LIZIZ(final int i, final C1238030iDG c1238030iDG) {
        if (LiveInitOptNewAB.LJFF() && LIZ.get() != 2 && LIZJ != 1.0f) {
            if (i != 7) {
                if (i != 12) {
                    if (i != 14) {
                        LIZJ(i, c1238030iDG);
                        return;
                    } else {
                        if (!LiveInitOptNewAB.LJ(8192)) {
                            return;
                        }
                        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0iDh
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AtomicInteger atomicInteger = LiveScenesInitManager.LIZ;
                                LiveScenesInitManager.LIZJ(i, c1238030iDG);
                            }
                        });
                        return;
                    }
                }
                if (!LiveInitOptNewAB.LJ(2048)) {
                    return;
                }
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0iDg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AtomicInteger atomicInteger = LiveScenesInitManager.LIZ;
                        LiveScenesInitManager.LIZJ(i, c1238030iDG);
                    }
                });
                return;
            }
            if (LiveInitOptNewAB.LJ(64)) {
                long jLJ = LiveInitOptNewAB.LIZJ().LJ();
                if (0 != jLJ && jLJ > 0) {
                    LIZ().schedule(new Runnable() { // from class: X.0iDe
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
                            final int i2 = i;
                            final InterfaceExecutorC1238370iDo interfaceExecutorC1238370iDo = c1238030iDG;
                            iOExecutor.execute(new Runnable() { // from class: X.0iDj
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    AtomicInteger atomicInteger = LiveScenesInitManager.LIZ;
                                    LiveScenesInitManager.LIZJ(i2, interfaceExecutorC1238370iDo);
                                }
                            });
                        }
                    }, jLJ, TimeUnit.MILLISECONDS);
                }
            }
            if (LiveInitOptNewAB.LJI()) {
                return;
            }
            long jLJI = LiveInitOptNewAB.LIZIZ().LJI();
            if (jLJI <= 0) {
                return;
            }
            ThreadUtils.LIZJ(jLJI, new Runnable() { // from class: X.0iDf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
                    final int i2 = i;
                    final InterfaceExecutorC1238370iDo interfaceExecutorC1238370iDo = c1238030iDG;
                    iOExecutor.execute(new Runnable() { // from class: X.0iDk
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AtomicInteger atomicInteger = LiveScenesInitManager.LIZ;
                            LiveScenesInitManager.LIZJ(i2, interfaceExecutorC1238370iDo);
                        }
                    });
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(final int r6, final X.InterfaceExecutorC1238370iDo r7) {
        /*
            X.0iDn r0 = X.InterfaceC1238350iDm.LIZ
            r0.getClass()
            r4 = 2
            r5 = 1
            if (r6 != r5) goto L5b
            r2 = 1
        La:
            r3 = 0
            if (r4 != r2) goto L2b
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.LiveInitOptNewAB.LJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5d
            switch(r6) {
                case 1: goto L34;
                case 2: goto L36;
                case 3: goto L38;
                case 4: goto L3a;
                case 5: goto L3d;
                case 6: goto L40;
                case 7: goto L43;
                case 8: goto L46;
                case 9: goto L49;
                case 10: goto L4c;
                case 11: goto L4f;
                case 12: goto L52;
                case 13: goto L55;
                case 14: goto L58;
                default: goto L1e;
            }
        L1e:
            r1 = 0
        L1f:
            X.0iDa r0 = com.ss.android.ugc.aweme.experiment.LiveInitOptNewAB.LIZJ()
            int r0 = r0.LIZ()
            r1 = r1 & r0
            if (r1 <= 0) goto L5d
            r2 = 1
        L2b:
            java.util.concurrent.atomic.AtomicInteger r0 = com.ss.android.ugc.aweme.opt.live.LiveScenesInitManager.LIZ
            boolean r0 = r0.compareAndSet(r3, r5)
            if (r0 != 0) goto L77
            return
        L34:
            r1 = 1
            goto L1f
        L36:
            r1 = 2
            goto L1f
        L38:
            r1 = 4
            goto L1f
        L3a:
            r1 = 8
            goto L1f
        L3d:
            r1 = 16
            goto L1f
        L40:
            r1 = 32
            goto L1f
        L43:
            r1 = 64
            goto L1f
        L46:
            r1 = 128(0x80, float:1.794E-43)
            goto L1f
        L49:
            r1 = 256(0x100, float:3.59E-43)
            goto L1f
        L4c:
            r1 = 512(0x200, float:7.175E-43)
            goto L1f
        L4f:
            r1 = 1024(0x400, float:1.435E-42)
            goto L1f
        L52:
            r1 = 2048(0x800, float:2.87E-42)
            goto L1f
        L55:
            r1 = 4096(0x1000, float:5.74E-42)
            goto L1f
        L58:
            r1 = 8192(0x2000, float:1.14794E-41)
            goto L1f
        L5b:
            r2 = 2
            goto La
        L5d:
            java.util.concurrent.atomic.AtomicInteger r1 = com.ss.android.ugc.aweme.opt.live.LiveScenesInitManager.LIZ
            boolean r0 = r1.compareAndSet(r5, r4)
            if (r0 != 0) goto L77
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.LiveInitOptNewAB.LJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L74
            return
        L74:
            r1.set(r4)
        L77:
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            java.lang.Thread r1 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.getLooperThread(r0)
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L96
            java.util.concurrent.ExecutorService r1 = com.ss.android.ugc.aweme.thread.ThreadPoolHelper.getIOExecutor()
            X.0iDi r0 = new X.0iDi
            r0.<init>()
            r1.execute(r0)
        L95:
            return
        L96:
            X.0iDm r0 = com.ss.android.ugc.aweme.opt.live.LiveScenesInitManager.LIZIZ
            if (r0 == 0) goto L95
            r0.LIZ(r6, r2, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.opt.live.LiveScenesInitManager.LIZJ(int, X.0iDo):void");
    }
}
