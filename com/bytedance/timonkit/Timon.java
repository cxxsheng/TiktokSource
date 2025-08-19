package com.bytedance.timonkit;

import X.C0IVA;
import X.C1243080iLP;
import X.C1243460iM1;
import X.C1243470iM2;
import X.C1243480iM3;
import X.C1243490iM4;
import X.C1243510iM6;
import X.C1243540iM9;
import X.C1243720iMR;
import X.C1287960jVn;
import Y.AComparatorS80S0000000_27;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timonbase.ITMBusinessService;
import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.config.TMSettingFetcher;
import com.bytedance.timonbase.report.TMMetric;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.bytedance.timonbase.scene.SensesUpdateBroadcastReceiver;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes21.dex */
public final class Timon {
    public static boolean LIZ;
    public static final CopyOnWriteArrayList<ITMLifecycleService> LIZIZ = new CopyOnWriteArrayList<>();

    public static void LIZ() {
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(AFLambdaS297S0000000_1.get$arr$(103));
    }

    public static void LJ() {
        ScenesDetector.LJIILIIL(ScenesDetector.LIZIZ(ScenesDetector.LJIILJJIL, true, false, false, false, false, 61));
        if (ScenesDetector.LJIIIZ()) {
            C0IVA c0iva = SensesUpdateBroadcastReceiver.LIZJ;
            Boolean bool = Boolean.TRUE;
            c0iva.getClass();
            C0IVA.LIZ(0, bool);
        }
    }

