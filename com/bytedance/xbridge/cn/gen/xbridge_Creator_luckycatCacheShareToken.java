package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatCacheShareToken {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fw9
            public final String a = "luckycatCacheShareToken";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                Context appContext = luckyCatConfigManager.getAppContext();
                JSONObject jSONObject = new JSONObject();
                try {
                    if (appContext != null) {
                        String strOptString = XCollectionsKt.optString(xReadableMap, "token", "");
                        if (TextUtils.isEmpty(strOptString)) {
                            jSONObject.put("error_code", -1);
                            jSONObject.put("error_msg", "token is empty");
                            c1151110fx4.LIZ(0, jSONObject, "failed");
                            return;
                        } else if (LuckyCatConfigManager.getInstance().cacheShareTokenContent(appContext, strOptString)) {
                            jSONObject.put("error_code", 1);
                            jSONObject.put("error_msg", "success");
                            c1151110fx4.LIZ(1, jSONObject, "success");
                            return;
                        } else {
                            jSONObject.put("error_code", -1);
                            jSONObject.put("error_msg", "cache failed");
                            c1151110fx4.LIZ(0, jSONObject, "failed");
                            return;
                        }
                    }
                    jSONObject.put("error_code", -1);
                    jSONObject.put("error_msg", "context_null");
                    c1151110fx4.LIZ(0, jSONObject, "failed");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.luc85", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    c1151110fx4.LIZ(0, jSONObject, "failed");
                }
            }
        };
    }
}
