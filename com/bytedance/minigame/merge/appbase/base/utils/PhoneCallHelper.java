package com.bytedance.minigame.merge.appbase.base.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class PhoneCallHelper {
    public static void markPhoneCall(Context context, String str) {
        if (str.startsWith("tel:")) {
            str = str.replace("tel:", "");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tel:");
        sb.append(str);
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse(StringBuilderCache.release(sb)));
        intent.setFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
