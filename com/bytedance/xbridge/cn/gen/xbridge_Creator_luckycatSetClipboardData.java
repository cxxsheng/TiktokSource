package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.utils.ClipboardHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatSetClipboardData {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fwM
            public final String a = "luckycatSetClipboardData";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                String strOptString = XCollectionsKt.optString(xReadableMap, "text", "");
                boolean zOptBoolean = XCollectionsKt.optBoolean(xReadableMap, "is_append_end", false);
                if (!XCollectionsKt.optBoolean(xReadableMap, "is_forced", false)) {
                    LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                    if (!luckyCatConfigManager.isEnableClipboardWrite()) {
                        c1151110fx4.LIZ(-1, new JSONObject(), "disable_write");
                        return;
                    }
                }
                if (zOptBoolean) {
                    LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
                    ClipboardHelper.appendText(luckyCatConfigManager2.getAppContext(), strOptString, "jsb");
                } else {
                    LuckyCatConfigManager luckyCatConfigManager3 = LuckyCatConfigManager.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager3, "LuckyCatConfigManager.getInstance()");
                    ClipboardHelper.setText(luckyCatConfigManager3.getAppContext(), "", strOptString, "jsb");
                }
                c1151110fx4.LIZ(1, new JSONObject(), "success");
            }
        };
    }
}
