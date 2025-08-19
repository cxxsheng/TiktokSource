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
public class xbridge_Creator_luckycatCheckContactsPermission {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fxW
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckycatCheckContactsPermission";
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
                LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                InterfaceC1151450fxc contactsConfig = luckyCatConfigManager.getContactsConfig();
                if (contactsConfig != null) {
                    int iLIZIZ = contactsConfig.LIZIZ();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", iLIZIZ);
                    c1151110fx4.LIZ(1, jSONObject, "success");
                    return;
                }
                c1151110fx4.LIZ(0, new JSONObject(), "");
            }
        };
    }
}
