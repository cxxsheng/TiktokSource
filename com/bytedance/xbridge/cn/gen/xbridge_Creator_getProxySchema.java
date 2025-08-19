package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.ss.android.ugc.aweme.goldbooster_api.dummy.ProxySchemaDummyServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_getProxySchema {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fc3
            public final String a = "getProxySchema";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String proxySchema = ProxySchemaDummyServiceImpl.LIZ().getProxySchema(XCollectionsKt.optString(params, "_proxy_id_", ""), null);
                JSONObject jSONObject = new JSONObject();
                if (proxySchema == null) {
                    proxySchema = "";
                }
                jSONObject.put("schemaValue", proxySchema);
                C639802Uv.LIZ(callback, 1, "success", jSONObject);
            }
        };
    }
}
