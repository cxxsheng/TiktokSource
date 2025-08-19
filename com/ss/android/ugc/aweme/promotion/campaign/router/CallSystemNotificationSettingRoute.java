package com.ss.android.ugc.aweme.promotion.campaign.router;

import X.C0HDD;
import X.C1105550ela;
import X.C1105700elp;
import X.C1105920emB;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.promotion.campaign.task.SwitchOnOuterPushTask;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class CallSystemNotificationSettingRoute implements IInterceptor {
    public static final C1105920emB Companion = new Object() { // from class: X.0emB
    };

    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "CallSystemNotificationSettingRoute";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    private final void doSthBeforeJump(RouteIntent routeIntent) {
        saveSocialCampaignTaskState(routeIntent);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        if (routeIntent == null) {
            return false;
        }
        Uri uri = routeIntent.getUri();
        String path = null;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        if (!Intrinsics.areEqual(host, "system")) {
            return false;
        }
        Uri uri2 = routeIntent.getUri();
        if (uri2 != null) {
            path = uri2.getPath();
        }
        if (!Intrinsics.areEqual(path, "/notification_setting")) {
            return false;
        }
        return true;
    }

    private final void saveSocialCampaignTaskState(RouteIntent routeIntent) {
        Uri uri;
        String url = routeIntent.getUrl();
        if (url != null && (uri = Uri.parse(url)) != null) {
            String queryParameter = uri.getQueryParameter("activity_id");
            String queryParameter2 = uri.getQueryParameter(MiPushMessage.KEY_TOPIC);
            String queryParameter3 = uri.getQueryParameter("task_token");
            if (queryParameter != null && !StringsKt__StringsKt.isBlank(queryParameter) && queryParameter2 != null && !StringsKt__StringsKt.isBlank(queryParameter2) && queryParameter3 != null && !StringsKt__StringsKt.isBlank(queryParameter3)) {
                C1105700elp c1105700elp = new C1105700elp(queryParameter, queryParameter2, queryParameter3);
                if (Intrinsics.areEqual(c1105700elp.LIZIZ, "switch_on_outer_push")) {
                    Keva kevaLIZIZ = SwitchOnOuterPushTask.LIZIZ();
                    kevaLIZIZ.storeBoolean("jumped_to_notification_setting_flag", true);
                    kevaLIZIZ.storeString("activity_id", c1105700elp.LIZ);
                    kevaLIZIZ.storeString("task_token", c1105700elp.LIZJ);
                }
            }
        }
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Context applicationContext;
        if (routeIntent == null) {
            return true;
        }
        if (context == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        } else {
            applicationContext = context;
        }
        doSthBeforeJump(routeIntent);
        C1105550ela.LIZ("CallSystemNotificationSettingRoute.onInterceptRoute: context=" + applicationContext + '}');
        if (Build.VERSION.SDK_INT >= 26) {
            Intent intent = new Intent();
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", applicationContext.getPackageName());
            intent.putExtra("android.provider.extra.CHANNEL_ID", applicationContext.getApplicationInfo().uid);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(applicationContext, intent);
            return true;
        }
        try {
            C0HDD.LIZLLL(applicationContext);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro17.cam.ro.cal18", "ointrou", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(applicationContext, new Intent("android.settings.SETTINGS"));
            return true;
        }
    }
}
