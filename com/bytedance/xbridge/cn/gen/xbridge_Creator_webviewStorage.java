package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge_Creator_webviewStorage {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0KTt
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "webviewStorage";
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Map<String, String> map = C522350KTu.LIZ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("code", 1);
                linkedHashMap.put("msg", "success");
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                linkedHashMap.put("data", jSONObject);
                callback.invoke(linkedHashMap);
            }
        };
    }
}
