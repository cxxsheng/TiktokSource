package com.minigame.merge.miniapp.exit;

import android.app.Application;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniapkExitService extends ContextService<BdpAppContext> {
    public final boolean onGameExit() {
        String launchFrom;
        JSONObject extra;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            launchFrom = schemeInfo.getLaunchFrom();
        } else {
            launchFrom = null;
        }
        if (!Intrinsics.areEqual(launchFrom, "miniapk") || (extra = schemeInfo.getExtra()) == null || (jSONObjectOptJSONObject = extra.optJSONObject("event_extra")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("miniapk_extra")) == null || !Intrinsics.areEqual(jSONObjectOptJSONObject2.optString("close_type", ""), "return")) {
            return false;
        }
        Application applicationContext = getAppContext().getApplicationContext();
        String strOptString = jSONObjectOptJSONObject2.optString("app_package", "");
        String strOptString2 = jSONObjectOptJSONObject2.optString("extra_info", "");
        if (strOptString == null || strOptString.length() == 0) {
            return false;
        }
        Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(applicationContext.getPackageManager(), strOptString);
        if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage != null) {
            intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.setFlags(268435456);
            intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.putExtra("extra_info", strOptString2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(applicationContext, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniapkExitService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
