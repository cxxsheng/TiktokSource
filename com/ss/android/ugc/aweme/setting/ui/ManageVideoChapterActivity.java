package com.ss.android.ugc.aweme.setting.ui;

import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1516605px;
import X.C19UD;
import X.C855730Xaq;
import Y.ACListenerS16S0200000_2;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.List;

/* loaded from: classes23.dex */
public final class ManageVideoChapterActivity extends C0XE4 {
    public View a;
    public View b;
    public TextView c;
    public ViewGroup d;
    public DmtSettingSwitch e;
    public ViewGroup f;
    public DmtSettingSwitch g;
    public String h;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d326f;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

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

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.ManageVideoChapterActivity", "com_ss_android_ugc_aweme_setting_ui_ManageVideoChapterActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.ManageVideoChapterActivity", "com_ss_android_ugc_aweme_setting_ui_ManageVideoChapterActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3(DmtSettingSwitch dmtSettingSwitch) {
        if (dmtSettingSwitch == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) UIUtils.dip2Px(this, 36.0f), -2);
        layoutParams.addRule(21);
        dmtSettingSwitch.setEnableTouch(false);
        dmtSettingSwitch.setTrackRadius((int) UIUtils.dip2Px(this, 42.0f));
        dmtSettingSwitch.setTrackPadding((int) UIUtils.dip2Px(this, 3.0f));
        dmtSettingSwitch.setThumbDrawable(getResources().getDrawable(R.drawable.__res_0x7f087c17));
        dmtSettingSwitch.setTrackTintList(CommonItemView.LJ(this));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtSettingSwitch, layoutParams);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        String name = ManageVideoChapterActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.a = findViewById(R.id.back_btn);
        this.b = findViewById(R.id.status_bar);
        this.c = (TextView) findViewById(R.id.title);
        View view = this.b;
        String stringExtra = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = StatusBarUtil.getStatusBarHeight();
            }
        } else {
            layoutParams = null;
        }
        View view2 = this.b;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(R.string.__res_0x7f117d54);
        }
        View view3 = this.a;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS16S0200000_2(view3, this, 1025));
        }
        C19UD.LIZ.getClass();
        boolean z = false;
        if (C19UD.LIZJ()) {
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id.xyj);
            this.d = viewGroup;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) findViewById(R.id.xwf);
            this.e = dmtSettingSwitch;
            X3(dmtSettingSwitch);
            DmtSettingSwitch dmtSettingSwitch2 = this.e;
            if (dmtSettingSwitch2 != null) {
                dmtSettingSwitch2.setChecked(C19UD.LIZ());
            }
            ViewGroup viewGroup2 = this.d;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS16S0200000_2(viewGroup2, this, 1022));
            }
        }
        if (C1516605px.LIZ()) {
            ViewGroup viewGroup3 = (ViewGroup) findViewById(R.id.xyk);
            this.f = viewGroup3;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            DmtSettingSwitch dmtSettingSwitch3 = (DmtSettingSwitch) findViewById(R.id.xwq);
            this.g = dmtSettingSwitch3;
            X3(dmtSettingSwitch3);
            DmtSettingSwitch dmtSettingSwitch4 = this.g;
            if (dmtSettingSwitch4 != null) {
                if (C855730Xaq.LIZJ.LIZ(0, "ds_ai_chapter_show") == 1) {
                    z = true;
                }
                dmtSettingSwitch4.setChecked(z);
            }
            ViewGroup viewGroup4 = this.f;
            if (viewGroup4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup4, new ACListenerS16S0200000_2(viewGroup4, this, 1023));
            }
        }
        Intent intent = getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("enter_method");
        }
        this.h = stringExtra;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ManageVideoChapterActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
