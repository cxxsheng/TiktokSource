package com.bytedance.locallife.dito.common.plugin;

import X.C1906160zat;
import X.C1906380zbF;
import X.C1906390zbG;
import X.C1906400zbH;
import X.C1908520zeh;
import X.C1912680zlP;
import X.InterfaceC1293750jf8;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoChunkDispatchPlugin extends AbsDitoLifeCyclePlugin implements Observer<C1908520zeh> {
    public C1906400zbH d = new C1906400zbH(0);

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null) {
            LJI().g.LJJIJIIJI().observe(ditoFragmentLJFF, this);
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
        C1908520zeh c1908520zeh = (C1908520zeh) obj;
        String pageKey = null;
        if (c1908520zeh != null && (ditoPage = c1908520zeh.LIZIZ) != null && (pageInfo2 = ditoPage.getPageInfo()) != null && (data = pageInfo2.getData()) != null) {
            obj2 = data.get("chunk_name");
        } else {
            obj2 = null;
        }
        String name = String.valueOf(obj2);
        if (c1908520zeh != null && (str = c1908520zeh.LIZ) != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1292132087) {
                if (iHashCode != -226946541) {
                    if (iHashCode == 1306800590 && str.equals("API_REQUEST_SUCCESS")) {
                        C1906400zbH c1906400zbH = this.d;
                        c1906400zbH.getClass();
                        Intrinsics.checkNotNullParameter(name, "name");
                        c1906400zbH.LIZ.put(name, Long.valueOf(System.currentTimeMillis()));
                        C1906400zbH c1906400zbH2 = this.d;
                        String str2 = c1906400zbH2.LIZJ;
                        if (str2 == null) {
                            DitoPage ditoPage2 = c1908520zeh.LIZIZ;
                            if (ditoPage2 != null && (pageInfo = ditoPage2.getPageInfo()) != null) {
                                pageKey = pageInfo.getPageKey();
                            }
                        } else {
                            pageKey = str2;
                        }
                        c1906400zbH2.LIZJ = pageKey;
                        return;
                    }
                    return;
                }
                if (!str.equals("REQUEST_SUCCESS")) {
                    return;
                }
                C1906400zbH c1906400zbH3 = this.d;
                c1906400zbH3.getClass();
                Intrinsics.checkNotNullParameter(name, "name");
                c1906400zbH3.LIZIZ.put(name, Long.valueOf(System.currentTimeMillis()));
                return;
            }
            if (!str.equals("REQUEST_COMPLETE")) {
                return;
            }
            Dito dito = Dito.LIZ;
            InterfaceC1293750jf8 interfaceC1293750jf8LJII = C1912680zlP.LJII();
            if (interfaceC1293750jf8LJII != null) {
                Pair[] pairArr = new Pair[2];
                C1906400zbH c1906400zbH4 = this.d;
                c1906400zbH4.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (String str3 : c1906400zbH4.LIZ.keySet()) {
                    Long l = c1906400zbH4.LIZ.get(str3);
                    if (l != null) {
                        long jLongValue = l.longValue();
                        Long l2 = c1906400zbH4.LIZIZ.get(str3);
                        if (l2 != null) {
                            linkedHashMap.put(str3, String.valueOf(l2.longValue() - jLongValue));
                        }
                    }
                }
                String json = GsonProtectorUtils.toJson(C1906160zat.LIZ(), linkedHashMap);
                Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(differences)");
                pairArr[0] = TuplesKt.to("chunk_dispatch_time", json);
                pairArr[1] = TuplesKt.to("page_key", this.d.LIZJ);
                ((C1906390zbG) interfaceC1293750jf8LJII).LIZIZ("poi_chunk_dispatch_info", MapsKt__MapsKt.mapOf(pairArr));
            }
            this.d = new C1906400zbH(0);
        }
    }
}
