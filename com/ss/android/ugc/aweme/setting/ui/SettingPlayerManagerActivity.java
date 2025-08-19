package com.ss.android.ugc.aweme.setting.ui;

import X.C0XE4;
import X.C10794043x;
import X.C1214150hak;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1476805jX;
import X.C1668980tQL;
import X.C1669160tQd;
import X.C1671290tU4;
import X.C1671300tU5;
import X.C1679050tga;
import X.C20150213m5;
import X.C2251331CxM;
import X.C2251411CxU;
import X.C2401081IsJ;
import X.C841600Wt9;
import X.DialogInterfaceOnClickListenerC1679060tgb;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import Y.ACListenerS6S0300000_4;
import Y.ACListenerS70S0100000_33;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.android.xrtc.proxy.XrSettingsService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgPlayService;
import com.ss.android.ugc.aweme.back_ground_play.helper.BgPlaybackModeHelper;
import com.ss.android.ugc.aweme.back_ground_play.helper.PlaybackMode;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlaybackModeConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.data.MultiDeviceResumeManager;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.service.PadPIPServiceImpl;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.ml.video.channel.service.MLVideoChannelImpl;
import com.ss.android.ugc.aweme.mute.api.IMuteModeService;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl;
import com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService;
import com.ss.android.ugc.aweme.search.hubble.ISlidesDetailService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.serverpush.api.PushSettingsApiManager;
import com.ss.android.ugc.aweme.setting.ui.SettingPlayerManagerActivity;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class SettingPlayerManagerActivity extends C0XE4 {
    public static boolean y;
    public static boolean z;
    public CommonItemView a;
    public LongPressPanelCommonItemView b;
    public C10794043x c;
    public CommonItemView d;
    public CommonItemView e;
    public CommonItemView f;
    public CommonItemView g;
    public CommonItemView h;
    public CommonItemView i;
    public CommonItemView j;
    public CommonItemView k;
    public CommonItemView l;

    /* renamed from: m, reason: collision with root package name */
    public CommonItemView f12311m;
    public LinearLayout n;
    public LinearLayout o;
    public LinearLayout p;
    public LinearLayout q;
    public final IMuteModeService r = MuteModeServiceImpl.LJJ();
    public final ISlidesDetailService s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12312t;
    public boolean u;
    public final List<PlaybackMode> v;
    public int w;
    public boolean x;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d3272;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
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

    public SettingPlayerManagerActivity() {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        this.s = (ISlidesDetailService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ISlidesDetailService.class));
        this.f12312t = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1371));
        this.v = new ArrayList();
    }

    public final void a4() {
        CommonItemView commonItemView;
        boolean muteStatus;
        ISlidesDetailService iSlidesDetailService = this.s;
        int i = 0;
        if (iSlidesDetailService != null && iSlidesDetailService.enableMute() && (commonItemView = this.i) != null) {
            CommonItemView commonItemView2 = this.h;
            if (commonItemView2 != null && commonItemView2.LJIIIZ()) {
                i = 8;
            } else {
                ISlidesDetailService iSlidesDetailService2 = this.s;
                if (iSlidesDetailService2 != null) {
                    muteStatus = iSlidesDetailService2.getMuteStatus();
                } else {
                    muteStatus = false;
                }
                commonItemView.setChecked(muteStatus);
            }
            commonItemView.setVisibility(i);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.SettingPlayerManagerActivity", "com_ss_android_ugc_aweme_setting_ui_SettingPlayerManagerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.SettingPlayerManagerActivity", "com_ss_android_ugc_aweme_setting_ui_SettingPlayerManagerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        CommonItemView commonItemView;
        CommonItemView commonItemView2;
        boolean z2;
        boolean value;
        LinearLayout linearLayout;
        View view;
        CommonItemView commonItemView3;
        boolean z3;
        boolean z4;
        String str;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        IKeepBgPlayService iKeepBgPlayServiceLJFF = KeepBgPlayServiceImpl.LJFF();
        CommonItemView commonItemView4 = this.a;
        if (commonItemView4 != null) {
            commonItemView4.setChecked(iKeepBgPlayServiceLJFF.LIZJ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView4, new ACListenerS6S0300000_4(iKeepBgPlayServiceLJFF, this, commonItemView4, 76));
            if (iKeepBgPlayServiceLJFF.LIZIZ()) {
                ViewExtensionsKt.LJIIIIZZ(commonItemView4);
            } else {
                ViewExtensionsKt.makeGone(commonItemView4);
                LinearLayout linearLayout2 = this.o;
                if (linearLayout2 != null) {
                    ViewExtensionsKt.makeGone(linearLayout2);
                }
            }
        }
        if (BgAudioPlaybackModeConfig.LIZLLL() && !this.x) {
            ((ArrayList) this.v).clear();
            CollectionsKt__MutableCollectionsKt.addAll(this.v, PlaybackMode.values());
            this.w = ((ArrayList) this.v).indexOf(BgPlaybackModeHelper.LIZIZ());
            LongPressPanelParams longPressPanelParams = new LongPressPanelParams();
            Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
            LongPressPanelCommonItemView longPressPanelCommonItemViewLIZIZ = C841600Wt9.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), longPressPanelParams);
            longPressPanelCommonItemViewLIZIZ.T1(R.drawable.__res_0x7f082cc1, false);
            if (y) {
                str = "设置";
            } else {
                str = "播放设置";
            }
            longPressPanelCommonItemViewLIZIZ.e2(str);
            longPressPanelCommonItemViewLIZIZ.I1(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(longPressPanelCommonItemViewLIZIZ.getResources(), R.color.TextPrimary));
            longPressPanelCommonItemViewLIZIZ.P1(new ALambdaS908S0100000_24(this, 625));
            FrameLayout frameLayoutQ1 = longPressPanelCommonItemViewLIZIZ.Q1();
            if (frameLayoutQ1 != null) {
                C1214150hak.LJII(frameLayoutQ1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            this.b = longPressPanelCommonItemViewLIZIZ;
            LinearLayout linearLayout3 = this.o;
            if (linearLayout3 != null) {
                linearLayout3.addView(longPressPanelCommonItemViewLIZIZ);
                this.x = true;
            }
            Z3(KeepBgPlayServiceImpl.LJFF().LIZJ());
        }
        if (BgPIPPlayOptConfig.LIZ()) {
            if (this.u) {
                if (C1669160tQd.LIZIZ()) {
                    C1668980tQL.LIZIZ("switch_on_success_setting");
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "后台小窗播放已开启");
                    FeedPinchService.INSTANCE.getPIPService().saveFeedPIPSwitch(true);
                } else {
                    C1668980tQL.LIZIZ("switch_on_fail");
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "后台小窗播放开启失败");
                    FeedPinchService.INSTANCE.getPIPService().saveFeedPIPSwitch(false);
                }
                this.u = false;
            }
            LinearLayout linearLayout4 = this.n;
            if (linearLayout4 != null) {
                ViewExtensionsKt.makeGone(linearLayout4);
            }
            boolean zIsFeedPIPEnable = FeedPinchService.INSTANCE.getPIPService().isFeedPIPEnable();
            boolean zLIZIZ = C1669160tQd.LIZIZ();
            CommonItemView commonItemView5 = this.g;
            if (commonItemView5 != null) {
                if (zIsFeedPIPEnable && zLIZIZ) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                commonItemView5.setChecked(z4);
            }
            CommonItemView commonItemView6 = this.g;
            if (commonItemView6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView6, new ACListenerS70S0100000_33(this, 23));
            }
        } else {
            IPadPIPService iPadPIPServiceLIZIZ = PadPIPServiceImpl.LIZIZ();
            if (!iPadPIPServiceLIZIZ.LJIJJ()) {
                CommonItemView commonItemView7 = this.d;
                if (commonItemView7 != null) {
                    commonItemView7.setVisibility(8);
                }
                LinearLayout linearLayout5 = this.n;
                if (linearLayout5 != null) {
                    ViewExtensionsKt.makeGone(linearLayout5);
                }
            } else {
                CommonItemView commonItemView8 = this.d;
                if (commonItemView8 != null) {
                    commonItemView8.setChecked(iPadPIPServiceLIZIZ.LIZ());
                }
                CommonItemView commonItemView9 = this.d;
                if (commonItemView9 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView9, new ACListenerS16S0200000_2(iPadPIPServiceLIZIZ, this, 1029));
                }
                if (iPadPIPServiceLIZIZ.LJIIJJI()) {
                    C1679050tga playUiResource = C2401081IsJ.LIZIZ.getPlayUiResource();
                    String str2 = playUiResource.LJII;
                    if (str2 != null && (commonItemView2 = this.d) != null) {
                        commonItemView2.setLeftTextOnly(str2);
                    }
                    String str3 = playUiResource.LJIIIIZZ;
                    if (str3 != null && (commonItemView = this.d) != null) {
                        commonItemView.setDesc(str3);
                    }
                }
            }
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            if (!feedPinchService.getPIPService().isPIPFeatEnable()) {
                CommonItemView commonItemView10 = this.g;
                if (commonItemView10 != null) {
                    commonItemView10.setVisibility(8);
                }
            } else {
                boolean zIsFeedPIPEnable2 = feedPinchService.getPIPService().isFeedPIPEnable();
                boolean zLIZIZ2 = C1669160tQd.LIZIZ();
                CommonItemView commonItemView11 = this.g;
                if (commonItemView11 != null) {
                    if (zIsFeedPIPEnable2 && zLIZIZ2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    commonItemView11.setChecked(z2);
                }
                CommonItemView commonItemView12 = this.g;
                if (commonItemView12 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView12, new ACListenerS40S0100000_2(this, 3834));
                }
            }
        }
        IPadPIPService iPadPIPServiceLIZIZ2 = PadPIPServiceImpl.LIZIZ();
        if (!iPadPIPServiceLIZIZ2.LIZLLL()) {
            CommonItemView commonItemView13 = this.e;
            if (commonItemView13 != null) {
                commonItemView13.setVisibility(8);
            }
        } else {
            CommonItemView commonItemView14 = this.e;
            if (commonItemView14 != null) {
                commonItemView14.setChecked(iPadPIPServiceLIZIZ2.LJIILL(true));
            }
            CommonItemView commonItemView15 = this.e;
            if (commonItemView15 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView15, new ACListenerS16S0200000_2(iPadPIPServiceLIZIZ2, this, 1028));
            }
        }
        AutoPlayExperiment.LIZ.getClass();
        if (AutoPlayExperiment.LIZIZ().LJIIJJI() == 1 && !PadPIPServiceImpl.LIZIZ().LJIJJ()) {
            CommonItemView commonItemView16 = this.f;
            if (commonItemView16 != null) {
                commonItemView16.setVisibility(0);
            }
            CommonItemView commonItemView17 = this.f;
            if (commonItemView17 != null) {
                commonItemView17.setChecked(C1476805jX.LIZ());
            }
            CommonItemView commonItemView18 = this.f;
            if (commonItemView18 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView18, new ACListenerS40S0100000_2(this, 3831));
            }
        }
        IXrtcProxyService iXrtcProxyService = (IXrtcProxyService) this.f12312t.getValue();
        if (iXrtcProxyService != null) {
            iXrtcProxyService.LJIIZILJ();
            value = XrSettingsService.LIZ.getValue("key_feed_share_pip", true);
        } else {
            value = true;
        }
        boolean zLIZIZ3 = C1669160tQd.LIZIZ();
        CommonItemView commonItemView19 = this.j;
        if (commonItemView19 != null) {
            if (value && zLIZIZ3) {
                z3 = true;
            } else {
                z3 = false;
            }
            commonItemView19.setChecked(z3);
        }
        CommonItemView commonItemView20 = this.j;
        if (commonItemView20 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView20, new ACListenerS40S0100000_2(this, 3836));
        }
        CommonItemView commonItemView21 = this.h;
        if (commonItemView21 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView21, new ACListenerS40S0100000_2(this, 3842));
        }
        if (this.r.isMuteExperimentOpen()) {
            ALog.i("mute_open_douyin", "play control mute experiment open in setting page");
            CommonItemView commonItemView22 = this.h;
            if (commonItemView22 != null) {
                commonItemView22.setVisibility(0);
            }
            CommonItemView commonItemView23 = this.h;
            if (commonItemView23 != null) {
                commonItemView23.setChecked(this.r.LJII());
            }
        } else {
            ALog.i("mute_open_douyin", "play control mute experiment close in setting page");
            CommonItemView commonItemView24 = this.h;
            if (commonItemView24 != null) {
                commonItemView24.setVisibility(8);
            }
        }
        ISlidesDetailService iSlidesDetailService = this.s;
        if (iSlidesDetailService != null && iSlidesDetailService.enableMute() && (commonItemView3 = this.i) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView3, new ACListenerS16S0200000_2(this, commonItemView3, 1030));
            a4();
        }
        IMLVideoChannelService iMLVideoChannelServiceLJJIL = MLVideoChannelImpl.LJJIL();
        CommonItemView commonItemView25 = (CommonItemView) findViewById(R.id.dcd);
        if (!iMLVideoChannelServiceLJJIL.LJIJI()) {
            commonItemView25.setVisibility(8);
            Object parent = commonItemView25.getParent();
            if ((parent instanceof View) && (view = (View) parent) != null) {
                view.setVisibility(8);
            }
        } else {
            commonItemView25.setChecked(iMLVideoChannelServiceLJJIL.LJJIJIIJI());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView25, new ACListenerS16S0200000_2(iMLVideoChannelServiceLJJIL, commonItemView25, 1024));
        }
        CommonItemView commonItemView26 = this.l;
        if (commonItemView26 != null) {
            C20150213m5 c20150213m5LJFF = LongerVideoProxyService.landscapeService().LJFF();
            if (!c20150213m5LJFF.LJIIJ()) {
                commonItemView26.setVisibility(8);
            } else {
                commonItemView26.setVisibility(0);
                commonItemView26.setChecked(c20150213m5LJFF.LIZ());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView26, new ACListenerS6S0300000_4(c20150213m5LJFF, commonItemView26, this, 75));
            }
        }
        if (MultiDeviceResumeExperiment.LIZJ().LIZIZ() == 1) {
            CommonItemView commonItemView27 = this.f12311m;
            if (commonItemView27 != null) {
                commonItemView27.setVisibility(0);
                commonItemView27.setChecked(MultiDeviceResumeManager.LIZJ());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView27, new ACListenerS4S0300000_2(commonItemView27, commonItemView27, this, 146));
            }
        } else if (C1671300tU5.LIZIZ.LIZJ() && (linearLayout = this.q) != null) {
            linearLayout.setVisibility(8);
        }
        CommonItemView commonItemView28 = this.k;
        if (commonItemView28 != null) {
            C1671300tU5 c1671300tU5 = C1671300tU5.LIZIZ;
            commonItemView28.setChecked(c1671300tU5.LIZIZ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView28, new ACListenerS16S0200000_2(this, commonItemView28, 1026));
            if (c1671300tU5.LIZJ()) {
                ViewExtensionsKt.LJIIIIZZ(commonItemView28);
                return;
            }
            ViewExtensionsKt.makeGone(commonItemView28);
            LinearLayout linearLayout6 = this.p;
            if (linearLayout6 == null) {
                return;
            }
            ViewExtensionsKt.makeGone(linearLayout6);
        }
    }

    public static void X3(boolean z2) {
        String str;
        if (z2) {
            str = "open";
        } else {
            str = "off";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("other_pages_small_window_mode_setting", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_status", str)), "com.ss.android.ugc.aweme.setting.ui.SettingPlayerManagerActivity", "com.ss.android.ugc.aweme.setting.ui.SettingPlayerManagerActivity", "mobPip", "(Z)V", "0");
    }

    public final void Z3(boolean z2) {
        LongPressPanelCommonItemView longPressPanelCommonItemView;
        int i;
        LongPressPanelCommonItemView longPressPanelCommonItemView2 = this.b;
        if (longPressPanelCommonItemView2 != null) {
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            longPressPanelCommonItemView2.setVisibility(i);
        }
        if (!z2) {
            BgPlaybackModeHelper.LIZLLL();
            int iIndexOf = ((ArrayList) this.v).indexOf(BgPlaybackModeHelper.LIZIZ());
            this.w = iIndexOf;
            C10794043x c10794043x = this.c;
            if (c10794043x != null) {
                c10794043x.setSelectIndex(iIndexOf);
                return;
            }
            return;
        }
        if (y || z || (longPressPanelCommonItemView = this.b) == null) {
            return;
        }
        TimonTransmit.android_view_View_post(longPressPanelCommonItemView, new Runnable() { // from class: X.0ePx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer numValueOf;
                Integer numValueOf2;
                SettingPlayerManagerActivity settingPlayerManagerActivity = this.a;
                LongPressPanelCommonItemView longPressPanelCommonItemView3 = settingPlayerManagerActivity.b;
                if (longPressPanelCommonItemView3 != null) {
                    int width = longPressPanelCommonItemView3.getWidth();
                    SmartCircleImageView iconImageView = longPressPanelCommonItemView3.getIconImageView();
                    Integer numValueOf3 = null;
                    if (iconImageView != null) {
                        numValueOf = Integer.valueOf(iconImageView.getWidth());
                    } else {
                        numValueOf = null;
                    }
                    TextView titleTextView = longPressPanelCommonItemView3.getTitleTextView();
                    if (titleTextView != null) {
                        numValueOf2 = Integer.valueOf(titleTextView.getWidth());
                    } else {
                        numValueOf2 = null;
                    }
                    FrameLayout frameLayoutQ1 = longPressPanelCommonItemView3.Q1();
                    if (frameLayoutQ1 != null) {
                        numValueOf3 = Integer.valueOf(frameLayoutQ1.getWidth());
                    }
                    if (width != 0 && numValueOf != null && numValueOf2 != null && numValueOf3 != null) {
                        float f = 32;
                        float f2 = 16;
                        if (((((width - numValueOf.intValue()) - numValueOf2.intValue()) - numValueOf3.intValue()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) < 0) {
                            TextView titleTextView2 = longPressPanelCommonItemView3.getTitleTextView();
                            if (titleTextView2 != null) {
                                titleTextView2.setText("设置");
                            }
                            SettingPlayerManagerActivity.y = true;
                            if (((((width - numValueOf.intValue()) - (numValueOf2.intValue() / 2)) - numValueOf3.intValue()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) < 0) {
                                Context context = longPressPanelCommonItemView3.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                settingPlayerManagerActivity.Y3(context, true);
                                SettingPlayerManagerActivity.z = true;
                            }
                        }
                    }
                }
            }
        });
    }

    public final void clickMuteOpenDouyin(View view) {
        boolean zLJIIIZ;
        CommonItemView commonItemView = this.h;
        if (commonItemView != null) {
            zLJIIIZ = commonItemView.LJIIIZ();
        } else {
            zLJIIIZ = false;
        }
        final boolean z2 = !zLJIIIZ;
        Single.create(new SingleOnSubscribe() { // from class: X.0GD7
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<BaseResponse> emitter) {
                int i;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                try {
                    if (z2) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    emitter.onSuccess(PushSettingsApiManager.LJII("silence_mode_state", i));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingPlayerManagerActivity$clickMuteOpenDouyin$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    emitter.tryOnError(e);
                }
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0XXk
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                DmtToast.makeNeutralToast(this, R.string.__res_0x7f116590).show();
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(BaseResponse baseResponse) {
                int i;
                String str;
                Intrinsics.checkNotNullParameter(baseResponse, "baseResponse");
                if (z2) {
                    i = 1;
                } else {
                    i = 2;
                }
                this.r.LJIIIZ(i, Boolean.TRUE, "");
                CommonItemView commonItemView2 = this.h;
                if (commonItemView2 != null) {
                    commonItemView2.setChecked(z2);
                }
                SettingPlayerManagerActivity settingPlayerManagerActivity = this;
                boolean z3 = z2;
                settingPlayerManagerActivity.getClass();
                if (z3) {
                    str = "open";
                } else {
                    str = "off";
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("open_mute_setting", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_status", str)), "com.ss.android.ugc.aweme.setting.ui.SettingPlayerManagerActivity", "com.ss.android.ugc.aweme.setting.ui.SettingPlayerManagerActivity", "mobMute", "(Z)V", "0");
                this.a4();
            }
        });
    }

    public final void onClickPip(View view) {
        CommonItemView commonItemView = this.g;
        boolean zLJIIIZ = false;
        if (commonItemView != null && commonItemView.LJIIIZ()) {
            CommonItemView commonItemView2 = this.g;
            if (commonItemView2 != null) {
                commonItemView2.setChecked(false);
            }
            FeedPinchService.INSTANCE.getPIPService().saveFeedPIPSwitch(false);
        } else if (!C1669160tQd.LIZIZ()) {
            FeedPinchService.INSTANCE.getPIPService().saveFeedPIPSwitch(true);
            if (!C1669160tQd.LIZ(this)) {
                DmtDialog.Builder builder = new DmtDialog.Builder(this);
                builder.setMessage("请前往设置页授予抖音悬浮窗权限");
                builder.setPositiveButton(R.string.__res_0x7f111e60, DialogInterfaceOnClickListenerC1679060tgb.a);
                builder.create().showDefaultDialog();
            }
        } else {
            CommonItemView commonItemView3 = this.g;
            if (commonItemView3 != null) {
                commonItemView3.setChecked(true);
            }
            FeedPinchService.INSTANCE.getPIPService().saveFeedPIPSwitch(true);
        }
        CommonItemView commonItemView4 = this.g;
        if (commonItemView4 != null) {
            zLJIIIZ = commonItemView4.LJIIIZ();
        }
        X3(zLJIIIZ);
    }

    public final void onClickFeedSharePip(View view) {
        boolean z2;
        boolean zLJIIIZ;
        boolean zLJIIIZ2;
        CommonItemView commonItemView = this.j;
        boolean zLJIIIZ3 = false;
        if (commonItemView != null && commonItemView.LJIIIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            CommonItemView commonItemView2 = this.j;
            if (commonItemView2 != null) {
                commonItemView2.setChecked(false);
            }
            IXrtcProxyService iXrtcProxyService = (IXrtcProxyService) this.f12312t.getValue();
            if (iXrtcProxyService != null) {
                iXrtcProxyService.LJIIZILJ();
                XrSettingsService xrSettingsService = XrSettingsService.LIZ;
                CommonItemView commonItemView3 = this.j;
                if (commonItemView3 != null) {
                    zLJIIIZ2 = commonItemView3.LJIIIZ();
                } else {
                    zLJIIIZ2 = false;
                }
                xrSettingsService.setValue("key_feed_share_pip", zLJIIIZ2);
            }
        } else if (!C1669160tQd.LIZIZ()) {
            IXrtcProxyService iXrtcProxyService2 = (IXrtcProxyService) this.f12312t.getValue();
            if (iXrtcProxyService2 != null) {
                iXrtcProxyService2.LJIIZILJ();
                XrSettingsService.LIZ.setValue("key_feed_share_pip", true);
            }
            if (!C1669160tQd.LIZ(this)) {
                DmtDialog.Builder builder = new DmtDialog.Builder(this);
                builder.setMessage("请前往设置页授予抖音悬浮窗权限");
                builder.setPositiveButton(R.string.__res_0x7f111e60, DialogInterfaceOnClickListenerC1679060tgb.a);
                builder.create().showDefaultDialog();
            }
        } else {
            CommonItemView commonItemView4 = this.j;
            if (commonItemView4 != null) {
                commonItemView4.setChecked(true);
            }
            IXrtcProxyService iXrtcProxyService3 = (IXrtcProxyService) this.f12312t.getValue();
            if (iXrtcProxyService3 != null) {
                iXrtcProxyService3.LJIIZILJ();
                XrSettingsService xrSettingsService2 = XrSettingsService.LIZ;
                CommonItemView commonItemView5 = this.j;
                if (commonItemView5 != null) {
                    zLJIIIZ = commonItemView5.LJIIIZ();
                } else {
                    zLJIIIZ = false;
                }
                xrSettingsService2.setValue("key_feed_share_pip", zLJIIIZ);
            }
        }
        CommonItemView commonItemView6 = this.j;
        if (commonItemView6 != null) {
            zLJIIIZ3 = commonItemView6.LJIIIZ();
        }
        X3(zLJIIIZ3);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String mob;
        String str;
        CommonItemView commonItemView;
        CommonItemView commonItemView2;
        CommonItemView commonItemView3;
        CommonItemView commonItemView4;
        CommonItemView commonItemView5;
        CommonItemView commonItemView6;
        CommonItemView commonItemView7;
        CommonItemView commonItemView8;
        ViewGroup.LayoutParams layoutParams;
        String name = SettingPlayerManagerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        View viewFindViewById = findViewById(R.id.status_bar);
        if (viewFindViewById != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtil.getStatusBarHeight();
        }
        View viewFindViewById2 = findViewById(R.id.back_btn);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3844));
        }
        this.a = (CommonItemView) findViewById(R.id.nwi);
        this.o = (LinearLayout) findViewById(R.id.nwj);
        this.n = (LinearLayout) findViewById(R.id.sx1);
        this.p = (LinearLayout) findViewById(R.id.nwh);
        this.q = (LinearLayout) findViewById(R.id.zpy);
        this.d = (CommonItemView) findViewById(R.id.sx0);
        this.e = (CommonItemView) findViewById(R.id.sxs);
        this.f = (CommonItemView) findViewById(R.id.baw);
        this.g = (CommonItemView) findViewById(R.id.ii__res_0x7f0a3afa);
        this.j = (CommonItemView) findViewById(R.id.ij__res_0x7f0a3b24);
        this.h = (CommonItemView) findViewById(R.id.zp1);
        ISlidesDetailService iSlidesDetailService = this.s;
        boolean z2 = true;
        if (iSlidesDetailService != null && iSlidesDetailService.enableMute()) {
            this.i = (CommonItemView) findViewById(R.id.zp2);
        }
        this.l = (CommonItemView) findViewById(R.id.id__res_0x7f0a3a34);
        this.f12311m = (CommonItemView) findViewById(R.id.zpx);
        this.k = (CommonItemView) findViewById(R.id.nwg);
        C1679050tga playUiResource = C2401081IsJ.LIZIZ.getPlayUiResource();
        String str2 = playUiResource.LIZ;
        if (str2 != null && (commonItemView8 = this.a) != null) {
            commonItemView8.setLeftText(str2);
        }
        String str3 = playUiResource.LIZIZ;
        if (str3 != null && (commonItemView7 = this.a) != null) {
            commonItemView7.setDesc(str3);
        }
        String str4 = playUiResource.LIZJ;
        if (str4 != null && (commonItemView6 = this.g) != null) {
            commonItemView6.setLeftText(str4);
        }
        String str5 = playUiResource.LIZLLL;
        if (str5 != null && (commonItemView5 = this.g) != null) {
            commonItemView5.setDesc(str5);
        }
        String str6 = playUiResource.LJ;
        if (str6 != null && (commonItemView4 = this.j) != null) {
            commonItemView4.setLeftText(str6);
        }
        String str7 = playUiResource.LJFF;
        if (str7 != null && (commonItemView3 = this.j) != null) {
            commonItemView3.setDesc(str7);
        }
        String str8 = playUiResource.LJI;
        if (str8 != null && (commonItemView2 = this.h) != null) {
            commonItemView2.setLeftText(str8);
        }
        if (BgPIPPlayOptConfig.LIZ() && (commonItemView = this.g) != null) {
            commonItemView.setLeftIcon(R.drawable.__res_0x7f085764);
        }
        View viewLIZ = C2251411CxU.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), getIntent());
        if (viewLIZ != null && (viewLIZ instanceof CommonItemView)) {
            View viewFindViewById3 = findViewById(R.id.sr_);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            C2251411CxU.LIZIZ((ScrollView) viewFindViewById3, (CommonItemView) viewLIZ, this);
        }
        C2251331CxM.LJ(this, (ViewGroup) findViewById(R.id.sr_), getIntent());
        String str9 = "off";
        if (KeepBgPlayServiceImpl.LJFF().LIZIZ()) {
            boolean zLIZJ = KeepBgPlayServiceImpl.LJFF().LIZJ();
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("enter_from", "personal_homepage");
            pairArr[1] = TuplesKt.to("source", "mine_set");
            if (C1671290tU4.LJFF() && BgAudioPlaybackModeConfig.LIZLLL()) {
                mob = BgPlaybackModeHelper.LIZIZ().getMob();
            } else {
                mob = "";
            }
            pairArr[2] = TuplesKt.to("play_mode", mob);
            if (!zLIZJ) {
                str = "off";
            } else {
                str = "on";
            }
            pairArr[3] = TuplesKt.to("status", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("background_play_entrance_show", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.setting.ui.SettingPlayerManagerActivity", "com.ss.android.ugc.aweme.setting.ui.SettingPlayerManagerActivity", "mobKeepBgPlayShow", "(Z)V", "0");
        }
        if (BgPIPPlayOptConfig.LIZ()) {
            if (!FeedPinchService.INSTANCE.getPIPService().isFeedPIPEnable() || !C1669160tQd.LIZIZ()) {
                z2 = false;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
            eventMapBuilderNewBuilder.appendParam("enter_method", "setting");
            if (z2) {
                str9 = "open";
            }
            eventMapBuilderNewBuilder.appendParam("show_status", str9);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_mode_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.utils.SettingPlayerMobHelper", "com.ss.android.ugc.aweme.setting.utils.SettingPlayerMobHelper", "mobKeepPiPShow", "(Z)V", "0");
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SettingPlayerManagerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void Y3(Context context, boolean z2) {
        int titleResId;
        C10794043x c10794043x = this.c;
        if (c10794043x != null) {
            List<PlaybackMode> list = this.v;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (PlaybackMode playbackMode : list) {
                if (z2) {
                    titleResId = playbackMode.getTitleResIdForLarge();
                } else {
                    titleResId = playbackMode.getTitleResId();
                }
                arrayList.add(context.getString(titleResId));
            }
            c10794043x.LIZ(arrayList, RangesKt___RangesKt.coerceAtLeast(0, this.w), new ALambdaS888S0100000_4(this, 682));
        }
    }
}
