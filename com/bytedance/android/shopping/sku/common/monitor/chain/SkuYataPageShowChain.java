package com.bytedance.android.shopping.sku.common.monitor.chain;

import X.C280700Asb;
import X.C350140DhJ;
import X.C351390DjK;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuYataPageShowChain {
    public final JSONObject LIZ;
    public int LIZIZ;

    public final void LIZ() {
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataPageShowChain", AFLambdaS303S0000000_7.get$arr$(672));
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            iECMonitorService.monitorEvent("ec_perf_page_start_sku_panel", this.LIZ, null, null);
        }
    }

    public SkuYataPageShowChain(JSONObject baseParams) {
        Intrinsics.checkNotNullParameter(baseParams, "baseParams");
        this.LIZ = baseParams;
    }

    public final void LIZIZ(C350140DhJ request, C351390DjK c351390DjK, Throwable th) {
        Intrinsics.checkNotNullParameter(request, "request");
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataPageShowChain", AFLambdaS303S0000000_7.get$arr$(673));
        int i = this.LIZIZ + 1;
        this.LIZIZ = i;
        if (i > 1) {
            return;
        }
        if (th == null && c351390DjK != null && c351390DjK.isSuccess()) {
            IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
            if (iECMonitorService != null) {
                JSONObject jSONObjectLIZ = C280700Asb.LIZ(this.LIZ);
                jSONObjectLIZ.put("status", "0");
                iECMonitorService.monitorEvent("ec_perf_page_show_sku_panel", jSONObjectLIZ, null, null);
                return;
            }
            return;
        }
        IECMonitorService iECMonitorService2 = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService2 == null) {
            return;
        }
        JSONObject jSONObjectLIZ2 = C280700Asb.LIZ(this.LIZ);
        jSONObjectLIZ2.put("status", ProfileManager.VERSION);
        iECMonitorService2.monitorEvent("ec_perf_page_show_sku_panel", jSONObjectLIZ2, null, null);
    }
}
