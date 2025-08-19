package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatAuthAlipay {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fxi
            public final String a = "luckycatAuthAlipay";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
                C1160410gC4.LIZJ("LuckyCatStorageBridge", "3.0: luckycatAuthAlipay");
                String strOptString = XCollectionsKt.optString(xReadableMap, "auth_info", "");
                if (!C0IJR.LIZ("com.eg.android.AlipayGphone")) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("error_code", 90021);
                        jSONObject.put("error_msg", "wx_not_install");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.luc66", "h", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    c1151110fx4.LIZ(0, jSONObject, "failed");
                    return;
                }
                RunnableC436420GxB.LIZ(new RunnableC1159180gA5(strOptString, c1151110fx4));
            }
        };
    }
}
