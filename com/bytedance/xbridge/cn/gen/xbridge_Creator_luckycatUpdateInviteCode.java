package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatUpdateInviteCode {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fw2
            public final String a = "luckycatUpdateInviteCode";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                C1150310fvm.LIZ().LJI("self_invite_code", XCollectionsKt.optString(xReadableMap, "invite_code", ""));
                c1151110fx4.LIZ(1, new JSONObject(), "success");
            }
        };
    }
}
