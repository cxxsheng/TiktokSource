package com.bytedance.locallife.cube.impl;

import X.C1504030p8I;
import X.C1521560paZ;
import X.C1533880puR;
import X.C1533950puY;
import X.C1533960puZ;
import X.C1533980pub;
import X.C1905160zZH;
import X.C1905330zZY;
import X.C1GFA;
import X.C2333051GEa;
import X.C2333271GEw;
import X.C527070Kf0;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.cube.ExtFunctionKt;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.CubeContext;
import com.bytedance.locallife.cube.api.config.CubeCreateThreadStrategy;
import com.bytedance.locallife.cube.api.config.LoadType;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.cube.api.model.DelegateStatus;
import com.bytedance.locallife.cube.exception.LynxDelegateCreateHostDestroyedException;
import com.bytedance.locallife.cube.exception.LynxDelegateCreateNullResultException;
import com.bytedance.locallife.cube.mob.PoiLynxKitMonitor;
import com.bytedance.locallife.cube.mob.PoiLynxKitReportInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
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
    public static final ConcurrentHashMap<Integer, List<IPoiLynxKitDelegate>> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, List<Job>> LIZIZ = new ConcurrentHashMap<>();

    public static void LJIIIIZZ(int i) {
        ConcurrentHashMap<Integer, List<IPoiLynxKitDelegate>> concurrentHashMap = LIZ;
        if (!concurrentHashMap.containsKey(Integer.valueOf(i))) {
            concurrentHashMap.put(Integer.valueOf(i), new CopyOnWriteArrayList());
        }
        ConcurrentHashMap<Integer, List<Job>> concurrentHashMap2 = LIZIZ;
        if (!concurrentHashMap2.containsKey(Integer.valueOf(i))) {
            concurrentHashMap2.put(Integer.valueOf(i), new CopyOnWriteArrayList());
        }
    }

    public static void LJIILIIL(IPoiLynxKitDelegate iPoiLynxKitDelegate) {
        if (iPoiLynxKitDelegate == null) {
            return;
        }
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            iPoiLynxKitDelegate.destroy();
        } else {
            BuildersKt__Builders_commonKt.launch$default(C527070Kf0.LIZIZ, null, null, new CubeDelegateManager$release$4(iPoiLynxKitDelegate, null), 3, null);
        }
    }

    public static IPoiLynxKitDelegate LJFF(int i) {
        Object next;
        List<IPoiLynxKitDelegate> list = LIZ.get(Integer.valueOf(i));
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

    public static void LJIIL(CubeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        int iLIZJ = ExtFunctionKt.LIZJ(config);
        List<Job> listRemove = LIZIZ.remove(Integer.valueOf(iLIZJ));
        if (listRemove != null) {
            for (Job job : listRemove) {
                if (job != null && job.isActive()) {
                    job.cancel((CancellationException) null);
                }
            }
        }
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            List<IPoiLynxKitDelegate> listRemove2 = LIZ.remove(Integer.valueOf(iLIZJ));
            if (listRemove2 != null) {
                Iterator<T> it = listRemove2.iterator();
                while (it.hasNext()) {
                    ((IPoiLynxKitDelegate) it.next()).destroy();
                }
                return;
            }
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(C527070Kf0.LIZIZ, null, null, new CubeDelegateManager$release$3(iLIZJ, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate LJI(com.bytedance.locallife.cube.api.config.CubeConfig r17, com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel r18) {
        /*
            com.bytedance.locallife.cube.impl.OperationType r2 = com.bytedance.locallife.cube.impl.OperationType.OPERATION_GET_DELEGATE
            java.lang.String r0 = "config"
            r11 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "operation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            long r9 = java.lang.System.currentTimeMillis()
            int r4 = com.bytedance.locallife.cube.ExtFunctionKt.LIZJ(r11)
            r5 = 0
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: java.lang.Throwable -> Lac
            r3.<init>()     // Catch: java.lang.Throwable -> Lac
            kotlin.jvm.internal.ALambdaS235S0300000_12 r1 = new kotlin.jvm.internal.ALambdaS235S0300000_12     // Catch: java.lang.Throwable -> Lac
            r0 = 8
            r12 = r18
            r1.<init>(r11, r12, r3, r0)     // Catch: java.lang.Throwable -> Lac
            com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate r2 = LJII(r4, r12, r11, r2, r1)     // Catch: java.lang.Throwable -> Lac
            r8 = 1
            if (r2 == 0) goto L5b
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> r7 = X.C2333051GEa.LIZLLL     // Catch: java.lang.Throwable -> Lac
            com.bytedance.locallife.cube.api.config.CubeContext r0 = r2.getCubeContext()     // Catch: java.lang.Throwable -> Lac
            java.lang.String r6 = r0.LJIILL     // Catch: java.lang.Throwable -> Lac
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lac
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> Lac
            r7.put(r6, r0)     // Catch: java.lang.Throwable -> Lac
            com.bytedance.locallife.cube.api.config.CubeContext r0 = r2.getCubeContext()     // Catch: java.lang.Throwable -> Lac
            r0.LJIIJ = r8     // Catch: java.lang.Throwable -> Lac
        L45:
            long r15 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lac
            long r15 = r15 - r9
            if (r2 == 0) goto L59
            com.bytedance.locallife.cube.api.config.CubeContext r0 = r2.getCubeContext()     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L59
            com.bytedance.locallife.cube.api.model.DelegateStatus r1 = r0.LIZ()     // Catch: java.lang.Throwable -> Lac
        L56:
            com.bytedance.locallife.cube.api.model.DelegateStatus r0 = com.bytedance.locallife.cube.api.model.DelegateStatus.SUCCESS     // Catch: java.lang.Throwable -> Lac
            goto L5d
        L59:
            r1 = r5
            goto L56
        L5b:
            r2 = r5
            goto L45
        L5d:
            if (r1 != r0) goto L63
            r14 = 1
        L60:
            if (r14 != 0) goto L65
            goto L67
        L63:
            r14 = 0
            goto L60
        L65:
            r13 = 0
            goto L79
        L67:
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.util.List<com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate>> r1 = com.bytedance.locallife.cube.impl.CubeDelegateManager.LIZ     // Catch: java.lang.Throwable -> Lac
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> Lac
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> Lac
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L65
            boolean r13 = kotlin.collections.CollectionsKt.contains(r0, r2)     // Catch: java.lang.Throwable -> Lac
        L79:
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.util.List<com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate>> r1 = com.bytedance.locallife.cube.impl.CubeDelegateManager.LIZ     // Catch: java.lang.Throwable -> Lac
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> Lac
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> Lac
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L8e
            java.util.Collection r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableCollection(r0)     // Catch: java.lang.Throwable -> Lac
            r0.remove(r2)     // Catch: java.lang.Throwable -> Lac
        L8e:
            if (r2 == 0) goto L92
            r10 = 1
            goto L95
        L92:
            r10 = 0
        L93:
            r1 = r5
            goto L9d
        L95:
            com.bytedance.locallife.cube.api.config.CubeContext r0 = r2.getCubeContext()     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L93
            java.lang.String r1 = r0.LJIILL     // Catch: java.lang.Throwable -> Lac
        L9d:
            T r0 = r3.element     // Catch: java.lang.Throwable -> Lac
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch: java.lang.Throwable -> Lac
            r17 = r1
            r18 = r0
            LJIILJJIL(r10, r11, r12, r13, r14, r15, r17, r18)     // Catch: java.lang.Throwable -> Lac
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> Lac
            goto Lbf
        Lac:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.cu.im.cub2"
            java.lang.String r0 = "getDelegate$cube_saas_release"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        Lbf:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 != 0) goto Lc6
            r5 = r2
        Lc6:
            com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate r5 = (com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.cube.impl.CubeDelegateManager.LJI(com.bytedance.locallife.cube.api.config.CubeConfig, com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel):com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate");
    }

    public static void LJIIJ(int i, CubeInternalSchemaModel cubeInternalSchemaModel, IPoiLynxKitDelegate iPoiLynxKitDelegate) {
        String schema = cubeInternalSchemaModel.getSchema();
        C1GFA.LIZ.getClass();
        String strLJI = C1GFA.LJI(cubeInternalSchemaModel);
        Map mapLIZIZ = C1521560paZ.LIZIZ(strLJI);
        if (mapLIZIZ == null && (mapLIZIZ = C1521560paZ.LIZ(strLJI)) == null) {
            mapLIZIZ = new LinkedHashMap();
        }
        mapLIZIZ.put("preload", Boolean.TRUE);
        iPoiLynxKitDelegate.getCubeContext().LJIIL = strLJI;
        iPoiLynxKitDelegate.load(cubeInternalSchemaModel, new ALambdaS926S0100000_42(mapLIZIZ, (Map<String, Object>) 119));
        List<IPoiLynxKitDelegate> list = LIZ.get(Integer.valueOf(i));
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
    public static IPoiLynxKitDelegate LJ(int i, CubeConfig cubeConfig, CubeInternalSchemaModel cubeInternalSchemaModel) {
        IPoiLynxKitDelegate iPoiLynxKitDelegate = null;
        if (cubeInternalSchemaModel == null) {
            return null;
        }
        C1GFA.LIZ.getClass();
        String strLJI = C1GFA.LJI(cubeInternalSchemaModel);
        if (strLJI == null) {
            return null;
        }
        List<IPoiLynxKitDelegate> list = LIZ.get(Integer.valueOf(i));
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
                LJIIIZ(lynxChannel, lynxBundle, 2, iPoiLynxKitDelegate.getCubeContext().LJIJ);
                return iPoiLynxKitDelegate;
            }
            LJIIIZ(lynxChannel, lynxBundle, 1, iPoiLynxKitDelegate.getCubeContext().LJIJ);
            return iPoiLynxKitDelegate;
        }
        LIZ(lynxChannel, lynxBundle, i, cubeConfig, strLJI);
        return iPoiLynxKitDelegate;
    }

    public static void LJIIIZ(String str, String str2, int i, LoadType loadType) {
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
            PoiLynxKitMonitor.LIZJ(poiLynxKitReportInfo);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.cu.im.cub2", "mpresu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZ(String str, String str2, int i, CubeConfig cubeConfig, String str3) {
        boolean z = false;
        String strRelease = "";
        int i2 = 0;
        for (Map.Entry<Integer, List<IPoiLynxKitDelegate>> entry : LIZ.entrySet()) {
            for (IPoiLynxKitDelegate iPoiLynxKitDelegate : entry.getValue()) {
                CubeContext cubeContext = iPoiLynxKitDelegate.getCubeContext();
                if (cubeContext.LJIIIIZZ && Intrinsics.areEqual(cubeContext.LJIIL, str3)) {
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
            C1533980pub.LJFF();
            C1533960puZ.LIZ.LIZLLL();
            try {
                PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, null, null, null, null);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("bundle", str2);
                jSONObject.put("channel", str);
                jSONObject.put("status", String.valueOf(i2));
                jSONObject.put("msg", strRelease);
                poiLynxKitReportInfo.setCategory(jSONObject);
                poiLynxKitReportInfo.setEventName("cube_preload_hit_result");
                PoiLynxKitMonitor.LIZJ(poiLynxKitReportInfo);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.cu.im.cub2", "mprefa", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static CubeInstance LIZIZ(CubeInternalSchemaModel cubeInternalSchemaModel, CubeConfig cubeConfig, boolean z, boolean z2, Function1 function1) {
        String schema;
        Object objCreateFailure;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createDelegate start with scene ");
        sb.append(cubeConfig.getScene());
        sb.append(" schema ");
        String str = null;
        if (cubeInternalSchemaModel != null) {
            schema = cubeInternalSchemaModel.getSchema();
        } else {
            schema = null;
        }
        sb.append(schema);
        StringBuilderCache.release(sb);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!cubeConfig.getActivity().isFinishing() && !cubeConfig.getActivity().isDestroyed()) {
            int i = 0;
            CubeInstance cubeInstanceLIZ = null;
            do {
                try {
                    CopyOnWriteArrayList<C1533880puR> copyOnWriteArrayList = CubeInstance.LJJII;
                    cubeInstanceLIZ = C1533950puY.LIZ(cubeConfig);
                    if (cubeInstanceLIZ != null) {
                        break;
                    }
                    i++;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.cu.ext24", "cins1wret", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
            } while (i <= 1);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C2333271GEw.LIZJ("CubeInstance create error", thM1869exceptionOrNullimpl);
            } else {
                thM1869exceptionOrNullimpl = null;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            long j = jCurrentTimeMillis2 - jCurrentTimeMillis;
            if (cubeInstanceLIZ != null) {
                if (z2) {
                    cubeInstanceLIZ.LIZLLL.LJIIIIZZ = z2;
                } else if (z) {
                    cubeInstanceLIZ.LIZLLL.LJII = z;
                }
                C2333051GEa.LIZIZ.put(cubeInstanceLIZ.LIZLLL.LJIILL, Long.valueOf(jCurrentTimeMillis));
                C2333051GEa.LIZJ.put(cubeInstanceLIZ.LIZLLL.LJIILL, Long.valueOf(jCurrentTimeMillis2));
                C2333051GEa.LIZ.put(cubeInstanceLIZ.LIZLLL.LJIILL, Long.valueOf(j));
                thM1869exceptionOrNullimpl = null;
                CubeContext cubeContext = cubeInstanceLIZ.LIZLLL;
                if (cubeContext != null) {
                    str = cubeContext.LJIILL;
                }
            } else {
                if (thM1869exceptionOrNullimpl == null) {
                    thM1869exceptionOrNullimpl = new LynxDelegateCreateNullResultException();
                }
                function1.invoke(thM1869exceptionOrNullimpl);
            }
            ExtFunctionKt.LIZIZ(cubeConfig, thM1869exceptionOrNullimpl, j, z, z2, str, Math.min(i, 1));
            return cubeInstanceLIZ;
        }
        LynxDelegateCreateHostDestroyedException lynxDelegateCreateHostDestroyedException = new LynxDelegateCreateHostDestroyedException();
        ExtFunctionKt.LIZIZ(cubeConfig, lynxDelegateCreateHostDestroyedException, System.currentTimeMillis() - jCurrentTimeMillis, z, z2, null, 0);
        function1.invoke(lynxDelegateCreateHostDestroyedException);
        return null;
    }

    public static void LIZLLL(CubeConfig config, Map cardInfos, CubeCreateThreadStrategy createThreadStrategy, CubeCreateThreadStrategy loadThreadStrategy, Function2 function2) {
        CoroutineDispatcher coroutineDispatcher;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(cardInfos, "cardInfos");
        Intrinsics.checkNotNullParameter(createThreadStrategy, "createThreadStrategy");
        Intrinsics.checkNotNullParameter(loadThreadStrategy, "loadThreadStrategy");
        CoroutineDispatcher coroutineDispatcherLIZ = ExtFunctionKt.LIZ(createThreadStrategy);
        CoroutineScope coroutineScopeLIZ = C527070Kf0.LIZ(coroutineDispatcherLIZ);
        if (cardInfos.isEmpty()) {
            int iLIZJ = ExtFunctionKt.LIZJ(config);
            LJIIIIZZ(iLIZJ);
            LJIILL(iLIZJ, 0, config, coroutineScopeLIZ, null, new ALambdaS485S0200000_12(function2, (Function2<? super CubeConfig, ? super Throwable, Unit>) config, (CubeConfig) 15));
            return;
        }
        CoroutineDispatcher coroutineDispatcherLIZ2 = ExtFunctionKt.LIZ(loadThreadStrategy);
        for (Map.Entry entry : cardInfos.entrySet()) {
            C1905160zZH c1905160zZH = (C1905160zZH) entry.getKey();
            String str = c1905160zZH.LIZ;
            if (str != null && str.length() != 0) {
                C1GFA.LIZ.getClass();
                CubeConfig cubeConfigLJIIJJI = C1GFA.LJIIJJI(C1GFA.LJIIL(str), config);
                int iLIZJ2 = ExtFunctionKt.LIZJ(cubeConfigLJIIJJI);
                LJIIIIZZ(iLIZJ2);
                Map map = (Map) entry.getValue();
                if (Intrinsics.areEqual(coroutineDispatcherLIZ2, coroutineDispatcherLIZ)) {
                    coroutineDispatcher = null;
                } else {
                    coroutineDispatcher = coroutineDispatcherLIZ2;
                }
                List<Job> list = LIZIZ.get(Integer.valueOf(iLIZJ2));
                if (list != null) {
                    list.add(BuildersKt__Builders_commonKt.launch$default(coroutineScopeLIZ, null, null, new CubeDelegateManager$startPreloadV2$1(c1905160zZH, iLIZJ2, cubeConfigLJIIJJI, function2, coroutineDispatcher, map, jCurrentTimeMillis, null), 3, null));
                }
            }
        }
    }

    public static IPoiLynxKitDelegate LJII(int i, CubeInternalSchemaModel cubeInternalSchemaModel, CubeConfig cubeConfig, OperationType operationType, Function1 function1) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getOrCreateDelegate with operation ");
        sb.append(operationType);
        sb.append(" on thread ");
        sb.append(ThreadMethodProxy.currentThread());
        sb.append(", cache count ");
        ConcurrentHashMap<Integer, List<IPoiLynxKitDelegate>> concurrentHashMap = LIZ;
        List<IPoiLynxKitDelegate> list = concurrentHashMap.get(Integer.valueOf(i));
        IPoiLynxKitDelegate iPoiLynxKitDelegateLJ = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        int i2 = C1905330zZY.LIZIZ[operationType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            iPoiLynxKitDelegateLJ = LJFF(i);
                            if (iPoiLynxKitDelegateLJ != null) {
                                iPoiLynxKitDelegateLJ.getCubeContext().LJIIIIZZ = true;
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
                    if (list2 != null && !list2.isEmpty() && (iPoiLynxKitDelegateLJ = LJ(i, cubeConfig, cubeInternalSchemaModel)) == null) {
                        return LJFF(i);
                    }
                }
            } else {
                return LJ(i, cubeConfig, cubeInternalSchemaModel);
            }
        } else {
            List<IPoiLynxKitDelegate> list3 = concurrentHashMap.get(Integer.valueOf(i));
            if (list3 != null && !list3.isEmpty()) {
                iPoiLynxKitDelegateLJ = LJ(i, cubeConfig, cubeInternalSchemaModel);
                if (iPoiLynxKitDelegateLJ == null && (iPoiLynxKitDelegateLJ = LJFF(i)) == null) {
                    return LIZIZ(cubeInternalSchemaModel, cubeConfig, false, false, function1);
                }
            } else {
                if (cubeInternalSchemaModel != null) {
                    C1GFA.LIZ.getClass();
                    String strLJI = C1GFA.LJI(cubeInternalSchemaModel);
                    if (strLJI != null) {
                        LIZ(cubeInternalSchemaModel.getLynxChannel(), cubeInternalSchemaModel.getLynxBundle(), i, cubeConfig, strLJI);
                    }
                }
                return LIZIZ(cubeInternalSchemaModel, cubeConfig, false, false, function1);
            }
        }
        return iPoiLynxKitDelegateLJ;
    }

    public static void LJIIJJI(int i, C1905160zZH c1905160zZH, CubeInternalSchemaModel cubeInternalSchemaModel, IPoiLynxKitDelegate iPoiLynxKitDelegate, Map map) {
        String schema = cubeInternalSchemaModel.getSchema();
        C1GFA.LIZ.getClass();
        String strLJI = C1GFA.LJI(cubeInternalSchemaModel);
        iPoiLynxKitDelegate.getCubeContext().LJIIL = strLJI;
        int i2 = C1905330zZY.LIZ[c1905160zZH.LIZLLL.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        if (map == null && (map = C1521560paZ.LIZIZ(strLJI)) == null && (map = C1521560paZ.LIZ(strLJI)) == null) {
                            map = new LinkedHashMap();
                        }
                        map.put("preload", Boolean.TRUE);
                        map.put("preload_type", Integer.valueOf(LoadType.NEW_PRELOAD_WITH_DATA.ordinal()));
                        iPoiLynxKitDelegate.preload(cubeInternalSchemaModel, c1905160zZH.LIZLLL, new ALambdaS934S0100000_50(map, (Map<String, Object>) 98));
                    }
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("preload", Boolean.TRUE);
                    linkedHashMap.put("preload_type", Integer.valueOf(LoadType.NEW_PRELOAD_WITHOUT_DATA.ordinal()));
                    iPoiLynxKitDelegate.preload(cubeInternalSchemaModel, c1905160zZH.LIZLLL, new ALambdaS934S0100000_50(linkedHashMap, (Map<String, Object>) 97));
                }
            } else {
                if (map == null && (map = C1521560paZ.LIZIZ(strLJI)) == null && (map = C1521560paZ.LIZ(strLJI)) == null) {
                    map = new LinkedHashMap();
                }
                map.put("preload", Boolean.TRUE);
                iPoiLynxKitDelegate.load(cubeInternalSchemaModel, new ALambdaS926S0100000_42(map, (Map<String, Object>) 118));
            }
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("preload", Boolean.TRUE);
            iPoiLynxKitDelegate.load(cubeInternalSchemaModel, new ALambdaS926S0100000_42(linkedHashMap2, (Map<String, Object>) 117));
        }
        List<IPoiLynxKitDelegate> list = LIZ.get(Integer.valueOf(i));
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

    public static void LJIILL(int i, int i2, CubeConfig cubeConfig, CoroutineScope coroutineScope, Function0 function0, Function1 function1) {
        if (i2 <= 0) {
            return;
        }
        int i3 = 0;
        do {
            if (function0 != null && ((Boolean) function0.invoke()).booleanValue()) {
                return;
            }
            List<Job> list = LIZIZ.get(Integer.valueOf(i));
            if (list != null) {
                list.add(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CubeDelegateManager$startCreate$1$1(i, cubeConfig, function1, null), 3, null));
            }
            i3++;
        } while (i3 < i2);
    }

    public static void LJIILLIIL(int i, CubeConfig cubeConfig, List list, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Function2 function2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            List<Job> list2 = LIZIZ.get(Integer.valueOf(i));
            if (list2 != null) {
                list2.add(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CubeDelegateManager$startPreload$1(str, i, cubeConfig, function2, coroutineDispatcher, jCurrentTimeMillis, null), 3, null));
            }
        }
    }

    public static void LJIILJJIL(boolean z, CubeConfig cubeConfig, CubeInternalSchemaModel cubeInternalSchemaModel, boolean z2, boolean z3, long j, String str, Throwable th) throws JSONException {
        String schema;
        if (cubeInternalSchemaModel != null) {
            schema = cubeInternalSchemaModel.getSchema();
        } else {
            schema = null;
        }
        String enterFrom = cubeConfig.getCubeInitConfig().getEnterFrom();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", C1504030p8I.LIZLLL(Boolean.valueOf(z)));
        jSONObject.put("is_precreate", C1504030p8I.LIZLLL(Boolean.valueOf(z2)));
        jSONObject.put("is_preload", C1504030p8I.LIZLLL(Boolean.valueOf(z3)));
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
        PoiLynxKitMonitor.LIZIZ(poiLynxKitReportInfo);
    }

    public static void LIZJ(CubeConfig config, int i, List list, CubeCreateThreadStrategy createThreadStrategy, CubeCreateThreadStrategy loadThreadStrategy, Function2 function2, boolean z, Function0 function0, int i2) {
        CoroutineDispatcher coroutineDispatcher;
        Function0 function02 = function0;
        if ((i2 & 64) != 0) {
            z = false;
        }
        CoroutineDispatcher coroutineDispatcher2 = null;
        if ((i2 & 128) != 0) {
            function02 = null;
        }
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(createThreadStrategy, "createThreadStrategy");
        Intrinsics.checkNotNullParameter(loadThreadStrategy, "loadThreadStrategy");
        int iLIZJ = ExtFunctionKt.LIZJ(config);
        LJIIIIZZ(iLIZJ);
        CoroutineDispatcher coroutineDispatcherLIZ = ExtFunctionKt.LIZ(createThreadStrategy);
        CoroutineScope coroutineScopeLIZ = C527070Kf0.LIZ(coroutineDispatcherLIZ);
        if (list != null && !list.isEmpty()) {
            CoroutineDispatcher coroutineDispatcherLIZ2 = ExtFunctionKt.LIZ(loadThreadStrategy);
            if (z) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (str.length() != 0) {
                        C1GFA.LIZ.getClass();
                        CubeConfig cubeConfigLJIIJJI = C1GFA.LJIIJJI(C1GFA.LJIIL(str), config);
                        int iLIZJ2 = ExtFunctionKt.LIZJ(cubeConfigLJIIJJI);
                        LJIIIIZZ(iLIZJ2);
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(str);
                        if (Intrinsics.areEqual(coroutineDispatcherLIZ2, coroutineDispatcherLIZ)) {
                            coroutineDispatcher = null;
                        } else {
                            coroutineDispatcher = coroutineDispatcherLIZ2;
                        }
                        LJIILLIIL(iLIZJ2, cubeConfigLJIIJJI, listListOf, coroutineScopeLIZ, coroutineDispatcher, function2);
                    }
                }
                return;
            }
            if (!Intrinsics.areEqual(coroutineDispatcherLIZ2, coroutineDispatcherLIZ)) {
                coroutineDispatcher2 = coroutineDispatcherLIZ2;
            }
            LJIILLIIL(iLIZJ, config, list, coroutineScopeLIZ, coroutineDispatcher2, function2);
            return;
        }
        LJIILL(iLIZJ, i, config, coroutineScopeLIZ, function02, new ALambdaS485S0200000_12(function2, (Function2<? super CubeConfig, ? super Throwable, Unit>) config, (CubeConfig) 14));
    }
}
