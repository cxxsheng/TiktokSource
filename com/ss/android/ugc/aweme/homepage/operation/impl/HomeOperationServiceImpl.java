package com.ss.android.ugc.aweme.homepage.operation.impl;

import X.C20282214Hp;
import X.C561480LtP;
import X.C561530LtU;
import X.C561580LtZ;
import X.C561610Ltc;
import X.InterfaceC561550LtW;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.operation.IHomeOperationService;
import com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager;
import com.ss.android.ugc.aweme.homepage.operation.listener.HomeOperationListenerManager;
import com.ss.android.ugc.aweme.homepage.tab.lottie.HomeTabLottieConfigManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS30S0100100_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class HomeOperationServiceImpl implements IHomeOperationService {
    public static volatile HomeOperationServiceImpl LIZ;

    public static HomeOperationServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (HomeOperationServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomeOperationServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationService
    public final boolean LJ() {
        C561580LtZ listener = C561580LtZ.LIZ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        HomeOperationDataManager.LIZ.getClass();
        if (HomeOperationDataManager.LJII) {
            HomeTabLottieConfigManager.LJ(2);
            return true;
        }
        HomeOperationDataManager.LJI.add(listener);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationService
    public final void init() {
        synchronized (HomeOperationDataManager.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("operation loadLocalData ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            HomeOperationDataManager.LJ(StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str : C20282214Hp.LIZJ()) {
                HomeOperationDataManager.LIZ.getClass();
                HomeOperationDataManager.LIZLLL(str);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("operation loadLocalData cost ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            HomeOperationDataManager.LJ(StringBuilderCache.release(sb2));
        }
        C561480LtP c561480LtP = HomeOperationDataManager.LJFF;
        if (c561480LtP.LIZ.compareAndSet(false, true)) {
            while (!c561480LtP.LIZJ.isEmpty()) {
                Runnable runnablePoll = c561480LtP.LIZJ.poll();
                if (runnablePoll != null) {
                    Object value = c561480LtP.LIZIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((ExecutorService) value).submit(runnablePoll);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationService
    public final void LIZ(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        long jCurrentTimeMillis = System.currentTimeMillis();
        HomeOperationDataManager homeOperationDataManager = HomeOperationDataManager.LIZ;
        ALambdaS30S0100100_1 aLambdaS30S0100100_1 = new ALambdaS30S0100100_1(callback, (Function1<Object, Unit>) jCurrentTimeMillis, 3);
        homeOperationDataManager.getClass();
        HomeOperationDataManager.LIZJ(aLambdaS30S0100100_1);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationService
    public final void LIZJ(final Map<String, ? extends List<C561610Ltc>> msgs) {
        Intrinsics.checkNotNullParameter(msgs, "msgs");
        HomeOperationDataManager.LIZ.getClass();
        C561480LtP c561480LtP = HomeOperationDataManager.LJFF;
        Runnable runnable = new Runnable() { // from class: X.0LtS
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:20:0x0078 A[PHI: r3
              0x0078: PHI (r3v4 com.google.gson.JsonObject) = (r3v1 com.google.gson.JsonObject), (r3v5 com.google.gson.JsonObject) binds: [B:19:0x0076, B:26:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0080 A[PHI: r3
              0x0080: PHI (r3v3 com.google.gson.JsonObject) = (r3v1 com.google.gson.JsonObject), (r3v4 com.google.gson.JsonObject) binds: [B:19:0x0076, B:21:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:31:0x00a2 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:35:0x0029 A[SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r9 = this;
                    com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager r2 = com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager.LIZ
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "onMsgUpdate: "
                    r1.append(r0)
                    java.util.Map<java.lang.String, java.util.List<X.0Ltc>> r0 = r1
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.getClass()
                    com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager.LJ(r0)
                    java.util.HashMap<java.lang.String, com.google.gson.JsonObject> r0 = com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager.LIZJ
                    r0.clear()
                    java.util.List r0 = X.C20282214Hp.LIZJ()
                    java.util.Map<java.lang.String, java.util.List<X.0Ltc>> r4 = r1
                    java.util.Iterator r8 = r0.iterator()
                L29:
                    boolean r0 = r8.hasNext()
                    if (r0 == 0) goto La8
                    java.lang.Object r5 = r8.next()
                    java.lang.String r5 = (java.lang.String) r5
                    java.lang.Class r7 = X.C20282214Hp.LIZIZ(r5)
                    if (r7 == 0) goto L29
                    java.lang.Object r2 = r4.get(r5)
                    java.util.List r2 = (java.util.List) r2
                    if (r2 == 0) goto L29
                    X.0LtL r1 = X.C20282214Hp.LIZ(r5)
                    java.util.HashMap<java.lang.String, com.google.gson.JsonObject> r0 = com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager.LIZIZ
                    java.lang.Object r3 = r0.get(r5)
                    com.google.gson.JsonObject r3 = (com.google.gson.JsonObject) r3
                    com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager r0 = com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager.LIZ
                    r0.getClass()
                    com.google.gson.JsonObject r6 = com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager.LIZ(r5, r2, r3)
                    if (r6 == 0) goto L76
                    if (r1 == 0) goto La6
                    X.0LtN r0 = r1.check(r6)
                    if (r0 == 0) goto La6
                    boolean r0 = r0.LIZ
                    if (r0 != 0) goto La6
                    r0 = 1
                    r0 = r0 ^ 1
                    if (r0 != 0) goto La6
                    com.ss.android.ugc.aweme.homepage.operation.sync.HomeOperationSyncSLO r2 = com.ss.android.ugc.aweme.homepage.operation.sync.HomeOperationSyncSLO.LJ
                    com.ss.android.ugc.aweme.homepage.operation.sync.HomeOperationSyncSLO$Error r1 = com.ss.android.ugc.aweme.homepage.operation.sync.HomeOperationSyncSLO.Error.MERGE_ERROR
                    java.lang.String r0 = r6.toString()
                    com.ss.android.ugc.aweme.homepage.operation.sync.HomeOperationSyncSLO.LJI(r2, r1, r0)
                L76:
                    if (r3 == 0) goto L80
                L78:
                    java.lang.Object r1 = com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager.LIZIZ(r3, r7)
                    X.02yn r1 = (X.InterfaceC807002yn) r1
                    if (r1 != 0) goto L85
                L80:
                    X.0Lta r1 = new X.0Lta
                    r1.<init>()
                L85:
                    java.util.HashMap<java.lang.String, com.google.gson.JsonObject> r0 = com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager.LIZJ
                    r0.put(r5, r3)
                    java.util.HashMap<java.lang.String, X.02yn> r0 = com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager.LIZLLL
                    r0.put(r5, r1)
                    X.0LtU r0 = com.ss.android.ugc.aweme.homepage.operation.listener.HomeOperationListenerManager.LIZ
                    java.lang.String r0 = "name"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    X.0LtU r0 = com.ss.android.ugc.aweme.homepage.operation.listener.HomeOperationListenerManager.LIZ
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0LtU> r0 = r0.LIZIZ
                    java.lang.Object r0 = r0.get(r5)
                    X.0LtU r0 = (X.C561530LtU) r0
                    if (r0 == 0) goto L29
                    com.ss.android.ugc.aweme.homepage.operation.listener.HomeOperationListenerManager.LIZIZ(r0, r1, r3)
                    goto L29
                La6:
                    r3 = r6
                    goto L78
                La8:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC561510LtS.run():void");
            }
        };
        c561480LtP.getClass();
        if (c561480LtP.LIZ.get()) {
            Object value = c561480LtP.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((ExecutorService) value).submit(runnable);
            return;
        }
        c561480LtP.LIZJ.offer(runnable);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationService
    public final void LIZIZ(InterfaceC561550LtW listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C561530LtU c561530LtU = HomeOperationListenerManager.LIZ;
        C561530LtU c561530LtULIZ = HomeOperationListenerManager.LIZ;
        ArrayList arrayList = new ArrayList();
        listener.LIZJ();
        if (listener.LIZLLL() != null) {
            String strLIZLLL = listener.LIZLLL();
            if (strLIZLLL != null) {
                arrayList.add(strLIZLLL);
            }
            listener.LIZIZ();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            C561530LtU c561530LtU2 = HomeOperationListenerManager.LIZ;
            c561530LtULIZ = HomeOperationListenerManager.LIZ(c561530LtULIZ.LIZIZ, str, new C561530LtU());
        }
        c561530LtULIZ.getClass();
        c561530LtULIZ.LIZJ.add(listener);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0047  */
    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> T LIZLLL(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            long r5 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager r0 = com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager.LIZ
            r0.getClass()
            java.lang.Class r1 = X.C20282214Hp.LIZIZ(r8)
            if (r1 == 0) goto L47
            X.02yn r4 = com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager.LIZLLL(r8)
            java.lang.Class r0 = r4.getClass()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L47
        L22:
            X.1BPj r3 = X.C2208601BPj.LIZIZ
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "get config cost: "
            r2.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r5
            r2.append(r0)
            java.lang.String r0 = ", config: "
            r2.append(r0)
            r2.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "HomeOperationService"
            r3.LIZLLL(r0, r1)
            return r4
        L47:
            r4 = 0
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.operation.impl.HomeOperationServiceImpl.LIZLLL(java.lang.String):java.lang.Object");
    }
}
