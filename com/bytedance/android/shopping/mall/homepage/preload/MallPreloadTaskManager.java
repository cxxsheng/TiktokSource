package com.bytedance.android.shopping.mall.homepage.preload;

import X.C0NAA;
import X.C0NAB;
import X.C0NAD;
import X.C0NAF;
import X.C0NAG;
import X.C0NAI;
import X.C0NAP;
import X.C0NAV;
import X.C0NB9;
import X.C0NBC;
import X.C0NBE;
import X.C0NBR;
import X.C0NFR;
import X.C582300Mlt;
import X.C584020Mof;
import X.InterfaceC584010Moe;
import X.InterfaceC584340MpB;
import Y.AConsumerS101S0100000_14;
import android.content.Context;
import android.os.Build;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineMap;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes7.dex */
public final class MallPreloadTaskManager implements InterfaceC584010Moe {
    public volatile int LJFF;
    public volatile Boolean LJI;
    public volatile boolean LJII;
    public volatile BehaviorSubject<List<C0NAV>> LJIIIIZZ;
    public volatile boolean LJIIJ;
    public volatile boolean LJIIL;
    public C0NAA LJIILJJIL;
    public final C0NB9 LIZ = C0NB9.LIZIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(318));
    public final ConcurrentHashMap<String, C0NAF<? extends Object>> LIZJ = new ConcurrentHashMap<>();
    public final List<String> LIZLLL = new ArrayList();
    public final Object LJ = new Object();
    public final List<C0NAI> LJIIIZ = new ArrayList();
    public final AtomicBoolean LJIIJJI = new AtomicBoolean(false);
    public long LJIILIIL = -1;

    @Override // X.InterfaceC584010Moe
    public final Boolean LJFF() {
        return this.LJI;
    }

    @Override // X.InterfaceC584010Moe
    public final C0NAA getPreloadConfig() {
        return this.LJIILJJIL;
    }

    static {
        new Object() { // from class: X.0NAH
        };
    }

    @Override // X.InterfaceC584010Moe
    public final void LIZ() {
        this.LJFF = 4;
        if (this.LJFF != 1) {
            this.LIZJ.clear();
        }
    }

    public final void LJIIIIZZ() {
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBE c0nbe = C0NBE.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWontPreloadLynxView, timestamp = ");
        sb.append(System.currentTimeMillis());
        ECMallLogUtil.LIZLLL(c0nbe, StringBuilderCache.release(sb));
        LJI(new ALambdaS845S0100000_14(this, 337), AFLambdaS368S0000000_14.get$arr$(126), AFLambdaS368S0000000_14.get$arr$(NitaOptAB.OPEN_ALL));
    }

    public static boolean LJII(List list) {
        String str = Build.VERSION.RELEASE;
        for (Object obj : list) {
            Intrinsics.checkNotNull(str);
            if (StringsKt__StringsJVMKt.startsWith$default(str, (String) obj, false, 2, null)) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC584010Moe
    public final void LJ(C582300Mlt listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.LJIIIZ) {
            ((ArrayList) this.LJIIIZ).add(listener);
            if (Intrinsics.areEqual(this.LJI, Boolean.FALSE)) {
                List<C0NAI> list = this.LJIIIZ;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof C584020Mof) {
                        arrayList.add(next);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((C584020Mof) it2.next()).getClass();
                }
            } else if (Intrinsics.areEqual(this.LJI, Boolean.TRUE) || this.LJII) {
                List<C0NAI> list2 = this.LJIIIZ;
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = ((ArrayList) list2).iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    if (next2 instanceof C584020Mof) {
                        arrayList2.add(next2);
                    }
                }
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    ((C584020Mof) it4.next()).onEnd();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a3  */
    @Override // X.InterfaceC584010Moe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final com.bytedance.android.shopping.api.mall.MallCommonPreloadContext r11) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.preload.MallPreloadTaskManager.LIZIZ(com.bytedance.android.shopping.api.mall.MallCommonPreloadContext):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC584010Moe
    public final <T> T LIZLLL(String name, Map<String, ? extends Object> map) {
        T tLIZIZ;
        Intrinsics.checkNotNullParameter(name, "name");
        T t2 = null;
        if (this.LJFF == 4) {
            return null;
        }
        synchronized (this.LJ) {
            if (((ArrayList) this.LIZLLL).contains(name)) {
                return null;
            }
            C0NAF<? extends Object> c0naf = this.LIZJ.get(name);
            if (c0naf != null) {
                tLIZIZ = c0naf.LIZIZ(map);
            } else {
                tLIZIZ = null;
            }
            if (tLIZIZ != null) {
                t2 = tLIZIZ;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NFR c0nfr = C0NFR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload task ");
            sb.append(name);
            sb.append(" result is ");
            sb.append(t2);
            ECMallLogUtil.LIZLLL(c0nfr, StringBuilderCache.release(sb));
            this.LIZJ.remove(name);
            return t2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC584010Moe
    public final void LIZJ(C0NAP taskContext, C0NAA c0naa) {
        Observable<ECHybridConfigDTO> observableTake;
        IHybridHostABService hostAB;
        Object value;
        Observable<ECHybridConfigDTO> observableTake2;
        C0NAA c0naa2 = c0naa;
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        BehaviorSubject<ECHybridConfigDTO> behaviorSubject = taskContext.LJIIL;
        if (behaviorSubject != null && (observableTake2 = behaviorSubject.take(1L)) != null) {
            observableTake2.subscribe(new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(128), 40));
        }
        if (c0naa2 == null) {
            C0NAA c0naa3 = new C0NAA(0, null, null, null, null, null, null, null, 0, 5000L, 10, 5);
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("mall_preload_config", c0naa3)) != 0) {
                c0naa3 = value;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("mall_preload_config");
            sb.append(", Value: ");
            sb.append(c0naa3);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
            c0naa2 = c0naa3;
        }
        this.LJIILJJIL = c0naa2;
        boolean z = taskContext.LJII;
        int iLJIIL = c0naa2.LJIIL();
        if (!z ? iLJIIL == 1 || iLJIIL == 3 : iLJIIL == 2 || iLJIIL == 3) {
            if (c0naa2.LIZIZ() != null && taskContext.LJIIL != null) {
                Lazy lazy2 = ECMallLogUtil.LIZ;
                C0NB9 c0nb9 = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preloadWithConfigInternal, check geckoVersion start, timestamp = ");
                sb2.append(System.currentTimeMillis());
                ECMallLogUtil.LIZLLL(c0nb9, StringBuilderCache.release(sb2));
                BehaviorSubject<ECHybridConfigDTO> behaviorSubject2 = taskContext.LJIIL;
                if (behaviorSubject2 != null && (observableTake = behaviorSubject2.take(1L)) != null) {
                    observableTake.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS237S0300000_14(c0naa2, this, taskContext, 35), 40));
                    return;
                }
                return;
            }
            Lazy lazy3 = ECMallLogUtil.LIZ;
            C0NB9 c0nb92 = this.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("preloadWithConfigInternal, ignore geckoVersion, timestamp = ");
            sb3.append(System.currentTimeMillis());
            ECMallLogUtil.LIZLLL(c0nb92, StringBuilderCache.release(sb3));
            LJIIIZ(taskContext, c0naa2);
            return;
        }
        Lazy lazy4 = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(this.LIZ, "preloadWithConfigInternal, check preloadTiming failed");
        LJIIIIZZ();
    }

    public final void LJIIIZ(C0NAP c0nap, C0NAA c0naa) {
        if (this.LJIIJJI.compareAndSet(false, true)) {
            this.LJIIJ = true;
            C0NAB c0nabLJIIIIZZ = c0naa.LJIIIIZZ();
            if (c0nabLJIIIIZZ != null && (!c0nabLJIIIIZZ.LJIIIZ())) {
                if (c0nabLJIIIIZZ.LIZLLL(c0nap.LIZIZ, c0nap.LJII)) {
                    Lazy lazy = ECMallLogUtil.LIZ;
                    ECMallLogUtil.LIZLLL(C0NBC.LIZIZ, "start pre decode without cardList");
                    LJIIJ(c0nap, CollectionsKt__CollectionsKt.emptyList(), c0nabLJIIIIZZ);
                }
            }
            Lazy lazy2 = ECMallLogUtil.LIZ;
            C0NB9 c0nb9 = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadWithConfigInternal, prepare cardList start, timestamp = ");
            sb.append(System.currentTimeMillis());
            ECMallLogUtil.LIZLLL(c0nb9, StringBuilderCache.release(sb));
            String str = c0nap.LIZIZ;
            String str2 = c0nap.LJFF;
            if (str2 == null) {
                str2 = "";
            }
            LJIIJJI(str, str2, c0nap.LIZ, c0nap.LIZJ, c0nap.LJIIJJI, c0nap.LJI).take(1L).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS237S0300000_14(this, c0nap, c0naa, 36), 40));
            return;
        }
        if (this.LJIIJ) {
            return;
        }
        LJIIIIZZ();
    }

    public static void LJIIJ(final C0NAP c0nap, List list, final C0NAB c0nab) {
        List<String> listLIZIZ = c0nab.LIZIZ();
        if (listLIZIZ == null) {
            listLIZIZ = CollectionsKt__CollectionsKt.mutableListOf("6");
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBC c0nbc = C0NBC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cur os version is ");
        sb.append(Build.VERSION.RELEASE);
        ECMallLogUtil.LIZLLL(c0nbc, StringBuilderCache.release(sb));
        if (LJII(listLIZIZ)) {
            return;
        }
        final List<C0NAG> listLJII = c0nab.LJII(list, c0nab.LJIIIIZZ());
        c0nap.LJI.submit(new Runnable() { // from class: X.0NA9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                C0NAP c0nap2 = c0nap;
                List<C0NAG> list2 = listLJII;
                Integer numLIZJ = c0nab.LIZJ();
                boolean z2 = false;
                if (numLIZJ != null && numLIZJ.intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                final C0NAD c0nad = new C0NAD(c0nap2, list2, z);
                String str = c0nad.LIZLLL.LJFF;
                if (str != null) {
                    DataEngineMap.LIZ.getClass();
                    final DataEngineWrapper dataEngineWrapperLIZ = DataEngineMap.LIZ(str);
                    synchronized (dataEngineWrapperLIZ) {
                        if (dataEngineWrapperLIZ.LIZ != null) {
                            z2 = true;
                        }
                    }
                    if (!z2) {
                        dataEngineWrapperLIZ.LJIL(null);
                    }
                    if (C0NAD.LJII) {
                        c0nad.LIZLLL(dataEngineWrapperLIZ);
                    }
                    dataEngineWrapperLIZ.LJIIJJI(new Function5<Boolean, Throwable, String, Long, ECHybridConfigDTO, Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.preload.MallPreDecode$run$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(5);
                        }

                        @Override // kotlin.jvm.functions.Function5
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Throwable th, String str2, Long l, ECHybridConfigDTO eCHybridConfigDTO) {
                            if (bool.booleanValue()) {
                                boolean z3 = C0NAD.LJII;
                                C0NAD.LJII = true;
                                c0nad.LIZLLL(dataEngineWrapperLIZ);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        });
    }

    public final void LJI(Function0<Unit> function0, Function1<? super C0NAI, Boolean> function1, Function1<? super C0NAI, Unit> function12) {
        synchronized (this.LJIIIZ) {
            function0.invoke();
            List<C0NAI> list = this.LJIIIZ;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                C0NAI c0nai = (C0NAI) next;
                if (function1 == null || function1.invoke(c0nai).booleanValue()) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                function12.invoke((C0NAI) it2.next());
            }
        }
    }

    public final BehaviorSubject<List<C0NAV>> LJIIJJI(String str, String str2, Context context, String str3, List<? extends InterfaceC584340MpB> list, ExecutorService executorService) {
        List<C0NAV> list2;
        ExecutorService iOExecutor = executorService;
        if (((Boolean) this.LIZIZ.getValue()).booleanValue()) {
            if (this.LJIIIIZZ != null) {
                BehaviorSubject<List<C0NAV>> behaviorSubject = this.LJIIIIZZ;
                Intrinsics.checkNotNull(behaviorSubject);
                return behaviorSubject;
            }
            this.LJIIIIZZ = BehaviorSubject.create();
            final StraightOutPrefetchTask straightOutPrefetchTask = new StraightOutPrefetchTask(str, str2, context, str3, list);
            this.LIZJ.put("mall_straight_out", straightOutPrefetchTask);
            if (iOExecutor == null) {
                iOExecutor = ThreadPoolHelper.getIOExecutor();
            }
            iOExecutor.submit(new Runnable() { // from class: X.0NA7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    straightOutPrefetchTask.LJ();
                    BehaviorSubject<List<C0NAV>> behaviorSubject2 = this.LJIIIIZZ;
                    if (behaviorSubject2 != null) {
                        behaviorSubject2.onNext(straightOutPrefetchTask.LJIIJJI);
                    }
                }
            });
            BehaviorSubject<List<C0NAV>> behaviorSubject2 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(behaviorSubject2);
            return behaviorSubject2;
        }
        BehaviorSubject<List<C0NAV>> behaviorSubjectCreate = BehaviorSubject.create();
        C0NAF<? extends Object> c0naf = this.LIZJ.get("mall_straight_out");
        if (c0naf != null && c0naf.LIZ() && (c0naf instanceof StraightOutPrefetchTask)) {
            list2 = ((StraightOutPrefetchTask) c0naf).LJIIJJI;
        } else {
            StraightOutPrefetchTask straightOutPrefetchTask2 = new StraightOutPrefetchTask(str, str2, context, str3, list);
            this.LIZJ.put("mall_straight_out", straightOutPrefetchTask2);
            straightOutPrefetchTask2.LJ();
            list2 = straightOutPrefetchTask2.LJIIJJI;
        }
        behaviorSubjectCreate.onNext(list2);
        return behaviorSubjectCreate;
    }
}
