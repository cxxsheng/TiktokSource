package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C1002310c54;
import X.C1906410zbI;
import X.C1906430zbK;
import X.C1908530zei;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoChunkDispatchPlugin extends AbsDitoLifeCyclePlugin implements Observer<C1908530zei> {
    public C1906410zbI d = new C1906410zbI(0);

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILIIL(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLIZIZ = LIZIZ();
        if (ditoFragmentLIZIZ != null) {
            LJ().g.LJJIJIIJI().observe(ditoFragmentLIZIZ, this);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Object obj2;
        String str;
        DitoPageInfo pageInfo;
        DitoPage ditoPage;
        DitoPageInfo pageInfo2;
        Map<String, Object> data;
        C1908530zei c1908530zei = (C1908530zei) obj;
        String pageKey = null;
        if (c1908530zei != null && (ditoPage = c1908530zei.LIZIZ) != null && (pageInfo2 = ditoPage.getPageInfo()) != null && (data = pageInfo2.getData()) != null) {
            obj2 = data.get("chunk_name");
        } else {
            obj2 = null;
        }
        String name = String.valueOf(obj2);
        if (c1908530zei != null && (str = c1908530zei.LIZ) != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1292132087) {
                if (iHashCode != -226946541) {
                    if (iHashCode == 1306800590 && str.equals("API_REQUEST_SUCCESS")) {
                        C1906410zbI c1906410zbI = this.d;
                        c1906410zbI.getClass();
                        Intrinsics.checkNotNullParameter(name, "name");
                        c1906410zbI.LIZ.put(name, Long.valueOf(System.currentTimeMillis()));
                        C1906410zbI c1906410zbI2 = this.d;
                        String str2 = c1906410zbI2.LIZJ;
                        if (str2 == null) {
                            DitoPage ditoPage2 = c1908530zei.LIZIZ;
                            if (ditoPage2 != null && (pageInfo = ditoPage2.getPageInfo()) != null) {
                                pageKey = pageInfo.getPageKey();
                            }
                        } else {
                            pageKey = str2;
                        }
                        c1906410zbI2.LIZJ = pageKey;
                        return;
                    }
                    return;
                }
                if (!str.equals("REQUEST_SUCCESS")) {
                    return;
                }
                C1906410zbI c1906410zbI3 = this.d;
                c1906410zbI3.getClass();
                Intrinsics.checkNotNullParameter(name, "name");
                c1906410zbI3.LIZIZ.put(name, Long.valueOf(System.currentTimeMillis()));
                return;
            }
            if (!str.equals("REQUEST_COMPLETE")) {
                return;
            }
            Pair[] pairArr = new Pair[2];
            C1906410zbI c1906410zbI4 = this.d;
            c1906410zbI4.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str3 : c1906410zbI4.LIZ.keySet()) {
                Intrinsics.checkNotNullExpressionValue(str3, "next(...)");
                Long l = c1906410zbI4.LIZ.get(str3);
                if (l != null) {
                    long jLongValue = l.longValue();
                    Long l2 = c1906410zbI4.LIZIZ.get(str3);
                    if (l2 != null) {
                        linkedHashMap.put(str3, String.valueOf(l2.longValue() - jLongValue));
                    }
                }
            }
            String json = GsonUtil.toJson(linkedHashMap);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            pairArr[0] = TuplesKt.to("chunk_dispatch_time", json);
            pairArr[1] = TuplesKt.to("page_key", this.d.LIZJ);
            C1002310c54.LIZJ("poi_chunk_dispatch_info", MapsKt__MapsKt.mapOf(pairArr));
            this.d = new C1906410zbI(0);
        }
    }
}
