package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatCheckFunctionSwitch {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fwF
            public final String a = "luckycatCheckFunctionSwitch";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
                JSONArray jSONArrayLIZ = C1151070fx0.LIZ(xReadableMap, "function_list");
                if (jSONArrayLIZ != null && jSONArrayLIZ.length() > 0) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        int length = jSONArrayLIZ.length();
                        for (int i = 0; i < length; i++) {
                            String strOptString = jSONArrayLIZ.optString(i);
                            if (strOptString != null) {
                                arrayList.add(strOptString);
                            }
                        }
                        String json = GsonProtectorUtils.toJson(new Gson(), C0HME.LIZ(getCurActivity(), arrayList));
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("function_switch", new JSONArray(json));
                        c1151110fx4.LIZ(1, jSONObject, "success");
                        return;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.luc53", "h", "org/json/JSONException", ProfileManager.VERSION);
                        c1151110fx4.LIZ(0, new JSONObject(), "failed");
                        e.getLocalizedMessage();
                        return;
                    }
                }
                c1151110fx4.LIZ(0, new JSONObject(), "failed");
            }
        };
    }
}
