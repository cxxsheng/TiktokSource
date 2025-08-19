package com.bytedance.locallife.host.tempo2.plugin;

import X.C1276160jCl;
import X.C1521560paZ;
import X.C1522600pcF;
import X.C1870560yfT;
import X.C1871120ygN;
import X.C1902910zVe;
import X.C1902950zVi;
import X.C1906380zbF;
import X.C1GFA;
import X.C506940Jnd;
import X.C977350bQo;
import X.InterfaceC1902810zVU;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.locallife.host.tempo2.POITempo2Config;
import com.bytedance.locallife.host.tempo2.preload.TempoPreloadHelper;
import com.bytedance.locallife.poi.experiment.PoiTempo2JsonConfig;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes32.dex */
public final class DitoTempo2Plugin extends AbsDitoLifeCyclePlugin {
    public static final String f;
    public static final String g;
    public String d = "";
    public final Function0<String> e = new ALambdaS862S0100000_31(this, 239);

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DitoTempo2Plugin.class.getName());
        sb.append("_tempo_key");
        f = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DitoTempo2Plugin.class.getName());
        sb2.append("_tempo_init_key");
        StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(DitoTempo2Plugin.class.getName());
        sb3.append("_tempo_preload_key");
        g = StringBuilderCache.release(sb3);
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILJJIL(C1906380zbF lifeData) {
        DitoViewModel ditoViewModelEW;
        ConcurrentHashMap<String, Object> concurrentHashMap;
        Integer numLJIILJJIL;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null && (ditoViewModelEW = ditoFragmentLJFF.eW()) != null && (concurrentHashMap = ditoViewModelEW.A) != null && concurrentHashMap.get(f) != null && (numLJIILJJIL = PoiTempo2JsonConfig.LIZIZ().LJIILJJIL()) != null && numLJIILJJIL.intValue() == 1) {
            Set<Integer> set = C977350bQo.LIZ;
            if (C977350bQo.LIZIZ) {
                C977350bQo.LIZIZ = false;
            }
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Context context;
        DitoFragment ditoFragmentLJFF;
        String str;
        PoiBundle poiBundle;
        DitoViewModel ditoViewModelEW;
        ConcurrentHashMap<String, Object> concurrentHashMap;
        DitoViewModel ditoViewModelEW2;
        ConcurrentHashMap<String, Object> concurrentHashMap2;
        Context context2;
        FragmentActivity activity;
        DitoViewModel ditoViewModelEW3;
        ConcurrentHashMap<String, Object> concurrentHashMap3;
        DitoViewModel ditoViewModelEW4;
        ConcurrentHashMap<String, Object> concurrentHashMap4;
        DitoViewModel ditoViewModelEW5;
        ConcurrentHashMap<String, Object> concurrentHashMap5;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJ().LJJIII().observeForever(new C506940Jnd(new ALambdaS921S0100000_37(this, 257)));
        DitoFragment ditoFragmentLJFF2 = LJFF();
        Object obj = null;
        if (ditoFragmentLJFF2 != null && (context2 = ditoFragmentLJFF2.getContext()) != null) {
            InterfaceC1902810zVU interfaceC1902810zVULJJJLIIL = HostServiceUtilsKt.LJJJLIIL();
            DitoFragment ditoFragmentLJFF3 = LJFF();
            if (ditoFragmentLJFF3 != null) {
                activity = ditoFragmentLJFF3.getActivity();
            } else {
                activity = null;
            }
            Object objLIZ = interfaceC1902810zVULJJJLIIL.LIZ(activity);
            if ((objLIZ instanceof C1871120ygN) && objLIZ != null) {
                DitoFragment ditoFragmentLJFF4 = LJFF();
                if (ditoFragmentLJFF4 != null && (ditoViewModelEW5 = ditoFragmentLJFF4.eW()) != null && (concurrentHashMap5 = ditoViewModelEW5.A) != null) {
                    concurrentHashMap5.put(f, objLIZ);
                }
                DitoFragment ditoFragmentLJFF5 = LJFF();
                if (ditoFragmentLJFF5 != null && (ditoViewModelEW4 = ditoFragmentLJFF5.eW()) != null && (concurrentHashMap4 = ditoViewModelEW4.A) != null) {
                    concurrentHashMap4.put(g, Boolean.TRUE);
                }
            } else {
                C1871120ygN c1871120ygN = new C1871120ygN(context2, false, 2);
                DitoFragment ditoFragmentLJFF6 = LJFF();
                if (ditoFragmentLJFF6 != null && (ditoViewModelEW3 = ditoFragmentLJFF6.eW()) != null && (concurrentHashMap3 = ditoViewModelEW3.A) != null) {
                    concurrentHashMap3.put(f, c1871120ygN);
                }
                C1871120ygN engine = TempoPreloadHelper.LIZ();
                Intrinsics.checkNotNullParameter(engine, "engine");
                if (!Intrinsics.areEqual(c1871120ygN, engine)) {
                    c1871120ygN.LIZ = engine.LIZIZ;
                }
            }
        }
        DitoFragment ditoFragmentLJFF7 = LJFF();
        if (ditoFragmentLJFF7 != null && (context = ditoFragmentLJFF7.getContext()) != null) {
            DitoFragment ditoFragmentLJFF8 = LJFF();
            if (ditoFragmentLJFF8 != null && (ditoViewModelEW2 = ditoFragmentLJFF8.eW()) != null && (concurrentHashMap2 = ditoViewModelEW2.A) != null) {
                obj = concurrentHashMap2.get(f);
            }
            TempoEngine tempoEngine = (TempoEngine) obj;
            if (tempoEngine != null && ((ditoFragmentLJFF = LJFF()) == null || (ditoViewModelEW = ditoFragmentLJFF.eW()) == null || (concurrentHashMap = ditoViewModelEW.A) == null || !Intrinsics.areEqual(concurrentHashMap.get(g), Boolean.TRUE))) {
                Object obj2 = LJI().A.get("poi_bundle");
                if (!(obj2 instanceof PoiBundle) || (poiBundle = (PoiBundle) obj2) == null || (str = poiBundle.poiBackendTypeCode) == null) {
                    str = "";
                }
                Lazy lazy = POITempo2Config.LIZ;
                List listLIZJ = POITempo2Config.LIZJ(this.e.invoke(), str);
                if (listLIZJ != null) {
                    Iterator it = ((ArrayList) listLIZJ).iterator();
                    while (it.hasNext()) {
                        C1870560yfT c1870560yfT = (C1870560yfT) it.next();
                        if (c1870560yfT != null) {
                            String strLIZJ = c1870560yfT.LIZJ();
                            String strLIZIZ = c1870560yfT.LIZIZ();
                            if (strLIZJ != null && strLIZIZ != null) {
                                if (Intrinsics.areEqual(strLIZIZ, "proto_tree")) {
                                    tempoEngine.LJI(strLIZJ);
                                } else if (Intrinsics.areEqual(strLIZIZ, "view_tree")) {
                                    C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
                                    String strLJFF = Cube.LJFF(strLIZJ);
                                    if (strLJFF != null) {
                                        Cube.LJIIIZ(strLJFF);
                                    }
                                    Gson gson = C1521560paZ.LIZ;
                                    C1GFA.LIZ.getClass();
                                    TempoEngine.LJII(tempoEngine, context, strLIZJ, C1521560paZ.LIZ(C1GFA.LJII(strLIZJ)), null, 56);
                                }
                            }
                        }
                    }
                }
            }
        }
        TempoPreloadHelper.LIZ = true;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        String str;
        List listLIZ;
        Map<String, Map<String, C1522600pcF<C1902950zVi>>> mapLIZIZ;
        Map<String, C1522600pcF<C1902950zVi>> map;
        PoiBundle poiBundle;
        DitoViewModel ditoViewModelEW;
        ConcurrentHashMap<String, Object> concurrentHashMap;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLJFF = LJFF();
        Object obj = null;
        if (ditoFragmentLJFF != null && (ditoViewModelEW = ditoFragmentLJFF.eW()) != null && (concurrentHashMap = ditoViewModelEW.A) != null) {
            obj = concurrentHashMap.get(f);
        }
        TempoEngine tempoEngine = (TempoEngine) obj;
        if (tempoEngine != null) {
            tempoEngine.LJ();
        }
        Object obj2 = LJI().A.get("poi_bundle");
        if (!(obj2 instanceof PoiBundle) || (poiBundle = (PoiBundle) obj2) == null || (str = poiBundle.poiBackendTypeCode) == null) {
            str = "";
        }
        boolean z = TempoPreloadHelper.LIZ;
        String bizCode = this.d;
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Lazy lazy = POITempo2Config.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("poi_tempo_preload_");
        sb.append("poi_detail_ng");
        sb.append('_');
        sb.append(bizCode);
        String strRelease = StringBuilderCache.release(sb);
        ArrayList arrayList = new ArrayList();
        C1902910zVe c1902910zVeLIZIZ = POITempo2Config.LIZIZ();
        if (c1902910zVeLIZIZ != null && (mapLIZIZ = c1902910zVeLIZIZ.LIZIZ()) != null && (map = mapLIZIZ.get(strRelease)) != null) {
            for (Object obj3 : map.values()) {
                if (obj3 != null) {
                    arrayList.add(obj3);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1522600pcF c1522600pcF = (C1522600pcF) it.next();
                String strLIZIZ = c1522600pcF.LIZIZ();
                if (strLIZIZ != null && new Regex(strLIZIZ).matches(str) && (listLIZ = c1522600pcF.LIZ()) != null) {
                    arrayList2.addAll(listLIZ);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(POITempo2Config.LIZ());
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            C1902950zVi c1902950zVi = (C1902950zVi) next;
            if (c1902950zVi != null && c1902950zVi.LJFF() == 1 && Intrinsics.areEqual(c1902950zVi.LIZIZ(), "view_tree")) {
                arrayList3.add(next);
            }
        }
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            final C1902950zVi c1902950zVi2 = (C1902950zVi) it3.next();
            if (c1902950zVi2 != null) {
                ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0zVh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z2 = TempoPreloadHelper.LIZ;
                        C952350amU.LIZLLL(new RunnableC1896520zLL(c1902950zVi2, "view_tree"));
                    }
                }, c1902950zVi2.LJII(), TimeUnit.MILLISECONDS);
            }
        }
        TempoPreloadHelper.LIZJ();
        TempoPreloadHelper.LIZ = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(TempoPreloadHelper.LJ, 1).storeLong(TempoPreloadHelper.LJFF, System.currentTimeMillis());
    }
}
