package com.bytedance.xbridge.cn.gen;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_campaign_getActCommon {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fuL
            public final XBridgeMethod.Access a = XBridgeMethod.Access.PRIVATE;

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "campaign.getActCommon";
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
            public final XBridgeMethod.Access getAccess() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Map<String, String> accountAllData = C1157360g79.LIZJ().getAccountAllData();
                if (accountAllData != null && !accountAllData.isEmpty()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String str = accountAllData.get("act_common");
                    if (str != null) {
                        try {
                            jSONObject = new JSONObject(str);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.bri.cam57", "forjstr", "java/lang/Throwable", ProfileManager.VERSION);
                            jSONObject = new JSONObject();
                        }
                        linkedHashMap.put("act_common", jSONObject);
                    }
                    onSuccess(callback, linkedHashMap, "success");
                    return;
                }
                XCoreBridgeMethod.onFailure$default(this, callback, 0, null, null, 12, null);
            }
        };
    }
}
