package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.utils.ClipboardHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatGetClipboardData {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fw3
            public final String a = "luckycatGetClipboardData";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                if (!XCollectionsKt.optBoolean(xReadableMap, "is_forced", false)) {
                    LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                    if (!luckyCatConfigManager.isEnableClipboardRead()) {
                        c1151110fx4.LIZ(-1, new JSONObject(), "disable_read");
                        return;
                    }
                }
                LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
                String clipBoardText = ClipboardHelper.getClipBoardText(luckyCatConfigManager2.getAppContext(), "jsb");
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("text", clipBoardText);
                    c1151110fx4.LIZ(1, jSONObject, "success");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.luc33", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    c1151110fx4.LIZ(0, new JSONObject(), th.toString());
                }
            }
        };
    }
}
