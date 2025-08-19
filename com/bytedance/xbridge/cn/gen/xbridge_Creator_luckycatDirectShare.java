package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.app.Activity;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatDirectShare {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fxe
            public final String a = "luckycatDirectShare";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                Activity curActivity = getCurActivity();
                if (curActivity != null) {
                    if (LuckyCatConfigManager.getInstance().share(curActivity, C1IF5.LIZ(XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMap)))) {
                        c1151110fx4.LIZ(1, new JSONObject(), "success");
                        return;
                    } else {
                        c1151110fx4.LIZ(1, new JSONObject(), "failed");
                        return;
                    }
                }
                c1151110fx4.LIZ(0, new JSONObject(), "context_null");
            }
        };
    }
}
