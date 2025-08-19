package com.ss.android.ugc.aweme.pizza_impl.mob;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class BasePzSLO {
    public static void LIZIZ(int i, String event, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ(event, i, jSONObject, null, null);
    }

    public static void LIZ(String event, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (jSONObject != null) {
            if (AccountProxyService.userService().isLogin()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("is_login", str);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pz_");
        sb.append(event);
        ApmAgent.monitorStatusAndEvent(StringBuilderCache.release(sb), i, jSONObject, jSONObject2, jSONObject3);
    }
}
