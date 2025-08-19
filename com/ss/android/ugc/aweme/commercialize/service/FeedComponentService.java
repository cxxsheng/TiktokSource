package com.ss.android.ugc.aweme.commercialize.service;

import X.AnonymousClass1966;
import X.C1007230cD0;
import X.C146D;
import X.C14B9;
import X.C1565500qjR;
import X.C1569230qpS;
import X.C1569760qqJ;
import X.C1569910qqY;
import X.C1569920qqZ;
import X.C1572130qu8;
import X.C1573230qvu;
import X.C1673020tWr;
import X.C1673160tX5;
import X.C1673210tXA;
import X.C1673250tXE;
import X.C1675070taA;
import X.C1677650teK;
import X.C18TS;
import X.C18TT;
import X.C192O;
import X.C193S;
import X.C194N;
import X.C194P;
import X.C20210213vl;
import X.C20213313wG;
import X.C21394218hF;
import X.C21402618ib;
import X.C215154191x;
import X.C215180192x;
import X.C215306197t;
import X.C879170YUe;
import X.C879180YUf;
import X.C879190YUg;
import X.C879890YWy;
import X.C929290aBI;
import X.C929460aBZ;
import X.C951610alI;
import X.C964220b5d;
import Y.ACListenerS34S0200000_21;
import Y.ACListenerS58S0100000_21;
import Y.AObjectS160S0100000_22;
import Y.AObjectS177S0100000_40;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.preload.session.AdPreloadSession;
import com.bytedance.android.ad.preload.session.generic.GenericAdPreloadSession;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.constant.TopViewSlideType;
import com.bytedance.ies.ugc.aweme.commercialize.splash.log.SplashAdClickMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.adxexplain.AdxExplainBannerComponent;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.settings.CoroutineComponentOptAB;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceConfig;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.ad.feed.ad3dvideo.uimodule.AdFeed3dVideoModule;
import com.ss.android.ugc.aweme.ad.feed.aigc.AdFeedAigcComponent;
import com.ss.android.ugc.aweme.ad.feed.bonus.AdBonusTagComponent;
import com.ss.android.ugc.aweme.ad.feed.downloadorder.AdFeedOrderCenterGuideComponent;
import com.ss.android.ugc.aweme.ad.feed.egg.FeedCNYLikeEggComponent;
import com.ss.android.ugc.aweme.ad.feed.egg.FeedCommerceEggComponent;
import com.ss.android.ugc.aweme.ad.feed.gesture.AdFeedGestureComponent;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedBaseAdLightFeedbackComponent;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedLynxAdLightFeedbackComponent;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedbackSceneInfo;
import com.ss.android.ugc.aweme.ad.feed.miniapp.MiniAppCardComponent;
import com.ss.android.ugc.aweme.ad.feed.quickpendant.PendantComponent;
import com.ss.android.ugc.aweme.ad.feed.shop.AdGoodsDetailPreloadECTR;
import com.ss.android.ugc.aweme.ad.feed.shop.AdGoodsDetailPreloadSessionConfig;
import com.ss.android.ugc.aweme.ad.feed.shop.AdShopDetailPreloadEctrIntercept;
import com.ss.android.ugc.aweme.ad.feed.shop.AdShopDetailPreloadExp;
import com.ss.android.ugc.aweme.ad.feed.turnarounds.AdCNYTurnaroundsComponent;
import com.ss.android.ugc.aweme.ad.feed.twist.FeedTwistComponent;
import com.ss.android.ugc.aweme.ad.feed.vibrator.VibratorAdComponent;
import com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationLinkComponent;
import com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationStateContext;
import com.ss.android.ugc.aweme.ad.lynxprefetch.AdLynxPrefetchApi;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.FeedAdLandPagePreloadPreconnect;
import com.ss.android.ugc.aweme.ad.preload.FeedAdLandPagePreloadUseHandlerThread;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdCCrRefineExperimentV2;
import com.ss.android.ugc.aweme.ad.similaradvert.multimaterialadvert.AdMultiMaterialComponent;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.bottombar.AdFeedBottomBarComponent;
import com.ss.android.ugc.aweme.commercialize.button.AdNewNativeButtonComponent;
import com.ss.android.ugc.aweme.commercialize.button.NativeButtonComponent;
import com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.NativeButtonComponentV2;
import com.ss.android.ugc.aweme.commercialize.exp.FeedAdLandPageExp;
import com.ss.android.ugc.aweme.commercialize.exp.FeedOrangeLandPagePreload;
import com.ss.android.ugc.aweme.commercialize.experiment.AsyncLokiComponentExp;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.ads4ads.Ads4AdsButtonComponent;
import com.ss.android.ugc.aweme.commercialize.feed.atm.AtmSDKInitHelper;
import com.ss.android.ugc.aweme.commercialize.feed.component.AdFeedUIControlComponent;
import com.ss.android.ugc.aweme.commercialize.feed.component.AdLowPowerComponent;
import com.ss.android.ugc.aweme.commercialize.feed.component.AdVideoSpeedComponent;
import com.ss.android.ugc.aweme.commercialize.feed.exp.AdScreenBrightnessOpt;
import com.ss.android.ugc.aweme.commercialize.feed.exp.FeedAdLandPagePreloadECTR;
import com.ss.android.ugc.aweme.commercialize.feed.exp.FeedAdLandPagePreloadEctrIntercept;
import com.ss.android.ugc.aweme.commercialize.feed.exp.FeedAdLandPagePreloadMemoryLimit;
import com.ss.android.ugc.aweme.commercialize.feed.exp.FeedAdLandPagePreloadNetworkLimitType;
import com.ss.android.ugc.aweme.commercialize.feed.exp.FeedAdLandPagePreloadOrangeGecko;
import com.ss.android.ugc.aweme.commercialize.feed.halfpage.AdPhoneNumberHalfPageComponent;
import com.ss.android.ugc.aweme.commercialize.feed.loki.AdLoki3DVideoComponent;
import com.ss.android.ugc.aweme.commercialize.feed.loki.AdMoreTurnaroundComponent;
import com.ss.android.ugc.aweme.commercialize.feed.loki.AdPlayableTurnaroundComponent;
import com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent;
import com.ss.android.ugc.aweme.commercialize.feed.loki.LokiComponent;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdFullScreenCardComponent;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdMixCardComponent;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdMixCloudGameComponent;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.MannorVideoComponent;
import com.ss.android.ugc.aweme.commercialize.feed.mask.FeedMaskComponent;
import com.ss.android.ugc.aweme.commercialize.feed.photo.AdPhotoCommonControlComponent;
import com.ss.android.ugc.aweme.commercialize.feed.photo.AdPhotoControlComponent;
import com.ss.android.ugc.aweme.commercialize.feed.util.AwemeAdPreloadConfigService;
import com.ss.android.ugc.aweme.commercialize.feed.zoom.AdVideoZoomComponent;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent;
import com.ss.android.ugc.aweme.commercialize.lynx.SearchLynxButtonClickComponent;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AdPTYFeedComponent;
import com.ss.android.ugc.aweme.commercialize.playfun.AdPlayFunComponent;
import com.ss.android.ugc.aweme.commercialize.playfun.AdPlayFunView;
import com.ss.android.ugc.aweme.commercialize.search.clientAI.SearchAdCCRServiceImpl;
import com.ss.android.ugc.aweme.commercialize.search.preload.SearchAdPreloadService;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdPreloadService;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.AdViewTagService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdViewTagService;
import com.ss.android.ugc.aweme.commercialize.uikit.view.AdMarqueeView;
import com.ss.android.ugc.aweme.commercialize.utils.AdDataUtilsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.setting.AdAnchorChannelPreloadList;
import com.ss.android.ugc.aweme.setting.AnchorChannelPreloadExp;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.a2;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.HttpException;

/* loaded from: classes40.dex */
public final class FeedComponentService implements IFeedComponentService {
    public static volatile FeedComponentService LIZ;

