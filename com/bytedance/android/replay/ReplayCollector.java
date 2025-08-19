package com.bytedance.android.replay;

import X.C0XNG;
import X.C0XNU;
import X.C0XNV;
import X.C0XNY;
import X.C437370Gyi;
import X.C502040Jfj;
import X.InterfaceC851860XNd;
import Y.ACallableS407S0100000_20;
import android.os.Handler;
import bolts.Task;
import com.bytedance.android.replay.ReplayCollector;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.replay.ReplayIO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ReplayCollector {
    public static long LIZLLL;
    public static long LJ;
    public static final ReplayCollector LJI = new ReplayCollector();
    public static final ConcurrentLinkedQueue<C0XNU> LIZ = new ConcurrentLinkedQueue<>();
    public static final ConcurrentLinkedQueue<C0XNU> LIZIZ = new ConcurrentLinkedQueue<>();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(17));
    public static int LJFF = 1;

    public static void LIZ(C0XNU collector) {
        Intrinsics.checkNotNullParameter(collector, "collector");
        if (collector.LJII()) {
            ConcurrentLinkedQueue<C0XNU> concurrentLinkedQueue = LIZ;
            if (!concurrentLinkedQueue.contains(collector)) {
                concurrentLinkedQueue.add(collector);
                return;
            }
            return;
        }
        ConcurrentLinkedQueue<C0XNU> concurrentLinkedQueue2 = LIZIZ;
        if (concurrentLinkedQueue2.contains(collector)) {
            return;
        }
        concurrentLinkedQueue2.add(collector);
    }

    public static void LIZIZ(C0XNY c0xny) {
        System.currentTimeMillis();
        for (C0XNU c0xnu : CollectionsKt___CollectionsKt.toList(LIZ)) {
            if ((!c0xny.LJ.isEmpty()) && c0xny.LJ.contains(c0xnu.LJFF())) {
                c0xnu.LIZJ(c0xny);
            }
            if (c0xny.LJ.isEmpty()) {
                c0xnu.LIZJ(c0xny);
            }
        }
        Task.callInBackground(new ACallableS407S0100000_20(c0xny, 0));
        System.currentTimeMillis();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Exception, java.lang.Throwable] */
    public static void LIZJ(final C0XNV c0xnv, final InterfaceC851860XNd interfaceC851860XNd) {
        int i;
        String strLIZLLL;
        System.currentTimeMillis();
        ReplayIO.f.getClass();
        if (ReplayIO.b.get()) {
            Function2<? super String, ? super Map<String, String>, Unit> function2 = ReplayContext.LIZJ;
            if (function2 != null) {
                function2.invoke("replay_dump", MapsKt__MapsKt.mapOf(TuplesKt.to("trigger", c0xnv.LIZ.getTag()), TuplesKt.to("type", "is_working")));
            }
            if (interfaceC851860XNd != null) {
                interfaceC851860XNd.LIZ(new C502040Jfj("Replay is working", null, false, 6));
            }
            Function3<? super Integer, ? super String, ? super String, Unit> function3 = ReplayContext.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Replay dump failed because writer is working right now, trigger");
            sb.append(c0xnv.LIZ);
            function3.invoke(3, "ReplayAndroid", StringBuilderCache.release(sb));
            return;
        }
        final ArrayList arrayList = new ArrayList();
        if (!ReplayContext.LJI.LJFF) {
            for (C0XNU c0xnu : CollectionsKt___CollectionsKt.toList(LIZ)) {
                if (c0xnu.LJIIJ(c0xnv)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        i = 1;
                        strLIZLLL = c0xnu.LIZLLL(c0xnv);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.rep2.ReplayCollector", "maithdum", "java/lang/Exception", ProfileManager.VERSION);
                        i = 0;
                        strLIZLLL = e;
                    }
                    arrayList.add(new C437370Gyi(C0XNG.LIZJ(Boolean.valueOf(c0xnu.LJII())), i, System.currentTimeMillis() - jCurrentTimeMillis, c0xnu.LJFF(), strLIZLLL));
                }
            }
        }
        Task.callInBackground(new Callable<Unit>() { // from class: X.0XNa
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Exception, java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Exception, java.lang.Throwable] */
            @Override // java.util.concurrent.Callable
            public final Unit call() {
                int i2;
                String strLIZLLL2;
                int i3;
                String strLIZLLL3;
                if (ReplayContext.LJI.LJFF) {
                    for (C0XNU c0xnu2 : CollectionsKt___CollectionsKt.toList(ReplayCollector.LIZ)) {
                        if (c0xnu2.LJIIJ(c0xnv)) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            try {
                                i3 = 1;
                                strLIZLLL3 = c0xnu2.LIZLLL(c0xnv);
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.rep2.ReplayCollector$mainThreadDump$$inlined$measureTimeMillis$lambda$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                i3 = 0;
                                strLIZLLL3 = e2;
                            }
                            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                            arrayList.add(new C437370Gyi(C0XNG.LIZJ(Boolean.valueOf(c0xnu2.LJII())), i3, jCurrentTimeMillis3, c0xnu2.LJFF(), strLIZLLL3));
                        }
                    }
                }
                for (C0XNU c0xnu3 : CollectionsKt___CollectionsKt.toList(ReplayCollector.LIZIZ)) {
                    if (c0xnu3.LJIIJ(c0xnv)) {
                        long jCurrentTimeMillis4 = System.currentTimeMillis();
                        try {
                            i2 = 1;
                            strLIZLLL2 = c0xnu3.LIZLLL(c0xnv);
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.a.rep2.ReplayCollector$mainThreadDump$$inlined$measureTimeMillis$lambda$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                            i2 = 0;
                            strLIZLLL2 = e3;
                        }
                        long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis4;
                        arrayList.add(new C437370Gyi(C0XNG.LIZJ(Boolean.valueOf(c0xnu3.LJII())), i2, jCurrentTimeMillis5, c0xnu3.LJFF(), strLIZLLL2));
                    }
                }
                final C0XNS c0xns = new C0XNS(c0xnv, arrayList);
                ReplayIO replayIO = ReplayIO.f;
                final InterfaceC851860XNd interfaceC851860XNd2 = interfaceC851860XNd;
                replayIO.getClass();
                ((Handler) ReplayIO.c.getValue()).post(new Runnable() { // from class: X.0XNc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ReplayIO replayIO2 = ReplayIO.f;
                        C0XNS c0xns2 = c0xns;
                        InterfaceC851860XNd interfaceC851860XNd3 = interfaceC851860XNd2;
                        replayIO2.getClass();
                        ReplayIO.LJI(c0xns2, interfaceC851860XNd3);
                    }
                });
                return Unit.INSTANCE;
            }
        });
        System.currentTimeMillis();
    }
}
