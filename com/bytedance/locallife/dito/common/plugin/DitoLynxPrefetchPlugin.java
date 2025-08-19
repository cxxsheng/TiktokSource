package com.bytedance.locallife.dito.common.plugin;

import X.C1276160jCl;
import X.C1539820q41;
import X.C1906380zbF;
import X.C1912220zkf;
import X.C1915010zpA;
import X.C1915040zpD;
import X.C1915060zpF;
import X.C1GFA;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.CubeCreateThreadStrategy;
import com.bytedance.locallife.cube.api.config.CubeInitConfig;
import com.bytedance.locallife.cube.api.config.LynxInitConfig;
import com.bytedance.locallife.cube.api.config.LynxLoadConfig;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.dito.common.settings.DitoCommonSetting;
import com.bytedance.locallife.dito.common.settings.DitoCommonSettings;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes32.dex */
public final class DitoLynxPrefetchPlugin extends AbsDitoLifeCyclePlugin {
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) throws JSONException {
        Map<String, List<C1915010zpA>> ditoLynxPrefetchConfig;
        List<C1915010zpA> list;
        int iIntValue;
        Map<String, String> mapMapOf;
        CubeConfig cubeConfig;
        C1915010zpA c1915010zpA;
        List<String> listLIZLLL;
        Integer numValueOf;
        List<String> listLIZLLL2;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        String str = LJI().d;
        DitoCommonSetting ditoCommonSetting = DitoCommonSettings.LIZ;
        if (str != null && (ditoLynxPrefetchConfig = DitoCommonSettings.LIZ().getDitoLynxPrefetchConfig()) != null && (list = ditoLynxPrefetchConfig.get(str)) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C1915040zpD c1915040zpD = null;
            for (C1915010zpA c1915010zpA2 : list) {
                String strLIZIZ = c1915010zpA2.LIZIZ();
                if (strLIZIZ != null) {
                    String scene = LJI().d;
                    FragmentActivity fragmentActivityRequireActivity = LJI().a.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "viewModel.fragment.requireActivity()");
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Uri uri = Uri.parse(strLIZIZ);
                    if (uri != null && Intrinsics.areEqual(uri.getScheme(), "cube") && Intrinsics.areEqual(uri.getHost(), "config")) {
                        C1GFA.LIZ.getClass();
                        CubeConfig cubeConfigLJIIJJI = C1GFA.LJIIJJI(C1GFA.LJIIL(strLIZIZ), new CubeConfig(fragmentActivityRequireActivity, scene, new CubeInitConfig(null, null), new LynxInitConfig(null, null, null, null, false, false, null, false, false, null, false, false, C1539820q41.LIZIZ(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false)));
                        if (cubeConfigLJIIJJI == null) {
                            cubeConfigLJIIJJI = new CubeConfig(fragmentActivityRequireActivity, scene, new CubeInitConfig(null, null), new LynxInitConfig(null, null, null, null, false, false, null, false, false, null, false, false, C1539820q41.LIZIZ(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
                        }
                        uri.getPath();
                        uri.getQuery();
                        c1915040zpD = new C1915040zpD(strLIZIZ, uri, cubeConfigLJIIJJI);
                        cubeConfig = c1915040zpD.LIZIZ;
                        if (cubeConfig == null) {
                        }
                    } else {
                        c1915040zpD = null;
                    }
                    FragmentActivity fragmentActivityRequireActivity2 = LJI().a.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "viewModel.fragment.requireActivity()");
                    cubeConfig = new CubeConfig(fragmentActivityRequireActivity2, LJI().d, new CubeInitConfig(null, null), new LynxInitConfig(null, null, null, null, false, false, null, false, false, null, false, false, C1539820q41.LIZIZ(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
                } else {
                    FragmentActivity fragmentActivityRequireActivity22 = LJI().a.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity22, "viewModel.fragment.requireActivity()");
                    cubeConfig = new CubeConfig(fragmentActivityRequireActivity22, LJI().d, new CubeInitConfig(null, null), new LynxInitConfig(null, null, null, null, false, false, null, false, false, null, false, false, C1539820q41.LIZIZ(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
                }
                if (linkedHashMap.containsKey(cubeConfig)) {
                    c1915010zpA = (C1915010zpA) linkedHashMap.get(cubeConfig);
                } else {
                    c1915010zpA = new C1915010zpA(null, 0, Boolean.TRUE, new ArrayList());
                    linkedHashMap.put(cubeConfig, c1915010zpA);
                }
                if (Intrinsics.areEqual(c1915010zpA2.LIZ(), Boolean.TRUE) && c1915040zpD != null) {
                    List<String> listLIZLLL3 = c1915010zpA2.LIZLLL();
                    if (listLIZLLL3 != null) {
                        Iterator<T> it = listLIZLLL3.iterator();
                        while (it.hasNext()) {
                            Uri.Builder builderBuildUpon = Uri.parse((String) it.next()).buildUpon();
                            Uri uri2 = c1915040zpD.LIZ;
                            Set<String> queryParameterNames = uri2.getQueryParameterNames();
                            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "configSchemaUri.queryParameterNames");
                            for (String str2 : queryParameterNames) {
                                builderBuildUpon.appendQueryParameter(str2, uri2.getQueryParameter(str2));
                            }
                            if (c1915010zpA != null && (listLIZLLL2 = c1915010zpA.LIZLLL()) != null) {
                                String string = builderBuildUpon.build().toString();
                                Intrinsics.checkNotNullExpressionValue(string, "realSchemaBuilder.build().toString()");
                                listLIZLLL2.add(string);
                            }
                        }
                    }
                } else {
                    List<String> listLIZLLL4 = c1915010zpA2.LIZLLL();
                    if (listLIZLLL4 != null && c1915010zpA != null && (listLIZLLL = c1915010zpA.LIZLLL()) != null) {
                        listLIZLLL.addAll(listLIZLLL4);
                    }
                }
                Integer numLIZJ = c1915010zpA2.LIZJ();
                if (numLIZJ != null) {
                    int iIntValue2 = numLIZJ.intValue();
                    if (c1915010zpA != null) {
                        Integer numLIZJ2 = c1915010zpA.LIZJ();
                        if (numLIZJ2 != null) {
                            numValueOf = Integer.valueOf(numLIZJ2.intValue() + iIntValue2);
                        } else {
                            numValueOf = null;
                        }
                        c1915010zpA.LJ(numValueOf);
                    }
                }
            }
            for (Map.Entry<CubeConfig, C1915010zpA> entry : new C1915060zpF(linkedHashMap).LIZ.entrySet()) {
                Integer numLIZJ3 = entry.getValue().LIZJ();
                if (numLIZJ3 != null) {
                    iIntValue = numLIZJ3.intValue();
                } else {
                    iIntValue = 0;
                }
                List<String> listLIZLLL5 = entry.getValue().LIZLLL();
                if (listLIZLLL5 != null) {
                    LynxLoadConfig lynxLoadConfig = entry.getKey().getLynxLoadConfig();
                    String strLIZLLL = C1912220zkf.LIZLLL(LJI());
                    if (strLIZLLL != null) {
                        mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_biz_code", strLIZLLL));
                    } else {
                        mapMapOf = null;
                    }
                    lynxLoadConfig.setMonitorContext(mapMapOf);
                    C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
                    CubeConfig key = entry.getKey();
                    CubeCreateThreadStrategy cubeCreateThreadStrategy = CubeCreateThreadStrategy.ON_CALLER_THREAD;
                    Cube.LJII(listLIZLLL5, key, cubeCreateThreadStrategy, cubeCreateThreadStrategy, null, false);
                }
                if (iIntValue > 0) {
                    C1276160jCl<ICubeGlobalListener> c1276160jCl2 = Cube.LIZ;
                    Cube.LJI(entry.getKey(), iIntValue, null, null, null, 28);
                }
            }
        }
    }
}
