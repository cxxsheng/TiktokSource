package com.ss.android.ugc.aweme.environment;

import android.app.Application;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;

/* loaded from: classes23.dex */
public class EnvironmentTips {
    public static void alertDialog(int i) {
        if (1 == i) {
            Application application = ApplicationHolder.getApplication();
            Intent intent = new Intent(application, (Class<?>) DialogWarningTipsActivity.class);
            intent.putExtra("type", 1);
            intent.setFlags(268435456);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(application, intent);
            return;
        }
        if (2 != i) {
            return;
        }
        Application application2 = ApplicationHolder.getApplication();
        Intent intent2 = new Intent(application2, (Class<?>) DialogWarningTipsActivity.class);
        intent2.putExtra("type", 2);
        intent2.setFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(application2, intent2);
    }
}
