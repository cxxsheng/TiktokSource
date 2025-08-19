package com.bytedance.android.shopping.sku.common.monitor.chain;

import X.C0D0J;
import X.C347790DdW;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.listener.ActionRateListener;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuYataBuyNowChain {
    public static void LIZIZ() {
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataBuyNowChain", AFLambdaS303S0000000_7.get$arr$(667));
        ECProcessMonitor.LIZ.getClass();
        ECProcessMonitor.LIZLLL("ec_sku").LJI();
    }

    public SkuYataBuyNowChain(JSONObject baseParams, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(baseParams, "baseParams");
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataBuyNowChain", AFLambdaS303S0000000_7.get$arr$(665));
        ECProcessMonitor.LIZ.getClass();
        ActionRateListener.LIZJ(ECProcessMonitor.LIZLLL("ec_sku"), baseParams, null, z, 2);
    }

    public static void LIZ(JSONObject jSONObject, C347790DdW buyNowData) {
        Intrinsics.checkNotNullParameter(buyNowData, "buyNowData");
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataBuyNowChain", AFLambdaS303S0000000_7.get$arr$(666));
        ECProcessMonitor.LIZ.getClass();
        C0D0J c0d0jLIZLLL = ECProcessMonitor.LIZLLL("ec_sku");
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("enter_from", buyNowData.LIZ.getSourcePage());
            if (jSONObject != null) {
                jSONObject2.put("product_source_page", jSONObject.optString("product_source_page"));
                jSONObject2.put("module_label", jSONObject.optString("module_label"));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.com.mon.cha5.sku14", "obuynowst", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        ActionRateListener.LIZJ(c0d0jLIZLLL, jSONObject2, null, false, 6);
        ECProcessMonitor.LIZ.getClass();
        ECProcessMonitor.LIZLLL("ec_sku").LIZLLL();
    }
}
