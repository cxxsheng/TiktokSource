package com.bytedance.xbridge.cn.gen;

import android.text.TextUtils;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_preloadTimor {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fng
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "preloadTimor";
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String strOptString = XCollectionsKt.optString(params, "schema", "");
                if (TextUtils.isEmpty(strOptString)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("err_msg", "schema is empty");
                    C639802Uv.LIZ(callback, 0, "fail", jSONObject);
                } else {
                    MiniAppServiceProxy.inst().getService().preloadMiniApp(strOptString);
                    C639802Uv.LIZ(callback, 1, "success", new JSONObject());
                }
            }
        };
    }
}
