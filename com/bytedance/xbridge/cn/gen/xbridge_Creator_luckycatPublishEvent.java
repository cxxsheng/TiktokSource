package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatContainerIDManager;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatPublishEvent {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fwh
            public final String a = "luckycatPublishEvent";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            public static boolean LJ(String str, JSONObject jSONObject) throws JSONException {
                InterfaceC1155450g44 luckyCatView;
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                for (String str2 : CollectionsKt___CollectionsKt.toList(((LinkedHashMap) LuckyCatContainerIDManager.LIZ).keySet())) {
                    if (str2 != null && str2.length() != 0) {
                        InterfaceC1152050fya interfaceC1152050fyaLIZ = LuckyCatContainerIDManager.LIZ(str2);
                        JSONObject jSONObject2 = new JSONObject();
                        if (jSONObject != null) {
                            jSONObject2.put("data", jSONObject);
                        }
                        if (interfaceC1152050fyaLIZ != null && (luckyCatView = interfaceC1152050fyaLIZ.getLuckyCatView()) != null) {
                            luckyCatView.sendEvent(str, jSONObject2);
                        }
                    }
                }
                return true;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
                String strOptString = XCollectionsKt.optString(xReadableMap, "eventName", "");
                JSONObject jSONObjectXReadableMapToJSONObject = null;
                XReadableMap xReadableMapOptMap = XCollectionsKt.optMap(xReadableMap, "params", null);
                if (xReadableMapOptMap != null) {
                    jSONObjectXReadableMapToJSONObject = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMapOptMap);
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    if (TextUtils.isEmpty(strOptString)) {
                        jSONObject.put("error_code", 0);
                        jSONObject.put("error_msg", "event name is null");
                        c1151110fx4.LIZ(1, jSONObject, "");
                    } else {
                        if (LJ(strOptString, jSONObjectXReadableMapToJSONObject)) {
                            jSONObject.put("error_code", 1);
                        } else {
                            jSONObject.put("error_code", 0);
                            jSONObject.put("error_msg", "send event error");
                        }
                        c1151110fx4.LIZ(1, jSONObject, "");
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.luc75", "h", "org/json/JSONException", ProfileManager.VERSION);
                    e.getMessage();
                }
            }
        };
    }
}
