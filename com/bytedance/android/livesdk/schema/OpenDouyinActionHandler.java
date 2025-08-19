package com.bytedance.android.livesdk.schema;

import X.C1606010rmm;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.OpenDouyinSchemaModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes25.dex */
public final class OpenDouyinActionHandler implements IBaseSchemaHandler<OpenDouyinSchemaModel> {
    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        return false;
    }

    private final void goToMarket(Context context) {
        if (!C1606010rmm.LIZIZ.action().openMarket(context, "com.ss.android.ugc.aweme")) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.ss.android.ugc.aweme"));
                intent.addFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            } catch (ActivityNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.sc.OpenDouyinActionHandler", "goToMarket", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                ToastUtil.centerToast("您的手机没有安装Android应用市场", 0);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, OpenDouyinSchemaModel openDouyinSchemaModel) {
        if (openDouyinSchemaModel == null || openDouyinSchemaModel.getUri() == null || context == null) {
            return false;
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(context.getPackageManager(), "com.ss.android.ugc.aweme") != null) {
            Intent intent = new Intent();
            intent.setData(openDouyinSchemaModel.getUri());
            intent.setFlags(268435456);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            return true;
        }
        goToMarket(context);
        return true;
    }
}
