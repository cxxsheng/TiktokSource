package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatGetDeviceUniqueId {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fwA
            public final String a = "luckycatGetDeviceUniqueId";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
                LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                String deviceUniqueId = luckyCatConfigManager.getDeviceUniqueId();
                if (deviceUniqueId != null && deviceUniqueId.length() > 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("device_unique_id", deviceUniqueId);
                    c1151110fx4.LIZ(1, jSONObject, "success");
                } else {
                    C1160410gC4.LIZ("LuckyCatDeviceUniqueIdXBridge", "device_unique_id is null or empty string");
                    c1151110fx4.LIZ(0, new JSONObject(), "");
                }
            }
        };
    }
}
