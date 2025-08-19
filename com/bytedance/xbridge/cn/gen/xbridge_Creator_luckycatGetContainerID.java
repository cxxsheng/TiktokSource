package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatGetContainerID {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fxG
            public final String a = "luckycatGetContainerID";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
                String containerID;
                JSONObject jSONObject = new JSONObject();
                InterfaceC1152050fya interfaceC1152050fyaLIZIZ = LIZIZ();
                if (interfaceC1152050fyaLIZIZ == null || (containerID = interfaceC1152050fyaLIZIZ.getContainerID()) == null) {
                    containerID = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                jSONObject.put("container_id", containerID);
                c1151110fx4.LIZ(1, jSONObject, "");
            }
        };
    }
}
