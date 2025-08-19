package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatCheckStepPermission {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fxm
            public final String a = "luckycatCheckStepPermission";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
                String str;
                boolean zHasPermission = LuckyCatConfigManager.getInstance().hasPermission(getCurActivity(), "android.permission.ACTIVITY_RECOGNITION");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("error_code", zHasPermission ? 1 : 0);
                if (zHasPermission) {
                    str = "permitted";
                } else {
                    str = "denied";
                }
                jSONObject.put("status", str);
                c1151110fx4.LIZ(1, jSONObject, "");
            }
        };
    }
}
