package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.app.Activity;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckycat.impl.browser.LuckyCatBrowserActivity;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatHideView {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fxk
            public final String a = "luckycatHideView";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                String strOptString = XCollectionsKt.optString(xReadableMap, "view", "");
                Activity curActivity = getCurActivity();
                if (curActivity instanceof LuckyCatBrowserActivity) {
                    ((LuckyCatBrowserActivity) curActivity).Z3(strOptString);
                    c1151110fx4.LIZ(1, new JSONObject(), "success");
                } else {
                    c1151110fx4.LIZ(1, new JSONObject(), "not LuckyCatBrowserActivity");
                }
            }
        };
    }
}
