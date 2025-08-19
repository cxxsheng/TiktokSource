package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.content.SharedPreferences;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatHandleDataXBridge {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fy2
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckycatHandleDataXBridge";
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                String spDataString = C1150310fvm.LIZ().LIZJ("luckycat_ad_data", "");
                Intrinsics.checkExpressionValueIsNotNull(spDataString, "spDataString");
                if (spDataString.length() > 0) {
                    JSONObject jSONObject = new JSONObject(spDataString);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("spDataString: ");
                    sb.append(spDataString);
                    C1160410gC4.LIZJ("LuckyCatHandleDataXBridge", StringBuilderCache.release(sb));
                    c1151110fx4.LIZ(1, jSONObject, "success");
                    return;
                }
                c1151110fx4.LIZ(1, new JSONObject(), "failed");
                SharedPreferences.Editor editorEdit = C1150310fvm.LIZ().LIZ.edit();
                editorEdit.remove("luckycat_ad_data");
                editorEdit.commit();
            }
        };
    }
}
