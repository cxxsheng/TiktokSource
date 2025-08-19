package com.ss.android.ugc.aweme.collect.util;

import X.C1005410cA4;
import X.RunnableC1005400cA3;
import X.RunnableC1005490cAC;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.utils.IPollingService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PollingServiceImpl implements IPollingService {
    public static volatile PollingServiceImpl LJI;
    public final ConcurrentHashMap<String, RunnableC1005400cA3> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, RunnableC1005490cAC> LIZIZ = new ConcurrentHashMap<>();
    public final TransmitHandler LIZJ;
    public final TransmitHandler LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public static PollingServiceImpl LIZLLL() {
        if (LJI == null) {
            synchronized (PollingServiceImpl.class) {
                if (LJI == null) {
                    LJI = new PollingServiceImpl();
                }
            }
        }
        return LJI;
    }

    public static IPollingService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPollingService.class, false);
        if (serviceFromMap != null) {
            return (IPollingService) serviceFromMap;
        }
        return LIZLLL();
    }

    public PollingServiceImpl() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PollingServiceImpl_<init>_mainHandler");
        this.LIZJ = transmitHandler;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("polling_background", -2);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler2 = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler2, "PollingServiceImpl_<init>_workerHandler");
        this.LIZLLL = transmitHandler2;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(405));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 298));
    }

    @Override // com.ss.android.ugc.aweme.poi.utils.IPollingService
    public final synchronized void LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try cancel Task id = ");
        sb.append(id);
        CrashlyticsWrapper.log(4, "PollingServiceImpl", StringBuilderCache.release(sb));
        RunnableC1005490cAC runnableC1005490cAC = this.LIZIZ.get(id);
        if (runnableC1005490cAC != null) {
            runnableC1005490cAC.d = true;
            QmiHandler.removeCallbacks2(this.LIZJ, runnableC1005490cAC);
            QmiHandler.removeCallbacks2(this.LIZLLL, runnableC1005490cAC);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cancel Task id = ");
            sb2.append(id);
            sb2.append(", task = ");
            sb2.append(runnableC1005490cAC.hashCode());
            CrashlyticsWrapper.log(4, "PollingServiceImpl", StringBuilderCache.release(sb2));
        }
        RunnableC1005400cA3 runnableC1005400cA3 = this.LIZ.get(id);
        if (runnableC1005400cA3 != null) {
            runnableC1005400cA3.LIZ();
        }
        this.LIZIZ.remove(id);
        this.LIZ.remove(id);
    }

    public final void LJ(C1005410cA4 c1005410cA4, Runnable runnable) {
        if (c1005410cA4.LIZJ()) {
            this.LIZLLL.postDelayed(runnable, c1005410cA4.LIZIZ() * 1000);
        } else {
            this.LIZJ.postDelayed(runnable, c1005410cA4.LIZIZ() * 1000);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.utils.IPollingService
    public final synchronized void LIZIZ(RunnableC1005400cA3 task, boolean z) {
        Intrinsics.checkNotNullParameter(task, "task");
        C1005410cA4 c1005410cA4 = task.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addTask = ");
        sb.append(c1005410cA4.LIZLLL());
        CrashlyticsWrapper.log(4, "PollingServiceImpl", StringBuilderCache.release(sb));
        if (this.LIZIZ.get(c1005410cA4.LIZLLL()) != null) {
            LIZ(c1005410cA4.LIZLLL());
        }
        this.LIZ.put(c1005410cA4.LIZLLL(), task);
        ConcurrentHashMap<String, RunnableC1005490cAC> concurrentHashMap = this.LIZIZ;
        String strLIZLLL = c1005410cA4.LIZLLL();
        RunnableC1005490cAC runnableC1005490cAC = new RunnableC1005490cAC(c1005410cA4, new ALambdaS907S0100000_23(this, 304));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("addTask id = ");
        sb2.append(c1005410cA4.LIZLLL());
        sb2.append(" ,task = ");
        sb2.append(runnableC1005490cAC.hashCode());
        CrashlyticsWrapper.log(4, "PollingServiceImpl", StringBuilderCache.release(sb2));
        if (!z) {
            LJ(runnableC1005490cAC.a, runnableC1005490cAC);
        } else if (c1005410cA4.LIZJ()) {
            this.LIZLLL.post(runnableC1005490cAC);
        } else {
            this.LIZJ.post(runnableC1005490cAC);
        }
        concurrentHashMap.put(strLIZLLL, runnableC1005490cAC);
    }
}
