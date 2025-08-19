package com.bytedance.locallife.host.tempo2;

import X.C1522600pcF;
import X.C1870560yfT;
import X.C1902910zVe;
import X.C1902950zVi;
import X.C1902960zVj;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes32.dex */
public final class POITempo2Config {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(186));

    public static C1902910zVe LIZIZ() {
        return (C1902910zVe) LIZ.getValue();
    }

    public static List LIZ() {
        C1902960zVj c1902960zVjLIZ;
        List<C1902950zVi> listLIZLLL;
        ArrayList arrayList = new ArrayList();
        C1902910zVe c1902910zVeLIZIZ = LIZIZ();
        if (c1902910zVeLIZIZ != null && (c1902960zVjLIZ = c1902910zVeLIZIZ.LIZ()) != null && (listLIZLLL = c1902960zVjLIZ.LIZLLL()) != null) {
            for (C1902950zVi c1902950zVi : listLIZLLL) {
                if (c1902950zVi != null) {
                    c1902950zVi.LJIIJ(c1902960zVjLIZ.LIZ());
                    c1902950zVi.LJIIJJI(c1902960zVjLIZ.LIZIZ());
                    c1902950zVi.LJIIL(c1902960zVjLIZ.LIZJ());
                    c1902950zVi.LJIILIIL(c1902960zVjLIZ.LJ());
                } else {
                    c1902950zVi = null;
                }
                arrayList.add(c1902950zVi);
            }
        }
        return arrayList;
    }

    public static List LIZJ(String bizCode, String backendType) {
        List listLIZ;
        Map<String, Map<String, C1522600pcF<C1870560yfT>>> mapLJ;
        Map<String, C1522600pcF<C1870560yfT>> map;
        Map<String, List<C1522600pcF<C1870560yfT>>> mapLIZLLL;
        List<C1522600pcF<C1870560yfT>> list;
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(backendType, "backendType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("poi_tempo_preload_");
        sb.append("poi_detail_ng");
        sb.append('_');
        sb.append(bizCode);
        String strRelease = StringBuilderCache.release(sb);
        ArrayList arrayList = new ArrayList();
        C1902910zVe c1902910zVeLIZIZ = LIZIZ();
        if (c1902910zVeLIZIZ != null && (mapLIZLLL = c1902910zVeLIZIZ.LIZLLL()) != null && (list = mapLIZLLL.get(strRelease)) != null) {
            arrayList.addAll(list);
        }
        C1902910zVe c1902910zVeLIZIZ2 = LIZIZ();
        if (c1902910zVeLIZIZ2 != null && (mapLJ = c1902910zVeLIZIZ2.LJ()) != null && (map = mapLJ.get(strRelease)) != null) {
            for (Object obj : map.values()) {
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1522600pcF c1522600pcF = (C1522600pcF) it.next();
            String strLIZIZ = c1522600pcF.LIZIZ();
            if (strLIZIZ != null && new Regex(strLIZIZ).matches(backendType) && (listLIZ = c1522600pcF.LIZ()) != null) {
                arrayList2.addAll(listLIZ);
            }
        }
        return arrayList2;
    }
}
