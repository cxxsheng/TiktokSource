package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatWebViewSettings {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fwV
            public final String a = "luckycatWebViewSettings";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                int iLIZLLL = C1151070fx0.LIZLLL(xReadableMap, "text_zoom");
                if (iLIZLLL < 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("text zoom ");
                    sb.append(iLIZLLL);
                    sb.append(" error");
                    c1151110fx4.LIZ(0, new JSONObject(), StringBuilderCache.release(sb));
                    return;
                }
                c1151110fx4.LIZ(1, new JSONObject(), "success");
            }
        };
    }
}
