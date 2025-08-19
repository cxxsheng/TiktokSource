package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatIsStepCountSupport {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fxv
            public final String a = "luckycatIsStepCountSupport";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                if (!LuckyCatConfigManager.getInstance().hasPermission(getCurActivity(), "android.permission.ACTIVITY_RECOGNITION") && C1151660fxx.LIZ()) {
                    C1151660fxx.LIZIZ(c1151110fx4, -6, false, false, false, "no activity recognition permission");
                    return;
                }
                LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                if (!luckyCatConfigManager.isPedometerSDKInit()) {
                    C1151660fxx.LIZIZ(c1151110fx4, -16, false, true, false, "pedometer not init");
                    return;
                }
                LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
                if (luckyCatConfigManager2.isSupportPedometer()) {
                    C1151660fxx.LIZIZ(c1151110fx4, 1, true, true, true, "pedometer is support");
                } else {
                    C1151660fxx.LIZIZ(c1151110fx4, -1000, false, true, true, "physical pedometer not work");
                }
            }
        };
    }
}
