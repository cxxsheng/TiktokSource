package com.tt.miniapp.permission.subpage;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C476770Ig4;
import X.C476780Ig5;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.CompoundButton;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.permission.PermissionRequester;
import java.util.List;
import kotlin.jvm.internal.ALambdaS26S1210000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LifeServicePermissionSettingActivity extends BaseSubPermissionSettingActivity {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public boolean com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.tt.miniapp.permission.subpage.BaseSubPermissionSettingActivity, com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.tt.miniapp.permission.subpage.BaseSubPermissionSettingActivity, com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    private final void mpPageShow() {
        Event.builder("mp_retain_info_deauthorize_page_show", this.mAppContext, null, null).flush();
    }

    public void com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        mpPageShow();
    }

    public static void com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(LifeServicePermissionSettingActivity lifeServicePermissionSettingActivity) {
        com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(lifeServicePermissionSettingActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(lifeServicePermissionSettingActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.per.sub1.LifeServicePermissionSettingActivity", "com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(LifeServicePermissionSettingActivity lifeServicePermissionSettingActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(lifeServicePermissionSettingActivity);
        lifeServicePermissionSettingActivity.com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity__onResume$___twin___();
    }

    public static void com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(LifeServicePermissionSettingActivity lifeServicePermissionSettingActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(lifeServicePermissionSettingActivity);
        lifeServicePermissionSettingActivity.com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity__onStart$___twin___();
    }

    public static void com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(LifeServicePermissionSettingActivity lifeServicePermissionSettingActivity) {
        lifeServicePermissionSettingActivity.com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(lifeServicePermissionSettingActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.per.sub1.LifeServicePermissionSettingActivity", "com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final void mpSettingClick(String str, boolean z) {
        String str2;
        Event.Builder builder = Event.builder("mp_retain_info_deauthorize_button_click", this.mAppContext, null, null);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        builder.kv("action_type", str2);
        builder.kv("permission_type", str);
        builder.flush();
    }

    public static void com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(LifeServicePermissionSettingActivity lifeServicePermissionSettingActivity, Bundle bundle) {
        String name = lifeServicePermissionSettingActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(lifeServicePermissionSettingActivity.getSupportFragmentManager());
        }
        lifeServicePermissionSettingActivity.com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity__onCreate$___twin___(bundle);
    }

    @Override // com.tt.miniapp.permission.subpage.BaseSubPermissionSettingActivity, android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        Object tag;
        String string;
        long j;
        if (compoundButton != null && (tag = compoundButton.getTag()) != null && (string = tag.toString()) != null) {
            if (Intrinsics.areEqual(string, "lifeService.address")) {
                PermissionRequester permissionRequester = getPermissionRequester();
                if (permissionRequester != null) {
                    if (z) {
                        j = 1;
                    } else {
                        j = 2;
                    }
                    permissionRequester.requestUpdateLiveAddressAuth(new C476770Ig4(new C476780Ig5(j))).map(new ALambdaS26S1210000_11(this, string, z, compoundButton, 2)).start();
                    return;
                }
                return;
            }
            mpSettingClick(string, z);
            super.onCheckedChanged(compoundButton, z);
        }
    }

    public static boolean com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(LifeServicePermissionSettingActivity lifeServicePermissionSettingActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), lifeServicePermissionSettingActivity.getClass().getName(), null);
        }
        return lifeServicePermissionSettingActivity.com_tt_miniapp_permission_subpage_LifeServicePermissionSettingActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
