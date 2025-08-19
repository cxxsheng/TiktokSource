package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatOpenApp {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fwC
            public final String a = "luckycatOpenApp";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
                int i;
                boolean zLIZLLL;
                int i2;
                String strOptString = XCollectionsKt.optString(xReadableMap, "pkg_name", "");
                String strOptString2 = XCollectionsKt.optString(xReadableMap, AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, "");
                String strOptString3 = XCollectionsKt.optString(xReadableMap, "url", "");
                JSONObject jSONObject = new JSONObject();
                try {
                    if (C0IJR.LIZIZ(strOptString)) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject.put("install_status", i);
                    Activity curActivity = getCurActivity();
                    if (curActivity != null) {
                        if (!TextUtils.isEmpty(strOptString3)) {
                            zLIZLLL = LuckyCatConfigManager.getInstance().openHostSchema(curActivity, strOptString3);
                        } else {
                            zLIZLLL = C0IJR.LIZLLL(curActivity, strOptString, strOptString2);
                        }
                        if (zLIZLLL) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        jSONObject.put("open_status", i2);
                        if (zLIZLLL) {
                            c1151110fx4.LIZ(1, jSONObject, "success");
                            return;
                        } else {
                            c1151110fx4.LIZ(0, jSONObject, "failed");
                            return;
                        }
                    }
                    c1151110fx4.LIZ(0, new JSONObject(), "failed");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.luc89", "h", "org/json/JSONException", ProfileManager.VERSION);
                    c1151110fx4.LIZ(0, new JSONObject(), e.toString());
                    e.getMessage();
                }
            }
        };
    }
}
