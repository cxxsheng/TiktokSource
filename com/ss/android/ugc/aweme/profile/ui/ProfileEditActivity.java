package com.ss.android.ugc.aweme.profile.ui;

import X.C0L5F;
import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditFragmentV2;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ProfileEditActivity extends AmeSSActivity {
    public static final /* synthetic */ int b = 0;
    public C0L5F a;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        this.a.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparent(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.fitsSystemWindows(false);
        immersionBarWith.fullScreen(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.ProfileEditActivity", "com_ss_android_ugc_aweme_profile_ui_ProfileEditActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pr.ui.ProfileEditActivity", "com_ss_android_ugc_aweme_profile_ui_ProfileEditActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void init() {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        C0L5F c0l5f = (C0L5F) getSupportFragmentManager().findFragmentByTag("user_profile_edit_fragment");
        this.a = c0l5f;
        if (c0l5f == null) {
            ProfileEditFragmentV2 profileEditFragmentV2 = new ProfileEditFragmentV2();
            this.a = profileEditFragmentV2;
            Bundle bundle = new Bundle();
            if (getIntent() != null) {
                bundle.putInt("jump_school_edit", getIntent().getIntExtra("jump_school_edit", 0));
                if (TextUtils.equals(getIntent().getStringExtra("enter_from"), "message")) {
                    bundle.putInt("need_focus_id_input", 3);
                } else {
                    bundle.putInt("need_focus_id_input", getIntent().getIntExtra("need_focus_id_input", 0));
                }
                bundle.putInt("need_focus_id_input", getIntent().getIntExtra("need_focus_id_input", 0));
                bundle.putString("enter_from", getIntent().getStringExtra("enter_from"));
                bundle.putString("enter_method", getIntent().getStringExtra("enter_method"));
                bundle.putString("type", getIntent().getStringExtra("type"));
                bundle.putString("ugptasktoken", getIntent().getStringExtra("ugptasktoken"));
                if (getIntent() != null) {
                    bundle.putString("activity_id", getIntent().getStringExtra("activity_id"));
                    bundle.putString(MiPushMessage.KEY_TOPIC, getIntent().getStringExtra(MiPushMessage.KEY_TOPIC));
                    bundle.putString("task_token", getIntent().getStringExtra("task_token"));
                }
                bundle.putString("profile_edit_enter_method", getIntent().getStringExtra("profile_edit_enter_method"));
                bundle.putString("show_edit_flow", getIntent().getStringExtra("show_edit_flow"));
                bundle.putString("mob_params", getIntent().getStringExtra("mob_params"));
                bundle.putBoolean("set_live_forenotice_time", getIntent().getBooleanExtra("set_live_forenotice_time", false));
            }
            profileEditFragmentV2.setArguments(bundle);
            fragmentTransactionBeginTransaction.replace(R.id.hkp, this.a, "user_profile_edit_fragment");
        }
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            if (!this.a.uV(motionEvent) && !super.dispatchTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        if (this.a.uV(motionEvent) || super.dispatchTouchEvent(motionEvent)) {
            z = true;
        }
        OperateMonitor.LIZJ(motionEvent);
        return z;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (getIntent().getBooleanExtra("need_right_to_left_enter_anim", false)) {
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2a04);
        getWindow().setSoftInputMode(48);
        init();
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060004);
        Window window = getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
    }

    public static void X3(Activity activity, Bundle bundle) {
        if (activity == null) {
            return;
        }
        if (bundle == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(activity, (Class<?>) ProfileEditActivity.class));
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) ProfileEditActivity.class);
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r5, int r6, android.content.Intent r7) {
        /*
            r4 = this;
            java.lang.String r1 = "onActivityResult"
            java.lang.String r0 = "activity"
            boolean r3 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r4, r1, r0)
            com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil r0 = com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil.INSTANCE
            boolean r0 = r0.isInit()
            if (r0 == 0) goto L1b
            java.lang.Class r0 = r4.getClass()
            java.lang.String r0 = r0.getSimpleName()
            com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil.callOnActivityResult(r0)
        L1b:
            super.onActivityResult(r5, r6, r7)
            X.0L5F r0 = r4.a
            r0.onActivityResult(r5, r6, r7)
            X.0L5F r0 = r4.a
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditFragmentV2
            r2 = 0
            if (r0 == 0) goto L56
            if (r6 != 0) goto L52
            if (r7 == 0) goto L52
            java.lang.String r0 = "extra_restart_gallery"
            boolean r0 = r7.getBooleanExtra(r0, r2)
            if (r0 == 0) goto L5a
            X.0L5F r0 = r4.a
            com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditFragmentV2 r0 = (com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditFragmentV2) r0
            com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditAvatarHelper r1 = r0.p
            if (r1 != 0) goto L44
            java.lang.String r0 = "mProfileEditAvatarHelper"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r1 = 0
        L44:
            com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter r0 = r1.e
            if (r0 == 0) goto L52
            r0.enableGalleryActivityAnimation(r2)
            com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter r1 = r1.e
            r0 = 11
            r1.chooseImage(r0)
        L52:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r3)
            return
        L56:
            if (r6 != 0) goto L52
            if (r7 == 0) goto L52
        L5a:
            java.lang.String r0 = "extra_need_try_finish_social_campaign_modify_avatar_task"
            boolean r0 = r7.getBooleanExtra(r0, r2)
            if (r0 == 0) goto L52
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r1 = "topic"
            java.lang.String r0 = "modify_avatar"
            r2.putString(r1, r0)
            com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj r0 = com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj.INSTANCE
            com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager r0 = r0.getSocialCampaignManager()
            r0.LJFF(r2)
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.ProfileEditActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRequestPermissionsResult(int r11, java.lang.String[] r12, int[] r13) {
        /*
            r10 = this;
            boolean r0 = com.ss.android.ugc.aweme.experiment.LocationStateOptAB.isCacheEnable()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "permission-activity"
            com.ss.android.ugc.aweme.utils.LocationStateHelper.dispatchStateChanged(r0)
        Lb:
            r2 = 102611(0x190d3, float:1.43789E-40)
            r6 = r10
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L5f
            r0 = 3
            java.lang.Object[] r7 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            r1 = 0
            r7[r1] = r0
            r0 = 1
            r7[r0] = r12
            r0 = 2
            r7[r0] = r13
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L5f
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I[Ljava/lang/String;[I)V"
            r9.<init>(r1, r0)
            r0 = -546412582(0xffffffffdf6e67da, float:-1.7178939E19)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 102611(0x190d3, float:1.43789E-40)
            java.lang.String r4 = "com/ss/android/ugc/aweme/base/activity/AmeSSActivity"
            java.lang.String r5 = "onRequestPermissionsResult"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L5f
        L52:
            r0 = 1001(0x3e9, float:1.403E-42)
            if (r11 == r0) goto L5b
            r0 = 65282(0xff02, float:9.148E-41)
            if (r11 != r0) goto L5e
        L5b:
            com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils.onRequestPermissionsResult(r6, r11, r12, r13)
        L5e:
            return
        L5f:
            super.onRequestPermissionsResult(r11, r12, r13)
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.ProfileEditActivity.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }
}
