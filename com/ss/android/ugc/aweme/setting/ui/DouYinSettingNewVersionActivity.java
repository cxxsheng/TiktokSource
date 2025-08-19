package com.ss.android.ugc.aweme.setting.ui;

import X.AbstractViewOnClickListenerC2252161Cyh;
import X.C01DO;
import X.C0FVR;
import X.C0H0B;
import X.C0IJF;
import X.C0KUR;
import X.C0VO9;
import X.C0X1W;
import X.C0XNL;
import X.C0XNV;
import X.C0XNY;
import X.C108C;
import X.C10W6;
import X.C1220130hkO;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1289400jY7;
import X.C1854620yFl;
import X.C1866710yZG;
import X.C2208611BPk;
import X.C2217251BjU;
import X.C2251331CxM;
import X.C2251751Cy2;
import X.C2252211Cym;
import X.C2252221Cyn;
import X.C2252321Cyx;
import X.C2252361Cz1;
import X.C243100q2;
import X.C479601n5;
import X.C800350VLa;
import X.C807540VfJ;
import X.C808820VhN;
import X.C809360ViF;
import X.C819780Vz3;
import X.C8398039t;
import X.C851880XNf;
import X.C854940XYz;
import X.C997103oM;
import X.InterfaceC1992507kW;
import X.RunnableC2252231Cyo;
import X.RunnableC818820VxV;
import Y.ACListenerS204S0000000_19;
import Y.ACListenerS567S0100000_48;
import Y.ACListenerS56S0100000_19;
import Y.ACListenerS84S0100000_48;
import Y.AObjectS114S0000000_20;
import Y.AObjectS120S0000000_27;
import Y.AObjectS135S0000000_44;
import Y.AObjectS138S0000000_48;
import Y.AObjectS335S0100000_48;
import Y.ARunnableS384S0100000_48;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.apm.ApmAgent;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.common.views.LargeFontOptSettings;
import com.bytedance.ies.dmt.ui.dialog.DmtBottomDialog;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.credential.AccountRedDotServiceImpl;
import com.ss.android.ugc.aweme.account.service.IAccountRedDotService;
import com.ss.android.ugc.aweme.account.service.IBindService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bind.BindGuideServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance.business.service.privacy.DefaultPrivacyProtocalService;
import com.ss.android.ugc.aweme.dylite_homepage_setting.DyliteHomePageSettingServiceDowngradeImpl;
import com.ss.android.ugc.aweme.feed.experiment.PersonalRecommendBottomBarConfig;
import com.ss.android.ugc.aweme.feed.monitor.JankDataManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.metrics.MobClickHelperV3$TrickEvent;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.replay.setting.ReplaySdkExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayUploadExp;
import com.ss.android.ugc.aweme.sdk.IWalletService;
import com.ss.android.ugc.aweme.sdk.WalletService;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.setting.ab.SettingActivityNightStyleOptimizeExp;
import com.ss.android.ugc.aweme.setting.search.SettingSearchManager;
import com.ss.android.ugc.aweme.setting.search.data.SettingSearchViewModel;
import com.ss.android.ugc.aweme.setting.serverpush.ui.PushSettingManagerActivity;
import com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity;
import com.ss.android.ugc.aweme.setting.ui.widget.SelfInfoItemView;
import com.ss.android.ugc.awemepushlib.interaction.PushSettingManagerService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class DouYinSettingNewVersionActivity extends AbstractViewOnClickListenerC2252161Cyh {
    public static final /* synthetic */ int w4 = 0;
    public CommonItemView C1;
    public CommonItemView C2;
    public SelfInfoItemView C3;
    public CommonItemView G2;
    public CommonItemView G3;
    public CommonItemView H1;
    public CommonItemView H2;
    public CommonItemView H3;
    public CommonItemView L1;
    public CommonItemView P1;
    public CommonItemView P2;
    public CommonItemView P3;
    public SettingNestedScrollView T1;
    public CommonItemView T2;
    public View V1;
    public CommonItemView V2;
    public CommonItemView V3;
    public View b2;
    public CommonItemView g2;
    public C108C m4;
    public DmtDialog n4;
    public CommonItemView o3;
    public DmtBottomDialog o4;
    public ViewGroup p2;
    public Disposable p4;
    public C2252321Cyx q4;
    public SettingSearchViewModel r4;
    public SettingSearchManager s4;
    public IAccountRedDotService t4;
    public ViewGroup u2;
    public ViewGroup v2;
    public ViewGroup x1;
    public CommonItemView x2;
    public CommonItemView y1;
    public CommonItemView y2;
    public final Keva b4 = Keva.getRepo("ad_center_yellow_dot");
    public String k4 = "";
    public int l4 = 0;
    public Boolean u4 = Boolean.FALSE;
    public RunnableC2252231Cyo v4 = null;

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void X3() {
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void d4() {
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void j4() {
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void k4() {
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void o4() {
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void v4() {
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void l4() {
        super.l4();
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh, X.C0XE4
    public final int getLayout() {
        return C2252361Cz1.LIZIZ.LIZ();
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void Y3() {
        Intrinsics.checkNotNullParameter(this, "context");
        Intent intent = new Intent(this, (Class<?>) SettingChatProtocolActivity.class);
        intent.putExtra("enter_method", "click_button");
        intent.putExtra("previous_page", "settings_page");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void a4() {
        super.a4();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "//setting/common");
        if (C854940XYz.LIZ) {
            smartRouteBuildRoute.withParam("highlight_id", "post_tab_style");
            C854940XYz.LIZ = false;
        }
        smartRouteBuildRoute.open();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        RelativeLayout relativeLayout = this.S;
        if (relativeLayout != null && relativeLayout.getVisibility() == 0) {
            B4();
        } else {
            super.onBackPressed();
        }
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void B4() {
        SettingSearchViewModel settingSearchViewModel;
        DmtStatusView dmtStatusView;
        RelativeLayout relativeLayout = this.S;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        SettingSearchManager settingSearchManager = this.s4;
        if (settingSearchManager != null && (settingSearchViewModel = this.r4) != null && (dmtStatusView = this.W) != null) {
            settingSearchManager.LJ(0, dmtStatusView, settingSearchViewModel);
        }
        SettingNestedScrollView settingNestedScrollView = this.T1;
        if (settingNestedScrollView != null) {
            settingNestedScrollView.setVisibility(0);
        }
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void c4() {
        MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent = new MobClickHelperV3$TrickEvent("enter_community_agreement");
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        mobClickHelperV3$TrickEvent.LJ("previous_page", "general_settings", c8398039t);
        mobClickHelperV3$TrickEvent.LJ("enter_method", "click_button", c8398039t);
        mobClickHelperV3$TrickEvent.post();
        Bundle bundle = new Bundle();
        bundle.putBoolean("show_load_dialog", true);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, SettingsManager.getInstance().getStringValue("community_policy_schema", "https://aweme.snssdk.com/falcon/douyin/policy_center/?hide_nav_bar=1&enter_from=sidebar_setting"));
        smartRouteBuildRoute.withParam(bundle);
        smartRouteBuildRoute.open();
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void n4() {
        super.n4();
        if (this.t4.LIZLLL("setting_page_red_dot") && this.f.r) {
            this.t4.LJI("setting_page_red_dot");
            this.t4.LIZIZ();
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "//setting/account_safety");
        smartRouteBuildRoute.withParam("is_pre_red_dot", this.f.r);
        smartRouteBuildRoute.open();
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh, X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.dou8", "com_ss_android_ugc_aweme_setting_ui_DouYinSettingNewVersionActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.dou8", "com_ss_android_ugc_aweme_setting_ui_DouYinSettingNewVersionActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void r4() {
        Intent intent = new Intent();
        intent.putExtra("show_load_dialog", true);
        intent.putExtra("hide_nav_bar", true);
        String privacyPolicyBriefProtocol = ComplianceBusinessServiceImpl.LIZ().getPrivacyPolicyBriefProtocol();
        if (privacyPolicyBriefProtocol == null) {
            privacyPolicyBriefProtocol = DefaultPrivacyProtocalService.LIZ().getConcisePrivacyPotocal(this);
        }
        intent.setData(Uri.parse(privacyPolicyBriefProtocol));
        AppBaseUtils.LIZJ(this, intent);
        boolean z = JankDataManager.LJFF;
        C819780Vz3.LIZ().getClass();
        C997103oM.LIZ.LJ = false;
        C1289400jY7.LIZ();
    }

    public final void V4() {
        if (!NetworkUtils.isNetworkAvailable(this)) {
            DmtToast.makeNeutralToast(this, R.string.network_unavailable).show();
            return;
        }
        if (BindGuideServiceImpl.LIZ().LIZIZ(this)) {
            return;
        }
        TimonTransmit.android_app_Activity_runOnUiThread(this, new ARunnableS384S0100000_48(this, 15));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "settings_page");
        eventMapBuilderNewBuilder.appendParam("f_mode", C10W6.LJIIIZ() ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("log_out", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "realLogout", "()V", "0");
        AccountProxyService.get().addLoginOrLogoutListener(this);
        AccountProxyService.loginService().logout("settings_logout", "user_logout");
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void initListener() {
        super.initListener();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.y1, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.C1, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g2, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.y2, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.C2, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.G2, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.P2, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.T2, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.V2, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.o3, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.G3, this);
        CommonItemView commonItemView = this.H3;
        if (commonItemView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.P3, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.P1, this);
        CommonItemView commonItemView2 = this.V3;
        if (commonItemView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView2, this);
        }
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        AccountProxyService.get().removeLoginOrLogoutListener(this);
        Disposable disposable = this.p4;
        if (disposable != null) {
            disposable.dispose();
        }
        if (this.q4 != null) {
            C2217251BjU.LIZIZ.getDataWatcher().LIZ(this.q4);
        }
        if (this.C3 != null && this.u4.booleanValue()) {
            this.u4 = Boolean.FALSE;
            ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(this.C3);
        }
        RunnableC2252231Cyo runnableC2252231Cyo = this.v4;
        if (runnableC2252231Cyo != null) {
            ThreadUtils.LIZ(runnableC2252231Cyo);
            this.v4 = null;
        }
        C2252221Cyn.LIZ = null;
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void q4() {
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("notice_manage_click");
        mobClickObtain.setLabelName("settings");
        MobClickHelper.onEvent(mobClickObtain);
        MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent = new MobClickHelperV3$TrickEvent("enter_notification_setting");
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        mobClickHelperV3$TrickEvent.LJ("previous_page", "settings_page", c8398039t);
        mobClickHelperV3$TrickEvent.LJ("enter_method", "click_button", c8398039t);
        mobClickHelperV3$TrickEvent.post();
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, new Intent(this, (Class<?>) PushSettingManagerActivity.class));
        CommonItemView commonItemView = this.g;
        if (commonItemView.r) {
            commonItemView.LJFF();
            PushSettingManagerService.LIZLLL().LIZIZ();
        }
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void t4() {
        MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent = new MobClickHelperV3$TrickEvent("enter_privacy_setting");
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        mobClickHelperV3$TrickEvent.LJ("previous_page", "settings_page", c8398039t);
        mobClickHelperV3$TrickEvent.LJ("enter_method", "click_button", c8398039t);
        mobClickHelperV3$TrickEvent.post();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "//privacy/setting");
        smartRouteBuildRoute.withParam("previous_page", "settings_page");
        smartRouteBuildRoute.open();
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService().getClass();
        C1854620yFl c1854620yFl = (C1854620yFl) C1866710yZG.LJ();
        c1854620yFl.LIZ.setEventName("privacy");
        c1854620yFl.LIZ.setLabelName("settings");
        C1866710yZG.onEvent(c1854620yFl);
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void w4() {
        MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent = new MobClickHelperV3$TrickEvent("enter_user_agreement");
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        mobClickHelperV3$TrickEvent.LJ("previous_page", "general_settings", c8398039t);
        mobClickHelperV3$TrickEvent.LJ("enter_method", "click_button", c8398039t);
        mobClickHelperV3$TrickEvent.post();
        if (!NetworkUtils.isNetworkAvailable(this)) {
            DmtToast.makeNegativeToast(this, R.string.network_unavailable).show();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("show_load_dialog", true);
        intent.putExtra("hide_nav_bar", true);
        if (AccountProxyService.userService().isBusinessAccount()) {
            SmartRouter.buildRoute(this, "//business_account_protocol").open();
            return;
        }
        String userAgreementProtocol = ComplianceBusinessServiceImpl.LIZ().getUserAgreementProtocol();
        if (userAgreementProtocol == null) {
            userAgreementProtocol = (String) AwemePaasTargetUtilsKt.call(new AObjectS138S0000000_48(7));
        }
        intent.setData(Uri.parse(userAgreementProtocol));
        AppBaseUtils.LIZJ(this, intent);
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void E4() {
        super.E4();
        this.L0.put(R.id.rxv, this.y1);
        this.L0.put(R.id.qyx, this.C1);
        this.L0.put(R.id._2r_res_0x7f0a04d2, this.H1);
        this.L0.put(R.id.x_5_res_0x7f0a9e51, this.L1);
        this.L0.put(R.id.s6g, this.P1);
        this.L0.put(R.id.y9__res_0x7f0aa47f, this.g2);
        this.L0.put(R.id._8__res_0x7f0a05d5, this.x2);
        this.L0.put(R.id.s_q, this.y2);
        this.L0.put(R.id._0g8_res_0x7f0aac88, this.C2);
        this.L0.put(R.id.s_o_res_0x7f0a7ee9, this.G2);
        this.L0.put(R.id.ekd, this.H2);
        this.L0.put(R.id.gqd, this.P2);
        this.L0.put(R.id.zpp, this.T2);
        this.L0.put(R.id.zou, this.V2);
        this.L0.put(R.id.zo__res_0x7f0aa77c, this.o3);
        this.L0.put(R.id.xra, this.C3);
        this.L0.put(R.id.slb, this.G3);
        this.L0.put(R.id.tky, this.H3);
        CommonItemView commonItemView = this.V3;
        if (commonItemView != null) {
            this.L0.put(R.id.etf, commonItemView);
        }
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void F4() throws Throwable {
        this.s4 = new SettingSearchManager();
        DmtStatusView dmtStatusView = this.W;
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
            this.s4.getClass();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this), R.layout.__res_0x7f0d331b, null, false);
            AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.liz);
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(R.drawable.__res_0x7f08347c);
                if (LargeFontOptSettings.LIZ()) {
                    float f = 80;
                    appCompatImageView.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    appCompatImageView.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
            if (textView != null) {
                textView.setText(getString(R.string.__res_0x7f117ef3));
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.desc);
            if (textView2 != null) {
                textView2.setText(getString(R.string.__res_0x7f117ef2));
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            builderCreateDefaultBuilder.setEmptyView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        SettingSearchViewModel settingSearchViewModel = (SettingSearchViewModel) ViewModelProviders.of(this).get(SettingSearchViewModel.class);
        this.r4 = settingSearchViewModel;
        this.s4.LIZLLL(this, this.T, this.W, this.V, this.U, this.S, this.T1, settingSearchViewModel, new AObjectS335S0100000_48(this, 2));
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void Z3() throws Resources.NotFoundException {
        Intent intent;
        boolean zLIZ = C479601n5.LIZ();
        CrashlyticsWrapper.log(3, "clear-cache", "enableSettingDiskManager: " + zLIZ);
        if (zLIZ) {
            if (C01DO.LIZ) {
                intent = new Intent(this, (Class<?>) DiskDeepCleanActivity.class);
                intent.putExtra("enter_from", "setting");
            } else {
                intent = new Intent(this, (Class<?>) DiskManagerActivity.class);
                intent.putExtra("enter_from", "setting");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "setting_page");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_storage_space", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "clickClearCache", "()V", "0");
            return;
        }
        MobClickHelperV3$TrickEvent mobClickHelperV3$TrickEvent = new MobClickHelperV3$TrickEvent("click_clean_cache_button");
        mobClickHelperV3$TrickEvent.LJ("enter_from", "settings_page", InterfaceC1992507kW.LIZ);
        mobClickHelperV3$TrickEvent.post();
        C0H0B.LIZ();
        try {
            String[] stringArray = getResources().getStringArray(R.array.__res_0x7f030012);
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setItems(stringArray, new ACListenerS567S0100000_48(this, 15));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.create());
        } catch (WindowManager.BadTokenException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.dou8", "clecanodis3man", "android/view/WindowManager$BadTokenException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void h4() {
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setLabelName("settings");
        mobClickObtain.setEventName("FAQ");
        MobClickHelper.onEvent(mobClickObtain);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "settings");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_feedback_entrance", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "clickFeedbackAndHelp", "()V", "0");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "settings");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("FAQ", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "clickFeedbackAndHelp", "()V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "settings");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_feedback_entrance", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "clickFeedbackAndHelp", "()V", "0");
        C0VO9.LIZ(new Runnable() { // from class: X.01ww
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (SettingsManager.getInstance().getBooleanValue("enable_feedback_apm_report", false)) {
                    ApmAgent.feedbackReport(System.currentTimeMillis() - 600000, System.currentTimeMillis(), true);
                }
            }
        });
        AwemePaasTargetUtilsKt.call(new AObjectS120S0000000_27(15));
        if ((ReplayUploadExp.LIZ() & 1024) != 0 && ReplaySdkExp.LIZ()) {
            C851880XNf c851880XNf = C851880XNf.LIZJ;
            C0KUR c0kur = C0KUR.LIZ;
            C851880XNf.LIZJ(c851880XNf, new C0XNY(c0kur));
            C851880XNf.LIZLLL(new C0XNV(c0kur, null, null, 0L, 14), null);
        }
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    public final void N4() {
        boolean z;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ab.swi15", "isena2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (ABManager.getInstance().getIntValue(true, "switch_account_guide_on_logout", 31744, 0) != 1) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (this.o4 == null) {
                C800350VLa c800350VLa = new C800350VLa(this);
                c800350VLa.LIZIZ = c800350VLa.LIZ.getString(R.string.__res_0x7f117d4e);
                c800350VLa.LIZ(R.string.__res_0x7f1101b8, new ACListenerS56S0100000_19(this, 75));
                c800350VLa.LIZIZ(R.string.__res_0x7f1154db, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f06093d)), Boolean.TRUE, new ACListenerS84S0100000_48(this, 29));
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: X.0VkU
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
                        eventMapBuilderNewBuilder.appendParam("status", "cancel");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_user_logout_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "lambda$showLogoutDialog$48", "(Landroid/view/View;)V", ProfileManager.VERSION);
                    }
                };
                String string = c800350VLa.LIZ.getString(R.string.__res_0x7f117b35);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                c800350VLa.LIZLLL = new C809360ViF(string, null, null, true, null, onClickListener);
                AccountProxyService.loginService().LJIILIIL();
                String nickname = AccountProxyService.userService().getCurUser().getNickname();
                if (!TextUtils.isEmpty(nickname)) {
                    String message = String.format("@%s", nickname);
                    Intrinsics.checkNotNullParameter(message, "message");
                    c800350VLa.LIZJ = message;
                }
                this.o4 = new DmtBottomDialog(c800350VLa);
            }
            C0X1W.LIZJ(this.o4);
            return;
        }
        if (this.n4 == null) {
            DmtDialog.Builder builder = new DmtDialog.Builder(this);
            builder.setTitle(R.string.__res_0x7f111e79);
            builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS204S0000000_19(1));
            builder.setPositiveButton(R.string.__res_0x7f115467, new ACListenerS567S0100000_48(this, 14));
            AccountProxyService.loginService().LJIILIIL();
            String nickname2 = AccountProxyService.userService().getCurUser().getNickname();
            if (!TextUtils.isEmpty(nickname2)) {
                builder.setMessage(String.format("@%s", nickname2));
            }
            this.n4 = builder.create();
        }
        this.n4.showDefaultDialog();
    }

    public final void U4() {
        int i;
        SettingNestedScrollView settingNestedScrollView = this.T1;
        if (settingNestedScrollView != null && settingNestedScrollView.getVisibility() == 0) {
            ArrayList arrayList = new ArrayList();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(settingNestedScrollView);
            int height = settingNestedScrollView.getHeight() + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(settingNestedScrollView, R.id.pro);
            if (viewGroup != null) {
                ArrayList arrayList2 = new ArrayList();
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2);
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof LinearLayout) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() > 0) {
                        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(settingNestedScrollView);
                        int height2 = settingNestedScrollView.getHeight() + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2;
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() > iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() < height2) || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() > iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() < height2)) {
                            ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                            int childCount2 = viewGroup2.getChildCount();
                            for (int i3 = 0; i3 < childCount2; i3++) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, i3);
                                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof CommonItemView) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getVisibility() == 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getHeight() > 0) {
                                    arrayList2.add(new Pair(Integer.valueOf(viewGroup2.getTop()), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2));
                                }
                            }
                        }
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    if (!settingNestedScrollView.e.contains(Integer.valueOf(((View) pair.getSecond()).getId()))) {
                        int iIntValue = ((Number) pair.getFirst()).intValue() + ((View) pair.getSecond()).getTop();
                        int iIntValue2 = ((Number) pair.getFirst()).intValue() + ((View) pair.getSecond()).getBottom();
                        int height3 = ((View) pair.getSecond()).getHeight();
                        if (iIntValue >= iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY && iIntValue2 <= height) {
                            i = height3;
                        } else if (iIntValue < iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY && iIntValue2 > height) {
                            i = height - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                        } else if (iIntValue < iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY && iIntValue2 <= height) {
                            i = iIntValue2 - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                        } else if (iIntValue >= iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY && iIntValue2 > height) {
                            i = height - iIntValue;
                        } else {
                            i = 0;
                        }
                        if (i / height3 > 0.5f) {
                            arrayList.add(Integer.valueOf(((View) pair.getSecond()).getId()));
                            settingNestedScrollView.e.add(Integer.valueOf(((View) pair.getSecond()).getId()));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Pair<String, String> pairM4 = M4(((Integer) it2.next()).intValue());
                    if (pairM4.getFirst().isEmpty()) {
                        C2208611BPk c2208611BPk = C2208611BPk.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("has empty itemId, title = ");
                        sb.append(pairM4.getSecond());
                        c2208611BPk.LIZ("mobShow", StringBuilderCache.release(sb));
                    }
                    C2252221Cyn.LIZ(this.b1, this.g1, pairM4.getSecond(), pairM4.getFirst());
                }
            }
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        String str;
        DmtTextView dmtTextView;
        ViewGroup viewGroup;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        AccountProxyService.userService().getCurUser();
        this.p2.setVisibility(8);
        List<String> settingBlackList = ComplianceServiceProvider.businessService().getSettingBlackList();
        if (!CollectionUtils.isEmpty(settingBlackList) && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.pro)) != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag();
                    if (tag instanceof String) {
                        String str2 = (String) tag;
                        if (!TextUtils.isEmpty(str2) && settingBlackList.contains(str2)) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
                        }
                    }
                }
            }
        }
        if (this.C3 != null && !ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            PersonalRecommendBottomBarConfig.LIZ.getClass();
            if (PersonalRecommendBottomBarConfig.LIZ()) {
                SelfInfoItemView selfInfoItemView = this.C3;
                selfInfoItemView.getClass();
                selfInfoItemView.setRightText(ResUtilKt.getString(R.string.__res_0x7f117fe5));
                SelfInfoItemView selfInfoItemView2 = this.C3;
                String str3 = (String) selfInfoItemView2.getRightTextWords();
                if (str3 != null && (dmtTextView = selfInfoItemView2.d) != null) {
                    TimonTransmit.android_view_View_post(dmtTextView, new RunnableC818820VxV(selfInfoItemView2, str3));
                }
            }
        }
        if (this.f != null) {
            if (this.t4.LIZLLL("setting_page_red_dot")) {
                C808820VhN c808820VhN = C808820VhN.LIZ;
                CommonItemView itemView = this.f;
                c808820VhN.getClass();
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Object tag2 = itemView.getTag();
                if (tag2 instanceof String) {
                    str = (String) tag2;
                } else {
                    str = null;
                }
                C807540VfJ c807540VfJLIZ = C808820VhN.LIZ(str);
                if (c807540VfJLIZ != null) {
                    C808820VhN.LJII(itemView, c807540VfJLIZ);
                }
                this.t4.LJFF("first_show");
            } else {
                this.f.LJFF();
                this.f.setRightText("");
            }
        }
        C2252211Cym c2252211Cym = C2252221Cyn.LIZ;
        if (c2252211Cym != null) {
            String str4 = c2252211Cym.LIZ;
            String str5 = c2252211Cym.LIZIZ;
            String str6 = c2252211Cym.LIZJ;
            String str7 = c2252211Cym.LIZLLL;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - c2252211Cym.LJ;
            int i2 = c2252211Cym.LJFF;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str4);
            eventMapBuilderNewBuilder.appendParam("enter_method", str5);
            eventMapBuilderNewBuilder.appendParam("bar_title", str6);
            eventMapBuilderNewBuilder.appendParam("bar_id", str7);
            eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
            eventMapBuilderNewBuilder.appendParam("click_order", i2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_setting_bar_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.utils.SettingItemMobHelper", "com.ss.android.ugc.aweme.setting.utils.SettingItemMobHelper", "mobItemDuration", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JI)V", "0");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0522  */
    @Override // X.AbstractViewOnClickListenerC2252161Cyh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initView() {
        /*
            Method dump skipped, instructions count: 1326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity.initView():void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onBindEvent(IBindService.BindEvent bindEvent) {
        LoginAuthLoadingDialog loginAuthLoadingDialog;
        if (!isFinishing() && (loginAuthLoadingDialog = this.P0) != null && loginAuthLoadingDialog.isShowing()) {
            this.P0.dismiss();
        }
    }

    @Override // X.AbstractViewOnClickListenerC2252161Cyh, android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            P4(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            P4(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(int i) {
        View viewInflate = LayoutInflater.from(this).inflate(i, (ViewGroup) null);
        ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._44x_res_0x7f0ac988)).inflate();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, viewInflate);
        new DouYinSettingNewVersionActivity_ViewBinding(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [X.1Cyo, java.lang.Runnable] */
    @Override // X.AbstractViewOnClickListenerC2252161Cyh, X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        IAccountRedDotService iAccountRedDotServiceLJII;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (getIntent().getBooleanExtra("need_alpha_anim", true)) {
            if (SettingActivityNightStyleOptimizeExp.LIZ()) {
                findViewById(android.R.id.content).setBackgroundResource(R.drawable.__res_0x7f08576f);
            } else {
                findViewById(android.R.id.content).setBackgroundResource(R.drawable.__res_0x7f08576e);
            }
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(200L);
            View viewFindViewById = findViewById(R.id.root);
            if (SettingActivityNightStyleOptimizeExp.LIZ()) {
                viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0618cb));
            }
            viewFindViewById.startAnimation(alphaAnimation);
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAccountRedDotService.class, false);
        if (serviceFromMap != null) {
            iAccountRedDotServiceLJII = (IAccountRedDotService) serviceFromMap;
        } else {
            iAccountRedDotServiceLJII = AccountRedDotServiceImpl.LJII();
        }
        this.t4 = iAccountRedDotServiceLJII;
        this.A.setLeftText(getString(R.string.__res_0x7f1101b8));
        if (C01DO.LIZ) {
            this.s.setLeftIcon(R.drawable.__res_0x7f0857d7);
            this.s.setLeftText(getString(R.string.__res_0x7f11147a));
        } else {
            this.s.setLeftIcon(R.drawable.__res_0x7f0857d9);
            this.s.setLeftText(getString(R.string.__res_0x7f11147a));
        }
        SettingNestedScrollView settingNestedScrollView = this.T1;
        if (settingNestedScrollView != null) {
            settingNestedScrollView.setScrollStateChangedListener(new C2251751Cy2(this));
            if (this.v4 == null) {
                ?? r2 = new Runnable() { // from class: X.1Cyo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DouYinSettingNewVersionActivity douYinSettingNewVersionActivity = this.a;
                        C2252221Cyn.LIZ(douYinSettingNewVersionActivity.b1, douYinSettingNewVersionActivity.g1, "搜索框", "settings_search_container");
                        this.a.U4();
                        this.a.v4 = null;
                    }
                };
                this.v4 = r2;
                ThreadUtils.LIZJ(1000L, r2);
            }
        }
    }

    public void com_ss_android_ugc_aweme_setting_ui_DouYinSettingNewVersionActivity__onClick$___twin___(View view) {
        long jElapsedRealtime;
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        int id = view.getId();
        if (id != R.id.xzv) {
            Pair<String, String> pairM4 = M4(id);
            if (pairM4.getFirst().isEmpty()) {
                C2208611BPk c2208611BPk = C2208611BPk.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("has empty itemId, title = ");
                sb.append(pairM4.getSecond());
                c2208611BPk.LIZ("mobClick", StringBuilderCache.release(sb));
            }
            if (this.p1 > 0) {
                jElapsedRealtime = SystemClock.elapsedRealtime() - this.p1;
            } else {
                jElapsedRealtime = -1;
            }
            String enterFrom = this.b1;
            String enterMethod = this.g1;
            String barTitle = pairM4.getSecond();
            String barId = pairM4.getFirst();
            int i = this.u1;
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            Intrinsics.checkNotNullParameter(barTitle, "barTitle");
            Intrinsics.checkNotNullParameter(barId, "barId");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
            eventMapBuilderNewBuilder.appendParam("bar_title", barTitle);
            eventMapBuilderNewBuilder.appendParam("bar_id", barId);
            eventMapBuilderNewBuilder.appendParam("click_order", i);
            eventMapBuilderNewBuilder.appendParam("click_duration", jElapsedRealtime);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_setting_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.utils.SettingItemMobHelper", "com.ss.android.ugc.aweme.setting.utils.SettingItemMobHelper", "mobItemClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JI)V", "0");
            if (id != R.id.h66) {
                String enterFrom2 = this.b1;
                String enterMethod2 = this.g1;
                String barTitle2 = pairM4.getSecond();
                String barId2 = pairM4.getFirst();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                int i2 = this.u1;
                Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                Intrinsics.checkNotNullParameter(enterMethod2, "enterMethod");
                Intrinsics.checkNotNullParameter(barTitle2, "barTitle");
                Intrinsics.checkNotNullParameter(barId2, "barId");
                C2252221Cyn.LIZ = new C2252211Cym(i2, enterFrom2, jElapsedRealtime2, enterMethod2, barTitle2, barId2);
            }
            this.u1++;
            if (id != R.id.xzv) {
                if (id == R.id.h66) {
                    RelativeLayout relativeLayout = this.S;
                    if (relativeLayout != null && this.r4 != null && this.V != null) {
                        relativeLayout.setVisibility(0);
                        this.r4.Yk1(1);
                        C1220130hkO.LJ(2, this.V);
                    }
                    SettingNestedScrollView settingNestedScrollView = this.T1;
                    if (settingNestedScrollView != null) {
                        settingNestedScrollView.setVisibility(8);
                        return;
                    }
                    return;
                }
                if (id == R.id.rxv) {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("enter_from", "settings_page");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "clickWalletForDouYin", "()V", "0");
                    IWalletService iWalletServiceCreateIWalletServicebyMonsterPlugin = WalletService.createIWalletServicebyMonsterPlugin(false);
                    if (iWalletServiceCreateIWalletServicebyMonsterPlugin != null && !TextUtils.equals("amazon", AppContextManager.INSTANCE.getChannel())) {
                        iWalletServiceCreateIWalletServicebyMonsterPlugin.openWallet(this, "page_index");
                    }
                    HashMap map = new HashMap();
                    map.put("enter_from", "settings_page");
                    map.put("scene_id", "1003");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_wallet_page", map, "com.ss.android.ugc.aweme.story.live.LiveLogger", "com.ss.android.ugc.aweme.story.live.LiveLogger", "enterWalletPage", "(Ljava/lang/String;)V", ProfileManager.VERSION);
                    SecApiImpl.LIZ().reportData("withdraw_money");
                    MobClick mobClick = new MobClick();
                    mobClick.setEventName("wallet");
                    mobClick.setLabelName("setting");
                    MobClickHelper.onEvent(mobClick);
                    return;
                }
                if (id == R.id.qyx) {
                    CommonItemView commonItemView = this.C1;
                    if (commonItemView.r) {
                        commonItemView.LJFF();
                        SharePrefCache.inst().getShowMiniAppFreshGuideNotify().LIZLLL(Boolean.FALSE, false);
                    }
                    EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder3.appendParam("enter_from", "settings_page");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_mp_entrance", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "clickMicroApp", "()V", "0");
                    SmartRouter.buildRoute(this, "//micro_app/recently").open();
                    return;
                }
                if (id == R.id.y9__res_0x7f0aa47f) {
                    User curUser = AccountProxyService.userService().getCurUser();
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "//story/slide");
                    smartRouteBuildRoute.withParam("user", (Serializable) curUser);
                    smartRouteBuildRoute.open();
                    return;
                }
                if (id == R.id._2r_res_0x7f0a04d2) {
                    EventMapBuilder eventMapBuilderNewBuilder4 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder4.appendParam("enter_from", "navigation_panel");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_starmap_assistant", eventMapBuilderNewBuilder4.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "clickStarAtlas", "()V", "0");
                    if (NetworkUtils.isNetworkAvailable(this)) {
                        String strLJFF = C0IJF.LJIIL().LJFF(this, "star_atlas_url_default");
                        if (TextUtils.isEmpty(strLJFF)) {
                            return;
                        }
                        AdOpenUtilsService.LIZ().openAdWebUrl(this, strLJFF, "");
                        return;
                    }
                    DmtToast.makeNegativeToast(this, R.string.network_unavailable).show();
                    return;
                }
                if (id == R.id._0g8_res_0x7f0aac88) {
                    EventMapBuilder eventMapBuilderNewBuilder5 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder5.appendParam("enter_from", "setting");
                    eventMapBuilderNewBuilder5.appendParam("params_for_special", "uc_login");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_access_cooperator_index", eventMapBuilderNewBuilder5.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "clickThirdPartySDKList", "()V", "0");
                    String thirdPartyList = ComplianceBusinessServiceImpl.LIZ().getThirdPartyList();
                    if (thirdPartyList == null) {
                        thirdPartyList = (String) AwemePaasTargetUtilsKt.call(new AObjectS114S0000000_20(0));
                    }
                    Intent intent = new Intent();
                    intent.putExtra("show_load_dialog", true);
                    intent.putExtra("hide_nav_bar", true);
                    intent.setData(Uri.parse(thirdPartyList));
                    AppBaseUtils.LIZJ(this, intent);
                    return;
                }
                if (id == R.id.s_o_res_0x7f0a7ee9) {
                    EventMapBuilder eventMapBuilderNewBuilder6 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder6.appendParam("enter_from", "setting");
                    eventMapBuilderNewBuilder6.appendParam("params_for_special", "uc_login");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_personal_information_management", eventMapBuilderNewBuilder6.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "clickPersonalMessageCollectionList", "()V", "0");
                    String personalMessageList = ComplianceBusinessServiceImpl.LIZ().getPersonalMessageList();
                    if (personalMessageList == null || personalMessageList.isEmpty()) {
                        personalMessageList = "https://api.amemv.com/ucenter_web/app/aweme/personal_information_v2?append_common_params=1&hide_nav_bar=1";
                    }
                    SmartRouter.buildRoute(this, personalMessageList).open();
                    return;
                }
                if (id == R.id.s_q) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("show_load_dialog", true);
                    intent2.putExtra("hide_nav_bar", true);
                    String permissionList = ComplianceBusinessServiceImpl.LIZ().getPermissionList();
                    if (permissionList == null) {
                        permissionList = (String) AwemePaasTargetUtilsKt.call(new AObjectS138S0000000_48(6));
                    }
                    intent2.setData(Uri.parse(permissionList));
                    AppBaseUtils.LIZJ(this, intent2);
                    return;
                }
                if (id == R.id.zpp) {
                    ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                    if (iLargeFontModeServiceLIZ == null) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("enter_from", "settings");
                    bundle.putString("setting_previous_page", this.b1);
                    iLargeFontModeServiceLIZ.startSwitchFontModeSettingActivity(this, bundle);
                    return;
                }
                if (id == R.id.zou) {
                    ILargeFontModeService iLargeFontModeServiceLIZ2 = LargeFontModeService.LIZ();
                    if (iLargeFontModeServiceLIZ2 == null) {
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("enter_from", "settings_page");
                    iLargeFontModeServiceLIZ2.startElderModeActivity(this, bundle2);
                    return;
                }
                if (id == R.id.zo__res_0x7f0aa77c) {
                    EventMapBuilder eventMapBuilderNewBuilder7 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder7.appendParam("enter_from", "sidebar");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_speed_performance_button_click", eventMapBuilderNewBuilder7.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "enterSwitchHighPerformanceMode", "()V", "0");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, new Intent(this, (Class<?>) HPModeSwitchActivity.class));
                    return;
                }
                if (id == R.id.slb) {
                    String openSourceProtocol = ComplianceBusinessServiceImpl.LIZ().getOpenSourceProtocol();
                    Intent intent3 = new Intent();
                    intent3.putExtra("show_load_dialog", true);
                    intent3.putExtra("hide_nav_bar", true);
                    if (openSourceProtocol == null) {
                        openSourceProtocol = (String) AwemePaasTargetUtilsKt.call(new AObjectS135S0000000_44(16));
                    }
                    intent3.setData(Uri.parse(openSourceProtocol));
                    AppBaseUtils.LIZJ(this, intent3);
                    return;
                }
                if (id == R.id.tky) {
                    SmartRouter.buildRoute(this, "//setting/player_manager").open();
                    EventMapBuilder eventMapBuilderNewBuilder8 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder8.appendParam("enter_from", "setting_first_page");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_play_setting", eventMapBuilderNewBuilder8.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "clickOpenPlayerManager", "()V", "0");
                    return;
                }
                if (id == R.id.ktf) {
                    C2217251BjU c2217251BjU = C2217251BjU.LIZIZ;
                    c2217251BjU.LIZJ(1);
                    this.P3.LJFF();
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt("key_enter_from", 1);
                    c2217251BjU.LJ(this, bundle3);
                    return;
                }
                if (id == R.id.gqd) {
                    DyliteHomePageSettingServiceDowngradeImpl.LIZ().notifySettingButtonClick();
                    DyliteHomePageSettingServiceDowngradeImpl.LIZ().openDyliteHomePageSetting(this);
                    return;
                }
                if (id == R.id.s6g) {
                    SmartRouter.buildRoute(this, C243100q2.LIZ).open();
                    EventMapBuilder eventMapBuilderNewBuilder9 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder9.appendParam("enter_from", "settings_page");
                    eventMapBuilderNewBuilder9.appendParam("params_for_special", "tppp");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("bytepay_setting_click", eventMapBuilderNewBuilder9.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "clickPaySettings", "()V", "0");
                    return;
                }
                if (id == R.id.etf) {
                    C0FVR.LIZIZ.LJIIJJI(this, "settings_page");
                    return;
                } else {
                    super.onClick(view);
                    return;
                }
            }
        }
        C2251331CxM.LIZIZ("点击搜索容器");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void P4(DouYinSettingNewVersionActivity douYinSettingNewVersionActivity, View view) {
        String simpleName;
        douYinSettingNewVersionActivity.com_ss_android_ugc_aweme_setting_ui_DouYinSettingNewVersionActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(douYinSettingNewVersionActivity.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.dou8", "com_ss_android_ugc_aweme_setting_ui_DouYinSettingNewVersionActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
