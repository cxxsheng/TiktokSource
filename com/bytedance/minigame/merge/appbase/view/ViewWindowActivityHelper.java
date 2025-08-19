package com.bytedance.minigame.merge.appbase.view;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindowRoot;
import java.util.UUID;

/* loaded from: classes10.dex */
public class ViewWindowActivityHelper {
    public static void showWithViewWindow(Context context, ViewWindowRoot viewWindowRoot) {
        Intent intent = new Intent(context, (Class<?>) ViewWindowActivity.class);
        intent.setFlags(268435456);
        String string = UUID.randomUUID().toString();
        ViewWindowActivity.viewWindowRootMap.put(string, viewWindowRoot);
        intent.putExtra("view_key", string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
