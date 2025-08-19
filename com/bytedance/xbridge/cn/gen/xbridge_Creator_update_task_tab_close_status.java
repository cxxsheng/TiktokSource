package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_update_task_tab_close_status {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fJK
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "update_task_tab_close_status";
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                XCollectionsKt.optBoolean(params, "show_white", false);
                C639802Uv.LIZ(callback, 1, "success", new JSONObject());
            }
        };
    }
}
