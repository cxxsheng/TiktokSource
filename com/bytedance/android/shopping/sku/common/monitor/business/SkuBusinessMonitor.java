package com.bytedance.android.shopping.sku.common.monitor.business;

import X.C280700Asb;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuBusinessMonitor {
    public final JSONObject LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;

    public SkuBusinessMonitor(JSONObject baseParams) {
        Intrinsics.checkNotNullParameter(baseParams, "baseParams");
        this.LIZ = baseParams;
        this.LIZLLL = System.currentTimeMillis();
    }

    public final void LIZ(String str, JSONObject jSONObject) {
        JSONObject jSONObjectLIZ = C280700Asb.LIZ(this.LIZ);
        jSONObjectLIZ.put("type", str);
        jSONObjectLIZ.put(MiPushMessage.KEY_EXTRA, jSONObject);
        ECEventService.INSTANCE.logV3("sku_business_monitor", jSONObjectLIZ);
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataBusiness", new ALambdaS838S0100000_7(jSONObjectLIZ, 946));
    }
}
