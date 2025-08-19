package com.ss.android.ugc.aweme.setting.ui;

import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1669160tQd;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS6S0110000_2;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPIPService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SettingPIPActivity extends C0XE4 {
    public TextView a;
    public CommonItemView b;
    public Boolean c;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d3271;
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.SettingPIPActivity", "com_ss_android_ugc_aweme_setting_ui_SettingPIPActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.SettingPIPActivity", "com_ss_android_ugc_aweme_setting_ui_SettingPIPActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        Boolean boolValueOf;
        String str;
        super.onDestroy();
        Boolean bool = this.c;
        CommonItemView commonItemView = this.b;
        if (commonItemView != null) {
            boolValueOf = Boolean.valueOf(commonItemView.LJIIIZ());
        } else {
            boolValueOf = null;
        }
        boolean z = true;
        if (!Intrinsics.areEqual(bool, boolValueOf)) {
            CommonItemView commonItemView2 = this.b;
            if (commonItemView2 != null && commonItemView2.LJIIIZ()) {
                str = "open";
            } else {
                str = "off";
            }
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("to_status", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_mode_setting", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingPIPActivity", "com.ss.android.ugc.aweme.setting.ui.SettingPIPActivity", "mobPIPSetting", "()V", "0");
        }
        IPIPService pIPService = FeedPinchService.INSTANCE.getPIPService();
        CommonItemView commonItemView3 = this.b;
        if (commonItemView3 == null || !commonItemView3.LJIIIZ()) {
            z = false;
        }
        pIPService.saveFeedPIPSwitch(z);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        Boolean boolValueOf;
        boolean z;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        boolean zIsFeedPIPEnable = FeedPinchService.INSTANCE.getPIPService().isFeedPIPEnable();
        boolean zLIZIZ = C1669160tQd.LIZIZ();
        CommonItemView commonItemView = this.b;
        if (commonItemView != null) {
            commonItemView.setLeftIcon(R.drawable.__res_0x7f085797);
        }
        CommonItemView commonItemView2 = this.b;
        if (commonItemView2 != null) {
            commonItemView2.setLeftText("专注模式下退出抖音，开启画中画");
        }
        CommonItemView commonItemView3 = this.b;
        if (commonItemView3 != null) {
            if (zIsFeedPIPEnable && zLIZIZ) {
                z = true;
            } else {
                z = false;
            }
            commonItemView3.setChecked(z);
        }
        CommonItemView commonItemView4 = this.b;
        if (commonItemView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView4, new ACListenerS6S0110000_2(this, zLIZIZ, 24));
        }
        if (this.c == null) {
            CommonItemView commonItemView5 = this.b;
            if (commonItemView5 != null) {
                boolValueOf = Boolean.valueOf(commonItemView5.LJIIIZ());
            } else {
                boolValueOf = null;
            }
            this.c = boolValueOf;
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        String name = SettingPIPActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), 9216);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        View viewFindViewById = findViewById(R.id.status_bar);
        if ((viewFindViewById instanceof View) && viewFindViewById != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtil.getStatusBarHeight();
        }
        View viewFindViewById2 = findViewById(R.id.back_btn);
        if ((viewFindViewById2 instanceof View) && viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3817));
        }
        this.a = (TextView) findViewById(R.id.title);
        this.b = (CommonItemView) findViewById(R.id.ii__res_0x7f0a3afa);
        TextView textView = this.a;
        if (textView != null) {
            textView.setText("画中画播放视频");
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SettingPIPActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
