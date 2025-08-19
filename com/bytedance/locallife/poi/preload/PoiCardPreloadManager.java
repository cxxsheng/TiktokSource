package com.bytedance.locallife.poi.preload;

import X.C028N;
import X.C1276160jCl;
import X.C1902850zVY;
import X.C1905160zZH;
import X.C1905170zZI;
import X.C1909630zgU;
import X.C1915200zpT;
import android.app.Activity;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.config.ApplicableScene;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.CubeCreateThreadStrategy;
import com.bytedance.locallife.cube.api.config.LynxLoadConfig;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.poi.experiment.PoiLynxPreloadOptimizeExperiment;
import com.bytedance.locallife.poi.experiment.PoiPreloadExperimentV2;
import com.bytedance.locallife.poi.settings.IPoiSetting;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.poi.perf.PoiLynxPreloadRule;
import com.ss.android.ugc.aweme.poi.perf.PoiLynxPreloadUrlConfig;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiCardPreloadManager {
    public final ApplicableScene LIZ;
    public final String LIZIZ;
    public volatile CubeConfig LIZJ;
    public final C1276160jCl<CubeConfig> LIZLLL;

    public final void LJI() {
        Iterator<CubeConfig> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            CubeConfig next = it.next();
            if (next != null) {
                C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
                Cube.LJIIJ(next);
            }
        }
    }

    public PoiCardPreloadManager(ApplicableScene preloadScene, String str) {
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        this.LIZ = preloadScene;
        this.LIZIZ = str;
        this.LIZLLL = new C1276160jCl<>();
    }

    public final void LIZIZ(Activity activity, String str) {
        Map<String, String> mapMapOf;
        if (this.LIZJ == null) {
            this.LIZJ = C1915200zpT.LIZ(activity, this.LIZIZ, C1909630zgU.LIZIZ());
            this.LIZLLL.add(this.LIZJ);
            CubeConfig cubeConfig = this.LIZJ;
            if (cubeConfig != null) {
                LynxLoadConfig lynxLoadConfig = cubeConfig.getLynxLoadConfig();
                if (str != null) {
                    mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_biz_code", str));
                } else {
                    mapMapOf = null;
                }
                lynxLoadConfig.setMonitorContext(mapMapOf);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.List] */
    public final Pair<C1902850zVY, List<C1905160zZH>> LIZ(String bizCode, String str) {
        List listLIZ;
        ArrayList<PoiLynxPreloadRule> arrayListEmptyList;
        ArrayList arrayList;
        List<String> arrayList2;
        ArrayList arrayList3;
        List<String> arrayList4;
        if (bizCode == null || bizCode.length() == 0) {
            bizCode = "default";
        }
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("poi_lynx_preload_");
        sb.append("poi_detail_ng");
        sb.append('_');
        sb.append(bizCode);
        String strRelease = StringBuilderCache.release(sb);
        Map<String, List<PoiLynxPreloadRule>> map = PoiPreloadExperimentV2.LIZ;
        if (map.containsKey(strRelease)) {
            ?? r6 = (List) ((LinkedHashMap) map).get(strRelease);
            arrayListEmptyList = r6;
            if (r6 == 0) {
                arrayListEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        } else {
            ArrayList arrayList5 = new ArrayList();
            List listLIZ2 = PoiPreloadExperimentV2.LIZ(strRelease, PoiPreloadExperimentV2.Type.LIBRA);
            if (listLIZ2 != null) {
                arrayList5.addAll(listLIZ2);
            }
            if (arrayList5.isEmpty() && (listLIZ = PoiPreloadExperimentV2.LIZ(strRelease, PoiPreloadExperimentV2.Type.SETTINGS)) != null) {
                arrayList5.addAll(listLIZ);
            }
            map.put(strRelease, arrayList5);
            arrayListEmptyList = arrayList5;
        }
        if (arrayListEmptyList.isEmpty()) {
            PoiSetting poiSettingLIZ = IPoiSetting.LIZ();
            if (poiSettingLIZ == null || (arrayList4 = poiSettingLIZ.LJJIZ()) == null) {
                arrayList4 = new ArrayList<>();
            }
            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                arrayList6.add(new PoiLynxPreloadUrlConfig((String) it.next(), 0, 0, null, false));
            }
            poiLynxPreloadRule = new PoiLynxPreloadRule(null, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList6), 4, false);
        } else if (str != null) {
            for (PoiLynxPreloadRule poiLynxPreloadRule : arrayListEmptyList) {
                String strLIZJ = poiLynxPreloadRule.LIZJ();
                if (strLIZJ != null && strLIZJ.length() != 0 && Pattern.matches(strLIZJ, str)) {
                    break;
                }
            }
            poiLynxPreloadRule = (PoiLynxPreloadRule) CollectionsKt___CollectionsKt.last((List) arrayListEmptyList);
        } else {
            poiLynxPreloadRule = (PoiLynxPreloadRule) CollectionsKt___CollectionsKt.last((List) arrayListEmptyList);
        }
        int iIntValue = ((Number) PoiLynxPreloadOptimizeExperiment.LIZ.getValue()).intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    return new Pair<>(new C1902850zVY(0, 2), new ArrayList());
                }
                if (poiLynxPreloadRule != null) {
                    C1902850zVY c1902850zVY = new C1902850zVY(poiLynxPreloadRule.LIZIZ(), poiLynxPreloadRule.LIZ());
                    List<PoiLynxPreloadUrlConfig> listLIZLLL = poiLynxPreloadRule.LIZLLL();
                    if (listLIZLLL != null) {
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj : listLIZLLL) {
                            PoiLynxPreloadUrlConfig poiLynxPreloadUrlConfig = (PoiLynxPreloadUrlConfig) obj;
                            if (this.LIZ.getValue() == poiLynxPreloadUrlConfig.LIZ() || poiLynxPreloadUrlConfig.LIZ() == ApplicableScene.ALL.getValue()) {
                                arrayList7.add(obj);
                            }
                        }
                        arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList7, 10));
                        Iterator it2 = arrayList7.iterator();
                        while (it2.hasNext()) {
                            PoiLynxPreloadUrlConfig poiLynxPreloadUrlConfig2 = (PoiLynxPreloadUrlConfig) it2.next();
                            arrayList3.add(new C1905160zZH(poiLynxPreloadUrlConfig2.LJ(), poiLynxPreloadUrlConfig2.LIZLLL(), poiLynxPreloadUrlConfig2.LIZIZ(), poiLynxPreloadUrlConfig2.LIZJ()));
                        }
                    } else {
                        arrayList3 = new ArrayList();
                    }
                    return new Pair<>(c1902850zVY, arrayList3);
                }
                return new Pair<>(new C1902850zVY(0, 2), new ArrayList());
            }
            C1902850zVY c1902850zVY2 = new C1902850zVY(3, 2);
            if (this.LIZ == ApplicableScene.INPAGE_PRELOAD) {
                PoiSetting poiSettingLIZ2 = IPoiSetting.LIZ();
                if (poiSettingLIZ2 == null || (arrayList2 = poiSettingLIZ2.LJJIZ()) == null) {
                    arrayList2 = new ArrayList<>();
                }
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    arrayList.add(new C1905160zZH((String) it3.next(), 0, 14));
                }
            } else {
                arrayList = new ArrayList();
            }
            return new Pair<>(c1902850zVY2, arrayList);
        }
        if (poiLynxPreloadRule != null) {
            return new Pair<>(new C1902850zVY(poiLynxPreloadRule.LIZIZ(), poiLynxPreloadRule.LIZ()), new ArrayList());
        }
        return new Pair<>(new C1902850zVY(0, 2), new ArrayList());
    }

    @Deprecated(message = "实验中，后续替换成 preloadCardWithoutDataSupportInterrupt ")
    public final void LJ(Activity activity, String str, String str2) {
        if (HostServiceUtilsKt.LJJIZ().LIZLLL()) {
            return;
        }
        Pair<C1902850zVY, List<C1905160zZH>> pairLIZ = LIZ(str, str2);
        int i = pairLIZ.getFirst().LIZ;
        int i2 = 0;
        for (C1905160zZH c1905160zZH : pairLIZ.getSecond()) {
            CubeCreateThreadStrategy cubeCreateThreadStrategy = CubeCreateThreadStrategy.ON_CALLER_THREAD;
            if (c1905160zZH.LIZJ) {
                cubeCreateThreadStrategy = CubeCreateThreadStrategy.ON_IO_THREAD;
            }
            if (LJFF(activity, str, c1905160zZH, cubeCreateThreadStrategy, cubeCreateThreadStrategy)) {
                i2++;
            }
        }
        CubeCreateThreadStrategy cubeCreateThreadStrategy2 = CubeCreateThreadStrategy.ON_CALLER_THREAD;
        if (pairLIZ.getFirst().LIZIZ) {
            cubeCreateThreadStrategy2 = CubeCreateThreadStrategy.ON_IO_THREAD;
        }
        LIZJ(activity, str, i - i2, cubeCreateThreadStrategy2, null);
    }

    public final boolean LIZLLL(Activity activity, C1905160zZH urlConfig, String str, Map<String, Object> map) {
        CubeConfig cubeConfig;
        Intrinsics.checkNotNullParameter(urlConfig, "urlConfig");
        if (activity != null && !activity.isDestroyed() && !activity.isFinishing() && C1905170zZI.LIZ()) {
            LIZIZ(activity, str);
            if (C028N.LIZ(urlConfig.LIZ) && (cubeConfig = this.LIZJ) != null) {
                C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(urlConfig, map));
                CubeCreateThreadStrategy cubeCreateThreadStrategy = CubeCreateThreadStrategy.ON_IO_THREAD;
                Cube.LJIIIIZZ(mapMutableMapOf, cubeConfig, cubeCreateThreadStrategy, cubeCreateThreadStrategy, new ALambdaS974S0100000_37(this, 14));
                return true;
            }
        }
        return false;
    }

    public final void LIZJ(Activity activity, String str, int i, CubeCreateThreadStrategy createThreadStrategy, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(createThreadStrategy, "createThreadStrategy");
        if (activity != null && !activity.isDestroyed() && !activity.isFinishing() && i > 0 && C1905170zZI.LIZ()) {
            LIZIZ(activity, str);
            CubeConfig cubeConfig = this.LIZJ;
            if (cubeConfig != null) {
                Cube.LJI(cubeConfig, i, createThreadStrategy, null, function0, 8);
            }
        }
    }

    public final boolean LJFF(Activity activity, String str, C1905160zZH urlConfig, CubeCreateThreadStrategy createThreadStrategy, CubeCreateThreadStrategy loadThreadStrategy) {
        CubeConfig cubeConfig;
        Intrinsics.checkNotNullParameter(urlConfig, "urlConfig");
        Intrinsics.checkNotNullParameter(createThreadStrategy, "createThreadStrategy");
        Intrinsics.checkNotNullParameter(loadThreadStrategy, "loadThreadStrategy");
        if (activity != null && !activity.isDestroyed() && !activity.isFinishing() && C1905170zZI.LIZ()) {
            LIZIZ(activity, str);
            if (C028N.LIZ(urlConfig.LIZ) && (cubeConfig = this.LIZJ) != null) {
                C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
                Cube.LJIIIIZZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(urlConfig, null)), cubeConfig, createThreadStrategy, loadThreadStrategy, new ALambdaS974S0100000_37(this, 15));
                return true;
            }
        }
        return false;
    }
}
