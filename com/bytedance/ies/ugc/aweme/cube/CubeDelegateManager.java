package com.bytedance.ies.ugc.aweme.cube;

import X.C0M06;
import X.C1007370cDE;
import X.C1521570paa;
import X.C1905260zZR;
import X.C1905340zZZ;
import X.C1GEU;
import X.C1GFB;
import X.C2333151GEk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeCacheKey;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeCreateThreadStrategy;
import com.bytedance.ies.ugc.aweme.cube.api.config.LoadType;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus;
import com.bytedance.ies.ugc.aweme.cube.mob.PoiLynxKitReportInfo;
import com.bytedance.ies.ugc.aweme.cube.precreate.model.PoiLynxKitDelegateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class CubeDelegateManager {
    public static final CubeDelegateManager LIZ = new CubeDelegateManager();
    public static final ConcurrentHashMap<CubeCacheKey, List<PoiLynxKitDelegateModel>> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, List<IPoiLynxKitDelegate>> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<CubeCacheKey, List<PoiLynxKitDelegateModel>> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<CubeCacheKey, List<Job>> LJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, List<Job>> LJFF = new ConcurrentHashMap<>();

    public static void LJI(int i) {
        ConcurrentHashMap<Integer, List<IPoiLynxKitDelegate>> concurrentHashMap = LIZJ;
        if (!concurrentHashMap.containsKey(Integer.valueOf(i))) {
            concurrentHashMap.put(Integer.valueOf(i), new CopyOnWriteArrayList());
        }
        ConcurrentHashMap<Integer, List<Job>> concurrentHashMap2 = LJFF;
        if (!concurrentHashMap2.containsKey(Integer.valueOf(i))) {
            concurrentHashMap2.put(Integer.valueOf(i), new CopyOnWriteArrayList());
        }
    }

    public static IPoiLynxKitDelegate LJ(int i) {
        Object next;
        List<IPoiLynxKitDelegate> list = LIZJ.get(Integer.valueOf(i));
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    CubeContext cubeContext = ((IPoiLynxKitDelegate) next).getCubeContext();
                    String str = cubeContext.LJIIL;
                    if (str == null || StringsKt__StringsKt.isBlank(str)) {
                        if (cubeContext.LIZ() == DelegateStatus.INIT && cubeContext.LJIILIIL.compareAndSet(false, true)) {
                            break;
                        }
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IPoiLynxKitDelegate iPoiLynxKitDelegate = (IPoiLynxKitDelegate) next;
            if (iPoiLynxKitDelegate != null) {
                return iPoiLynxKitDelegate;
            }
        }
        return null;
    }

    public static void LJIIIIZZ(int i, CubeInternalSchemaModel cubeInternalSchemaModel, IPoiLynxKitDelegate iPoiLynxKitDelegate) {
        String schema = cubeInternalSchemaModel.getSchema();
        C1GFB.LIZ.getClass();
        String strLJI = C1GFB.LJI(cubeInternalSchemaModel);
        Map mapLIZIZ = C1521570paa.LIZIZ(strLJI);
        if (mapLIZIZ == null && (mapLIZIZ = C1521570paa.LIZ(strLJI)) == null) {
            mapLIZIZ = new LinkedHashMap();
        }
        mapLIZIZ.put("preload", Boolean.TRUE);
        iPoiLynxKitDelegate.getCubeContext().LJIIL = strLJI;
        iPoiLynxKitDelegate.load(cubeInternalSchemaModel, new ALambdaS907S0100000_23(mapLIZIZ, (Map<String, ? extends Object>) 15));
        List<IPoiLynxKitDelegate> list = LIZJ.get(Integer.valueOf(i));
        if (list != null) {
            if (!list.contains(iPoiLynxKitDelegate)) {
                list.add(iPoiLynxKitDelegate);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add delegate,url:");
                sb.append(schema);
                StringBuilderCache.release(sb);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("delegate is ready added,url:");
            sb2.append(schema);
            StringBuilderCache.release(sb2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static IPoiLynxKitDelegate LIZLLL(int i, CubeConfig cubeConfig, CubeInternalSchemaModel cubeInternalSchemaModel) {
        IPoiLynxKitDelegate iPoiLynxKitDelegate = null;
        if (cubeInternalSchemaModel == null) {
            return null;
        }
        C1GFB.LIZ.getClass();
        String strLJI = C1GFB.LJI(cubeInternalSchemaModel);
        if (strLJI == null) {
            return null;
        }
        List<IPoiLynxKitDelegate> list = LIZJ.get(Integer.valueOf(i));
        if (list != null) {
            for (Object obj : list) {
                IPoiLynxKitDelegate iPoiLynxKitDelegate2 = (IPoiLynxKitDelegate) obj;
                CubeContext cubeContext = iPoiLynxKitDelegate2.getCubeContext();
                String str = cubeContext.LJIIL;
                if (str != null && !StringsKt__StringsKt.isBlank(str) && Intrinsics.areEqual(cubeContext.LJIIL, strLJI) && (cubeContext.LIZ() == DelegateStatus.SUCCESS || iPoiLynxKitDelegate2.isPreloadSuccess())) {
                    iPoiLynxKitDelegate = obj;
                    break;
                }
            }
            iPoiLynxKitDelegate = iPoiLynxKitDelegate;
        }
        String lynxChannel = cubeInternalSchemaModel.getLynxChannel();
        String lynxBundle = cubeInternalSchemaModel.getLynxBundle();
        if (iPoiLynxKitDelegate != null) {
            if (iPoiLynxKitDelegate.getCubeContext().LIZ() == DelegateStatus.LOADING) {
                LJII(lynxChannel, lynxBundle, 2, iPoiLynxKitDelegate.getCubeContext().LJIJ);
                return iPoiLynxKitDelegate;
            }
            LJII(lynxChannel, lynxBundle, 1, iPoiLynxKitDelegate.getCubeContext().LJIJ);
            return iPoiLynxKitDelegate;
        }
        LIZ(lynxChannel, lynxBundle, i, cubeConfig, strLJI);
        return iPoiLynxKitDelegate;
    }

    public static void LJII(String str, String str2, int i, LoadType loadType) {
        try {
            PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, null, null, null, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bundle", str2);
            jSONObject.put("channel", str);
            jSONObject.put("status", ProfileManager.VERSION);
            jSONObject.put("progress", String.valueOf(i));
            jSONObject.put("load_type", String.valueOf(loadType.ordinal()));
            poiLynxKitReportInfo.setCategory(jSONObject);
            poiLynxKitReportInfo.setEventName("cube_preload_hit_result");
            C1GEU.LIZJ(poiLynxKitReportInfo);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.cub2", "mpresu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJIIJJI(int i, int i2, CubeConfig cubeConfig, CoroutineScope coroutineScope, Function1 function1) {
        if (i2 <= 0) {
            return;
        }
        int i3 = 0;
        do {
            List<Job> list = LJFF.get(Integer.valueOf(i));
            if (list != null) {
                list.add(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CubeDelegateManager$startCreate$2$1(i, cubeConfig, function1, null), 3, null));
            }
            i3++;
        } while (i3 < i2);
    }

    public static void LIZ(String str, String str2, int i, CubeConfig cubeConfig, String str3) {
        boolean z = false;
        String strRelease = "";
        int i2 = 0;
        for (Map.Entry<Integer, List<IPoiLynxKitDelegate>> entry : LIZJ.entrySet()) {
            for (IPoiLynxKitDelegate iPoiLynxKitDelegate : entry.getValue()) {
                CubeContext cubeContext = iPoiLynxKitDelegate.getCubeContext();
                if (cubeContext.LJIIIZ && Intrinsics.areEqual(cubeContext.LJIIL, str3)) {
                    if (entry.getKey().intValue() != i) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("预加载和正式加载的cubeconfig不同：");
                        sb.append(cubeConfig.different(cubeContext.LJIJI));
                        strRelease = StringBuilderCache.release(sb);
                        i2 = -2;
                    }
                    if (cubeContext.LIZ() == DelegateStatus.LOADING && !iPoiLynxKitDelegate.isPreloadSuccess()) {
                        strRelease = "对于老的预加载方案，说明预加载还没完成。对于新的预加载方案（pending js），说明模板资源还在下载中";
                        i2 = -1;
                    }
                    z = true;
                }
            }
        }
        if (z) {
            try {
                PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, null, null, null, null);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("bundle", str2);
                jSONObject.put("channel", str);
                jSONObject.put("status", String.valueOf(i2));
                jSONObject.put("msg", strRelease);
                poiLynxKitReportInfo.setCategory(jSONObject);
                poiLynxKitReportInfo.setEventName("cube_preload_hit_result");
                C1GEU.LIZJ(poiLynxKitReportInfo);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.cub2", "mprefa", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static IPoiLynxKitDelegate LJFF(int i, CubeInternalSchemaModel cubeInternalSchemaModel, CubeConfig cubeConfig, OperationType operationType, Function1 function1) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getOrCreateDelegate with operation ");
        sb.append(operationType);
        sb.append(" on thread ");
        sb.append(ThreadMethodProxy.currentThread());
        sb.append(", cache count ");
        ConcurrentHashMap<Integer, List<IPoiLynxKitDelegate>> concurrentHashMap = LIZJ;
        List<IPoiLynxKitDelegate> list = concurrentHashMap.get(Integer.valueOf(i));
        IPoiLynxKitDelegate iPoiLynxKitDelegateLIZLLL = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        int i2 = C1905340zZZ.LIZIZ[operationType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            iPoiLynxKitDelegateLIZLLL = LJ(i);
                            if (iPoiLynxKitDelegateLIZLLL != null) {
                                iPoiLynxKitDelegateLIZLLL.getCubeContext().LJIIIZ = true;
                            } else {
                                return LIZIZ(cubeInternalSchemaModel, cubeConfig, false, true, function1);
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        return LIZIZ(cubeInternalSchemaModel, cubeConfig, true, false, function1);
                    }
                } else {
                    List<IPoiLynxKitDelegate> list2 = concurrentHashMap.get(Integer.valueOf(i));
                    if (list2 != null && !list2.isEmpty() && (iPoiLynxKitDelegateLIZLLL = LIZLLL(i, cubeConfig, cubeInternalSchemaModel)) == null) {
                        return LJ(i);
                    }
                }
            } else {
                return LIZLLL(i, cubeConfig, cubeInternalSchemaModel);
            }
        } else {
            List<IPoiLynxKitDelegate> list3 = concurrentHashMap.get(Integer.valueOf(i));
            if (list3 != null && !list3.isEmpty()) {
                iPoiLynxKitDelegateLIZLLL = LIZLLL(i, cubeConfig, cubeInternalSchemaModel);
                if (iPoiLynxKitDelegateLIZLLL == null && (iPoiLynxKitDelegateLIZLLL = LJ(i)) == null) {
                    return LIZIZ(cubeInternalSchemaModel, cubeConfig, false, false, function1);
                }
            } else {
                if (cubeInternalSchemaModel != null) {
                    C1GFB.LIZ.getClass();
                    String strLJI = C1GFB.LJI(cubeInternalSchemaModel);
                    if (strLJI != null) {
                        LIZ(cubeInternalSchemaModel.getLynxChannel(), cubeInternalSchemaModel.getLynxBundle(), i, cubeConfig, strLJI);
                    }
                }
                return LIZIZ(cubeInternalSchemaModel, cubeConfig, false, false, function1);
            }
        }
        return iPoiLynxKitDelegateLIZLLL;
    }

    public static void LJIIIZ(int i, C1905260zZR c1905260zZR, CubeInternalSchemaModel cubeInternalSchemaModel, IPoiLynxKitDelegate iPoiLynxKitDelegate, Map map) {
        String schema = cubeInternalSchemaModel.getSchema();
        C1GFB.LIZ.getClass();
        String strLJI = C1GFB.LJI(cubeInternalSchemaModel);
        iPoiLynxKitDelegate.getCubeContext().LJIIL = strLJI;
        int i2 = C1905340zZZ.LIZ[c1905260zZR.LIZJ.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        if (map == null && (map = C1521570paa.LIZIZ(strLJI)) == null && (map = C1521570paa.LIZ(strLJI)) == null) {
                            map = new LinkedHashMap();
                        }
                        map.put("preload", Boolean.TRUE);
                        map.put("preload_type", Integer.valueOf(LoadType.NEW_PRELOAD_WITH_DATA.ordinal()));
                        iPoiLynxKitDelegate.preload(cubeInternalSchemaModel, c1905260zZR.LIZJ, new ALambdaS934S0100000_50(map, (Map<String, Object>) 92));
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("preload", Boolean.TRUE);
                    linkedHashMap.put("preload_type", Integer.valueOf(LoadType.NEW_PRELOAD_WITHOUT_DATA.ordinal()));
                    iPoiLynxKitDelegate.preload(cubeInternalSchemaModel, c1905260zZR.LIZJ, new ALambdaS934S0100000_50(linkedHashMap, (Map<String, Object>) 91));
                }
            } else {
                if (map == null && (map = C1521570paa.LIZIZ(strLJI)) == null && (map = C1521570paa.LIZ(strLJI)) == null) {
                    map = new LinkedHashMap();
                }
                map.put("preload", Boolean.TRUE);
                iPoiLynxKitDelegate.load(cubeInternalSchemaModel, new ALambdaS907S0100000_23(map, (Map<String, ? extends Object>) 14));
            }
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("preload", Boolean.TRUE);
            iPoiLynxKitDelegate.load(cubeInternalSchemaModel, new ALambdaS907S0100000_23(linkedHashMap2, (Map<String, ? extends Object>) 13));
        }
        List<IPoiLynxKitDelegate> list = LIZJ.get(Integer.valueOf(i));
        if (list != null) {
            if (!list.contains(iPoiLynxKitDelegate)) {
                list.add(iPoiLynxKitDelegate);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add delegate,url:");
                sb.append(schema);
                StringBuilderCache.release(sb);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("delegate is ready added,url:");
            sb2.append(schema);
            StringBuilderCache.release(sb2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate LIZIZ(com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel r17, com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig r18, boolean r19, boolean r20, kotlin.jvm.functions.Function1 r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.cube.CubeDelegateManager.LIZIZ(com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel, com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig, boolean, boolean, kotlin.jvm.functions.Function1):com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate");
    }

    public static void LJIIL(CubeDelegateManager cubeDelegateManager, int i, CubeConfig cubeConfig, List list, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Function2 function2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        cubeDelegateManager.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            List<Job> list2 = LJFF.get(Integer.valueOf(i));
            if (list2 != null) {
                list2.add(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CubeDelegateManager$startPreload$2(str, i, cubeConfig, function2, coroutineDispatcher, jCurrentTimeMillis, null), 3, null));
            }
        }
    }

    public final void LIZJ(CubeConfig config, int i, List<String> list, CubeCreateThreadStrategy createThreadStrategy, CubeCreateThreadStrategy loadThreadStrategy, Function2<? super CubeConfig, ? super Throwable, Unit> function2, boolean z) {
        CoroutineDispatcher coroutineDispatcher;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(createThreadStrategy, "createThreadStrategy");
        Intrinsics.checkNotNullParameter(loadThreadStrategy, "loadThreadStrategy");
        int iLIZJ = C2333151GEk.LIZJ(config);
        LJI(iLIZJ);
        CoroutineDispatcher coroutineDispatcherLIZ = C2333151GEk.LIZ(createThreadStrategy);
        CoroutineScope coroutineScopeLIZ = C0M06.LIZ(coroutineDispatcherLIZ);
        if (list != null && !list.isEmpty()) {
            CoroutineDispatcher coroutineDispatcherLIZ2 = C2333151GEk.LIZ(loadThreadStrategy);
            CoroutineDispatcher coroutineDispatcher2 = null;
            if (z) {
                for (String str : list) {
                    if (str.length() != 0) {
                        C1GFB.LIZ.getClass();
                        CubeConfig cubeConfigLJIIJJI = C1GFB.LJIIJJI(C1GFB.LJIIL(str), config);
                        int iLIZJ2 = C2333151GEk.LIZJ(cubeConfigLJIIJJI);
                        LJI(iLIZJ2);
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(str);
                        if (Intrinsics.areEqual(coroutineDispatcherLIZ2, coroutineDispatcherLIZ)) {
                            coroutineDispatcher = null;
                        } else {
                            coroutineDispatcher = coroutineDispatcherLIZ2;
                        }
                        LJIIL(this, iLIZJ2, cubeConfigLJIIJJI, listListOf, coroutineScopeLIZ, coroutineDispatcher, function2);
                    }
                }
                return;
            }
            if (!Intrinsics.areEqual(coroutineDispatcherLIZ2, coroutineDispatcherLIZ)) {
                coroutineDispatcher2 = coroutineDispatcherLIZ2;
            }
            LJIIL(this, iLIZJ, config, list, coroutineScopeLIZ, coroutineDispatcher2, function2);
            return;
        }
        LJIIJJI(iLIZJ, i, config, coroutineScopeLIZ, new ALambdaS496S0200000_23((Function2) function2, (Function2<? super CubeConfig, ? super Throwable, Unit>) config, (CubeConfig) 1));
    }

    public static void LJIIJ(boolean z, CubeConfig cubeConfig, CubeInternalSchemaModel cubeInternalSchemaModel, boolean z2, boolean z3, long j, String str, Throwable th) throws JSONException {
        String schema;
        if (cubeInternalSchemaModel != null) {
            schema = cubeInternalSchemaModel.getSchema();
        } else {
            schema = null;
        }
        String enterFrom = cubeConfig.getCubeInitConfig().getEnterFrom();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", C1007370cDE.LIZLLL(Boolean.valueOf(z)));
        jSONObject.put("is_precreate", C1007370cDE.LIZLLL(Boolean.valueOf(z2)));
        jSONObject.put("is_preload", C1007370cDE.LIZLLL(Boolean.valueOf(z3)));
        jSONObject.put("cube_key", cubeConfig.getScene());
        jSONObject.put("activity_class", cubeConfig.getActivity().getClass().getName());
        if (str == null) {
            str = "unknown";
        }
        jSONObject.put("session_id", str);
        if (th != null) {
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, th.getMessage());
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("duration", j);
        PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, schema, jSONObject2, jSONObject, enterFrom);
        poiLynxKitReportInfo.setEventName("cube_instance_get");
        C1GEU.LIZIZ(poiLynxKitReportInfo);
    }
}