    public static FeedComponentService LJJZZIII() {
        if (LIZ == null) {
            synchronized (FeedComponentService.class) {
                if (LIZ == null) {
                    LIZ = new FeedComponentService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdLowPowerComponent LIZ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdLowPowerComponent(provider);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.18TS] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C18TS LIZIZ(final C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new BaseAdFeedComponent(provider) { // from class: X.18TS
            public final SplashAdClickMonitor A;
            public final AObjectS160S0100000_22 B;

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return AdFeedComponentEnum.TOPVIEW_COMMON_EVENT;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJIJLIJ() {
                super.LJJIJLIJ();
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                callScope.getHasMatched();
                callScope.getCallResult();
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJJL() {
                C1673740tY1 c1673740tY1;
                C1673830tYA<C929260aBF> c1673830tYA;
                super.LJJJJJL();
                SplashAdClickMonitor splashAdClickMonitor = this.A;
                C18NI c18niLIZ = C18TQ.LIZ(this.a.getAweme());
                splashAdClickMonitor.getClass();
                if (SplashAdClickMonitor.LIZJ()) {
                    SplashAdLogger.COMMON.i("splash_ad_click_tracer", "start");
                    splashAdClickMonitor.LIZJ = c18niLIZ;
                    C1565020qif.LIZJ(splashAdClickMonitor.LJIIIIZZ);
                }
                Fragment fragment = this.a.getFragment();
                if (fragment != null && (c1673740tY1 = this.b) != null && (c1673830tYA = c1673740tY1.g) != null) {
                    c1673830tYA.observe(fragment, this.B, false);
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJLI() {
                C1673830tYA<C929260aBF> c1673830tYA;
                super.LJJJJLI();
                C1673740tY1 c1673740tY1 = this.b;
                if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.g) != null) {
                    c1673830tYA.removeObserver(this.B);
                }
                this.A.LIZIZ();
                SplashAdServices.getSplashAdService().LJJIJ().onNext(TopViewSlideType.SLIDE);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
                this.A = new SplashAdClickMonitor();
                this.B = new AObjectS160S0100000_22(provider, 217);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdMoreTurnaroundComponent LIZJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdMoreTurnaroundComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdMultiMaterialComponent LIZLLL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdMultiMaterialComponent(provider);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0YWy] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C879890YWy LJ(final C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new BaseAdFeedComponent(provider) { // from class: X.0YWy
            public View A;
            public AdMarqueeView B;

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return AdFeedComponentEnum.FeedAdAppCompliance;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJLI() {
                super.LJJJJLI();
                AdMarqueeView adMarqueeView = this.B;
                if (adMarqueeView != null) {
                    adMarqueeView.LIZIZ();
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJJL() {
                AwemeRawAd awemeRawAdLIZIZ;
                AwemeRawAd awemeRawAdLIZIZ2;
                PkgInfos pkgInfos;
                super.LJJJJJL();
                Aweme aweme = this.a.getAweme();
                if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getPkgInfos() != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (pkgInfos = awemeRawAdLIZIZ2.getPkgInfos()) != null && pkgInfos.getShowType() == 0) {
                    C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "othershow", null);
                    c19818112ZcLJ.LIZLLL("download_compliance", "refer");
                    c19818112ZcLJ.LJIIIZ();
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJL() {
                Object objCreateFailure;
                View view;
                super.LJJJJL();
                try {
                    objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ad_hide_when_unbind", true));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ab.adh11", "ena", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Boolean bool = Boolean.TRUE;
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = bool;
                }
                if (((Boolean) objCreateFailure).booleanValue() && (view = this.A) != null) {
                    view.setVisibility(8);
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJIJLIJ() {
                AdMarqueeView adMarqueeView;
                C1673830tYA<Boolean> c1673830tYA;
                PkgInfos pkgInfos;
                C1673830tYA<Boolean> c1673830tYA2;
                ViewGroup viewGroup;
                Activity activity;
                super.LJJIJLIJ();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.iy__res_0x7f0a3d78);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    return;
                }
                this.A = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Context context = this.a.getContext();
                Aweme aweme = this.a.getAweme();
                if (aweme == null) {
                    return;
                }
                Context context2 = this.a.getContext();
                if (!(context2 instanceof Activity) || (activity = (Activity) context2) == null || (adMarqueeView = (AdMarqueeView) AdViewPreloadServiceImpl.LJ().LIZLLL(activity, R.layout.__res_0x7f0d1f72, "FeedAd_FeedTopAdAppComplianceWidget", null, false, 0)) == null) {
                    adMarqueeView = (AdMarqueeView) View.inflate(this.a.getContext(), R.layout.__res_0x7f0d1f72, null);
                }
                this.B = adMarqueeView;
                if (adMarqueeView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(adMarqueeView, new ACListenerS34S0200000_21(context, aweme, 46));
                }
                View view = this.A;
                if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                    viewGroup.addView(this.B);
                }
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null && (pkgInfos = awemeRawAdLIZIZ.getPkgInfos()) != null && pkgInfos.getShowType() == 0) {
                    View view2 = this.A;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    AdMarqueeView adMarqueeView2 = this.B;
                    if (adMarqueeView2 != null) {
                        adMarqueeView2.setText(this.a.getContext().getString(R.string.__res_0x7f112f4d, pkgInfos.getDeveloperName(), pkgInfos.getVersionName()));
                    }
                    AdFeedUIControlVM adFeedUIControlVM = this.c;
                    if (adFeedUIControlVM != null && (c1673830tYA2 = adFeedUIControlVM.d) != null) {
                        c1673830tYA2.setValue(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                View view3 = this.A;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                AdFeedUIControlVM adFeedUIControlVM2 = this.c;
                if (adFeedUIControlVM2 == null || (c1673830tYA = adFeedUIControlVM2.d) == null) {
                    return;
                }
                c1673830tYA.setValue(Boolean.FALSE);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJI(String str) {
                super.LJJJJI(str);
                AdMarqueeView adMarqueeView = this.B;
                if (adMarqueeView != null) {
                    adMarqueeView.LIZ();
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJJ(String str) {
                super.LJJJJJ(str);
                AdMarqueeView adMarqueeView = this.B;
                if (adMarqueeView != null) {
                    adMarqueeView.LIZ();
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJ(String str) {
                super.LJJJ(str);
                AdMarqueeView adMarqueeView = this.B;
                if (adMarqueeView != null && adMarqueeView.i != 1) {
                    adMarqueeView.i = 1;
                    adMarqueeView.invalidate();
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.194P] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C194P LJFF(final C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AbsLynxAdButtonViewComponent(provider) { // from class: X.194P
            public final SearchLynxButtonClickComponent P1;

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return AdFeedComponentEnum.SEARCH_LYNX_BUTTON;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJIJLIJ() {
                super.LJJIJLIJ();
                this.P1.getClass();
            }

            @Override // com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent
            public final boolean LJZ() {
                boolean z;
                String strLJLILLLLZI = LJLILLLLZI();
                if (strLJLILLLLZI != null && strLJLILLLLZI.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                return !z;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent
            public final String LJLI() {
                List<AdLynxContainerModel> adLynxContainerModel;
                AwemeRawAd awemeRawAdLJLIIL = LJLIIL();
                if (awemeRawAdLJLIIL != null && (adLynxContainerModel = awemeRawAdLJLIIL.getAdLynxContainerModel()) != null) {
                    for (AdLynxContainerModel adLynxContainerModel2 : adLynxContainerModel) {
                        if (adLynxContainerModel2.getLynxType() == 100) {
                            return adLynxContainerModel2.getLynxRawData();
                        }
                    }
                }
                return super.LJLI();
            }

            @Override // com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent
            public final String LJLILLLLZI() {
                List<AdLynxContainerModel> adLynxContainerModel;
                AwemeRawAd awemeRawAdLJLIIL = LJLIIL();
                if (awemeRawAdLJLIIL != null && (adLynxContainerModel = awemeRawAdLJLIIL.getAdLynxContainerModel()) != null) {
                    for (AdLynxContainerModel adLynxContainerModel2 : adLynxContainerModel) {
                        if (adLynxContainerModel2.getLynxType() == 100) {
                            return adLynxContainerModel2.getTemplateUrl();
                        }
                    }
                }
                return super.LJLILLLLZI();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
                this.P1 = new SearchLynxButtonClickComponent(provider);
            }

            @Override // com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent
            public final void LJLLILLLL(C1566690qlM buttonClickEvent) {
                Intrinsics.checkNotNullParameter(buttonClickEvent, "buttonClickEvent");
                this.P1.LJJJZ(buttonClickEvent);
            }

            @Override // com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent
            public final void LJZI(C194X animationParams) throws JSONException {
                Intrinsics.checkNotNullParameter(animationParams, "animationParams");
                if (!this.W) {
                    super.LJZI(animationParams);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C1569760qqJ LJI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C1569760qqJ(provider);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0YUe] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C879170YUe LJII(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C192O(provider) { // from class: X.0YUe
            public AdMarqueeView I;

            /* renamed from: J, reason: collision with root package name */
            public TextView f2599J;
            public TextView K;

            @Override // X.C192O
            public final int LJJLIIJ() {
                return R.layout.__res_0x7f0d1f87;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return AdFeedComponentEnum.FeedTopAdAppComplianceV1;
            }

            @Override // X.C192O, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJLI() {
                super.LJJJJLI();
                AdMarqueeView adMarqueeView = this.I;
                if (adMarqueeView != null) {
                    adMarqueeView.LIZIZ();
                }
            }

            @Override // X.C192O
            public final void LJJLIIIJJIZ() throws Resources.NotFoundException {
                String descUrl;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                AwemeRawAd awemeRawAdLIZIZ;
                PkgInfos pkgInfos;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                AwemeRawAd awemeRawAdLIZIZ2;
                PkgInfos pkgInfos2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                TextView textView;
                TextView textView2;
                AdMarqueeView adMarqueeView;
                String regUrl = null;
                if (this.I == null) {
                    ViewGroup viewGroup = this.B;
                    if (viewGroup != null) {
                        adMarqueeView = (AdMarqueeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ifu);
                    } else {
                        adMarqueeView = null;
                    }
                    this.I = adMarqueeView;
                }
                if (this.f2599J == null) {
                    ViewGroup viewGroup2 = this.B;
                    if (viewGroup2 != null) {
                        textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.ifz);
                    } else {
                        textView2 = null;
                    }
                    this.f2599J = textView2;
                }
                if (this.K == null) {
                    ViewGroup viewGroup3 = this.B;
                    if (viewGroup3 != null) {
                        textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.ify);
                    } else {
                        textView = null;
                    }
                    this.K = textView;
                }
                ViewGroup viewGroup4 = this.B;
                if (viewGroup4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.ifx)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS58S0100000_21(this, 84));
                }
                ViewGroup viewGroup5 = this.B;
                if (viewGroup5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.ifw)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS58S0100000_21(this, 85));
                }
                Aweme awemeLJJLIIIJLJLI = LJJLIIIJLJLI();
                if (awemeLJJLIIIJLJLI != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI)) != null && (pkgInfos2 = awemeRawAdLIZIZ2.getPkgInfos()) != null) {
                    descUrl = pkgInfos2.getDescUrl();
                } else {
                    descUrl = null;
                }
                if (!TextUtils.isEmpty(descUrl)) {
                    ViewGroup viewGroup6 = this.B;
                    if (viewGroup6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.ifs)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                    }
                    ViewGroup viewGroup7 = this.B;
                    if (viewGroup7 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.ifs)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS58S0100000_21(this, 86));
                    }
                } else {
                    ViewGroup viewGroup8 = this.B;
                    if (viewGroup8 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id.ifs)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    }
                }
                Aweme awemeLJJLIIIJLJLI2 = LJJLIIIJLJLI();
                if (awemeLJJLIIIJLJLI2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJLJLI2)) != null && (pkgInfos = awemeRawAdLIZIZ.getPkgInfos()) != null) {
                    regUrl = pkgInfos.getRegUrl();
                }
                if (!TextUtils.isEmpty(regUrl)) {
                    TextView textView3 = this.K;
                    if (textView3 != null) {
                        textView3.setVisibility(0);
                    }
                    TextView textView4 = this.K;
                    if (textView4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS58S0100000_21(this, 87));
                    }
                } else {
                    TextView textView5 = this.K;
                    if (textView5 != null) {
                        textView5.setVisibility(8);
                    }
                }
                Context context = this.a.getContext();
                PkgInfos pkgInfosLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ();
                if (pkgInfosLJJLIIIJLLLLLLLZ != null) {
                    AdMarqueeView adMarqueeView2 = this.I;
                    if (adMarqueeView2 != null) {
                        adMarqueeView2.setText(pkgInfosLJJLIIIJLLLLLLLZ.getDeveloperName());
                    }
                    AdMarqueeView adMarqueeView3 = this.I;
                    if (adMarqueeView3 != null) {
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061749);
                        TextPaint textPaint = adMarqueeView3.a;
                        if (textPaint != null) {
                            textPaint.setShadowLayer(2.0f, 0.0f, 2.0f, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                        }
                    }
                    TextView textView6 = this.f2599J;
                    if (textView6 != null) {
                        textView6.setText(context.getString(R.string.__res_0x7f11303e, pkgInfosLJJLIIIJLLLLLLLZ.getVersionName()));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJI(String str) {
                super.LJJJJI(str);
                AdMarqueeView adMarqueeView = this.I;
                if (adMarqueeView != null) {
                    adMarqueeView.LIZ();
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJJ(String str) {
                super.LJJJJJ(str);
                AdMarqueeView adMarqueeView = this.I;
                if (adMarqueeView != null) {
                    adMarqueeView.LIZ();
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJ(String str) {
                super.LJJJ(str);
                AdMarqueeView adMarqueeView = this.I;
                if (adMarqueeView != null && adMarqueeView.i != 1) {
                    adMarqueeView.i = 1;
                    adMarqueeView.invalidate();
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0YUg] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C879190YUg LJIIIIZZ(final C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new BaseAdFeedComponent(provider) { // from class: X.0YUg
            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return AdFeedComponentEnum.SEARCH_COMMON_LOGIC;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJJL() {
                super.LJJJJJL();
                if (SearchAdCCrRefineExperimentV2.LIZ()) {
                    SearchAdCCRServiceImpl.LIZ().registerReportEvent();
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJLI() {
                super.LJJJJLI();
                if (SearchAdCCrRefineExperimentV2.LIZ()) {
                    SearchAdCCRServiceImpl.LIZ().unRegisterReportEvent();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:131:0x022c  */
            /* JADX WARN: Removed duplicated region for block: B:134:0x023b  */
            /* JADX WARN: Removed duplicated region for block: B:148:0x0272  */
            /* JADX WARN: Removed duplicated region for block: B:149:0x0275 A[PHI: r15
              0x0275: PHI (r15v4 java.lang.String) = (r15v0 java.lang.String), (r15v5 java.lang.String) binds: [B:124:0x021a, B:122:0x0217] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0160  */
            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJIJLIJ() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 937
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C879190YUg.LJJIJLIJ():void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJIZL(int i) {
                if (SearchAdCCrRefineExperimentV2.LIZ()) {
                    SearchAdCCRServiceImpl.LIZ().onResume(true);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C1677650teK LJIIIZ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C1677650teK(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdPlayableTurnaroundComponent LJIIJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdPlayableTurnaroundComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C14B9 LJIIJJI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C14B9(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdIndicationLinkComponent LJIIL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdIndicationLinkComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdFeedBottomBarComponent LJIILIIL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdFeedBottomBarComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C215306197t LJIILJJIL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C215306197t(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdCNYTurnaroundsComponent LJIILL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdCNYTurnaroundsComponent(provider);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0qu8] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C1572130qu8 LJIILLIIL(final C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new BaseAdFeedComponent(provider) { // from class: X.0qu8
            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return AdFeedComponentEnum.AD_LYNX_PREFETCH;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJL() {
                super.LJJJJL();
                Disposable disposable = AdLynxPrefetchApi.LIZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                String strLJJLIIIJJIZ = LJJLIIIJJIZ();
                if (strLJJLIIIJJIZ != null) {
                    AdLynxPrefetchApi.LIZJ.remove((Object) strLJJLIIIJJIZ);
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJIJLIJ() {
                super.LJJIJLIJ();
                try {
                    String strLJJLIIIJJIZ = LJJLIIIJJIZ();
                    if (strLJJLIIIJJIZ != null) {
                        AdLynxPrefetchApi.LIZ(strLJJLIIIJJIZ);
                    }
                } catch (HttpException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.lyn28.adl3", "pre3d", "retrofit2/HttpException", ProfileManager.VERSION);
                    e.getMessage();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ad.lyn28.adl3", "pre3d", "java/lang/Exception", ProfileManager.VERSION);
                    e2.getMessage();
                }
            }

            public final String LJJLIIIJJIZ() {
                AwemeRawAd awemeRawAdLIZIZ;
                String nativeSiteAdInfo;
                String strOptString;
                boolean z;
                Aweme aweme = this.a.getAweme();
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                if (awemeRawAdLIZIZ != null && (nativeSiteAdInfo = awemeRawAdLIZIZ.getNativeSiteAdInfo()) != null) {
                    try {
                        strOptString = new JSONObject(nativeSiteAdInfo).optString("json_url");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.lyn28.adl3", "gjur", "java/lang/Exception", ProfileManager.VERSION);
                        e.getMessage();
                        strOptString = "";
                    }
                    if (strOptString.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        return strOptString;
                    }
                }
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0qjR] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C1565500qjR LJIIZILJ(final C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new BaseAdFeedComponent(provider) { // from class: X.0qjR
            public C195J A;

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return AdFeedComponentEnum.FEED_TOP_COMPLIANCE;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJL() {
                super.LJJJJL();
                EventBusWrapper.unregister(this);
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJIJLIJ() {
                super.LJJIJLIJ();
                EventBusWrapper.register(this);
                C195J c195j = null;
                ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.a.getFragment(), null, true);
                if (viewModelProviderLIZ != null) {
                    c195j = (C195J) viewModelProviderLIZ.get(C195J.class);
                }
                this.A = c195j;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
            }

            @Subscribe
            public final void onFeedAdClickComplianceEvent(C1564750qiE event) {
                Intrinsics.checkNotNullParameter(event, "event");
                Aweme aweme = event.LIZ;
                int i = event.LIZIZ;
                if (CommonAdDataBaseUtils.LJIJ(aweme) == null) {
                    return;
                }
                CommercializeFeedServiceImpl.LJJJJZI().LJIIJJI(this.a.getContext(), aweme, i, this.A);
            }

            @Subscribe
            public final void onFeedAdClickCouponEvent(C1565510qjS feedAdClickCouponEvent) {
                Intrinsics.checkNotNullParameter(feedAdClickCouponEvent, "feedAdClickCouponEvent");
                Aweme aweme = feedAdClickCouponEvent.LIZ;
                int i = feedAdClickCouponEvent.LIZIZ;
                if ((CommonAdDataBaseUtils.LJIIZILJ(aweme) == null && CommonAdDataBaseUtils.LJIJ(aweme) == null) || !CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 6, 3, 17, 25, 8, 45, 67, 69, 68}).contains(Integer.valueOf(i))) {
                    return;
                }
                CommercializeFeedServiceImpl.LJJJJZI().LJIIJJI(this.a.getContext(), aweme, i, this.A);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0aBZ] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C929460aBZ LJIJ(final C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new BaseAdFeedComponent(provider) { // from class: X.0aBZ
            public final IAdViewTagService A;

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return AdFeedComponentEnum.AUTOMATIC_TAG;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJIJLIJ() {
                super.LJJIJLIJ();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id._4lb_res_0x7f0ac672);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    this.A.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.a.getAweme(), "feed_title", "label");
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.mb8);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    this.A.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this.a.getAweme(), "feed_source", "label");
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJJL() {
                super.LJJJJJL();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.user_avatar);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    this.A.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.a.getAweme(), "feed_avatar", UGCMonitor.TYPE_PHOTO);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
                this.A = AdViewTagService.LIZJ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C18TT LJIJI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C18TT(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdFeedGestureComponent LJIJJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdFeedGestureComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C1673210tXA LJIJJLI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C1673210tXA(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdPlayFunComponent LJIL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdPlayFunComponent(provider);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.191x] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C215154191x LJJ(final C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new BaseAdFeedComponent(provider) { // from class: X.191x
            public AnonymousClass1918 A;

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return CommonFeedComponentEnum.CommonExtendLifecycleComponent;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJIJLIJ() {
                IFeedViewHolder iFeedViewHolder;
                VideoItemParams videoItemParams;
                InterfaceC1659530tB6 interfaceC1659530tB6;
                IFeedDataContext iFeedDataContextFeedDataContext;
                FragmentActivity fragmentActivity;
                Object objLIZIZ = this.a.LIZIZ();
                if ((objLIZIZ instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) objLIZIZ) != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null && iFeedDataContextFeedDataContext.getCurrentPosition() > 0) {
                    super.LJJIJLIJ();
                    Context context = this.a.getContext();
                    if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                        this.A = AnonymousClass1917.LIZ(fragmentActivity);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJI(String str) {
                IFeedViewHolder iFeedViewHolder;
                VideoItemParams videoItemParams;
                InterfaceC1659530tB6 interfaceC1659530tB6;
                IFeedDataContext iFeedDataContextFeedDataContext;
                int currentPosition;
                MutableLiveData<C215155191y> mutableLiveData;
                Object objLIZIZ = this.a.LIZIZ();
                if ((objLIZIZ instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) objLIZIZ) != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null && (currentPosition = iFeedDataContextFeedDataContext.getCurrentPosition()) > 0) {
                    super.LJJJJI(str);
                    C215155191y c215155191y = new C215155191y(str, this.a.getPageType(), currentPosition);
                    AnonymousClass1918 anonymousClass1918 = this.A;
                    if (anonymousClass1918 != null && (mutableLiveData = anonymousClass1918.a) != null) {
                        mutableLiveData.setValue(c215155191y);
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final VibratorAdComponent LJJI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new VibratorAdComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final PendantComponent LJJII(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new PendantComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C1569230qpS LJJIII(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C1569230qpS(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdFullScreenCardComponent LJJIIJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdFullScreenCardComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C1573230qvu LJJIIJZLJL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C1573230qvu(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C20213313wG LJJIIZ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C20213313wG(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final FeedTwistComponent LJJIIZI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new FeedTwistComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final FeedCNYLikeEggComponent LJJIJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new FeedCNYLikeEggComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdNewNativeButtonComponent LJJIJIIJI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdNewNativeButtonComponent(provider);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0YUf] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C879180YUf LJJIJIIJIL(final C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C192O(provider) { // from class: X.0YUf
            public TextView I;

            @Override // X.C192O
            public final int LJJLIIJ() {
                return R.layout.__res_0x7f0d1f88;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return AdFeedComponentEnum.FeedTopAdAppComplianceV2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:83:0x017f  */
            @Override // X.C192O
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJLIIIJJIZ() {
                /*
                    Method dump skipped, instructions count: 386
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C879180YUf.LJJLIIIJJIZ():void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdPhotoCommonControlComponent LJJIJIL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdPhotoCommonControlComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C1673160tX5 LJJIJL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C1673160tX5(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C194N LJJIJLIJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C194N(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdPTYFeedComponent LJJIL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdPTYFeedComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdFeedUIControlComponent LJJIZ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdFeedUIControlComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdBonusTagComponent LJJJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdBonusTagComponent(provider);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.192x] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C215180192x LJJJI(final C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new FeedBaseAdLightFeedbackComponent(provider) { // from class: X.192x
            @Override // com.ss.android.ugc.aweme.ad.feed.lynx.FeedBaseAdLightFeedbackComponent
            public final void LJJLIIIJLJLI(FrameLayout container, FeedbackSceneInfo feedbackSceneInfo) {
                Intrinsics.checkNotNullParameter(container, "container");
            }

            @Override // com.ss.android.ugc.aweme.ad.feed.lynx.FeedBaseAdLightFeedbackComponent
            public final void LJJLJLI() {
            }

            @Override // com.ss.android.ugc.aweme.ad.feed.lynx.FeedBaseAdLightFeedbackComponent
            public final void LJJLL() {
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return AdFeedComponentEnum.FeedBottomLightFeedBackBarSheo;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
            }

            @Override // com.ss.android.ugc.aweme.ad.feed.lynx.FeedBaseAdLightFeedbackComponent
            public final void LJJLIIIJL(AdLynxContainerModel lynxLightFeedbackModel, Fragment fragment) {
                Intrinsics.checkNotNullParameter(lynxLightFeedbackModel, "lynxLightFeedbackModel");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                this.G = true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C1007230cD0 LJJJIL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C1007230cD0(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final FeedCommerceEggComponent LJJJJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new FeedCommerceEggComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdVideoZoomComponent LJJJJI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdVideoZoomComponent(provider);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.193S] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C193S LJJJJIZL(final C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new BaseAdFeedComponent(provider) { // from class: X.193S
            public C193T A;

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return AdFeedComponentEnum.AD_NEW_BUTTON;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJL() {
                super.LJJJJL();
                C193T c193t = this.A;
                if (c193t != null) {
                    c193t.setClickListener(null);
                }
                C193T c193t2 = this.A;
                if (c193t2 != null) {
                    c193t2.setVisibility(8);
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJLI() {
                super.LJJJJLI();
                C193T c193t = this.A;
                if (c193t != null) {
                    c193t.setClickListener(null);
                    C193T c193t2 = this.A;
                    if (c193t2 != null) {
                        c193t2.setVisibility(8);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJJL() {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                AdIndicationStateContext stateContext;
                super.LJJJJJL();
                final Aweme aweme = this.a.getAweme();
                if (aweme != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.bh4)) != null) {
                    if (this.A == null) {
                        this.A = C215293197g.LIZIZ.LJIILJJIL(this.a.getContext(), (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    }
                    C193T c193t = this.A;
                    if (c193t != null) {
                        c193t.setVisibility(0);
                    }
                    C193T c193t2 = this.A;
                    if (c193t2 != null) {
                        c193t2.LIZIZ();
                    }
                    C193T c193t3 = this.A;
                    if (c193t3 != null) {
                        c193t3.setClickListener(new C193N() { // from class: X.193b
                            @Override // X.C193N
                            public final void onClick(int i) {
                                AdOpenUtilsService.LIZ().LIZLLL(this.LIZ.a.getContext(), aweme, this.LIZ.a.LIZLLL(), i, this.LIZ.a.LJ());
                            }
                        });
                    }
                    C193T c193t4 = this.A;
                    if (c193t4 != null) {
                        c193t4.LIZ(aweme);
                    }
                    if (AdDataUtilsServiceImpl.LJJ().LJIIIIZZ(this.a.getAweme())) {
                        BaseAdFeedComponent baseAdFeedComponentLJI = this.a.LJI(AdFeedComponentEnum.AD_PLAY_FUN);
                        if (baseAdFeedComponentLJI instanceof AdPlayFunComponent) {
                            C193T c193t5 = this.A;
                            AdPlayFunView adPlayFunView = ((AdPlayFunComponent) baseAdFeedComponentLJI).C;
                            if (adPlayFunView != null) {
                                adPlayFunView.setMAdNewButton(c193t5);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    AdFeedComponentEnum adFeedComponentEnum = AdFeedComponentEnum.INDICATION_LINK;
                    if (!adFeedComponentEnum.shouldLoad(this.a)) {
                        return;
                    }
                    BaseAdFeedComponent baseAdFeedComponentLJI2 = this.a.LJI(adFeedComponentEnum);
                    if (!(baseAdFeedComponentLJI2 instanceof AdIndicationLinkComponent)) {
                        return;
                    }
                    C193T c193t6 = this.A;
                    C193P c193p = ((AdIndicationLinkComponent) baseAdFeedComponentLJI2).A;
                    if (c193p == null || (stateContext = c193p.getStateContext()) == null) {
                        return;
                    }
                    stateContext.LJIIIZ = c193t6;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final Ads4AdsButtonComponent LJJJJJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new Ads4AdsButtonComponent(provider);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0b5d] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C964220b5d LJJJJJL(final C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new BaseAdFeedComponent(provider) { // from class: X.0b5d
            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return AdFeedComponentEnum.AD_BRIGHTNESS_CONTROL;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJL() {
                Activity activity;
                super.LJJJJL();
                Context context = this.a.getContext();
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    C964210b5c c964210b5c = C964210b5c.LIZ;
                    String eventType = this.a.getEventType();
                    if (eventType == null) {
                        eventType = "";
                    }
                    if (C964210b5c.LIZ(eventType)) {
                        c964210b5c.LIZIZ(activity);
                    }
                    C964210b5c.LIZJ = null;
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJLI() {
                Activity activity;
                super.LJJJJLI();
                Context context = this.a.getContext();
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    C964210b5c c964210b5c = C964210b5c.LIZ;
                    String eventType = this.a.getEventType();
                    if (eventType == null) {
                        eventType = "";
                    }
                    if (C964210b5c.LIZ(eventType)) {
                        c964210b5c.LIZIZ(activity);
                    }
                    C964210b5c.LIZJ = null;
                }
            }

            /* JADX WARN: Type inference failed for: r0v8, types: [X.0b5f] */
            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJJL() {
                Activity activity;
                Object objCreateFailure;
                super.LJJJJJL();
                Context context = this.a.getContext();
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    String eventType = this.a.getEventType();
                    if (eventType == null) {
                        eventType = "";
                    }
                    if (C964210b5c.LIZ(eventType) && !C964210b5c.LIZLLL) {
                        C964210b5c.LIZJ = new WeakReference<>(activity);
                        C964210b5c.LIZIZ = new ContentObserver() { // from class: X.0b5f
                            public AsyncContext _async_context;

                            @Override // android.database.ContentObserver
                            public final void onChange(boolean z) {
                                Activity activity2;
                                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                try {
                                    super.onChange(z);
                                    C964210b5c c964210b5c = C964210b5c.LIZ;
                                    if (!C964210b5c.LJ) {
                                        C964210b5c.LIZLLL = true;
                                        if (!Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                                            ThreadUtils.runOnUiThread(C964210b5c.LJII);
                                        } else {
                                            WeakReference<Activity> weakReference = C964210b5c.LIZJ;
                                            if (weakReference != null && (activity2 = weakReference.get()) != null) {
                                                c964210b5c.LIZIZ(activity2);
                                            }
                                        }
                                    }
                                } finally {
                                    CallbackContextCarrier.restore(zReplay);
                                }
                            }
                        };
                        C964240b5f c964240b5f = C964210b5c.LIZIZ;
                        if (!activity.isFinishing() && !activity.isDestroyed() && c964240b5f != null) {
                            try {
                                ContentResolver contentResolver = activity.getContentResolver();
                                if (contentResolver != null) {
                                    a2.LIZIZ(contentResolver, Settings.System.getUriFor("screen_brightness"), c964240b5f);
                                }
                                ContentResolver contentResolver2 = activity.getContentResolver();
                                if (contentResolver2 != null) {
                                    a2.LIZIZ(contentResolver2, Settings.System.getUriFor("screen_auto_brightness_adj"), c964240b5f);
                                }
                                ContentResolver contentResolver3 = activity.getContentResolver();
                                if (contentResolver3 != null) {
                                    a2.LIZIZ(contentResolver3, Settings.System.getUriFor("screen_brightness_mode"), c964240b5f);
                                }
                                objCreateFailure = Boolean.TRUE;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Boolean bool = Boolean.FALSE;
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = bool;
                            }
                            ((Boolean) objCreateFailure).booleanValue();
                        }
                        if (AdScreenBrightnessOpt.LIZ().getStartDelay() > 0) {
                            ThreadUtils.LIZJ(AdScreenBrightnessOpt.LIZ().getStartDelay(), C964210b5c.LJIIIIZZ);
                        } else {
                            C964210b5c.LJIIIIZZ.run();
                        }
                        if (AdScreenBrightnessOpt.LIZ().getRestoreDelay() > 0) {
                            ThreadUtils.LIZJ(AdScreenBrightnessOpt.LIZ().getRestoreDelay(), C964210b5c.LJII);
                        }
                        C964210b5c.LJ = false;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJIZ(int i) {
                WeakReference<Activity> weakReference;
                Activity activity;
                float fFloatValue;
                String eventType = this.a.getEventType();
                if (eventType == null) {
                    eventType = "";
                }
                if (C964210b5c.LIZ(eventType) && (weakReference = C964210b5c.LIZJ) != null && (activity = weakReference.get()) != null) {
                    Float fLIZLLL = a2.LIZLLL(activity);
                    if (fLIZLLL != null) {
                        fFloatValue = fLIZLLL.floatValue();
                    } else {
                        fFloatValue = -1.0f;
                    }
                    C964210b5c.LJFF = fFloatValue;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("currentBrightness: ");
                    sb.append(C964210b5c.LJFF);
                    StringBuilderCache.release(sb);
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJIZL(int i) {
                WeakReference<Activity> weakReference;
                Activity activity;
                float fFloatValue;
                boolean z;
                String eventType = this.a.getEventType();
                if (eventType == null) {
                    eventType = "";
                }
                if (C964210b5c.LIZ(eventType) && (weakReference = C964210b5c.LIZJ) != null && (activity = weakReference.get()) != null) {
                    Float fLIZLLL = a2.LIZLLL(activity);
                    if (fLIZLLL != null) {
                        fFloatValue = fLIZLLL.floatValue();
                    } else {
                        fFloatValue = -1.0f;
                    }
                    if (C964210b5c.LJFF == fFloatValue) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C964210b5c.LIZLLL = !z;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onResume brightnessHasChangedByUser: ");
                    sb.append(C964210b5c.LIZLLL);
                    StringBuilderCache.release(sb);
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.18ib] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C21402618ib LJJJJL(final C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new BaseAdFeedComponent(provider) { // from class: X.18ib
            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return AdFeedComponentEnum.ATM_SDK_COMPONENT;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJIJLIJ() {
                super.LJJIJLIJ();
                Lazy lazy = AtmSDKInitHelper.LIZ;
                AtmSDKInitHelper.LIZ(this.a.getFragment());
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJL() {
                super.LJJJJL();
                Lazy lazy = AtmSDKInitHelper.LIZ;
                AtmSDKInitHelper.LIZJ = null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdVideoSpeedComponent LJJJJLI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdVideoSpeedComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final MannorVideoComponent LJJJJLL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new MannorVideoComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final FeedLynxAdLightFeedbackComponent LJJJJZ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new FeedLynxAdLightFeedbackComponent(provider);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0qqZ] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C1569920qqZ LJJJJZI(final C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new BaseAdFeedComponent(provider) { // from class: X.0qqZ
            public InterfaceC1570070qqo A;

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return AdFeedComponentEnum.GOODS_DETAIL_PRELOAD;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJJL() {
                super.LJJJJJL();
                InterfaceC1570070qqo interfaceC1570070qqo = this.A;
                if (interfaceC1570070qqo != null) {
                    interfaceC1570070qqo.LIZ();
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJL() {
                super.LJJJJL();
                InterfaceC1570070qqo interfaceC1570070qqo = this.A;
                if (interfaceC1570070qqo != null) {
                    interfaceC1570070qqo.release();
                }
                this.A = null;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJLI() {
                super.LJJJJLI();
                InterfaceC1570070qqo interfaceC1570070qqo = this.A;
                if (interfaceC1570070qqo != null) {
                    interfaceC1570070qqo.clear();
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJIJLIJ() {
                InterfaceC1570070qqo c1570110qqs;
                super.LJJIJLIJ();
                if (!((Boolean) AdShopDetailPreloadExp.LIZ.getValue()).booleanValue()) {
                    this.A = null;
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C1570020qqj(this.a.getAweme(), ((Number) AdGoodsDetailPreloadECTR.LIZ.getValue()).doubleValue(), ((Boolean) AdShopDetailPreloadEctrIntercept.LIZ.getValue()).booleanValue()));
                AdGoodsDetailPreloadSessionConfig adGoodsDetailPreloadSessionConfig = new AdGoodsDetailPreloadSessionConfig(this.a, arrayList);
                String str = adGoodsDetailPreloadSessionConfig.LIZ;
                if (str != null && str.length() != 0) {
                    c1570110qqs = new GenericAdPreloadSession(adGoodsDetailPreloadSessionConfig.LIZ, adGoodsDetailPreloadSessionConfig);
                } else {
                    c1570110qqs = new C1570110qqs();
                }
                this.A = c1570110qqs;
                c1570110qqs.checkUpdate();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0qqY] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C1569910qqY LJJJLIIL(final C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new BaseAdFeedComponent(provider) { // from class: X.0qqY
            public InterfaceC1570070qqo A;

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return AdFeedComponentEnum.AD_LAND_PAGE_PRELOAD;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJJL() {
                super.LJJJJJL();
                InterfaceC1570070qqo interfaceC1570070qqo = this.A;
                if (interfaceC1570070qqo != null) {
                    interfaceC1570070qqo.LIZ();
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJL() {
                super.LJJJJL();
                InterfaceC1570070qqo interfaceC1570070qqo = this.A;
                if (interfaceC1570070qqo != null) {
                    interfaceC1570070qqo.release();
                }
                this.A = null;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJLI() {
                super.LJJJJLI();
                InterfaceC1570070qqo interfaceC1570070qqo = this.A;
                if (interfaceC1570070qqo != null) {
                    interfaceC1570070qqo.clear();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [X.0qcr, java.util.List] */
            /* JADX WARN: Type inference failed for: r1v1, types: [X.0qqo] */
            /* JADX WARN: Type inference failed for: r1v6 */
            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJIJLIJ() {
                AwemeRawAd awemeRawAdLIZIZ;
                AwemeRawAd awemeRawAdLIZIZ2;
                String openUrl;
                int iIntValue;
                String strLJIILJJIL;
                String str;
                Integer num;
                AnchorInfo anchorInfo;
                super.LJJIJLIJ();
                final C1569890qqW c1569890qqWLJJII = CommonAdDataBaseUtils.LJJII(this.a.getAweme());
                HashMap map = (HashMap) FeedAdLandPageExp.LIZIZ.getValue();
                final int i = 2;
                final ?? LIZ2 = 0;
                AwemeRawAd awemeRawAdLIZIZ3 = null;
                if (c1569890qqWLJJII != null) {
                    final Aweme aweme = this.a.getAweme();
                    final C1561420qcr c1561420qcr = new C1561420qcr(FeedOrangeLandPagePreload.LIZ().LIZ(), FeedOrangeLandPagePreload.LIZ().LIZIZ(), true, false, 56);
                    C1569930qqa c1569930qqa = new C1569930qqa(aweme, c1569890qqWLJJII, c1561420qcr) { // from class: X.0qqc
                        /* JADX WARN: Illegal instructions before constructor call */
                        {
                            List customizedChecker = CollectionsKt__CollectionsKt.emptyList();
                            Intrinsics.checkNotNullParameter(c1569890qqWLJJII, "landingPagePreloadConfig");
                            Intrinsics.checkNotNullParameter(customizedChecker, "customizedChecker");
                            Intrinsics.checkNotNullParameter(c1561420qcr, "config");
                            super(c1569890qqWLJJII, new ALambdaS915S0100000_31(aweme, 145), customizedChecker, new AwemeAdPreloadConfigService(c1561420qcr), C1570050qqm.LIZ, 10);
                        }
                    };
                    c1569890qqWLJJII.LJIIJ = true;
                    if (AnchorChannelPreloadExp.getEnable()) {
                        try {
                            Aweme aweme2 = this.a.getAweme();
                            if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null) {
                                openUrl = anchorInfo.getOpenUrl();
                            } else {
                                openUrl = null;
                            }
                            String queryParameter = Uri.parse(openUrl).getQueryParameter("channel");
                            Map<String, Integer> channel_names = AdAnchorChannelPreloadList.INSTANCE.get().getChannel_names();
                            if (channel_names != null && (num = channel_names.get(queryParameter)) != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                            if (iAdLandPagePreloadServiceLJIILL != null) {
                                if (iIntValue != 1) {
                                    if (iIntValue == 2) {
                                        str = "clue";
                                    } else {
                                        str = "";
                                    }
                                } else {
                                    str = "lynx_splash";
                                }
                                strLJIILJJIL = iAdLandPagePreloadServiceLJIILL.LJIILJJIL(str);
                            } else {
                                strLJIILJJIL = null;
                            }
                            if (queryParameter != null && queryParameter.length() != 0 && strLJIILJJIL != null && strLJIILJJIL.length() != 0) {
                                c1569890qqWLJJII.LJIIIZ = new C1561390qco(CollectionsKt__CollectionsJVMKt.listOf(queryParameter), strLJIILJJIL);
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.com3.adl20", "obi", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL2 = AdLandPagePreloadServiceImpl.LJIILL();
                    Aweme aweme3 = this.a.getAweme();
                    if (aweme3 != null) {
                        awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme3);
                    }
                    AdPreloadSession adPreloadSessionLIZ = C1569900qqX.LIZ(iAdLandPagePreloadServiceLJIILL2.LJFF(awemeRawAdLIZIZ3), c1569930qqa, map);
                    this.A = adPreloadSessionLIZ;
                    adPreloadSessionLIZ.checkUpdate();
                    return;
                }
                if (C193I.LJIIJJI(this.a.getEventType())) {
                    Aweme aweme4 = this.a.getAweme();
                    if (aweme4 == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme4)) == null || awemeRawAdLIZIZ2.getPreloadWeb() != 12) {
                        return;
                    }
                    ISearchAdPreloadService iSearchAdPreloadServiceLIZIZ = SearchAdPreloadService.LIZIZ();
                    if (iSearchAdPreloadServiceLIZIZ != null) {
                        LIZ2 = iSearchAdPreloadServiceLIZIZ.LIZ(awemeRawAdLIZIZ2);
                    }
                    this.A = LIZ2;
                    if (LIZ2 != 0) {
                        LIZ2.checkUpdate();
                        return;
                    }
                    return;
                }
                Aweme aweme5 = this.a.getAweme();
                if (aweme5 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme5)) == null || awemeRawAdLIZIZ.getPreloadWeb() != 12) {
                    return;
                }
                String channelName = awemeRawAdLIZIZ.getChannelName();
                if (channelName != null && channelName.length() != 0) {
                    if (awemeRawAdLIZIZ.getChannelName() == null) {
                        return;
                    }
                    final ArrayList arrayList = new ArrayList();
                    arrayList.add(new C1570020qqj(this.a.getAweme(), ((Number) FeedAdLandPagePreloadECTR.LIZ.getValue()).doubleValue(), ((Boolean) FeedAdLandPagePreloadEctrIntercept.LIZ.getValue()).booleanValue()));
                    final Aweme aweme6 = this.a.getAweme();
                    final int i2 = 4;
                    InterfaceC1570070qqo interfaceC1570070qqoLIZIZ = C1569900qqX.LIZIZ(new C1569930qqa(aweme6, arrayList, LIZ2, i2) { // from class: X.0qqd
                        /* JADX WARN: Illegal instructions before constructor call */
                        {
                            String channelName2;
                            AwemeRawAd awemeRawAdLIZIZ4;
                            AwemeRawAd awemeRawAdLIZIZ5;
                            C1561420qcr config = LIZ2;
                            List customizedChecker = arrayList;
                            customizedChecker = (i2 & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : customizedChecker;
                            config = (i2 & 4) != 0 ? new C1561420qcr(((Number) FeedAdLandPagePreloadMemoryLimit.LIZ.getValue()).intValue(), ((Number) FeedAdLandPagePreloadNetworkLimitType.LIZ.getValue()).intValue(), ((Boolean) FeedAdLandPagePreloadPreconnect.LIZ.getValue()).booleanValue(), ((Boolean) FeedAdLandPagePreloadUseHandlerThread.LIZ.getValue()).booleanValue(), 24) : config;
                            Intrinsics.checkNotNullParameter(customizedChecker, "customizedChecker");
                            Intrinsics.checkNotNullParameter(config, "config");
                            C1569890qqW c1569890qqWLJJIFFI = CommonAdDataBaseUtils.LJJIFFI(AwemeRawAdExtensions.LIZIZ(aweme6));
                            String webUrl = null;
                            if (aweme6 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme6)) != null) {
                                channelName2 = awemeRawAdLIZIZ5.getChannelName();
                            } else {
                                channelName2 = null;
                            }
                            if (TextUtils.isEmpty(channelName2) && !((Boolean) FeedAdLandPagePreloadOrangeGecko.LIZ.getValue()).booleanValue()) {
                                c1569890qqWLJJIFFI.LIZJ(null);
                            }
                            if (aweme6 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme6)) != null) {
                                webUrl = awemeRawAdLIZIZ4.getWebUrl();
                            }
                            c1569890qqWLJJIFFI.LJIIJJI = webUrl;
                            super(c1569890qqWLJJIFFI, new ALambdaS915S0100000_31(aweme6, 146), customizedChecker, new AwemeAdPreloadConfigService(config), C1570050qqm.LIZ, 10);
                        }
                    }, true, map);
                    this.A = interfaceC1570070qqoLIZIZ;
                    interfaceC1570070qqoLIZIZ.checkUpdate();
                    return;
                }
                final Aweme aweme7 = this.a.getAweme();
                final C1561420qcr c1561420qcr2 = new C1561420qcr(FeedOrangeLandPagePreload.LIZ().LIZ(), FeedOrangeLandPagePreload.LIZ().LIZIZ(), true, false, 56);
                AdPreloadSession adPreloadSessionLIZ2 = C1569900qqX.LIZ(AdLandPagePreloadServiceImpl.LJIILL().LJFF(awemeRawAdLIZIZ), new C1569930qqa(aweme7, LIZ2, c1561420qcr2, i) { // from class: X.0qqd
                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        String channelName2;
                        AwemeRawAd awemeRawAdLIZIZ4;
                        AwemeRawAd awemeRawAdLIZIZ5;
                        C1561420qcr config = c1561420qcr2;
                        List customizedChecker = LIZ2;
                        customizedChecker = (i & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : customizedChecker;
                        config = (i & 4) != 0 ? new C1561420qcr(((Number) FeedAdLandPagePreloadMemoryLimit.LIZ.getValue()).intValue(), ((Number) FeedAdLandPagePreloadNetworkLimitType.LIZ.getValue()).intValue(), ((Boolean) FeedAdLandPagePreloadPreconnect.LIZ.getValue()).booleanValue(), ((Boolean) FeedAdLandPagePreloadUseHandlerThread.LIZ.getValue()).booleanValue(), 24) : config;
                        Intrinsics.checkNotNullParameter(customizedChecker, "customizedChecker");
                        Intrinsics.checkNotNullParameter(config, "config");
                        C1569890qqW c1569890qqWLJJIFFI = CommonAdDataBaseUtils.LJJIFFI(AwemeRawAdExtensions.LIZIZ(aweme7));
                        String webUrl = null;
                        if (aweme7 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme7)) != null) {
                            channelName2 = awemeRawAdLIZIZ5.getChannelName();
                        } else {
                            channelName2 = null;
                        }
                        if (TextUtils.isEmpty(channelName2) && !((Boolean) FeedAdLandPagePreloadOrangeGecko.LIZ.getValue()).booleanValue()) {
                            c1569890qqWLJJIFFI.LIZJ(null);
                        }
                        if (aweme7 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme7)) != null) {
                            webUrl = awemeRawAdLIZIZ4.getWebUrl();
                        }
                        c1569890qqWLJJIFFI.LJIIJJI = webUrl;
                        super(c1569890qqWLJJIFFI, new ALambdaS915S0100000_31(aweme7, 146), customizedChecker, new AwemeAdPreloadConfigService(config), C1570050qqm.LIZ, 10);
                    }
                }, map);
                this.A = adPreloadSessionLIZ2;
                adPreloadSessionLIZ2.checkUpdate();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0aBI] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C929290aBI LJJJLL(final C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new BaseAdFeedComponent(provider) { // from class: X.0aBI
            public Aweme A;

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return AdFeedComponentEnum.COMPONENT_TRACE;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJIJLIJ() {
                AwemeRawAd awemeRawAdLIZIZ;
                super.LJJIJLIJ();
                Aweme aweme = this.a.getAweme();
                if (!Intrinsics.areEqual(this.A, aweme)) {
                    Lazy lazy = ComponentTraceHelper.LIZ;
                    Aweme aweme2 = this.A;
                    if (aweme2 != null) {
                        awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                    } else {
                        awemeRawAdLIZIZ = null;
                    }
                    if (ComponentTraceConfig.LIZ().LIZ() && awemeRawAdLIZIZ != null) {
                        if (ComponentTraceConfig.LIZ().LIZJ()) {
                            InterfaceC929310aBK interfaceC929310aBKLIZIZ = ComponentTraceHelper.LIZIZ();
                            if (interfaceC929310aBKLIZIZ != null) {
                                String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
                                if (creativeIdStr == null) {
                                    creativeIdStr = "";
                                }
                                interfaceC929310aBKLIZIZ.removeRecord(creativeIdStr);
                            }
                        } else {
                            if (!ComponentTraceHelper.LIZIZ) {
                                ComponentTraceHelper.LIZLLL();
                            }
                            try {
                                HashMap<AwemeRawAd, HashMap<String, C929280aBH>> map = ComponentTraceHelper.LIZJ;
                                if (map.containsKey(awemeRawAdLIZIZ)) {
                                    ComponentTraceHelper.LJIIJJI(awemeRawAdLIZIZ);
                                    map.remove(awemeRawAdLIZIZ);
                                    TransmitHandler transmitHandler = ComponentTraceHelper.LIZLLL;
                                    C03WJ c03wj = ComponentTraceHelper.LJ;
                                    QmiHandler.removeCallbacks2(transmitHandler, c03wj);
                                    transmitHandler.postDelayed(c03wj, 2000L);
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ba.tra2.com71", "remrec", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    }
                    this.A = aweme;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0taA] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C1675070taA LJJJLZIJ(final C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new BaseAdFeedComponent(provider) { // from class: X.0taA
            public QUIManager A;
            public AdFeed3dVideoModule B;

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return AdFeedComponentEnum.FEED_3D_VIDEO;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJL() throws JSONException {
                super.LJJJJL();
                QUIManager qUIManager = this.A;
                if (qUIManager != null) {
                    qUIManager.unbind(AdFeed3dVideoModule.class);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x007e  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00b5  */
            /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r12v0, types: [X.0taB] */
            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJIJLIJ() {
                /*
                    r20 = this;
                    r2 = r20
                    super.LJJIJLIJ()
                    X.146D r0 = r2.a
                    com.ss.android.ugc.aweme.feed.model.Aweme r5 = r0.getAweme()
                    r14 = 0
                    if (r5 == 0) goto Lba
                    com.ss.android.ugc.aweme.feed.model.AdAlphaVideoResource r4 = X.C399730Ff6.LIZ(r5)
                    X.0taB r12 = new X.0taB
                    X.146D r0 = r2.a
                    android.view.View r3 = r0.getRootView()
                    kotlin.jvm.internal.ALambdaS862S0100000_31 r1 = new kotlin.jvm.internal.ALambdaS862S0100000_31
                    r0 = 279(0x117, float:3.91E-43)
                    r1.<init>(r2, r0)
                    r12.<init>(r3, r1)
                    X.18j5 r6 = new X.18j5
                    java.lang.String r7 = r5.getAid()
                    X.146D r0 = r2.a
                    android.content.Context r8 = r0.getContext()
                    X.146D r0 = r2.a
                    androidx.fragment.app.Fragment r9 = r0.getFragment()
                    X.146D r0 = r2.a
                    androidx.fragment.app.Fragment r0 = r0.getFragment()
                    if (r0 == 0) goto L87
                    androidx.fragment.app.FragmentActivity r10 = r0.requireActivity()
                L42:
                    X.146D r0 = r2.a
                    android.view.View r1 = r0.getRootView()
                    r0 = 2131363915(0x7f0a084b, float:1.8347652E38)
                    android.view.View r11 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                    android.view.ViewStub r11 = (android.view.ViewStub) r11
                    if (r4 == 0) goto L83
                    com.ss.android.ugc.aweme.base.model.UrlModel r0 = r4.getFeed3dResources()
                    if (r0 == 0) goto L83
                    java.util.List r13 = r0.getUrlList()
                L5d:
                    java.util.List r14 = r4.getInteractionDisableTime()
                L61:
                    X.146D r0 = r2.a
                    java.lang.String r15 = r0.getEventType()
                    java.lang.String r16 = r5.getGroupId()
                    java.lang.String r17 = r5.getAuthorUid()
                    boolean r18 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJJ(r5)
                    X.146D r0 = r2.a
                    r19 = r0
                    r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
                    com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = r2.A
                    if (r0 != 0) goto Lb1
                    android.view.ViewStub r1 = r6.e
                    if (r1 != 0) goto L89
                    return
                L83:
                    r13 = r14
                    if (r4 == 0) goto L61
                    goto L5d
                L87:
                    r10 = r14
                    goto L42
                L89:
                    com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = new com.ss.android.ugc.aweme.kiwi.ui.QUIManager
                    r0.<init>()
                    r2.A = r0
                    com.ss.android.ugc.aweme.ad.feed.ad3dvideo.uimodule.AdFeed3dVideoModule r0 = new com.ss.android.ugc.aweme.ad.feed.ad3dvideo.uimodule.AdFeed3dVideoModule
                    r0.<init>(r1)
                    r2.B = r0
                    androidx.fragment.app.Fragment r1 = r6.c
                    if (r1 == 0) goto La2
                    com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = r2.A
                    if (r0 == 0) goto La2
                    r0.setFragment(r1)
                La2:
                    com.ss.android.ugc.aweme.kiwi.ui.QUIManager r4 = r2.A
                    if (r4 == 0) goto Lb1
                    com.ss.android.ugc.aweme.ad.feed.ad3dvideo.uimodule.AdFeed3dVideoModule r3 = r2.B
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                    android.content.Context r1 = r6.b
                    r0 = 1
                    r4.init(r3, r1, r0)
                Lb1:
                    com.ss.android.ugc.aweme.kiwi.ui.QUIManager r1 = r2.A
                    if (r1 == 0) goto Lba
                    java.lang.Class<com.ss.android.ugc.aweme.ad.feed.ad3dvideo.uimodule.AdFeed3dVideoModule> r0 = com.ss.android.ugc.aweme.ad.feed.ad3dvideo.uimodule.AdFeed3dVideoModule.class
                    r1.bind(r0, r6)
                Lba:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1675070taA.LJJIJLIJ():void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdxExplainBannerComponent LJJJZ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdxExplainBannerComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final MiniAppCardComponent LJJL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new MiniAppCardComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdMixCloudGameComponent LJJLI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdMixCloudGameComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdPhotoControlComponent LJJLIIIIJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdPhotoControlComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C951610alI LJJLIIIJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C951610alI(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C1673020tWr LJJLIIIJILLIZJL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C1673020tWr(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C21394218hF LJJLIIIJJI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C21394218hF(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdPhoneNumberHalfPageComponent LJJLIIIJJIZ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdPhoneNumberHalfPageComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final NativeButtonComponentV2 LJJLIIIJL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new NativeButtonComponentV2(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdMixCardComponent LJJLIIIJLJLI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdMixCardComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdFeedAigcComponent LJJLIIIJLLLLLLLZ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdFeedAigcComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdLoki3DVideoComponent LJJLIIJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdLoki3DVideoComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C1673250tXE LJJLIL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C1673250tXE(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final FeedMaskComponent LJJLJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new FeedMaskComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final NativeButtonComponent LJJLJLI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new NativeButtonComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AnonymousClass1966 LJJLL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AnonymousClass1966(provider);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final AdFeedOrderCenterGuideComponent LJJZ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdFeedOrderCenterGuideComponent(provider);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.13vl] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final C20210213vl LJJZZI(final C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new BaseAdFeedComponent(provider) { // from class: X.13vl
            public final AObjectS177S0100000_40 A;
            public final C790540Usz B;

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
            public final InterfaceC944310aZW LJJL() {
                return CommonFeedComponentEnum.AdFpsTracerComponent;
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJIJLIJ() {
                ViewModelProvider viewModelProviderLIZ;
                C20210413vn c20210413vn;
                super.LJJIJLIJ();
                Fragment fragment = this.a.getFragment();
                if (fragment != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) != null && (c20210413vn = (C20210413vn) viewModelProviderLIZ.get(C20210413vn.class)) != null) {
                    C1673830tYA<C20027413Hp> c1673830tYA = c20210413vn.a;
                    if (c1673830tYA != null) {
                        c1673830tYA.observe(fragment, this.A, false);
                    }
                    C1673830tYA<C20027413Hp> c1673830tYA2 = c20210413vn.b;
                    if (c1673830tYA2 != null) {
                        c1673830tYA2.observe(fragment, this.B, false);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJL() {
                C20210413vn c20210413vn;
                super.LJJJJL();
                Fragment fragment = this.a.getFragment();
                if (fragment != null) {
                    ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
                    if (viewModelProviderLIZ != null && (c20210413vn = (C20210413vn) viewModelProviderLIZ.get(C20210413vn.class)) != null) {
                        C1673830tYA<C20027413Hp> c1673830tYA = c20210413vn.a;
                        if (c1673830tYA != null) {
                            c1673830tYA.removeObserver(this.A);
                        }
                        C1673830tYA<C20027413Hp> c1673830tYA2 = c20210413vn.b;
                        if (c1673830tYA2 != null) {
                            c1673830tYA2.removeObserver(this.B);
                        }
                    }
                    FpsMonitorFactory.Companion.create("ad_action").stop();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider);
                Intrinsics.checkNotNullParameter(provider, "provider");
                this.A = new AObjectS177S0100000_40(provider, 78);
                this.B = C790540Usz.a;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IFeedComponentService
    public final BaseAdFeedComponent LJJIFFI(C146D provider) {
        int iLJIJ;
        IFeedViewHolder iFeedViewHolder;
        VideoItemParams videoItemParams;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Aweme aweme = provider.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getEnableSimilarAd()) {
            return new LokiComponent(provider);
        }
        Object objLIZIZ = provider.LIZIZ();
        if ((objLIZIZ instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) objLIZIZ) != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null) {
            iLJIJ = videoItemParams.LJIJ();
        } else {
            iLJIJ = UserPublishActiveness.INVALID_VALUE;
        }
        if (((Boolean) AsyncLokiComponentExp.LIZ.getValue()).booleanValue() && iLJIJ >= CoroutineComponentOptAB.LIZJ().LJ()) {
            return new AsyncLokiComponent(provider);
        }
        return new LokiComponent(provider);
    }
}
