package com.tt.miniapp.activity;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class KeepLiveManager {
    public WeakReference<KeepActivity> reference;

    public static class Holder {
        public static KeepLiveManager instance = new KeepLiveManager();
    }

    public static KeepLiveManager getInst() {
        return Holder.instance;
    }

    public KeepLiveManager() {
    }

    public void finishKeepLiveActivity() {
        WeakReference<KeepActivity> weakReference = this.reference;
        if (weakReference != null && weakReference.get() != null) {
            this.reference.get().finish();
        }
    }

    public void setKeepLiveActivity(KeepActivity keepActivity) {
        this.reference = new WeakReference<>(keepActivity);
    }

    public void startKeepLiveActivity(Context context) {
        Intent intent = new Intent(context, (Class<?>) KeepActivity.class);
        intent.addFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
