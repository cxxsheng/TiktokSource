package com.bytedance.android.shopping.sku.common.monitor.chain;

import X.C0D0S;
import X.C350140DhJ;
import X.C351390DjK;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.listener.ActionRateListener;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuYataOpenSkuChain {
    public static void LIZ() {
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataOpenSkuChain", AFLambdaS303S0000000_7.get$arr$(669));
        ECProcessMonitor.LIZ.getClass();
        ECProcessMonitor.LJIILJJIL().LJIIIZ.invoke();
    }

    public static void LIZIZ() {
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataOpenSkuChain", AFLambdaS303S0000000_7.get$arr$(670));
        ECProcessMonitor.LIZ.getClass();
        ECProcessMonitor.LJIILJJIL().LJIIIZ();
    }

    public SkuYataOpenSkuChain(JSONObject baseParams, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(baseParams, "baseParams");
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataOpenSkuChain", AFLambdaS303S0000000_7.get$arr$(668));
        ECProcessMonitor.LIZ.getClass();
        ActionRateListener.LIZJ(ECProcessMonitor.LJIILJJIL(), baseParams, null, z, 2);
    }

    public final void LIZJ(C350140DhJ request, C351390DjK c351390DjK, Throwable th) {
        String logId;
        int iIntValue;
        Intrinsics.checkNotNullParameter(request, "request");
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataOpenSkuChain", AFLambdaS303S0000000_7.get$arr$(671));
        ECProcessMonitor.LIZ.getClass();
        C0D0S c0d0sLJIILJJIL = ECProcessMonitor.LJIILJJIL();
        JSONObject jSONObject = new JSONObject();
        if (c351390DjK != null) {
            logId = c351390DjK.getLogId();
        } else {
            logId = null;
        }
        jSONObject.put("log_id", logId);
        c0d0sLJIILJJIL.LIZ(jSONObject);
        if (th == null) {
            if (c351390DjK != null) {
                if (c351390DjK.isSuccess()) {
                    c0d0sLJIILJJIL.LJI();
                    return;
                }
            } else {
                return;
            }
        }
        if (c351390DjK != null) {
            Integer statusCode = c351390DjK.getStatusCode();
            if (statusCode != null) {
                iIntValue = statusCode.intValue();
            } else {
                iIntValue = -1;
            }
            c0d0sLJIILJJIL.LJIIIIZZ(Integer.valueOf(iIntValue), c351390DjK.getStatusMsg());
        }
        if (th == null) {
            return;
        }
        c0d0sLJIILJJIL.LJIIIIZZ(-1, th.getMessage());
    }
}
