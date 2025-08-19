package com.ss.android.ugc.aweme.dito.plugin;

import X.C01LP;
import X.C1499250p0a;
import X.C1521570paa;
import X.C1522540pc9;
import X.C1523410pdY;
import X.C1523420pdZ;
import X.C1906430zbK;
import X.C1GFB;
import Y.AObjectS168S0100000_31;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.ies.ugc.aweme.poi.toolkit.res.ResLoader;
import com.bytedance.ies.ugc.aweme.tempo.api.IResLoaderDelegate;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS113S1200000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes26.dex */
public final class DitoTempoPlugin extends AbsDitoLifeCyclePlugin {
    public static final String e;
    public static final String f;
    public final Function0<String> d = new ALambdaS862S0100000_31(this, 375);

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DitoTempoPlugin.class.getName());
        sb.append("_tempo_key");
        e = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DitoTempoPlugin.class.getName());
        sb2.append("_tempo_init_key");
        f = StringBuilderCache.release(sb2);
    }

    public final boolean LJIILL() {
        Context context;
        C1523420pdZ c1523420pdZLIZ;
        DitoViewModel ditoViewModelCW;
        ConcurrentHashMap<String, Object> concurrentHashMap;
        DitoFragment ditoFragmentLIZIZ = LIZIZ();
        if (ditoFragmentLIZIZ != null && (context = ditoFragmentLIZIZ.getContext()) != null && (c1523420pdZLIZ = C1523410pdY.LIZ(context)) != null) {
            DitoFragment ditoFragmentLIZIZ2 = LIZIZ();
            if (ditoFragmentLIZIZ2 != null && (ditoViewModelCW = ditoFragmentLIZIZ2.cW()) != null && (concurrentHashMap = ditoViewModelCW.z) != null) {
                concurrentHashMap.put(e, c1523420pdZLIZ);
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1906430zbK lifeData) {
        Object obj;
        Object obj2;
        DitoViewModel ditoViewModelCW;
        ConcurrentHashMap<String, Object> concurrentHashMap;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLIZIZ = LIZIZ();
        if (ditoFragmentLIZIZ != null && (ditoViewModelCW = ditoFragmentLIZIZ.cW()) != null && (concurrentHashMap = ditoViewModelCW.z) != null) {
            obj = concurrentHashMap.get(e);
        } else {
            obj = null;
        }
        C1523420pdZ c1523420pdZ = (C1523420pdZ) obj;
        if (c1523420pdZ != null && (obj2 = c1523420pdZ.LIZJ) != null) {
            c1523420pdZ.LIZIZ.LIZ(obj2);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJII(C1906430zbK lifeData) {
        Object obj;
        DitoViewModel ditoViewModelCW;
        ConcurrentHashMap<String, Object> concurrentHashMap;
        Context context;
        String str;
        String strLIZIZ;
        Integer numLIZ;
        String strLIZIZ2;
        PoiBundle poiBundle;
        DitoViewModel ditoViewModelCW2;
        ConcurrentHashMap<String, Object> concurrentHashMap2;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJIILL();
        LIZ().LJJJJZ(1, f).observeForever(new AObjectS168S0100000_31(this, 79));
        DitoFragment ditoFragmentLIZIZ = LIZIZ();
        Object obj2 = null;
        if (ditoFragmentLIZIZ != null && (ditoViewModelCW2 = ditoFragmentLIZIZ.cW()) != null && (concurrentHashMap2 = ditoViewModelCW2.z) != null) {
            obj = concurrentHashMap2.get(e);
        } else {
            obj = null;
        }
        C1523420pdZ c1523420pdZ = (C1523420pdZ) obj;
        DitoFragment ditoFragmentLIZIZ2 = LIZIZ();
        if (ditoFragmentLIZIZ2 != null && (context = ditoFragmentLIZIZ2.getContext()) != null) {
            Object obj3 = LJ().z.get("poi_bundle");
            if (!(obj3 instanceof PoiBundle) || (poiBundle = (PoiBundle) obj3) == null || (str = poiBundle.poiBackendTypeCode) == null) {
                str = "";
            }
            Iterator it = PoiTempoFullExperiment.LIZIZ(this.d.invoke()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1522540pc9 c1522540pc9 = (C1522540pc9) it.next();
                if (c1522540pc9 != null && (strLIZIZ = c1522540pc9.LIZIZ()) != null && new Regex(strLIZIZ).matches(str)) {
                    C1499250p0a[] c1499250p0aArrLIZ = c1522540pc9.LIZ();
                    if (c1499250p0aArrLIZ != null) {
                        for (C1499250p0a c1499250p0a : c1499250p0aArrLIZ) {
                            if (c1499250p0a != null && (numLIZ = c1499250p0a.LIZ()) != null && numLIZ.intValue() == 2 && c1499250p0a != null && (strLIZIZ2 = c1499250p0a.LIZIZ()) != null) {
                                ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
                                Keva keva = C1521570paa.LIZ;
                                C1GFB.LIZ.getClass();
                                Map<String, ? extends Object> mapLIZ = C1521570paa.LIZ(C1GFB.LJII(strLIZIZ2));
                                if (c1523420pdZ != null) {
                                    if (!(mapLIZ instanceof Map)) {
                                        mapLIZ = null;
                                    }
                                    Object obj4 = c1523420pdZ.LIZJ;
                                    if (obj4 != null) {
                                        c1523420pdZ.LIZIZ.preloadToView(obj4, context, strLIZIZ2, mapLIZ);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        IResLoaderDelegate iResLoaderDelegate = (IResLoaderDelegate) ServiceManager.get().getServiceForReal(IResLoaderDelegate.class);
        DitoFragment ditoFragmentLIZIZ3 = LIZIZ();
        if (ditoFragmentLIZIZ3 != null && (ditoViewModelCW = ditoFragmentLIZIZ3.cW()) != null && (concurrentHashMap = ditoViewModelCW.z) != null) {
            obj2 = concurrentHashMap.get(e);
        }
        C1523420pdZ c1523420pdZ2 = (C1523420pdZ) obj2;
        for (String str2 : C01LP.LIZ()) {
            if (str2 != null) {
                ResLoader.LIZLLL(new ResLoader("", str2), new ALambdaS113S1200000_31(iResLoaderDelegate, str2, c1523420pdZ2, 15));
            }
        }
    }
}
