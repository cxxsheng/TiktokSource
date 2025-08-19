package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatGetStatusBarHeight {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fx3
            public final String a = "luckycatGetStatusBarHeight";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                try {
                    LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                    int iLIZ = C19843412dh.LIZ(luckyCatConfigManager.getAppContext(), false);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("status_bar_height", Integer.valueOf(iLIZ));
                    c1151110fx4.invoke(C1151070fx0.LIZJ("success", linkedHashMap));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.luc61", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    th.getMessage();
                }
            }
        };
    }
}
