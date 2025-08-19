package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatSendSMS {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fyX
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckycatSendSMS";
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
                String strOptString = XCollectionsKt.optString(xReadableMap, MiPushMessage.KEY_CONTENT, "");
                String strOptString2 = XCollectionsKt.optString(xReadableMap, "phoneNumber", "");
                Activity curActivity = getCurActivity();
                JSONObject jSONObject = new JSONObject();
                if (curActivity == null) {
                    jSONObject.put("status", 0);
                    c1151110fx4.LIZ(0, jSONObject, "Context not provided in host");
                    return;
                }
                Intent intent = new Intent("android.intent.action.SENDTO", Uri.fromParts("smsto", strOptString2, null));
                intent.putExtra("sms_body", strOptString);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(curActivity, intent);
                jSONObject.put("status", 1);
                c1151110fx4.LIZ(1, jSONObject, "success");
            }
        };
    }
}
