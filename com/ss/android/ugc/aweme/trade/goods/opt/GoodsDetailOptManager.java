package com.ss.android.ugc.aweme.trade.goods.opt;

import X.C028L;
import X.C1009840cHD;
import X.C16P6;
import X.C16PI;
import X.C16PJ;
import X.C16R8;
import X.C1905260zZR;
import X.C1918060zu5;
import X.C605302Ho;
import X.C965400b7X;
import X.C966890b9w;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.CubeDelegateManager;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeCreateThreadStrategy;
import com.bytedance.ies.ugc.aweme.cube.api.config.LoadType;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.trade.goods.settings.GoodsOptVsync;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS79S0301000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GoodsDetailOptManager {
    public static final GoodsDetailOptManager LIZ = new GoodsDetailOptManager();
    public static final int LIZIZ;
    public static final TransmitHandler LIZJ;
    public static final C605302Ho LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;

    public static C1009840cHD LJ() {
        return (C1009840cHD) LJFF.getValue();
    }

    public static boolean LJII() {
        return ((Boolean) LJI.getValue()).booleanValue();
    }

    public static boolean LIZIZ() {
        boolean z = false;
        if (ABManager.getInstance().getIntValue(true, "goods_detail_preload_verify_ab", 31744, 0) == 1) {
            z = true;
        }
        return !z;
    }

    static {
        int iIntValue;
        Integer numLJJJJI;
        String[] strArr = C16PJ.LIZ;
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi != null && (numLJJJJI = c16pi.LJJJJI()) != null) {
            iIntValue = numLJJJJI.intValue();
        } else {
            iIntValue = 6;
        }
        LIZIZ = iIntValue;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GoodsDetailOptManager_<clinit>_mainHandler");
        LIZJ = transmitHandler;
        LIZLLL = new C605302Ho();
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(865));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(864));
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(363));
    }

    public static boolean LJIIIIZZ(String str) {
        String[] strArrLIZ;
        C966890b9w c966890b9wLJFF = C16PJ.LJFF();
        if (c966890b9wLJFF != null && (strArrLIZ = c966890b9wLJFF.LIZ()) != null) {
            int length = strArrLIZ.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str2 = strArrLIZ[i];
                if (Intrinsics.areEqual(str2, str)) {
                    if (str2 == null) {
                        break;
                    }
                    return false;
                }
                i++;
            }
        }
        return true;
    }

    public static String LIZ(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            List<String> list = C028L.LIZ;
            return C028L.LIZ(str2, MapsKt__MapsKt.mapOf(TuplesKt.to("biz_code", str), TuplesKt.to("life_biz_code", str)), null, 12);
        }
        return str2;
    }

    public static CubeConfig LIZJ(Activity activity, C16P6 lynxLoadConfig, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lynxLoadConfig, "lynxLoadConfig");
        return LIZLLL(activity, "cube_goods_detail", lynxLoadConfig, z);
    }

    public static CubeConfig LJFF(FragmentActivity activity, C16P6 lynxLoadConfig, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lynxLoadConfig, "lynxLoadConfig");
        return LIZLLL(activity, "cube_goods_detail_waterfall_flow_key", new C16P6(lynxLoadConfig.LIZ(), lynxLoadConfig.LIZLLL(), Integer.valueOf(ThreadStrategyForRendering.ALL_ON_UI.id()), lynxLoadConfig.LIZIZ(), Boolean.FALSE), z);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig LJI(android.app.Activity r5, java.lang.String r6, X.C16P6 r7) {
        /*
            int r0 = X.C1918040zu3.LIZ
            java.lang.Integer r4 = r7.LIZJ()
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            long r0 = java.lang.System.currentTimeMillis()
            r2.append(r0)
            java.util.UUID r0 = java.util.UUID.randomUUID()
            r2.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig r3 = X.C1918040zu3.LIZ(r5, r6)
            com.bytedance.ies.ugc.aweme.cube.api.config.CubeInitConfig r1 = r3.getCubeInitConfig()
            java.lang.String r0 = "goods_detail"
            r1.setEnterFrom(r0)
            r1.setIdentifierId(r2)
            com.bytedance.ies.ugc.aweme.cube.api.config.LynxInitConfig r2 = r3.getLynxInitConfig()
            r0 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r2.setFontScale(r0)
            if (r4 == 0) goto L4c
            int r0 = r4.intValue()
            r2.setThreadStrategy(r0)
        L4c:
            com.ss.android.ugc.aweme.poi.service.IPoiService r0 = com.ss.android.ugc.aweme.poi.PoiServiceImpl.LLJJJJLIIL()
            if (r0 == 0) goto L6c
            boolean r0 = r0.LLILZLL()
            r1 = 1
            if (r0 != r1) goto L6c
            java.lang.String r0 = "poi_all_default_lynx_group"
        L5b:
            r2.setGroupName(r0)
            r2.setShareGroup(r1)
            kotlin.jvm.internal.ALambdaS921S0100000_37 r1 = new kotlin.jvm.internal.ALambdaS921S0100000_37
            r0 = 594(0x252, float:8.32E-43)
            r1.<init>(r7, r0)
            X.C1918060zu5.LIZIZ(r3, r1)
            return r3
        L6c:
            r1 = 0
            java.lang.String r0 = "poi_goods_detail_lynx_group"
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.opt.GoodsDetailOptManager.LJI(android.app.Activity, java.lang.String, X.16P6):com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig");
    }

    public static CubeConfig LIZLLL(Activity activity, String str, C16P6 c16p6, boolean z) {
        CubeConfig cubeConfig;
        if (z) {
            return LJI(activity, str, c16p6);
        }
        String name = activity.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (LJIIIIZZ(name)) {
            return LJI(activity, str, c16p6);
        }
        synchronized (LJ()) {
            Map<String, CubeConfig> map = LJ().get(activity.toString());
            if (map != null && (cubeConfig = map.get(str)) != null) {
                map.remove(str);
                return cubeConfig;
            }
            return LJI(activity, str, c16p6);
        }
    }

    public static void LJIIJ(Activity activity, String str, C16P6 lynxLoadConfig, List list, List list2) {
        Intrinsics.checkNotNullParameter(lynxLoadConfig, "lynxLoadConfig");
        if (!LIZIZ() || activity == null) {
            return;
        }
        String name = activity.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (LJIIIIZZ(name)) {
            return;
        }
        String string = activity.toString();
        synchronized (LJ()) {
            Map<String, CubeConfig> map = LJ().get(string);
            if (map != null && map.get("cube_goods_detail") != null) {
                return;
            }
            CubeConfig cubeConfigLIZJ = LIZJ(activity, lynxLoadConfig, false);
            C1009840cHD c1009840cHDLJ = LJ();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("cube_goods_detail", cubeConfigLIZJ);
            c1009840cHDLJ.put(string, linkedHashMap);
            if (GoodsOptVsync.LIZ(str)) {
                C1918060zu5.LIZIZ(cubeConfigLIZJ, AFLambdaS395S0000000_37.get$arr$(137));
            }
            int i = LIZIZ;
            LoadType loadType = LoadType.OLD_PRELOAD_WITH_DATA;
            C605302Ho c605302Ho = LIZLLL;
            LJIIIZ(i, cubeConfigLIZJ, str, list, list2, new ALambdaS79S0301000_23(c605302Ho, activity, i, loadType, 1), new ALambdaS79S0301000_23(c605302Ho, activity, i, LoadType.NEW_PRELOAD_WITH_DATA, 1));
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(string);
            sb.append("] Cube预创建，提供给商详页面展现时使用 [");
            sb.append(ThreadMethodProxy.currentThread());
            sb.append(']');
            StringBuilderCache.release(sb);
        }
    }

    public static void LJIIIZ(int i, CubeConfig config, String str, List list, List list2, Function2 onCompletion, Function2 v2OnCompletion) {
        ArrayList arrayList;
        int size = i;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(onCompletion, "onCompletion");
        Intrinsics.checkNotNullParameter(v2OnCompletion, "v2OnCompletion");
        if (!LIZIZ()) {
            return;
        }
        Map<String, String> mapMapOf = null;
        if (list != null) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strLIZ = LIZ(str, (String) it.next());
                if (strLIZ != null) {
                    arrayList.add(strLIZ);
                }
            }
        } else {
            arrayList = null;
        }
        C16R8.LIZ(config.getLynxInitConfig());
        LynxLoadConfig lynxLoadConfig = config.getLynxLoadConfig();
        if (str != null) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_biz_code", str));
        }
        lynxLoadConfig.setMonitorContext(mapMapOf);
        if (arrayList != null && !arrayList.isEmpty()) {
            ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
            CubeCreateThreadStrategy cubeCreateThreadStrategy = CubeCreateThreadStrategy.ON_IO_THREAD;
            Cube.LJI(arrayList, config, cubeCreateThreadStrategy, cubeCreateThreadStrategy, onCompletion, LJII());
            size -= arrayList.size();
        }
        if (list2 != null && (!list2.isEmpty())) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                C965400b7X c965400b7X = (C965400b7X) it2.next();
                linkedHashMap.put(new C1905260zZR(LIZ(str, c965400b7X.LIZ), LoadType.NEW_PRELOAD_WITH_DATA.ordinal()), c965400b7X.LIZIZ);
            }
            ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet2 = Cube.LIZ;
            CubeCreateThreadStrategy cubeCreateThreadStrategy2 = CubeCreateThreadStrategy.ON_IO_THREAD;
            Cube.LJIIIIZZ(linkedHashMap, config, cubeCreateThreadStrategy2, cubeCreateThreadStrategy2, v2OnCompletion);
            size -= list2.size();
        }
        if (size > 0) {
            ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet3 = Cube.LIZ;
            CubeCreateThreadStrategy createThreadStrategy = CubeCreateThreadStrategy.ON_IO_THREAD;
            Intrinsics.checkNotNullParameter(createThreadStrategy, "createThreadStrategy");
            CubeDelegateManager.LIZ.LIZJ(config, size, null, createThreadStrategy, createThreadStrategy, onCompletion, false);
        }
    }
}
