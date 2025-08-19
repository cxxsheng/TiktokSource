package com.bytedance.locallife.dito.performance;

import X.C1911960zkF;
import X.C1915800zqR;
import X.C1916070zqs;
import X.C1916090zqu;
import X.C1916110zqw;
import X.C1916190zr4;
import X.C1916250zrA;
import X.InterfaceC1915860zqX;
import Y.AObjectS174S0100000_37;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class DitoActionPerformancePlugin extends AbsPerformancePlugin {
    public C1916070zqs b;
    public final long c;
    public final boolean d;

    public DitoActionPerformancePlugin() {
        long j;
        boolean zLJ;
        Dito dito = Dito.LIZ;
        InterfaceC1915860zqX interfaceC1915860zqX = (InterfaceC1915860zqX) Dito.LIZ().LIZ(InterfaceC1915860zqX.class);
        if (interfaceC1915860zqX != null) {
            interfaceC1915860zqX.LIZIZ();
            j = 0;
        } else {
            j = -1;
        }
        this.c = j;
        InterfaceC1915860zqX interfaceC1915860zqX2 = (InterfaceC1915860zqX) Dito.LIZ().LIZ(InterfaceC1915860zqX.class);
        if (interfaceC1915860zqX2 != null) {
            zLJ = interfaceC1915860zqX2.LJ();
        } else {
            zLJ = false;
        }
        this.d = zLJ;
    }

    @Override // com.bytedance.locallife.dito.performance.AbsPerformancePlugin
    public final void LJI(DitoViewModel ditoViewMode) {
        PerformanceGatherStage performanceGatherStageLJFF;
        Intrinsics.checkNotNullParameter(ditoViewMode, "ditoViewMode");
        this.b = new C1916070zqs(ditoViewMode.i);
        LIZLLL().LJJLIIIIJ().observeForever(new AObjectS174S0100000_37(this, 23));
        Dito dito = Dito.LIZ;
        InterfaceC1915860zqX interfaceC1915860zqX = (InterfaceC1915860zqX) Dito.LIZ().LIZ(InterfaceC1915860zqX.class);
        if (interfaceC1915860zqX != null) {
            performanceGatherStageLJFF = interfaceC1915860zqX.LJFF();
        } else {
            performanceGatherStageLJFF = null;
        }
        if (performanceGatherStageLJFF == PerformanceGatherStage.FMP) {
            LIZLLL().LJJLIIIJJI().observeForever(new AObjectS174S0100000_37(this, 24));
        }
    }

    public final JSONObject LJII(boolean z) {
        C1916110zqw c1916110zqw;
        Long l;
        C1916070zqs c1916070zqs = null;
        if (this.b == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1915800zqR.LIZLLL(linkedHashMap, LJFF());
        if (z) {
            C1916070zqs c1916070zqs2 = this.b;
            if (c1916070zqs2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ditoActionTimingCollector");
            } else {
                c1916070zqs = c1916070zqs2;
            }
            Map<C1911960zkF, C1916110zqw> map = c1916070zqs.LIZIZ;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                String str = ((C1911960zkF) entry.getKey()).LJFF;
                if (str == null) {
                    str = "";
                }
                linkedHashMap2.put(str, entry.getValue());
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap2.size()));
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                Object key = entry2.getKey();
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("start_ts", ((C1916110zqw) entry2.getValue()).LIZ);
                pairArr[1] = TuplesKt.to("cost", ((C1916110zqw) entry2.getValue()).LIZIZ);
                Map<String, C1916250zrA> map2 = ((C1916110zqw) entry2.getValue()).LIZJ;
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
                for (Map.Entry entry3 : ((LinkedHashMap) map2).entrySet()) {
                    linkedHashMap4.put(entry3.getKey(), MapsKt__MapsKt.mapOf(TuplesKt.to("start_ts", ((C1916250zrA) entry3.getValue()).LIZIZ), TuplesKt.to("cost", ((C1916250zrA) entry3.getValue()).LIZJ)));
                }
                pairArr[2] = TuplesKt.to("handlers_timing", linkedHashMap4);
                linkedHashMap3.put(key, MapsKt__MapsKt.mapOf(pairArr));
            }
            linkedHashMap.putAll(linkedHashMap3);
        } else {
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            C1916070zqs c1916070zqs3 = this.b;
            if (c1916070zqs3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ditoActionTimingCollector");
            } else {
                c1916070zqs = c1916070zqs3;
            }
            for (Map.Entry entry4 : ((LinkedHashMap) c1916070zqs.LIZIZ).entrySet()) {
                String str2 = ((C1911960zkF) entry4.getKey()).LJFF;
                if (str2 != null && (l = (c1916110zqw = (C1916110zqw) entry4.getValue()).LIZIZ) != null) {
                    long jLongValue = l.longValue();
                    if (jLongValue > this.c) {
                        Object c1916090zqu = linkedHashMap5.get(str2);
                        if (c1916090zqu == null) {
                            c1916090zqu = new C1916090zqu(0L, 0L);
                            linkedHashMap5.put(str2, c1916090zqu);
                        }
                        C1916090zqu c1916090zqu2 = (C1916090zqu) c1916090zqu;
                        c1916090zqu2.LJ(c1916090zqu2.LIZJ() + 1);
                        c1916090zqu2.LJFF(c1916090zqu2.LIZLLL() + jLongValue);
                        for (C1916250zrA c1916250zrA : ((LinkedHashMap) c1916110zqw.LIZJ).values()) {
                            Map<String, C1916190zr4> mapLIZ = c1916090zqu2.LIZ();
                            if (mapLIZ != null) {
                                String str3 = c1916250zrA.LIZ;
                                C1916190zr4 c1916190zr4 = mapLIZ.get(str3);
                                if (c1916190zr4 == null) {
                                    c1916190zr4 = new C1916190zr4(0L, 0L);
                                    mapLIZ.put(str3, c1916190zr4);
                                }
                                C1916190zr4 c1916190zr42 = c1916190zr4;
                                c1916190zr42.LJ(c1916190zr42.LIZIZ() + 1);
                                Long l2 = c1916250zrA.LIZJ;
                                if (l2 != null) {
                                    c1916190zr42.LIZLLL(c1916190zr42.LIZ() + l2.longValue());
                                }
                            }
                        }
                    }
                }
            }
            linkedHashMap.putAll(linkedHashMap5);
        }
        return C1915800zqR.LJI(linkedHashMap);
    }
}
