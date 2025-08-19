package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatApplyStepPermission {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fxs
            public final String a = "luckycatApplyStepPermission";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, final C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
                if (C1151660fxx.LIZ() && !LuckyCatConfigManager.getInstance().hasPermission(getCurActivity(), "android.permission.ACTIVITY_RECOGNITION")) {
                    LuckyCatConfigManager.getInstance().requestPermissions(getCurActivity(), new String[]{"android.permission.ACTIVITY_RECOGNITION"}, new InterfaceC1550930qLw() { // from class: X.0fxt
                        @Override // X.InterfaceC1550930qLw
                        public final void onGranted() throws JSONException {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("error_code", 1);
                            jSONObject.put("status", "permitted");
                            c1151110fx4.LIZ(1, jSONObject, "");
                        }

                        @Override // X.InterfaceC1550930qLw
                        public final void onDenied(String str) throws JSONException {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("error_code", 0);
                            jSONObject.put("status", "denied");
                            c1151110fx4.LIZ(0, jSONObject, "");
                        }
                    });
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("error_code", 1);
                jSONObject.put("status", "permitted");
                c1151110fx4.LIZ(1, jSONObject, "");
            }
        };
    }
}
