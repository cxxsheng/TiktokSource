package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatUnregisterStepListener {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fxQ
            public final String a = "luckycatUnregisterStepListener";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                LuckyCatConfigManager.getInstance().stopStepMonitor();
                LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                if (luckyCatConfigManager.isSupportPedometer()) {
                    c1151110fx4.LIZ(1, new JSONObject(), "success");
                } else {
                    c1151110fx4.LIZ(0, new JSONObject(), "failed");
                }
            }
        };
    }
}
