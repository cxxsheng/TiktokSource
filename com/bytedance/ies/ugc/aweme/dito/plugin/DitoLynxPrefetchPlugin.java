package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C1906430zbK;
import X.C1915000zp9;
import X.C1915030zpC;
import X.C1915070zpG;
import X.C1GFB;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.CubeDelegateManager;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeCreateThreadStrategy;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.dito.config.AwemeDitoSetting;
import com.bytedance.ies.ugc.aweme.dito.config.AwemeDitoSettings;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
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
    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJII(C1906430zbK lifeData) throws JSONException {
        List<C1915000zp9> list;
        int iIntValue;
        Map<String, String> mapMapOf;
        CubeConfig cubeConfig;
        C1915000zp9 c1915000zp9;
        List<String> listLIZLLL;
        Integer numValueOf;
        List<String> listLIZLLL2;
        Map<String, List<C1915000zp9>> ditoLynxPrefetchConfig;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        String str = LJ().d;
        AwemeDitoSetting awemeDitoSetting = AwemeDitoSettings.LIZ;
        if (str != null && (ditoLynxPrefetchConfig = AwemeDitoSettings.LIZ().getDitoLynxPrefetchConfig()) != null) {
            list = ditoLynxPrefetchConfig.get(str);
        } else {
            list = null;
        }
        if (list != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C1915030zpC c1915030zpC = null;
            for (C1915000zp9 c1915000zp92 : list) {
                String strLIZIZ = c1915000zp92.LIZIZ();
                if (strLIZIZ != null) {
                    String scene = LJ().d;
                    FragmentActivity fragmentActivityRequireActivity = LJ().a.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Uri uri = Uri.parse(strLIZIZ);
                    if (uri != null && Intrinsics.areEqual(uri.getScheme(), "cube") && Intrinsics.areEqual(uri.getHost(), "config")) {
                        C1GFB.LIZ.getClass();
                        CubeConfig cubeConfigLJIIJJI = C1GFB.LJIIJJI(C1GFB.LJIIL(strLIZIZ), new CubeConfig(fragmentActivityRequireActivity, scene, new CubeInitConfig(null, null), new LynxInitConfig(null, null, false, false, null, false, false, null, false, false, ScreenUtil.INSTANCE.getScreenWidth(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false)));
                        if (cubeConfigLJIIJJI == null) {
                            cubeConfigLJIIJJI = new CubeConfig(fragmentActivityRequireActivity, scene, new CubeInitConfig(null, null), new LynxInitConfig(null, null, false, false, null, false, false, null, false, false, ScreenUtil.INSTANCE.getScreenWidth(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
                        }
                        uri.getPath();
                        uri.getQuery();
                        c1915030zpC = new C1915030zpC(strLIZIZ, uri, cubeConfigLJIIJJI);
                        cubeConfig = c1915030zpC.LIZIZ;
                        if (cubeConfig == null) {
                        }
                    } else {
                        c1915030zpC = null;
                    }
                    FragmentActivity fragmentActivityRequireActivity2 = LJ().a.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                    cubeConfig = new CubeConfig(fragmentActivityRequireActivity2, LJ().d, new CubeInitConfig(null, null), new LynxInitConfig(null, null, false, false, null, false, false, null, false, false, ScreenUtil.INSTANCE.getScreenWidth(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
                } else {
                    FragmentActivity fragmentActivityRequireActivity22 = LJ().a.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity22, "requireActivity(...)");
                    cubeConfig = new CubeConfig(fragmentActivityRequireActivity22, LJ().d, new CubeInitConfig(null, null), new LynxInitConfig(null, null, false, false, null, false, false, null, false, false, ScreenUtil.INSTANCE.getScreenWidth(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
                }
                if (linkedHashMap.containsKey(cubeConfig)) {
                    c1915000zp9 = (C1915000zp9) linkedHashMap.get(cubeConfig);
                } else {
                    c1915000zp9 = new C1915000zp9(null, 0, Boolean.TRUE, new ArrayList());
                    linkedHashMap.put(cubeConfig, c1915000zp9);
                }
                if (Intrinsics.areEqual(c1915000zp92.LIZ(), Boolean.TRUE) && c1915030zpC != null) {
                    List<String> listLIZLLL3 = c1915000zp92.LIZLLL();
                    if (listLIZLLL3 != null) {
                        Iterator<T> it = listLIZLLL3.iterator();
                        while (it.hasNext()) {
                            Uri.Builder builderBuildUpon = Uri.parse((String) it.next()).buildUpon();
                            Uri uri2 = c1915030zpC.LIZ;
                            Set<String> queryParameterNames = uri2.getQueryParameterNames();
                            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                            for (String str2 : queryParameterNames) {
                                builderBuildUpon.appendQueryParameter(str2, uri2.getQueryParameter(str2));
                            }
                            if (c1915000zp9 != null && (listLIZLLL2 = c1915000zp9.LIZLLL()) != null) {
                                String string = builderBuildUpon.build().toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                listLIZLLL2.add(string);
                            }
                        }
                    }
                } else {
                    List<String> listLIZLLL4 = c1915000zp92.LIZLLL();
                    if (listLIZLLL4 != null && c1915000zp9 != null && (listLIZLLL = c1915000zp9.LIZLLL()) != null) {
                        listLIZLLL.addAll(listLIZLLL4);
                    }
                }
                Integer numLIZJ = c1915000zp92.LIZJ();
                if (numLIZJ != null) {
                    int iIntValue2 = numLIZJ.intValue();
                    if (c1915000zp9 != null) {
                        Integer numLIZJ2 = c1915000zp9.LIZJ();
                        if (numLIZJ2 != null) {
                            numValueOf = Integer.valueOf(numLIZJ2.intValue() + iIntValue2);
                        } else {
                            numValueOf = null;
                        }
                        c1915000zp9.LJ(numValueOf);
                    }
                }
            }
            for (Map.Entry<CubeConfig, C1915000zp9> entry : new C1915070zpG(linkedHashMap).LIZ.entrySet()) {
                Integer numLIZJ3 = entry.getValue().LIZJ();
                if (numLIZJ3 != null) {
                    iIntValue = numLIZJ3.intValue();
                } else {
                    iIntValue = 0;
                }
                List<String> listLIZLLL5 = entry.getValue().LIZLLL();
                if (listLIZLLL5 != null) {
                    LynxLoadConfig lynxLoadConfig = entry.getKey().getLynxLoadConfig();
                    String strLJ = DitoExtUtilsKt.LJ(LJ());
                    if (strLJ != null) {
                        mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_biz_code", strLJ));
                    } else {
                        mapMapOf = null;
                    }
                    lynxLoadConfig.setMonitorContext(mapMapOf);
                    ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
                    CubeConfig key = entry.getKey();
                    CubeCreateThreadStrategy cubeCreateThreadStrategy = CubeCreateThreadStrategy.ON_CALLER_THREAD;
                    Cube.LJI(listLIZLLL5, key, cubeCreateThreadStrategy, cubeCreateThreadStrategy, null, false);
                }
                if (iIntValue > 0) {
                    ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet2 = Cube.LIZ;
                    CubeConfig config = entry.getKey();
                    CubeCreateThreadStrategy createThreadStrategy = CubeCreateThreadStrategy.ON_CALLER_THREAD;
                    Intrinsics.checkNotNullParameter(config, "config");
                    Intrinsics.checkNotNullParameter(createThreadStrategy, "createThreadStrategy");
                    CubeDelegateManager.LIZ.LIZJ(config, iIntValue, null, createThreadStrategy, createThreadStrategy, null, false);
                }
            }
        }
    }
}
