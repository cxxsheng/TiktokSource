package com.ss.android.ugc.aweme.setting.ui;

import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19270310Kk;
import X.C2251331CxM;
import Y.ACListenerS40S0100000_2;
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
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPanelRepository;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.ui.ScreenshotSettingActivity;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ScreenshotSettingActivity extends C0XE4 {
    public LoadingDialog a;
    public CommonItemView b;
    public CommonItemView c;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d327a;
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.ScreenshotSettingActivity", "com_ss_android_ugc_aweme_setting_ui_ScreenshotSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.ScreenshotSettingActivity", "com_ss_android_ugc_aweme_setting_ui_ScreenshotSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ScreenshotSettingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        View viewFindViewById = findViewById(R.id.status_bar);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        layoutParams.height = StatusBarUtil.getStatusBarHeight();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
        View viewFindViewById2 = findViewById(R.id.hpr);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.b = (CommonItemView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.hps);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.c = (CommonItemView) viewFindViewById3;
        CommonItemView commonItemView = this.b;
        CommonItemView commonItemView2 = null;
        if (commonItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelSwitch");
            commonItemView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new ACListenerS40S0100000_2(this, 3847));
        CommonItemView commonItemView3 = this.c;
        if (commonItemView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userSwitch");
            commonItemView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView3, new ACListenerS40S0100000_2(this, 3848));
        ((TextView) findViewById(R.id.title)).setText("截图后功能面板");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.back_btn), new ACListenerS40S0100000_2(this, 3826));
        CommonItemView commonItemView4 = this.b;
        if (commonItemView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelSwitch");
            commonItemView4 = null;
        }
        commonItemView4.setChecked(ScreenshotPanelRepository.Setting.LIZIZ("setting_page"));
        CommonItemView commonItemView5 = this.c;
        if (commonItemView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userSwitch");
        } else {
            commonItemView2 = commonItemView5;
        }
        commonItemView2.setChecked(ScreenshotPanelRepository.Setting.LIZJ());
        C2251331CxM.LJ(this, (ViewGroup) findViewById(R.id.xv__res_0x7f0a9bfb), getIntent());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ScreenshotSettingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void X3(final CommonItemView commonItemView, final String str) {
        final boolean zLJIIIZ = commonItemView.LJIIIZ();
        boolean z = !zLJIIIZ;
        commonItemView.setChecked(z);
        LoadingDialog loadingDialog = this.a;
        if (loadingDialog == null) {
            LoadingDialog loadingDialogShow = LoadingDialog.show(this, "");
            this.a = loadingDialogShow;
            if (loadingDialogShow != null) {
                loadingDialogShow.setIndeterminate(false);
            }
        } else {
            Intrinsics.checkNotNull(loadingDialog);
            if (!loadingDialog.isShowing()) {
                LoadingDialog loadingDialog2 = this.a;
                Intrinsics.checkNotNull(loadingDialog2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(loadingDialog2);
                LoadingDialog loadingDialog3 = this.a;
                Intrinsics.checkNotNull(loadingDialog3);
                loadingDialog3.showLoading();
            }
        }
        ScreenshotPanelTracker.LJFF(z);
        Intrinsics.checkNotNullExpressionValue(C19270310Kk.LIZIZ.LIZJ().LIZIZ(z ? 1 : 0, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.05q0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                if (Intrinsics.areEqual(str, "screenshot_guide_pane")) {
                    ScreenshotPanelRepository.Setting.LIZ("setting_page", !zLJIIIZ);
                } else {
                    boolean z2 = !zLJIIIZ;
                    Boolean bool = ScreenshotPanelRepository.Setting.LIZ;
                    ((Keva) ScreenshotPanelRepository.Setting.LIZIZ.getValue()).storeBoolean("screenshot_panel_by_user", z2);
                }
                ScreenshotSettingActivity screenshotSettingActivity = this;
                LoadingDialog loadingDialog4 = screenshotSettingActivity.a;
                if (loadingDialog4 != null) {
                    Intrinsics.checkNotNull(loadingDialog4);
                    if (loadingDialog4.isShowing()) {
                        LoadingDialog loadingDialog5 = screenshotSettingActivity.a;
                        Intrinsics.checkNotNull(loadingDialog5);
                        loadingDialog5.dismiss();
                    }
                }
            }
        }, new Consumer() { // from class: X.05q1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object error) {
                Intrinsics.checkNotNullParameter(error, "error");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("change status 2 ");
                sb.append(!zLJIIIZ);
                sb.append(" err: ");
                sb.append(error);
                ALog.e("SSPanelSetting", StringBuilderCache.release(sb));
                DuxToast.showText(this, R.string.__res_0x7f11622c);
                ScreenshotSettingActivity screenshotSettingActivity = this;
                LoadingDialog loadingDialog4 = screenshotSettingActivity.a;
                if (loadingDialog4 != null) {
                    Intrinsics.checkNotNull(loadingDialog4);
                    if (loadingDialog4.isShowing()) {
                        LoadingDialog loadingDialog5 = screenshotSettingActivity.a;
                        Intrinsics.checkNotNull(loadingDialog5);
                        loadingDialog5.dismiss();
                    }
                }
                if (Intrinsics.areEqual(str, "screenshot_guide_pane")) {
                    ScreenshotPanelRepository.Setting.LIZ("setting_page", zLJIIIZ);
                } else {
                    boolean z2 = zLJIIIZ;
                    Boolean bool = ScreenshotPanelRepository.Setting.LIZ;
                    ((Keva) ScreenshotPanelRepository.Setting.LIZIZ.getValue()).storeBoolean("screenshot_panel_by_user", z2);
                }
                commonItemView.setChecked(zLJIIIZ);
            }
        }), "subscribe(...)");
    }
}
