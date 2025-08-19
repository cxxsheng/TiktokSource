package com.bytedance.android.shopping.buynow.controller;

import X.C1146150fp4;
import X.C352400Dkx;
import X.C352520Dl9;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class BuyNowOrderLoadingController {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Boolean bool, boolean z, Map map, C352400Dkx c352400Dkx, Context context) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z2 = false;
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            if (z) {
                if (c352400Dkx != null) {
                    c352400Dkx.LIZIZ(new C352520Dl9(z2, z2));
                    return;
                }
                return;
            } else {
                if (c352400Dkx == null) {
                    return;
                }
                c352400Dkx.LIZJ();
                return;
            }
        }
        if (z) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("service", 61);
                jSONObject2.put("sdk_info", new JSONObject().put("loading_status", 1));
                JSONObject jSONObject3 = new JSONObject();
                if (map == null || (jSONObject = ECHybridGsonUtilKt.toJSONObject(map)) == null) {
                    jSONObject = new JSONObject();
                }
                jSONObject2.put("ext", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3.put("sdk_show_info", jSONObject)));
                C1146150fp4.LIZ(context, jSONObject2, AFLambdaS415S0000000_2.get$arr$(9));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.con2.buy4", "tog1loa", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                return;
            }
        }
        try {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("service", 61);
            jSONObject4.put("sdk_info", new JSONObject().put("loading_status", 0));
            C1146150fp4.LIZ(context, jSONObject4, AFLambdaS415S0000000_2.get$arr$(10));
            if (c352400Dkx != null) {
                c352400Dkx.LIZJ();
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.buy.con2.buy4", "tog1loa", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e2);
        }
    }
}
