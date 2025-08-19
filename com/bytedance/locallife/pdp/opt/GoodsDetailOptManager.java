package com.bytedance.locallife.pdp.opt;

import X.C028M;
import X.C1276160jCl;
import X.C1534220puz;
import X.C1539820q41;
import X.C16P5;
import X.C16PI;
import X.C16PK;
import X.C1905160zZH;
import X.C1907370zcq;
import X.C1915410zpo;
import X.C965390b7W;
import X.C966890b9w;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.CubeCreateThreadStrategy;
import com.bytedance.locallife.cube.api.config.CubeInitConfig;
import com.bytedance.locallife.cube.api.config.LoadType;
import com.bytedance.locallife.cube.api.config.LynxInitConfig;
import com.bytedance.locallife.cube.api.config.LynxLoadConfig;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS79S0301000_23;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GoodsDetailOptManager {
    public static final GoodsDetailOptManager LIZ = new GoodsDetailOptManager();
    public static final int LIZIZ;
    public static final TransmitHandler LIZJ;
    public static final C1907370zcq LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;

    public static C1534220puz LIZLLL() {
        return (C1534220puz) LJ.getValue();
    }

    public static boolean LJI() {
        return ((Boolean) LJFF.getValue()).booleanValue();
    }

    static {
        int iIntValue;
        Integer numLJJJJI;
        C16PI c16pi = C16PK.LIZ;
        if (c16pi != null && (numLJJJJI = c16pi.LJJJJI()) != null) {
            iIntValue = numLJJJJI.intValue();
        } else {
            iIntValue = 6;
        }
        LIZIZ = iIntValue;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GoodsDetailOptManager_<clinit>_mainHandler");
        LIZJ = transmitHandler;
        LIZLLL = new C1907370zcq();
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(255));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(198));
    }

    public static boolean LJII(String str) {
        C966890b9w c966890b9wLJJIJIIJIL;
        String[] strArrLIZ;
        C16PI c16pi = C16PK.LIZ;
        if (c16pi != null && (c966890b9wLJJIJIIJIL = c16pi.LJJIJIIJIL()) != null && (strArrLIZ = c966890b9wLJJIJIIJIL.LIZ()) != null) {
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
            List<String> list = C028M.LIZ;
            return C028M.LIZ(str2, MapsKt__MapsKt.mapOf(TuplesKt.to("biz_code", str), TuplesKt.to("life_biz_code", str)));
        }
        return str2;
    }

    public static CubeConfig LIZIZ(Activity activity, C16P5 lynxLoadConfig, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lynxLoadConfig, "lynxLoadConfig");
        return LIZJ(activity, "cube_goods_detail", lynxLoadConfig, z);
    }

    public static CubeConfig LJ(FragmentActivity activity, C16P5 lynxLoadConfig, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lynxLoadConfig, "lynxLoadConfig");
        return LIZJ(activity, "cube_goods_detail_waterfall_flow_key", new C16P5(lynxLoadConfig.LIZ(), lynxLoadConfig.LIZLLL(), Integer.valueOf(ThreadStrategyForRendering.ALL_ON_UI.id()), lynxLoadConfig.LIZIZ(), Boolean.FALSE), z);
    }

    public static CubeConfig LJFF(Activity activity, String str, C16P5 c16p5) {
        int iLJJJIL;
        String str2;
        CubeConfig cubeConfig = new CubeConfig(activity, str, new CubeInitConfig(null, null), new LynxInitConfig(null, null, null, null, false, false, null, false, false, null, false, false, C1539820q41.LIZIZ(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
        CubeInitConfig cubeInitConfig = cubeConfig.getCubeInitConfig();
        cubeInitConfig.setEnterFrom("goods_detail");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append(UUID.randomUUID());
        cubeInitConfig.setIdentifierId(StringBuilderCache.release(sb));
        LynxInitConfig lynxInitConfig = cubeConfig.getLynxInitConfig();
        lynxInitConfig.setFontScale(Float.valueOf(1.0f));
        Integer numLIZJ = c16p5.LIZJ();
        if (numLIZJ != null) {
            lynxInitConfig.setThreadStrategy(numLIZJ.intValue());
        }
        C16PI c16pi = C16PK.LIZ;
        if (c16pi != null) {
            iLJJJIL = c16pi.LJJJIL();
        } else {
            iLJJJIL = 0;
        }
        if ((iLJJJIL & 4) != 0) {
            str2 = "poi_all_default_lynx_group";
        } else {
            str2 = "poi_goods_detail_lynx_group";
        }
        lynxInitConfig.setGroupName(str2);
        lynxInitConfig.setShareGroup(true);
        C1915410zpo.LIZIZ(cubeConfig, new ALambdaS921S0100000_37(c16p5, 261));
        return cubeConfig;
    }

    public static CubeConfig LIZJ(Activity activity, String str, C16P5 c16p5, boolean z) {
        CubeConfig cubeConfig;
        if (z) {
            return LJFF(activity, str, c16p5);
        }
        String name = activity.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "activity::class.java.name");
        if (LJII(name)) {
            return LJFF(activity, str, c16p5);
        }
        synchronized (LIZLLL()) {
            Map<String, CubeConfig> map = LIZLLL().get(activity.toString());
            if (map != null && (cubeConfig = map.get(str)) != null) {
                map.remove(str);
                return cubeConfig;
            }
            return LJFF(activity, str, c16p5);
        }
    }

    public static void LJIIIZ(Activity activity, String str, C16P5 lynxLoadConfig, List list, List list2) {
        Intrinsics.checkNotNullParameter(lynxLoadConfig, "lynxLoadConfig");
        if (activity == null) {
            return;
        }
        String name = activity.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "activity::class.java.name");
        if (LJII(name)) {
            return;
        }
        String string = activity.toString();
        synchronized (LIZLLL()) {
            Map<String, CubeConfig> map = LIZLLL().get(string);
            if (map != null && map.get("cube_goods_detail") != null) {
                return;
            }
            CubeConfig cubeConfigLIZIZ = LIZIZ(activity, lynxLoadConfig, false);
            C1534220puz c1534220puzLIZLLL = LIZLLL();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("cube_goods_detail", cubeConfigLIZIZ);
            c1534220puzLIZLLL.put(string, linkedHashMap);
            int i = LIZIZ;
            LoadType loadType = LoadType.OLD_PRELOAD_WITH_DATA;
            C1907370zcq c1907370zcq = LIZLLL;
            LJIIIIZZ(i, cubeConfigLIZIZ, str, list, list2, new ALambdaS79S0301000_23(c1907370zcq, activity, i, loadType, 0), new ALambdaS79S0301000_23(c1907370zcq, activity, i, LoadType.NEW_PRELOAD_WITH_DATA, 0));
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(string);
            sb.append("] Cube预创建，提供给商详页面展现时使用 [");
            sb.append(ThreadMethodProxy.currentThread());
            sb.append(']');
            StringBuilderCache.release(sb);
        }
    }

    public static void LJIIIIZZ(int i, CubeConfig config, String str, List list, List list2, Function2 onCompletion, Function2 v2OnCompletion) {
        ArrayList arrayList;
        int size = i;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(onCompletion, "onCompletion");
        Intrinsics.checkNotNullParameter(v2OnCompletion, "v2OnCompletion");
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
        HostServiceUtilsKt.LJIL().LIZIZ(config.getLynxInitConfig());
        LynxLoadConfig lynxLoadConfig = config.getLynxLoadConfig();
        if (str != null) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_biz_code", str));
        }
        lynxLoadConfig.setMonitorContext(mapMapOf);
        if (arrayList != null && !arrayList.isEmpty()) {
            C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
            CubeCreateThreadStrategy cubeCreateThreadStrategy = CubeCreateThreadStrategy.ON_IO_THREAD;
            Cube.LJII(arrayList, config, cubeCreateThreadStrategy, cubeCreateThreadStrategy, onCompletion, LJI());
            size -= arrayList.size();
        }
        if (list2 != null && (!list2.isEmpty())) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                C965390b7W c965390b7W = (C965390b7W) it2.next();
                linkedHashMap.put(new C1905160zZH(LIZ(str, c965390b7W.LIZ), LoadType.NEW_PRELOAD_WITH_DATA.ordinal(), 12), c965390b7W.LIZIZ);
            }
            C1276160jCl<ICubeGlobalListener> c1276160jCl2 = Cube.LIZ;
            CubeCreateThreadStrategy cubeCreateThreadStrategy2 = CubeCreateThreadStrategy.ON_IO_THREAD;
            Cube.LJIIIIZZ(linkedHashMap, config, cubeCreateThreadStrategy2, cubeCreateThreadStrategy2, v2OnCompletion);
            size -= list2.size();
        }
        if (size > 0) {
            C1276160jCl<ICubeGlobalListener> c1276160jCl3 = Cube.LIZ;
            Cube.LJI(config, size, CubeCreateThreadStrategy.ON_IO_THREAD, onCompletion, null, 16);
        }
    }
}
