package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.app.Activity;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatRemoveBackKey {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fxT
            public final String a = "luckycatRemoveBackKey";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                Activity curActivity = getCurActivity();
                if (curActivity == null) {
                    c1151110fx4.LIZ(1, new JSONObject(), "activity is null");
                } else if (curActivity instanceof InterfaceC969190bDe) {
                    C969180bDd.LIZJ(curActivity);
                }
            }
        };
    }
}
