package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatCheckAppsInstalled {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fw5
            public final String a = "luckycatCheckAppsInstalled";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                int i;
                JSONArray jSONArrayLIZ = C1151070fx0.LIZ(xReadableMap, "pkg_list");
                JSONObject jSONObject = new JSONObject();
                if (jSONArrayLIZ != null) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        int length = jSONArrayLIZ.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            String string = JSONArrayProtectorUtils.getString(jSONArrayLIZ, i2);
                            Intrinsics.checkExpressionValueIsNotNull(string, "appList.getString(i)");
                            if (C0IJR.LIZIZ(string)) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            jSONObject2.put(string, i);
                        }
                        jSONObject.put("apps_installed", jSONObject2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.luc86", "h", "java/lang/Throwable", ProfileManager.VERSION);
                        c1151110fx4.LIZ(0, jSONObject, th.toString());
                        return;
                    }
                }
                c1151110fx4.LIZ(1, jSONObject, "success");
            }
        };
    }
}
