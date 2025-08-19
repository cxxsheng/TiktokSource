package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatIsLogin {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fw6
            public final String a = "luckycatIsLogin";

            @Override // X.AbstractC1152060fyb, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
                int i;
                JSONObject jSONObject = new JSONObject();
                try {
                    LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                    if (luckyCatConfigManager.isLogin()) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject.put("is_login", i);
                    c1151110fx4.LIZ(1, jSONObject, "success");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.luc79", "h", "org/json/JSONException", ProfileManager.VERSION);
                    c1151110fx4.LIZ(0, jSONObject, e.toString());
                }
            }
        };
    }
}
