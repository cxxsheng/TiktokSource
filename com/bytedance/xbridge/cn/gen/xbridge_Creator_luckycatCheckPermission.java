package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatCheckPermission {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fxl
            public final String a = "luckycatCheckPermission";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
                String[] strArr;
                String str;
                String strOptString = XCollectionsKt.optString(xReadableMap, "permission", "");
                if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                    Map<String, String[]> map = C1151570fxo.b;
                    if (map.containsKey(strOptString)) {
                        strArr = map.get(strOptString);
                    } else {
                        strArr = new String[]{strOptString};
                    }
                    boolean zHasPermissions = LuckyCatConfigManager.getInstance().hasPermissions(getCurActivity(), strArr);
                    JSONObject jSONObject = new JSONObject();
                    if (zHasPermissions) {
                        str = "permitted";
                    } else {
                        str = "denied";
                    }
                    jSONObject.put("status", str);
                    c1151110fx4.LIZ(1, jSONObject, "");
                    return;
                }
                c1151110fx4.LIZ(0, new JSONObject(), "permission is null");
            }
        };
    }
}
