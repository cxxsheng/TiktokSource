package com.ss.ugc.android.cachalot.common.async.controller;

import X.C0Z84;
import X.C1218570hhs;
import X.C2295431EmI;
import X.C2295481EmN;
import X.C2295531EmS;
import X.C2295551EmU;
import X.C2295561EmV;
import X.C2295571EmW;
import X.C2295581EmX;
import X.C2295601EmZ;
import X.C892570YtA;
import X.C894710Ywc;
import X.C895330Yxc;
import X.FutureC2295621Emb;
import X.InterfaceC2289561Ecp;
import X.InterfaceC2295641Emd;
import X.InterfaceC2295661Emf;
import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.vlayout.CachalotLayoutHelperCodeAB;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.api.TaskInfo;
import com.ss.ugc.android.cachalot.api.Trigger;
import com.ss.ugc.android.cachalot.common.async.core.AsyncCacheExtension;
import com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager;
import com.ss.ugc.android.cachalot.common.async.pipeline.SerialPreloader;
import com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager;
import com.ss.ugc.android.cachalot.core.async.AsyncUtils;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy;
import com.ss.ugc.android.cachalot.core.async.IPreloadResultListener;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS91S0100100_49;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class AsyncVhManager<T> implements C0Z84, InterfaceC2289561Ecp {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final RecyclerView LIZ;
    public final CachalotAsyncConfig<T> LIZIZ;
    public final Function2<Integer, Boolean, RecyclerView.ViewHolder> LIZJ;
    public final Function4<RecyclerView.ViewHolder, Integer, T, Boolean, Unit> LIZLLL;
    public final Lazy LJ;
    public final C2295571EmW LJFF;
    public final AsyncBindManager<T> LJI;
    public final C2295601EmZ LJII;

    @Override // X.C0Z84
    public final C2295601EmZ LJIIZILJ() {
        return this.LJII;
    }

    public final ExecutorService LJI() {
        Object value = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExecutorService) value;
    }

    public final void LJ() {
        RecyclerView view = this.LIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTag(2147483393, Boolean.FALSE);
        RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.setItemPrefetchEnabled(true);
        }
    }

    public final void LJIIIIZZ() {
        if (this.LJI != null && AsyncUtils.LIZIZ(this.LIZ)) {
            final AsyncBindManager<T> asyncBindManager = this.LJI;
            TimonTransmit.android_view_View_postDelayed(asyncBindManager.LIZJ, new Runnable() { // from class: com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager$onRefreshScreenRenderEnd$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AsyncBindManager<Object> asyncBindManager2 = asyncBindManager;
                    IntProgression intProgressionLJFF = asyncBindManager2.LJI.LJFF(asyncBindManager2.LIZJ);
                    if (intProgressionLJFF != null) {
                        AsyncBindManager<Object> asyncBindManager3 = asyncBindManager;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        asyncBindManager3.LJIJI = Long.valueOf(jCurrentTimeMillis);
                        LinkedList linkedList = new LinkedList();
                        int first = intProgressionLJFF.getFirst();
                        int last = intProgressionLJFF.getLast();
                        int step = intProgressionLJFF.getStep();
                        if (step <= 0 ? !(step >= 0 || last > first) : first <= last) {
                            while (true) {
                                linkedList.add(Integer.valueOf(first));
                                if (first == last) {
                                    break;
                                } else {
                                    first += step;
                                }
                            }
                        }
                        new SerialPreloader(asyncBindManager3, linkedList, new ALambdaS91S0100100_49(asyncBindManager3, (AsyncBindManager<Object>) jCurrentTimeMillis, 1), false, Trigger.FIRST_SCREEN_END, asyncBindManager3.LJI.LJ(), new ALambdaS880S0100000_49(asyncBindManager3, 273), 8).LIZ();
                    }
                }
            }, asyncBindManager.LJI.LIZJ());
        }
    }

    public final void LJIIIZ() {
        if (this.LJI != null && AsyncUtils.LIZIZ(this.LIZ)) {
            final AsyncBindManager<T> asyncBindManager = this.LJI;
            TimonTransmit.android_view_View_postDelayed(asyncBindManager.LIZJ, new Runnable() { // from class: com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager$onSetData$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AsyncBindManager<Object> asyncBindManager2 = asyncBindManager;
                    IntProgression intProgressionLJI = asyncBindManager2.LJI.LJI(asyncBindManager2.LIZJ);
                    if (intProgressionLJI != null) {
                        AsyncBindManager<Object> asyncBindManager3 = asyncBindManager;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        asyncBindManager3.LJIJI = Long.valueOf(jCurrentTimeMillis);
                        LinkedList linkedList = new LinkedList();
                        int first = intProgressionLJI.getFirst();
                        int last = intProgressionLJI.getLast();
                        int step = intProgressionLJI.getStep();
                        if (step <= 0 ? !(step >= 0 || last > first) : first <= last) {
                            while (true) {
                                linkedList.add(Integer.valueOf(first));
                                if (first == last) {
                                    break;
                                } else {
                                    first += step;
                                }
                            }
                        }
                        new SerialPreloader(asyncBindManager3, linkedList, new ALambdaS91S0100100_49(asyncBindManager3, (AsyncBindManager<Object>) jCurrentTimeMillis, 3), false, Trigger.FIRST_SCREEN_END, asyncBindManager3.LJI.LJ(), new ALambdaS880S0100000_49(asyncBindManager3, 274), 8).LIZ();
                    }
                }
            }, asyncBindManager.LJI.LIZJ());
        }
    }

    public final void LJIIJ() {
        if (this.LJI != null && AsyncUtils.LIZIZ(this.LIZ)) {
            final AsyncBindManager<T> asyncBindManager = this.LJI;
            TimonTransmit.android_view_View_postDelayed(asyncBindManager.LIZJ, new Runnable() { // from class: com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager$onSetDataAfterLoadMore$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AsyncBindManager<Object> asyncBindManager2 = asyncBindManager;
                    IntProgression intProgressionLIZLLL = asyncBindManager2.LJI.LIZLLL(asyncBindManager2.LIZJ);
                    if (intProgressionLIZLLL != null) {
                        AsyncBindManager<Object> asyncBindManager3 = asyncBindManager;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        asyncBindManager3.LJIJI = Long.valueOf(jCurrentTimeMillis);
                        LinkedList linkedList = new LinkedList();
                        int first = intProgressionLIZLLL.getFirst();
                        int last = intProgressionLIZLLL.getLast();
                        int step = intProgressionLIZLLL.getStep();
                        if (step <= 0 ? !(step >= 0 || last > first) : first <= last) {
                            while (true) {
                                linkedList.add(Integer.valueOf(first));
                                if (first == last) {
                                    break;
                                } else {
                                    first += step;
                                }
                            }
                        }
                        new SerialPreloader(asyncBindManager3, linkedList, new ALambdaS91S0100100_49(asyncBindManager3, (AsyncBindManager<Object>) jCurrentTimeMillis, 4), false, Trigger.ON_SET_DATA_AFTER_LOAD_MORE, asyncBindManager3.LJI.LJ(), null, 72).LIZ();
                    }
                }
            }, asyncBindManager.LJI.LIZJ());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            r10 = this;
            androidx.recyclerview.widget.RecyclerView r3 = r10.LIZ
            java.lang.String r2 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            r1 = 2147483393(0x7fffff01, float:NaN)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r3.setTag(r1, r0)
            com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig<T> r0 = r10.LIZIZ
            X.1EmV<T> r0 = r0.LIZ
            r5 = 1
            r9 = 0
            if (r0 == 0) goto L72
            boolean r0 = r0.LJ
            if (r0 != r5) goto L72
            androidx.recyclerview.widget.RecyclerView r8 = r10.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
            java.lang.Class<androidx.recyclerview.widget.RecyclerView> r1 = androidx.recyclerview.widget.RecyclerView.class
            java.lang.String r0 = "mGapWorker"
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch: java.lang.Throwable -> L66
            r0.setAccessible(r5)     // Catch: java.lang.Throwable -> L66
            java.lang.Object r7 = r0.get(r8)     // Catch: java.lang.Throwable -> L66
            if (r7 == 0) goto L72
            java.lang.Class r6 = r7.getClass()     // Catch: java.lang.Throwable -> L66
            java.lang.String r2 = "prefetchPositionWithDeadline"
            r4 = 3
            java.lang.Class[] r1 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L66
            java.lang.Class<androidx.recyclerview.widget.RecyclerView> r0 = androidx.recyclerview.widget.RecyclerView.class
            r1[r9] = r0     // Catch: java.lang.Throwable -> L66
            java.lang.Class r0 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L66
            r1[r5] = r0     // Catch: java.lang.Throwable -> L66
            java.lang.Class r0 = java.lang.Long.TYPE     // Catch: java.lang.Throwable -> L66
            r3 = 2
            r1[r3] = r0     // Catch: java.lang.Throwable -> L66
            java.lang.reflect.Method r2 = r6.getDeclaredMethod(r2, r1)     // Catch: java.lang.Throwable -> L66
            r2.setAccessible(r5)     // Catch: java.lang.Throwable -> L66
            java.lang.Object[] r1 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L66
            r1[r9] = r8     // Catch: java.lang.Throwable -> L66
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L66
            r1[r5] = r0     // Catch: java.lang.Throwable -> L66
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L66
            r1[r3] = r0     // Catch: java.lang.Throwable -> L66
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r7, r1)     // Catch: java.lang.Throwable -> L66
            if (r0 != 0) goto L72
            goto L73
        L66:
            r4 = move-exception
            java.lang.String r3 = "c.s.u.a.cac.co.asy.asy14"
            java.lang.String r2 = "supmaithpre3"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L72:
            r5 = 0
        L73:
            androidx.recyclerview.widget.RecyclerView r0 = r10.LIZ
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            if (r0 == 0) goto L7e
            r0.setItemPrefetchEnabled(r5)
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager.LJFF():void");
    }

    public final void LJII() {
        LIZ();
        try {
            if (!LJI().isShutdown()) {
                LJI().shutdownNow();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.asy.con2.asy22", "odes", "java/lang/Exception", ProfileManager.VERSION);
        }
        C2295571EmW c2295571EmW = this.LJFF;
        if (c2295571EmW != null) {
            try {
                C2295531EmS<RecyclerView.ViewHolder> c2295531EmS = c2295571EmW.LJII;
                c2295531EmS.LIZJ();
                try {
                    if (!c2295531EmS.LIZLLL.isShutdown()) {
                        c2295531EmS.LIZLLL.shutdownNow();
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.u.a.cac.com.asy.tas.asy4", "des", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (!c2295571EmW.LIZJ.isShutdown()) {
                    c2295571EmW.LIZJ.shutdownNow();
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.u.a.cac.com.asy.pip1.asy13", "odes", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        AsyncBindManager<T> asyncBindManager = this.LJI;
        if (asyncBindManager != null) {
            try {
                if (!asyncBindManager.LIZLLL.isShutdown()) {
                    asyncBindManager.LIZLLL.shutdownNow();
                }
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.s.u.a.cac.com.asy.pip1.asy12", "odes", "java/lang/Exception", ProfileManager.VERSION);
            }
            asyncBindManager.LJIIJJI = false;
            asyncBindManager.LIZJ.removeOnScrollListener(asyncBindManager.LJIJJLI);
        }
    }

    @Override // X.C0Z84
    public final void LIZ() {
        CachalotLayoutManager cachalotLayoutManager;
        CachalotLayoutManager cachalotLayoutManager2;
        AsyncBindManager<T> asyncBindManager = this.LJI;
        if (asyncBindManager != null) {
            asyncBindManager.LJIILLIIL.LIZJ();
            AsyncCacheExtension<T> asyncCacheExtension = asyncBindManager.LJIIIIZZ;
            Iterator<T> it = asyncCacheExtension.LJI.values().iterator();
            while (it.hasNext()) {
                asyncCacheExtension.LIZLLL((C2295431EmI) it.next(), true);
            }
            asyncCacheExtension.LJI.clear();
            C895330Yxc.LIZLLL = null;
            C895330Yxc.LIZJ.clear();
            Iterator<SerialPreloader> it2 = asyncBindManager.LJIJJ.iterator();
            while (it2.hasNext()) {
                SerialPreloader next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.LJII = true;
                it2.remove();
            }
            RecyclerView.LayoutManager layoutManager = asyncBindManager.LIZJ.getLayoutManager();
            if ((layoutManager instanceof CachalotLayoutManager) && (cachalotLayoutManager2 = (CachalotLayoutManager) layoutManager) != null) {
                C1218570hhs c1218570hhs = cachalotLayoutManager2.g;
                int[] iArr = c1218570hhs.LJFF;
                iArr[0] = 0;
                iArr[1] = 0;
                c1218570hhs.LIZJ = 0;
                ((LinkedHashMap) cachalotLayoutManager2.h.LIZLLL).clear();
            }
            RecyclerView.LayoutManager layoutManager2 = asyncBindManager.LIZJ.getLayoutManager();
            if ((layoutManager2 instanceof CachalotLayoutManager) && (cachalotLayoutManager = (CachalotLayoutManager) layoutManager2) != null) {
                cachalotLayoutManager.LJIJ();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC2289561Ecp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(int r8) {
        /*
            r7 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r7.LIZ
            androidx.recyclerview.widget.RecyclerView$Adapter r6 = r0.getAdapter()
            boolean r1 = r6 instanceof X.C1EKV
            r3 = 0
            if (r1 == 0) goto L43
            r0 = r6
            X.1EKV r0 = (X.C1EKV) r0
        Le:
            r5 = 1
            if (r0 == 0) goto L17
            java.lang.String r4 = r0.LJIIZILJ(r8)
            if (r4 != 0) goto L25
        L17:
            if (r6 == 0) goto L6b
            int r0 = r6.getItemViewType(r8)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r4 = r0.toString()
        L25:
            com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig<T> r0 = r7.LIZIZ
            boolean r0 = r0.getDisableLynxRVPrefetch()
            r2 = 0
            if (r0 == 0) goto L45
            if (r1 == 0) goto L41
            X.1EKV r6 = (X.C1EKV) r6
            if (r6 == 0) goto L41
            java.lang.String r1 = r6.LJLILLLLZI(r8)
        L38:
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L45
            return r2
        L41:
            r1 = r3
            goto L38
        L43:
            r0 = r3
            goto Le
        L45:
            com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig<T> r0 = r7.LIZIZ
            X.1EmV<T> r0 = r0.LIZ
            if (r0 == 0) goto L6c
            kotlin.jvm.functions.Function3<java.lang.String, java.lang.Integer, T, X.0YtA> r1 = r0.LIZ
            if (r1 == 0) goto L6c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            java.lang.Object r2 = r1.invoke(r4, r0, r3)
            X.0YtA r2 = (X.C892570YtA) r2
        L59:
            com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig<T> r0 = r7.LIZIZ
            boolean r0 = r0.LIZIZ
            if (r0 == 0) goto L6e
            if (r2 == 0) goto L63
            com.ss.ugc.android.cachalot.core.async.Mode r3 = r2.LIZ
        L63:
            com.ss.ugc.android.cachalot.core.async.Mode r1 = com.ss.ugc.android.cachalot.core.async.Mode.ON_MAIN_THREAD
            if (r3 != r1) goto L6e
            com.ss.ugc.android.cachalot.core.async.Mode r0 = r2.LIZIZ
            if (r0 != r1) goto L71
        L6b:
            return r5
        L6c:
            r2 = r3
            goto L59
        L6e:
            if (r2 != 0) goto L71
            return r5
        L71:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager.LIZIZ(int):boolean");
    }

    public final RecyclerView.ViewHolder LIZLLL(int i) throws ExecutionException, InterruptedException, TimeoutException {
        Future<C2295481EmN<RecyclerView.ViewHolder>> futureRemove;
        C2295481EmN<RecyclerView.ViewHolder> c2295481EmN;
        RecyclerView.ViewHolder viewHolderInvoke;
        if (!AsyncUtils.LIZIZ(this.LIZ)) {
            return this.LIZJ.invoke(Integer.valueOf(i), Boolean.FALSE);
        }
        C2295571EmW c2295571EmW = this.LJFF;
        if (c2295571EmW != null) {
            SystemClock.uptimeMillis();
            String.valueOf(i);
            C2295531EmS<RecyclerView.ViewHolder> c2295531EmS = c2295571EmW.LJII;
            CopyOnWriteArrayList<Future<C2295481EmN<RecyclerView.ViewHolder>>> copyOnWriteArrayListLIZLLL = c2295531EmS.LIZLLL(i);
            if (copyOnWriteArrayListLIZLLL.size() > 0) {
                futureRemove = copyOnWriteArrayListLIZLLL.remove(0);
            } else {
                futureRemove = null;
            }
            if (futureRemove != null && !futureRemove.isCancelled()) {
                if (futureRemove instanceof FutureC2295621Emb) {
                    FutureC2295621Emb futureC2295621Emb = (FutureC2295621Emb) futureRemove;
                    if (!futureC2295621Emb.isDone()) {
                        futureC2295621Emb.cancel(true);
                    }
                    c2295481EmN = new C2295481EmN<>((RecyclerView.ViewHolder) null, 2, (Exception) null, 28);
                } else {
                    try {
                        c2295481EmN = futureRemove.get(100L, TimeUnit.MICROSECONDS);
                        if (c2295481EmN.LIZIZ == 1) {
                            c2295531EmS.LIZIZ.put(Integer.valueOf(i), Boolean.TRUE);
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("AsyncTaskExecutor waitForResult: [");
                            sb.append(c2295531EmS.LJ);
                            sb.append(' ');
                            sb.append(i);
                            sb.append("] hit result");
                            StringBuilderCache.release(sb);
                        }
                        Intrinsics.checkNotNull(c2295481EmN);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.asy.tas.asy4", "wafores", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("waitForResult time out : ");
                        sb2.append(100L);
                        sb2.append(" ms");
                        c2295481EmN = new C2295481EmN<>((RecyclerView.ViewHolder) null, 1, new TimeoutException(StringBuilderCache.release(sb2)), 24);
                    }
                }
            } else {
                c2295481EmN = new C2295481EmN<>((RecyclerView.ViewHolder) null, 2, (Exception) null, 28);
            }
            SystemClock.uptimeMillis();
            int i2 = c2295481EmN.LIZIZ;
            if (i2 != 0) {
                if (i2 == 1 || i2 != 2) {
                    viewHolderInvoke = c2295571EmW.LIZ.invoke(Integer.valueOf(i), Boolean.FALSE);
                } else {
                    viewHolderInvoke = c2295571EmW.LIZ.invoke(Integer.valueOf(i), Boolean.FALSE);
                }
            } else {
                RecyclerView.ViewHolder viewHolder = c2295481EmN.LIZ;
                Intrinsics.checkNotNull(viewHolder);
                viewHolderInvoke = viewHolder;
            }
            if (viewHolderInvoke != null) {
                return viewHolderInvoke;
            }
        }
        return this.LIZJ.invoke(Integer.valueOf(i), Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZJ(int i, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        AsyncBindManager<T> asyncBindManager = this.LJI;
        if (asyncBindManager != null) {
            Map<Integer, Boolean> map = C895330Yxc.LIZ;
            Set<Integer> set = C895330Yxc.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(viewHolder.itemView.hashCode());
            sb.append('@');
            sb.append(viewHolder.getPosition());
            boolean zContains = set.contains(Integer.valueOf(StringBuilderCache.release(sb).hashCode()));
            try {
                if (viewHolder instanceof InterfaceC2295661Emf) {
                    ((InterfaceC2295661Emf) viewHolder).LLLLLJLJLL(zContains);
                }
                if (zContains) {
                    if (viewHolder instanceof InterfaceC2295661Emf) {
                        Integer numValueOf = Integer.valueOf(viewHolder.itemView.hashCode());
                        Map<Integer, Boolean> map2 = C895330Yxc.LIZ;
                        if (((ConcurrentHashMap) map2).containsKey(numValueOf)) {
                            ((ConcurrentHashMap) map2).remove(Integer.valueOf(viewHolder.itemView.hashCode()));
                            ((InterfaceC2295661Emf) viewHolder).LLI();
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(viewHolder.itemView.hashCode());
                    sb2.append('@');
                    sb2.append(viewHolder.getPosition());
                    set.remove(Integer.valueOf(StringBuilderCache.release(sb2).hashCode()));
                } else {
                    int iHashCode = viewHolder.itemView.hashCode();
                    ((ConcurrentHashMap) C895330Yxc.LIZ).remove(Integer.valueOf(iHashCode));
                    asyncBindManager.LJFF(i, viewHolder);
                    asyncBindManager.LJ.invoke(viewHolder, Integer.valueOf(i), null, Boolean.FALSE);
                }
                RecyclerView recyclerView = asyncBindManager.LIZJ;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                TaskInfo taskInfo = (TaskInfo) C895330Yxc.LIZ(recyclerView).remove(Integer.valueOf(i));
                IPreloadResultListener iPreloadResultListener = asyncBindManager.LJIIJ;
                if (iPreloadResultListener != null) {
                    iPreloadResultListener.onBind(zContains, taskInfo, Integer.valueOf(asyncBindManager.LJIJ), viewHolder, i);
                }
                return zContains;
            } catch (Throwable th) {
                Map<Integer, Boolean> map3 = C895330Yxc.LIZ;
                RecyclerView recyclerView2 = asyncBindManager.LIZJ;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                TaskInfo taskInfo2 = (TaskInfo) C895330Yxc.LIZ(recyclerView2).remove(Integer.valueOf(i));
                IPreloadResultListener iPreloadResultListener2 = asyncBindManager.LJIIJ;
                if (iPreloadResultListener2 != null) {
                    iPreloadResultListener2.onBind(zContains, taskInfo2, Integer.valueOf(asyncBindManager.LJIJ), viewHolder, i);
                }
                throw th;
            }
        }
        this.LIZLLL.invoke(viewHolder, Integer.valueOf(i), null, Boolean.FALSE);
        return false;
    }

    /* JADX WARN: Type inference failed for: r16v0, types: [X.1Eme] */
    public AsyncVhManager(RecyclerView recyclerView, final InterfaceC2295641Emd<T> asyncLoader, CachalotAsyncConfig<T> asyncConfig) {
        boolean z;
        AsyncBindManager<T> asyncBindManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(asyncLoader, "asyncLoader");
        Intrinsics.checkNotNullParameter(asyncConfig, "asyncConfig");
        this.LIZ = recyclerView;
        this.LIZIZ = asyncConfig;
        ALambdaS958S0100000_21 aLambdaS958S0100000_21 = new ALambdaS958S0100000_21(asyncLoader, 54);
        this.LIZJ = aLambdaS958S0100000_21;
        Function4<RecyclerView.ViewHolder, Integer, T, Boolean, Unit> function4 = new Function4<RecyclerView.ViewHolder, Integer, T, Boolean, Unit>() { // from class: com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager$bindViewHolderMethod$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(RecyclerView.ViewHolder viewHolder, Integer num, Object obj, Boolean bool) {
                RecyclerView.ViewHolder viewHolder2 = viewHolder;
                int iIntValue = num.intValue();
                boolean zBooleanValue = bool.booleanValue();
                if (iIntValue == -1) {
                    asyncLoader.LLIIL(viewHolder2, obj, zBooleanValue);
                } else {
                    asyncLoader.LJJLIIIJJIZ(viewHolder2, iIntValue, zBooleanValue);
                }
                return Unit.INSTANCE;
            }
        };
        this.LIZLLL = function4;
        recyclerView.setTag(2147483394, asyncConfig);
        recyclerView.setTag(2147483396, this);
        if (asyncConfig.LJ <= 0.0f && asyncConfig.LJFF <= 0.0f) {
            z = false;
        } else {
            z = true;
        }
        CachalotLayoutHelperCodeAB.runNewCode = z;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(753));
        C2295571EmW c2295571EmW = new C2295571EmW(new C2295581EmX(recyclerView, asyncLoader, aLambdaS958S0100000_21, LJI(), (AsyncVhManager$asyncCreateManager$1) new Function4<Integer, Integer, Integer, Boolean, Boolean>() { // from class: com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager$asyncCreateManager$1
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num, Integer num2, Integer num3, Boolean bool) {
                boolean z2;
                num.intValue();
                num2.intValue();
                int iIntValue = num3.intValue();
                boolean zBooleanValue = bool.booleanValue();
                if (iIntValue <= 3 && !zBooleanValue) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            }
        }, new IPreloadResultListener() { // from class: X.1Eme
            @Override // com.ss.ugc.android.cachalot.core.async.IPreloadResultListener
            public final void onBind(boolean z2, TaskInfo taskInfo, Integer num, RecyclerView.ViewHolder viewHolder, int i) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }

            @Override // com.ss.ugc.android.cachalot.core.async.IPreloadResultListener
            public final void onCacheRecycled(TaskInfo taskInfo) {
                Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
            }
        }, asyncConfig.LIZJ));
        this.LJFF = c2295571EmW;
        C2295561EmV<T> c2295561EmV = asyncConfig.LIZ;
        if (c2295561EmV != null) {
            ExecutorService executorServiceLJI = LJI();
            Function3<String, Integer, T, C892570YtA> function3 = c2295561EmV.LIZ;
            Function4<Integer, Integer, Integer, Boolean, Boolean> function42 = c2295561EmV.LIZIZ;
            IAsyncPrefetchStrategy c894710Ywc = c2295561EmV.LIZJ;
            c894710Ywc = c894710Ywc == null ? new C894710Ywc() : c894710Ywc;
            IPreloadResultListener iPreloadResultListener = c2295561EmV.LIZLLL;
            asyncBindManager = new AsyncBindManager<>(new C2295551EmU(asyncConfig, recyclerView, executorServiceLJI, function4, asyncLoader, function3, function42, c894710Ywc, iPreloadResultListener == null ? new IPreloadResultListener() { // from class: X.1Eme
                @Override // com.ss.ugc.android.cachalot.core.async.IPreloadResultListener
                public final void onBind(boolean z2, TaskInfo taskInfo, Integer num, RecyclerView.ViewHolder viewHolder, int i) {
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                }

                @Override // com.ss.ugc.android.cachalot.core.async.IPreloadResultListener
                public final void onCacheRecycled(TaskInfo taskInfo) {
                    Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
                }
            } : iPreloadResultListener, c2295561EmV.LJFF), c2295571EmW);
        } else {
            asyncBindManager = null;
        }
        this.LJI = asyncBindManager;
        this.LJII = new C2295601EmZ(LJI(), asyncBindManager);
    }
}
