package com.ss.android.ugc.aweme.zhima;

import X.C0VMG;
import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1279010jHM;
import X.C18B4;
import X.C930890aDs;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveDummyActivity;
import com.ss.android.ugc.aweme.live.LiveDummyTransparentActivity;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.List;

/* loaded from: classes38.dex */
public class ZhiMaInterActivity extends C0XE4 {
    public String a;

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.zhi.ZhiMaInterActivity", "com_ss_android_ugc_aweme_zhima_ZhiMaInterActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.zhi.ZhiMaInterActivity", "com_ss_android_ugc_aweme_zhima_ZhiMaInterActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        Activity activityLJIIJJI;
        Class cls;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        String stringExtra3 = getIntent().getStringExtra("type");
        if (TextUtils.isEmpty(stringExtra3)) {
            stringExtra3 = "other";
        }
        C930890aDs.LJIILLIIL("livesdk_enter_verify_if_douyin_verify", stringExtra3);
        if (stringExtra3.startsWith("live&")) {
            this.a = "live";
            C930890aDs.LJIILLIIL("livesdk_enter_verify_if_live", "live");
            String[] strArrSplit = stringExtra3.split("&");
            int length = strArrSplit.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str = strArrSplit[i];
                if (!TextUtils.isEmpty(str) && str.startsWith("account_type")) {
                    String[] strArrSplit2 = str.split("=");
                    if (strArrSplit2.length >= 2) {
                        stringExtra = strArrSplit2[1];
                    }
                } else {
                    i++;
                }
            }
            stringExtra = null;
            stringExtra2 = "live_take";
        } else {
            stringExtra = getIntent().getStringExtra("account_type");
            stringExtra2 = getIntent().getStringExtra("enter_from");
            this.a = stringExtra3;
        }
        if (AccountProxyService.userService().getCurUser() != null && AccountProxyService.userService().getCurUser().getBindPhone() != null && AccountProxyService.userService().getCurUser().getBindPhone().isEmpty() && !this.a.equals("live")) {
            ((C0VMG) AccountProxyService.bindService()).LIZIZ(this, "", null, null);
            finish();
            return;
        }
        if (LiveOuterService.LLLLLLIL().getLive() == null) {
            finish();
            return;
        }
        String strRelease = (String) LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("live_verify_url", "https://webcast.amemv.com/falcon/webcast_douyin/page/certification/index.html?hide_nav_bar=1&__live_platform__=webcast");
        ILive live = LiveOuterService.LLLLLLIL().getLive();
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = (Boolean) live.getLiveSettingValue("live_verify_intercept_back", bool);
        if (TextUtils.equals(this.a, "live") && bool2.booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append("&intercept_back=1");
            strRelease = StringBuilderCache.release(sb);
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("&account_type=");
            sb2.append(stringExtra);
            strRelease = StringBuilderCache.release(sb2);
        }
        boolean zLIZJ = C1279010jHM.LIZJ(this, this.a);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append("&isArtiCertification=");
        sb3.append(zLIZJ);
        String strRelease2 = StringBuilderCache.release(sb3);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", stringExtra2);
        eventMapBuilderNewBuilder.appendParam("useZhima", Boolean.valueOf(zLIZJ));
        eventMapBuilderNewBuilder.appendParam("_param_live_platform", "live");
        eventMapBuilderNewBuilder.appendParam("event_page", "live_take_page");
        eventMapBuilderNewBuilder.appendParam("event_belong", "live_take");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_enter_verify_start", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.story.live.LiveLogger", "com.ss.android.ugc.aweme.story.live.LiveLogger", "logVerifyStart", "(Ljava/lang/String;Ljava/lang/String;Z)V", ProfileManager.VERSION);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease2);
        sb4.append("&type=");
        sb4.append(stringExtra3);
        String strRelease3 = StringBuilderCache.release(sb4);
        String stringExtra4 = getIntent().getStringExtra("type");
        if (!TextUtils.isEmpty(stringExtra4)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("http://fake_path?");
            sb5.append(stringExtra4);
            if (TextUtils.equals(Uri.parse(StringBuilderCache.release(sb5)).getQueryParameter("enter_from"), "from_small_game") && ((Boolean) LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("use_half_screen_verify_h5", bool)).booleanValue()) {
                String str2 = (String) LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("verify_half_screen_h5_url", "sslocal://webcast_webview?type=popup&gravity=bottom&height_percent=60&landscape_custom_width=1&hide_nav_bar=1&hide_status_bar=0&url=https%3A%2F%2Fwebcast.amemv.com%2Ffalcon%2Fwebcast_douyin%2Fpage%2Fcertification%2Findex.html%3Fenter_from%3Dfrom_small_game%26hide_nav_bar%3D1%26hide_status_bar%3D0%26app_theme%3Dlight");
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("is_half_screen", true);
                LiveOuterService.LLLLLLIL().LLL().getClass();
                new C18B4();
                if (!C18B4.LJFF() || (activityLJIIJJI = C18B4.LJIIJJI(this)) == null) {
                    activityLJIIJJI = this;
                }
                if (bundle2.getBoolean("is_half_screen", false)) {
                    cls = LiveDummyTransparentActivity.class;
                } else {
                    cls = LiveDummyActivity.class;
                }
                Intent intent = new Intent(activityLJIIJJI, (Class<?>) cls);
                bundle2.putString("url", str2);
                bundle2.putBoolean("show_progress", false);
                intent.putExtra("intent_type", 5);
                intent.putExtras(bundle2);
                int intExtra = intent.getIntExtra("request_code", 0);
                if (intExtra != 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activityLJIIJJI, intent, intExtra);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityLJIIJJI, intent);
                }
                finish();
                return;
            }
        }
        LiveOuterService.LLLLLLIL().LLL().LIZ(strRelease3, new Bundle(), this);
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
