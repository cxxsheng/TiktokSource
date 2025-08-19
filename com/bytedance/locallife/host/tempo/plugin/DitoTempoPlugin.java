package com.bytedance.locallife.host.tempo.plugin;

import X.C01LP;
import X.C1276160jCl;
import X.C1499250p0a;
import X.C1521560paZ;
import X.C1522540pc9;
import X.C1523410pdY;
import X.C1523420pdZ;
import X.C1906380zbF;
import X.C1GFA;
import Y.AObjectS168S0100000_31;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.poi.toolkit.res.ResLoader;
import com.bytedance.ies.ugc.aweme.tempo.api.IResLoaderDelegate;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.dito.plugin.PoiTempoFullExperiment;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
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
    public final Function0<String> d = new ALambdaS862S0100000_31(this, 238);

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

    public final boolean LJIJI() {
        Context context;
        C1523420pdZ c1523420pdZLIZ;
        DitoViewModel ditoViewModelEW;
        ConcurrentHashMap<String, Object> concurrentHashMap;
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null && (context = ditoFragmentLJFF.getContext()) != null && (c1523420pdZLIZ = C1523410pdY.LIZ(context)) != null) {
            DitoFragment ditoFragmentLJFF2 = LJFF();
            if (ditoFragmentLJFF2 != null && (ditoViewModelEW = ditoFragmentLJFF2.eW()) != null && (concurrentHashMap = ditoViewModelEW.A) != null) {
                concurrentHashMap.put(e, c1523420pdZLIZ);
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Object obj;
        Object obj2;
        DitoViewModel ditoViewModelEW;
        ConcurrentHashMap<String, Object> concurrentHashMap;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null && (ditoViewModelEW = ditoFragmentLJFF.eW()) != null && (concurrentHashMap = ditoViewModelEW.A) != null) {
            obj = concurrentHashMap.get(e);
        } else {
            obj = null;
        }
        C1523420pdZ c1523420pdZ = (C1523420pdZ) obj;
        if (c1523420pdZ != null && (obj2 = c1523420pdZ.LIZJ) != null) {
            c1523420pdZ.LIZIZ.LIZ(obj2);
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Object obj;
        DitoViewModel ditoViewModelEW;
        ConcurrentHashMap<String, Object> concurrentHashMap;
        Context context;
        String str;
        String strLIZIZ;
        Integer numLIZ;
        String strLIZIZ2;
        PoiBundle poiBundle;
        DitoViewModel ditoViewModelEW2;
        ConcurrentHashMap<String, Object> concurrentHashMap2;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJIJI();
        LJ().LJJJJZI(1, f).observeForever(new AObjectS168S0100000_31(this, 3));
        DitoFragment ditoFragmentLJFF = LJFF();
        Object obj2 = null;
        if (ditoFragmentLJFF != null && (ditoViewModelEW2 = ditoFragmentLJFF.eW()) != null && (concurrentHashMap2 = ditoViewModelEW2.A) != null) {
            obj = concurrentHashMap2.get(e);
        } else {
            obj = null;
        }
        C1523420pdZ c1523420pdZ = (C1523420pdZ) obj;
        DitoFragment ditoFragmentLJFF2 = LJFF();
        if (ditoFragmentLJFF2 != null && (context = ditoFragmentLJFF2.getContext()) != null) {
            Object obj3 = LJI().A.get("poi_bundle");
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
                                C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
                                Gson gson = C1521560paZ.LIZ;
                                C1GFA.LIZ.getClass();
                                Map<String, ? extends Object> mapLIZ = C1521560paZ.LIZ(C1GFA.LJII(strLIZIZ2));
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
        DitoFragment ditoFragmentLJFF3 = LJFF();
        if (ditoFragmentLJFF3 != null && (ditoViewModelEW = ditoFragmentLJFF3.eW()) != null && (concurrentHashMap = ditoViewModelEW.A) != null) {
            obj2 = concurrentHashMap.get(e);
        }
        C1523420pdZ c1523420pdZ2 = (C1523420pdZ) obj2;
        for (String str2 : C01LP.LIZ()) {
            if (str2 != null) {
                ResLoader.LIZLLL(new ResLoader("", str2), new ALambdaS113S1200000_31(iResLoaderDelegate, str2, c1523420pdZ2, 9));
            }
        }
    }
}
