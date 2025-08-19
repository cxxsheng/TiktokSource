package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_dyLiteCloseUGPage {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0flk
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "dyLiteCloseUGPage";
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                C1145950fok.LIZ();
                C639802Uv.LIZ(callback, 1, "success", new JSONObject());
            }
        };
    }
}
