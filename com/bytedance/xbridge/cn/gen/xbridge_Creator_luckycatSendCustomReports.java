package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatSendCustomReports {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fw8
            public final String a = "luckycatSendCustomReports";

            @Override // X.AbstractC1152060fyb, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                JSONArray jSONArrayLIZ = C1151070fx0.LIZ(xReadableMap, "reports");
                if (jSONArrayLIZ != null && jSONArrayLIZ.length() != 0) {
                    int length = jSONArrayLIZ.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayLIZ.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            jSONObjectOptJSONObject.optJSONObject("data");
                        }
                    }
                    c1151110fx4.LIZ(1, new JSONObject(), "success");
                    return;
                }
                c1151110fx4.LIZ(0, new JSONObject(), "failed");
            }
        };
    }
}