    public static void LIZIZ() {
        C1243470iM2 c1243470iM2 = C1243460iM1.LIZ;
        if (c1243470iM2 != null) {
            c1243470iM2.a.clear();
        }
        for (C1243480iM3 c1243480iM3 : ((LinkedHashMap) C1243460iM1.LIZIZ).values()) {
            c1243480iM3.a = null;
            c1243480iM3.b = false;
        }
        if (TMEnv.LIZLLL) {
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(AFLambdaS325S0000000_27.get$arr$(375));
            return;
        }
        CopyOnWriteArrayList<ITMLifecycleService> copyOnWriteArrayList = LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<ITMLifecycleService> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ITMLifecycleService next = it.next();
            if (next.enable()) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ITMLifecycleService iTMLifecycleService = (ITMLifecycleService) it2.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iTMLifecycleService.getClass().getSimpleName());
            sb.append(" invoke update config");
            C1243720iMR.LIZ("Timon", StringBuilderCache.release(sb));
            iTMLifecycleService.onConfigUpdate();
        }
    }

    public static ITMBusinessService LIZJ(Class cls) {
        Object service = ServiceManager.get().getService(cls);
        Intrinsics.checkExpressionValueIsNotNull(service, "ServiceManager.get().getService(business)");
        return (ITMBusinessService) service;
    }

    public static void LJFF(boolean z) {
        ScenesDetector.LJIILIIL(ScenesDetector.LIZIZ(ScenesDetector.LJIILJJIL, false, false, z, false, false, 55));
        if (ScenesDetector.LJIIIZ()) {
            C0IVA c0iva = SensesUpdateBroadcastReceiver.LIZJ;
            Boolean boolValueOf = Boolean.valueOf(z);
            c0iva.getClass();
            C0IVA.LIZ(1, boolValueOf);
        }
    }

    public static void LJI(String str, Function0 function0) {
        if (TMEnv.LIZIZ) {
            C1243720iMR.LIZJ("Timon", "registerSubSettingsFetcher too late, timon has initialed");
        } else {
            C1243460iM1.LIZIZ.put(str, new C1243480iM3(function0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZLLL(final int i, final String str, final Function0 function0, final Application application, final C1243510iM6 c1243510iM6) throws JSONException {
        C1243540iM9 c1243540iM9 = new C1243540iM9(null, 7);
        TMEnv.LIZIZ = true;
        TMEnv.LJIIJ = function0;
        TMEnv.LJFF = i;
        TMEnv.LJI = str;
        TMEnv.LJII = c1243510iM6.LIZ;
        TMEnv.LJIIIIZZ = c1243510iM6.LIZIZ;
        TMEnv.LJIIIZ = c1243510iM6.LIZJ;
        TMEnv.LJ = application;
        if ((application.getApplicationInfo().flags & 2) != 0) {
            C1243490iM4.LIZLLL().LIZ();
            TMEnv.LIZ = true;
        }
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread.getName(), "Thread.currentThread().name");
        LIZIZ.clear();
        if (!LIZ) {
            TMSettingFetcher tMSettingFetcher = new TMSettingFetcher(AFLambdaS325S0000000_27.get$arr$(376));
            C1243460iM1.LIZ = new C1243470iM2(tMSettingFetcher);
            TMEnv.LJIIL = "timon";
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(new ALambdaS552S0200000_27(application, tMSettingFetcher, 27));
        }
        if (TMThreadUtils.LIZIZ == null) {
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(8);
            Intrinsics.checkExpressionValueIsNotNull(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool, "Executors.newFixedThreadPool(8)");
            TMThreadUtils.LIZIZ = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool;
        }
        C1243490iM4.LIZLLL = new C1287960jVn(application, str, (String) function0.invoke(), i, TMEnv.LJII, TMEnv.LJIIIZ);
        ScenesDetector.LJIILJJIL.LJIILJJIL(application);
        Function2<List<? extends ITMLifecycleService>, EnumUtils$WorkType, Unit> function2 = new Function2<List<? extends ITMLifecycleService>, EnumUtils$WorkType, Unit>() { // from class: com.bytedance.timonkit.Timon$init$startService$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends ITMLifecycleService> list, EnumUtils$WorkType enumUtils$WorkType) {
                EnumUtils$WorkType enumUtils$WorkType2 = enumUtils$WorkType;
                C1243540iM9 c1243540iM92 = new C1243540iM9(null, 7);
                for (ITMLifecycleService iTMLifecycleService : CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS80S0000000_27(16))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(iTMLifecycleService.getClass());
                    sb.append(" init called");
                    C1243720iMR.LIZ("Timon", StringBuilderCache.release(sb));
                    c1243540iM92.LIZIZ(iTMLifecycleService.LIZ());
                    iTMLifecycleService.LJIIJJI(i, str, function0, application, c1243510iM6);
                    Timon.LIZIZ.add(iTMLifecycleService);
                    c1243540iM92.LIZ();
                }
                TMMetric.LIZLLL(c1243540iM92, enumUtils$WorkType2);
                return Unit.INSTANCE;
            }
        };
        ServiceManager.get();
        Set setCom_bytedance_timonbase_ITMLifecycleService = MonsterSingleTon.com_bytedance_timonbase_ITMLifecycleService(false);
        Intrinsics.checkExpressionValueIsNotNull(setCom_bytedance_timonbase_ITMLifecycleService, "ServiceManager.get().get…cycleService::class.java)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setCom_bytedance_timonbase_ITMLifecycleService) {
            if (((ITMLifecycleService) obj).enable()) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            EnumUtils$WorkType enumUtils$WorkTypeLJJ = ((ITMLifecycleService) next).LJJ();
            Object arrayList2 = linkedHashMap.get(enumUtils$WorkTypeLJJ);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(enumUtils$WorkTypeLJJ, arrayList2);
            }
            ((List) arrayList2).add(next);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int i2 = C1243080iLP.LIZ[((EnumUtils$WorkType) entry.getKey()).ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    Lazy lazy2 = TMThreadUtils.LIZ;
                    TMThreadUtils.LIZ(new ALambdaS552S0200000_27(entry, function2, 26));
                }
            } else {
                function2.invoke(entry.getValue(), EnumUtils$WorkType.MAIN);
            }
        }
        Lazy lazy3 = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(AFLambdaS307S0000000_11.get$arr$(313));
        TMMetric.LIZIZ(c1243540iM9, TMThreadUtils.LIZJ());
        TMMetric.LIZ();
    }
}
