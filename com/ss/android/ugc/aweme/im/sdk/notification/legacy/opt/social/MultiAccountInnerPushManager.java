package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social;

import X.C0VQK;
import X.C809310ViA;
import X.C809340ViD;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.im.InnerPush;
import com.ss.android.ugc.aweme.im.NotificationInnerPush;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.MultiAccountInnerPushManager;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes13.dex */
public final class MultiAccountInnerPushManager {
    public static final Context LIZ = PlatformAbility.LIZIZ.getApplication().getApplicationContext();

    public static InnerPushMessage LIZIZ(List messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (messages.isEmpty()) {
            return null;
        }
        return (InnerPushMessage) messages.get(messages.size() - 1);
    }

    public static void LJFF(Function0 function0) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new MultiAccountInnerPushManager$runOnUiThread$1(function0, null), 2, null);
    }

    public static void LJI(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), text, 17, 0, 0, -1, 0);
    }

    public static Uri LIZJ(InnerPushMessage innerPushMessage) {
        boolean z;
        Uri uri = null;
        if (innerPushMessage == null) {
            return null;
        }
        String openUrl = innerPushMessage.getOpenUrl();
        if (openUrl != null && openUrl.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                uri = Uri.parse(openUrl);
                return uri;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.so.mul83", "gopuri", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return uri;
    }

    @JvmStatic
    public static final void LIZLLL(InnerPushMessage message, Function1<? super Boolean, Unit> callBack) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Uri uriLIZJ = LIZJ(message);
        if (uriLIZJ != null) {
            queryParameter = uriLIZJ.getQueryParameter("sec_target_uid");
        } else {
            queryParameter = null;
        }
        AccountProxyService.loginService().LJJII(queryParameter, callBack);
    }

    public static void LIZ(InnerPushMessage innerPushMessage, final InnerPush pushType) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(pushType, "pushType");
        AccountProxyService.loginService().LJJI("click inner push");
        final Uri uriLIZJ = LIZJ(innerPushMessage);
        if (uriLIZJ == null || (queryParameter = uriLIZJ.getQueryParameter("sec_target_uid")) == null) {
            queryParameter = "";
        }
        if (!AccountProxyService.loginService().LJIIZILJ(uriLIZJ, pushType)) {
            String string = LIZ.getString(R.string.__res_0x7f113be8);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            LJI(string);
            AccountProxyService.loginService().LJIIL(pushType);
            return;
        }
        final Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            String string2 = LIZ.getString(R.string.__res_0x7f113be8);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            LJI(string2);
            AccountProxyService.loginService().LJIIL(pushType);
            return;
        }
        C0VQK c0vqk = new C0VQK() { // from class: X.0ViC
            @Override // X.C0VQK
            public final void onSuccess() {
                if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                    AccountProxyService.loginService().LJJI("当前处于未成年人模式,停止跳转会话页");
                } else {
                    Intent intentP0 = PlatformAbility.LIZIZ.getAwemeMain().P0(topActivity, uriLIZJ, pushType);
                    ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("站内 push startActivity, intent: ");
                    sb.append(intentP0);
                    iLoginServiceLoginService.LJJI(StringBuilderCache.release(sb));
                    if (intentP0 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(topActivity, intentP0);
                    }
                    if (Intrinsics.areEqual(pushType, NotificationInnerPush.INSTANCE)) {
                        Context context = MultiAccountInnerPushManager.LIZ;
                        HashMap map = new HashMap();
                        map.put("account_type", "interaction");
                        map.put("action_type", "click_multi_account_inner_push");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_notice", map, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.MultiAccountInnerPushManager", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.MultiAccountInnerPushManager", "logInnerPushClickEvent", "()V", "0");
                    }
                }
                AccountProxyService.loginService().LJIIL(pushType);
            }

            @Override // X.C0VQK
            public final void onError(Integer num, String str) {
                ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ISwitchCallback error, errorCode:");
                sb.append(num);
                sb.append(".errorMsg:");
                sb.append(str);
                iLoginServiceLoginService.LJJI(StringBuilderCache.release(sb));
                String string3 = MultiAccountInnerPushManager.LIZ.getString(R.string.__res_0x7f113be8);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                MultiAccountInnerPushManager.LJI(string3);
                AccountProxyService.loginService().LJIIL(pushType);
            }
        };
        C809340ViD c809340ViD = new C809340ViD();
        c809340ViD.LIZ = queryParameter;
        c809340ViD.LIZIZ = pushType;
        c809340ViD.LIZJ = true;
        AccountProxyService.loginService().LJIIIZ(topActivity, new C809310ViA(c809340ViD), c0vqk);
    }

    public static boolean LJ(Uri uri, InnerPushMessage message) {
        String title;
        String openUrl;
        Intrinsics.checkNotNullParameter(message, "message");
        if (uri == null) {
            return false;
        }
        ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开始账号切换检测,openurl = ");
        sb.append(uri);
        iLoginServiceLoginService.LJJI(StringBuilderCache.release(sb));
        String text = message.getText();
        if (text != null && text.length() != 0 && (title = message.getTitle()) != null && title.length() != 0 && (openUrl = message.getOpenUrl()) != null && openUrl.length() != 0) {
            return AccountProxyService.loginService().LJJJIL(uri);
        }
        AccountProxyService.loginService().LJJI("message 中的 text, title 或 openUrl 字段为空");
        return false;
    }
}
