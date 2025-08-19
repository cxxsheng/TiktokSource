package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatSendCustomReport {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fwd
            public final String a = "luckycatSendCustomReport";

            @Override // X.AbstractC1152060fyb, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                int i = C1151070fx0.LIZ;
                XReadableMap xReadableMapOptMap = XCollectionsKt.optMap(xReadableMap, "data", null);
                if (xReadableMapOptMap != null && xReadableMapOptMap != null) {
                    XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMapOptMap);
                } else {
                    new JSONObject();
                }
                c1151110fx4.LIZ(1, new JSONObject(), "success");
            }
        };
    }
}
