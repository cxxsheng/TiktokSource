package com.bytedance.locallife.host.poi.plugin.poi.delivery;

import X.C01QC;
import X.C505740Jlh;
import X.C861303Ia;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiDeliveryShelfPrefetchDataPlugin extends PoiDetailBizContainerPlugin {
    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJ().LJJIJIIJI().observeForever(new C861303Ia(new ALambdaS926S0100000_42(this, 123)));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJJIIJZLJL(com.google.gson.JsonObject r6) {
        /*
            r5 = 0
            java.lang.String r0 = "industry_ext_data"
            com.google.gson.JsonObject r1 = X.C505740Jlh.LIZJ(r6, r0)     // Catch: java.lang.Throwable -> L43
            if (r1 == 0) goto L10
            java.lang.String r0 = "deliver"
            java.lang.String r1 = X.C505740Jlh.LIZLLL(r1, r0)     // Catch: java.lang.Throwable -> L43
            goto L11
        L10:
            r1 = r5
        L11:
            if (r1 == 0) goto L1b
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L1b
            r0 = 0
            goto L1c
        L1b:
            r0 = 1
        L1c:
            if (r0 != 0) goto L33
            java.lang.Class<com.google.gson.JsonObject> r0 = com.google.gson.JsonObject.class
            java.lang.Object r1 = X.C02A8.LIZ(r1, r0)     // Catch: java.lang.Throwable -> L43
            com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1     // Catch: java.lang.Throwable -> L43
            if (r1 == 0) goto L2f
            java.lang.String r0 = "preload_product_info"
            com.google.gson.JsonObject r1 = X.C505740Jlh.LIZJ(r1, r0)     // Catch: java.lang.Throwable -> L43
            goto L30
        L2f:
            r1 = r5
        L30:
            if (r1 == 0) goto L33
            goto L35
        L33:
            r1 = r5
            goto L3f
        L35:
            boolean r0 = r1.isJsonNull()     // Catch: java.lang.Throwable -> L43
            if (r0 != 0) goto L33
            java.lang.String r1 = X.C02A8.LIZJ(r1)     // Catch: java.lang.Throwable -> L43
        L3f:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L43
            goto L56
        L43:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.hos.p.plu.p.del1.poi28"
            java.lang.String r2 = "gser1ifshe2"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L56:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L5d
            r5 = r1
        L5d:
            java.lang.String r5 = (java.lang.String) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.host.poi.plugin.poi.delivery.PoiDeliveryShelfPrefetchDataPlugin.LJJIIJZLJL(com.google.gson.JsonObject):java.lang.String");
    }

    public static Map LJJIIZ(JsonObject jsonObject) {
        Object obj;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("price_suffix", jsonObject.get("price_suffix"));
            linkedHashMap.put("spu_name", jsonObject.get("spu_name"));
            linkedHashMap.put("biz_code", jsonObject.get("biz_code"));
            linkedHashMap.put("origin_price", jsonObject.get("origin_price"));
            linkedHashMap.put("spu_id", jsonObject.get("spu_id"));
            linkedHashMap.put("price", jsonObject.get("price"));
            linkedHashMap.put("spu_stat", jsonObject.get("spu_stat"));
            linkedHashMap.put("image_url", jsonObject.get("image_url"));
            Result.m1866constructorimpl(linkedHashMap);
            obj = linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.p.plu.p.del1.poi28", "gsimifshe2", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        return (Map) obj2;
    }

    public static void LJJIIZI(String str, JsonArray jsonArray) {
        JsonObject jsonObjectLIZIZ;
        String strLIZLLL;
        String strLIZLLL2;
        Unit unit = null;
        if (jsonArray != null) {
            try {
                Iterator<JsonElement> it = jsonArray.iterator();
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    if (next != null && (jsonObjectLIZIZ = C505740Jlh.LIZIZ(next)) != null && (strLIZLLL = C505740Jlh.LIZLLL(jsonObjectLIZIZ, "spu_id")) != null && strLIZLLL.length() > 0) {
                        String strLIZLLL3 = C505740Jlh.LIZLLL(jsonObjectLIZIZ, "biz_code");
                        C01QC c01qc = new C01QC("deliver_shelf", LJJIIZ(jsonObjectLIZIZ), LJJIIJZLJL(jsonObjectLIZIZ));
                        JsonObject jsonObjectLIZJ = C505740Jlh.LIZJ(jsonObjectLIZIZ, "entry");
                        if (jsonObjectLIZJ != null) {
                            strLIZLLL2 = C505740Jlh.LIZLLL(jsonObjectLIZJ, "url");
                        } else {
                            strLIZLLL2 = null;
                        }
                        if (Intrinsics.areEqual("deliver", strLIZLLL3)) {
                            DeliveryGoodsDetailPrefetchDataManager.LIZ.getClass();
                            DeliveryGoodsDetailPrefetchDataManager.LJIIIIZZ(str, strLIZLLL, c01qc, strLIZLLL2);
                        }
                    }
                }
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.hos.p.plu.p.del1.poi28", "hspuli", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(unit);
    }
}
