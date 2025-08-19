package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.scene.Scene;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatActivate {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fwU
            public final String a = "luckycatActivate";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                LuckyCatConfigManager.getInstance().activate(XCollectionsKt.optString(xReadableMap, Scene.SCENE_SERVICE, ""), C1151070fx0.LIZLLL(xReadableMap, "status"));
                c1151110fx4.LIZ(1, new JSONObject(), "success");
            }
        };
    }
}
