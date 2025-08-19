package com.bytedance.ies.ugc.aweme.cube;

import X.C0M06;
import X.C1007370cDE;
import X.C1521570paa;
import X.C1905260zZR;
import X.C1GFB;
import X.C2333151GEk;
import X.InterfaceC1523450pdc;
import android.util.LruCache;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeCacheKey;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeCreateThreadStrategy;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.ILynxTemplateDecodeService;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.i.TemplateBundleBuildOptions;
import com.bytedance.ies.ugc.aweme.cube.api.model.DecodeInfo;
import com.bytedance.ies.ugc.aweme.cube.api.model.FileLoadOptions;
import com.bytedance.ies.ugc.aweme.cube.api.model.GeckoInfo;
import com.bytedance.ies.ugc.aweme.cube.decode.LynxTemplateDecodeImpl;
import com.bytedance.ies.ugc.aweme.cube.impl.CubeServiceImpl;
import com.bytedance.ies.ugc.aweme.cube.precreate.model.PoiLynxKitDelegateModel;
import com.bytedance.ies.ugc.aweme.cube.preload.LynxTemplatePreLoader;
import com.bytedance.ies.ugc.aweme.cube.preload.Type;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.json.JSONException;

/* loaded from: classes26.dex */
public final class Cube {
    public static final ConcurrentHashSet<ICubeGlobalListener> LIZ = new ConcurrentHashSet<>();
    public static InterfaceC1523450pdc LIZIZ;

    static {
        CubeServiceImpl.createICubeServicebyMonsterPlugin(false).onCubeInit();
    }

    public static void LJIIIZ(String urlKey) {
        Intrinsics.checkNotNullParameter(urlKey, "urlKey");
        Keva keva = C1521570paa.LIZ;
        ((ArrayList) C1521570paa.LIZJ).add(urlKey);
    }

    public static void LJIIL(IPoiLynxKitDelegate iPoiLynxKitDelegate) {
        if (iPoiLynxKitDelegate != null) {
            if (C1007370cDE.LIZIZ()) {
                iPoiLynxKitDelegate.destroy();
            } else {
                BuildersKt__Builders_commonKt.launch$default(C0M06.LIZIZ, null, null, new CubeDelegateManager$release$7(iPoiLynxKitDelegate, null), 3, null);
            }
        }
    }

    public static DecodeInfo LJFF(String url) {
        String channel;
        ILynxTemplateDecodeService iLynxTemplateDecodeServiceLIZ;
        Intrinsics.checkNotNullParameter(url, "url");
        C1GFB.LIZ.getClass();
        GeckoInfo geckoInfo = GeckoInfo.Companion.parse(url);
        String bundle = null;
        if (geckoInfo != null) {
            channel = geckoInfo.getChannel();
            bundle = geckoInfo.getBundle();
        } else {
            channel = null;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILynxTemplateDecodeService.class, false);
        if (serviceFromMap != null) {
            iLynxTemplateDecodeServiceLIZ = (ILynxTemplateDecodeService) serviceFromMap;
        } else {
            iLynxTemplateDecodeServiceLIZ = LynxTemplateDecodeImpl.LIZ();
        }
        return iLynxTemplateDecodeServiceLIZ.getTemplateBundleByUrl(channel, bundle);
    }

    public static void LJIIJ(CubeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        int iLIZJ = C2333151GEk.LIZJ(config);
        List<Job> listRemove = CubeDelegateManager.LJFF.remove(Integer.valueOf(iLIZJ));
        if (listRemove != null) {
            for (Job job : listRemove) {
                if (job != null && job.isActive()) {
                    job.cancel((CancellationException) null);
                }
            }
        }
        if (C1007370cDE.LIZIZ()) {
            List<IPoiLynxKitDelegate> listRemove2 = CubeDelegateManager.LIZJ.remove(Integer.valueOf(iLIZJ));
            if (listRemove2 != null) {
                Iterator<T> it = listRemove2.iterator();
                while (it.hasNext()) {
                    ((IPoiLynxKitDelegate) it.next()).destroy();
                }
                return;
            }
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(C0M06.LIZIZ, null, null, new CubeDelegateManager$release$6(iLIZJ, null), 3, null);
    }

    public static void LJIIJJI(CubeCacheKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        List<Job> listRemove = CubeDelegateManager.LJ.remove(key);
        if (listRemove != null) {
            for (Job job : listRemove) {
                if (job != null && job.isActive()) {
                    job.cancel((CancellationException) null);
                }
            }
        }
        List<PoiLynxKitDelegateModel> listRemove2 = CubeDelegateManager.LIZIZ.remove(key);
        if (listRemove2 != null) {
            Iterator<T> it = listRemove2.iterator();
            while (it.hasNext()) {
                BuildersKt__Builders_commonKt.launch$default(C0M06.LIZIZ, null, null, new CubeDelegateManager$release$2$1((PoiLynxKitDelegateModel) it.next(), null), 3, null);
            }
        }
        List<PoiLynxKitDelegateModel> listRemove3 = CubeDelegateManager.LIZLLL.remove(key);
        if (listRemove3 != null) {
            Iterator<T> it2 = listRemove3.iterator();
            while (it2.hasNext()) {
                BuildersKt__Builders_commonKt.launch$default(C0M06.LIZIZ, null, null, new CubeDelegateManager$release$3$1((PoiLynxKitDelegateModel) it2.next(), null), 3, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007f A[Catch: all -> 0x00a8, TryCatch #0 {all -> 0x00a8, blocks: (B:3:0x0017, B:5:0x002b, B:6:0x0044, B:8:0x004b, B:10:0x0051, B:11:0x0055, B:19:0x0071, B:21:0x007f, B:28:0x0091, B:31:0x0099, B:30:0x0097, B:16:0x005e, B:18:0x006d), top: B:42:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d2 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate LIZLLL(com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig r17, com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel r18, long r19) {
        /*
            java.lang.String r0 = "config"
            r11 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.bytedance.ies.ugc.aweme.cube.OperationType r2 = com.bytedance.ies.ugc.aweme.cube.OperationType.OPERATION_GET_DELEGATE
            java.lang.String r0 = "operation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            long r9 = java.lang.System.currentTimeMillis()
            int r4 = X.C2333151GEk.LIZJ(r11)
            r8 = 0
            r12 = r18
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: java.lang.Throwable -> La8
            r3.<init>()     // Catch: java.lang.Throwable -> La8
            kotlin.jvm.internal.ALambdaS227S0300000_4 r1 = new kotlin.jvm.internal.ALambdaS227S0300000_4     // Catch: java.lang.Throwable -> La8
            r0 = 7
            r1.<init>(r11, r12, r3, r0)     // Catch: java.lang.Throwable -> La8
            com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate r2 = com.bytedance.ies.ugc.aweme.cube.CubeDelegateManager.LJFF(r4, r12, r11, r2, r1)     // Catch: java.lang.Throwable -> La8
            r7 = 1
            if (r2 == 0) goto L5c
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> r6 = X.C2333101GEf.LIZLLL     // Catch: java.lang.Throwable -> La8
            com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext r0 = r2.getCubeContext()     // Catch: java.lang.Throwable -> La8
            java.lang.String r5 = r0.LJIILL     // Catch: java.lang.Throwable -> La8
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> La8
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> La8
            r6.put(r5, r0)     // Catch: java.lang.Throwable -> La8
            com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext r0 = r2.getCubeContext()     // Catch: java.lang.Throwable -> La8
            r0.LJIIJ = r7     // Catch: java.lang.Throwable -> La8
        L44:
            long r15 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> La8
            long r15 = r15 - r9
            if (r2 == 0) goto L5a
            com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext r0 = r2.getCubeContext()     // Catch: java.lang.Throwable -> La8
            if (r0 == 0) goto L5a
            com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus r1 = r0.LIZ()     // Catch: java.lang.Throwable -> La8
        L55:
            com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus r0 = com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus.SUCCESS     // Catch: java.lang.Throwable -> La8
            if (r1 != r0) goto L5e
            goto L87
        L5a:
            r1 = r8
            goto L55
        L5c:
            r2 = r8
            goto L44
        L5e:
            r14 = 0
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.util.List<com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate>> r1 = com.bytedance.ies.ugc.aweme.cube.CubeDelegateManager.LIZJ     // Catch: java.lang.Throwable -> La8
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> La8
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> La8
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> La8
            if (r0 == 0) goto L88
            boolean r13 = kotlin.collections.CollectionsKt.contains(r0, r2)     // Catch: java.lang.Throwable -> La8
        L71:
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.util.List<com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate>> r1 = com.bytedance.ies.ugc.aweme.cube.CubeDelegateManager.LIZJ     // Catch: java.lang.Throwable -> La8
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> La8
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> La8
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> La8
            if (r0 == 0) goto L8a
            java.util.Collection r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableCollection(r0)     // Catch: java.lang.Throwable -> La8
            r0.remove(r2)     // Catch: java.lang.Throwable -> La8
            goto L8a
        L87:
            r14 = 1
        L88:
            r13 = 0
            goto L71
        L8a:
            if (r2 == 0) goto L8e
            r10 = 1
            goto L91
        L8e:
            r10 = 0
        L8f:
            r1 = r8
            goto L99
        L91:
            com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext r0 = r2.getCubeContext()     // Catch: java.lang.Throwable -> La8
            if (r0 == 0) goto L8f
            java.lang.String r1 = r0.LJIILL     // Catch: java.lang.Throwable -> La8
        L99:
            T r0 = r3.element     // Catch: java.lang.Throwable -> La8
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch: java.lang.Throwable -> La8
            r17 = r1
            r18 = r0
            com.bytedance.ies.ugc.aweme.cube.CubeDelegateManager.LJIIJ(r10, r11, r12, r13, r14, r15, r17, r18)     // Catch: java.lang.Throwable -> La8
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> La8
            goto Lbb
        La8:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.u.aw.cu.cub2"
            java.lang.String r2 = "getDelegate$cube_base_release"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        Lbb:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto Lc2
            r2 = r8
        Lc2:
            com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate r2 = (com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate) r2
            if (r2 == 0) goto Ld2
            kotlin.jvm.internal.ALambdaS57S0100100_31 r1 = new kotlin.jvm.internal.ALambdaS57S0100100_31
            r0 = 1
            r3 = r19
            r1.<init>(r3, r12, r0)
            X.C1534110puo.LIZ(r2, r1)
            return r2
        Ld2:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.cube.Cube.LIZLLL(com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig, com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel, long):com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate");
    }

    public static void LJII(String timing, List templates, boolean z, Type dynamic) {
        Intrinsics.checkNotNullParameter(timing, "timing");
        Intrinsics.checkNotNullParameter(templates, "templates");
        Intrinsics.checkNotNullParameter(dynamic, "dynamic");
        LynxTemplatePreLoader.LIZLLL(timing, templates, z, dynamic, 0L);
    }

    public static void LIZ(String str, Map map, Integer num, int i) {
        if (num != null) {
            if (num.intValue() == 0) {
                Keva keva = C1521570paa.LIZ;
                if (str != null) {
                    C1GFB.LIZ.getClass();
                    String strLJII = C1GFB.LJII(str);
                    if (CollectionsKt___CollectionsKt.contains(C1521570paa.LIZJ, strLJII)) {
                        C1521570paa.LIZ.storeString(strLJII, GsonProtectorUtils.toJson(C1521570paa.LIZIZ, map));
                        return;
                    }
                    return;
                }
                return;
            }
            if (num.intValue() != 1) {
                return;
            }
            Keva keva2 = C1521570paa.LIZ;
            if (str == null) {
                return;
            }
            C1GFB.LIZ.getClass();
            String strLJII2 = C1GFB.LJII(str);
            if (!CollectionsKt___CollectionsKt.contains(C1521570paa.LIZJ, strLJII2)) {
                return;
            }
            LruCache<String, String> lruCache = C1521570paa.LIZLLL;
            if (lruCache == null) {
                if (i <= 0) {
                    i = 20;
                }
                C1521570paa.LIZLLL = new LruCache<>(i);
                return;
            }
            lruCache.put(strLJII2, GsonProtectorUtils.toJson(C1521570paa.LIZIZ, map));
        }
    }

    public static void LJIIIIZZ(Map cardInfo, CubeConfig config, CubeCreateThreadStrategy createThreadStrategy, CubeCreateThreadStrategy loadThreadStrategy, Function2 function2) throws JSONException {
        CoroutineDispatcher coroutineDispatcher;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(createThreadStrategy, "createThreadStrategy");
        Intrinsics.checkNotNullParameter(loadThreadStrategy, "loadThreadStrategy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        CoroutineDispatcher coroutineDispatcherLIZ = C2333151GEk.LIZ(createThreadStrategy);
        CoroutineScope coroutineScopeLIZ = C0M06.LIZ(coroutineDispatcherLIZ);
        if (cardInfo.isEmpty()) {
            int iLIZJ = C2333151GEk.LIZJ(config);
            CubeDelegateManager.LJI(iLIZJ);
            CubeDelegateManager.LJIIJJI(iLIZJ, 0, config, coroutineScopeLIZ, new ALambdaS496S0200000_23(function2, (Function2<? super CubeConfig, ? super Throwable, Unit>) config, (CubeConfig) 2));
            return;
        }
        CoroutineDispatcher coroutineDispatcherLIZ2 = C2333151GEk.LIZ(loadThreadStrategy);
        for (Map.Entry entry : ((LinkedHashMap) cardInfo).entrySet()) {
            C1905260zZR c1905260zZR = (C1905260zZR) entry.getKey();
            String str = c1905260zZR.LIZ;
            if (str != null && str.length() != 0) {
                C1GFB.LIZ.getClass();
                CubeConfig cubeConfigLJIIJJI = C1GFB.LJIIJJI(C1GFB.LJIIL(str), config);
                int iLIZJ2 = C2333151GEk.LIZJ(cubeConfigLJIIJJI);
                CubeDelegateManager.LJI(iLIZJ2);
                Map map = (Map) entry.getValue();
                if (Intrinsics.areEqual(coroutineDispatcherLIZ2, coroutineDispatcherLIZ)) {
                    coroutineDispatcher = null;
                } else {
                    coroutineDispatcher = coroutineDispatcherLIZ2;
                }
                List<Job> list = CubeDelegateManager.LJFF.get(Integer.valueOf(iLIZJ2));
                if (list != null) {
                    list.add(BuildersKt__Builders_commonKt.launch$default(coroutineScopeLIZ, null, null, new CubeDelegateManager$startPreloadV2$1(c1905260zZR, iLIZJ2, cubeConfigLJIIJJI, function2, coroutineDispatcher, map, jCurrentTimeMillis, null), 3, null));
                    coroutineScopeLIZ = coroutineScopeLIZ;
                }
            }
        }
    }

    public static void LIZJ(String url, boolean z, FileLoadOptions fileLoadOptions, TemplateBundleBuildOptions templateBundleBuildOptions, boolean z2, int i) {
        ILynxTemplateDecodeService iLynxTemplateDecodeServiceLIZ;
        boolean z3 = z2;
        TemplateBundleBuildOptions templateBundleBuildOptions2 = templateBundleBuildOptions;
        FileLoadOptions fileLoadOptions2 = fileLoadOptions;
        if ((i & 8) != 0) {
            fileLoadOptions2 = new FileLoadOptions(false, false);
        }
        if ((i & 16) != 0) {
            templateBundleBuildOptions2 = null;
        }
        if ((i & 32) != 0) {
            z3 = false;
        }
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fileLoadOptions2, "fileLoadOptions");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILynxTemplateDecodeService.class, false);
        if (serviceFromMap != null) {
            iLynxTemplateDecodeServiceLIZ = (ILynxTemplateDecodeService) serviceFromMap;
        } else {
            iLynxTemplateDecodeServiceLIZ = LynxTemplateDecodeImpl.LIZ();
        }
        iLynxTemplateDecodeServiceLIZ.cacheTemplateBundleByUrl(url, z, null, fileLoadOptions2, templateBundleBuildOptions2, z3);
    }

    public static void LJI(List schemas, CubeConfig config, CubeCreateThreadStrategy createThreadStrategy, CubeCreateThreadStrategy loadThreadStrategy, Function2 function2, boolean z) {
        Intrinsics.checkNotNullParameter(schemas, "schemas");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(createThreadStrategy, "createThreadStrategy");
        Intrinsics.checkNotNullParameter(loadThreadStrategy, "loadThreadStrategy");
        CubeDelegateManager.LIZ.LIZJ(config, 0, schemas, createThreadStrategy, loadThreadStrategy, function2, z);
    }
}
