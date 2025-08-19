package com.ss.android.ugc.aweme.playlet.pocket;

import X.C094F;
import X.C0LMT;
import X.C0LNK;
import X.C0M2O;
import X.C1024360ced;
import X.C1025120cfr;
import X.C1131800fRv;
import X.C1298800jnH;
import X.C1341050ktQ;
import X.C1355740lH7;
import X.C14HE;
import X.C1681230tk6;
import X.C1681250tk8;
import X.C1681590tkg;
import X.C1691420u0X;
import X.C1691750u14;
import X.C1692490u2G;
import X.C1692520u2J;
import X.C1692890u2u;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1693570u40;
import X.C1694520u5X;
import X.C1695920u7n;
import X.C1695980u7t;
import X.C1696010u7w;
import X.C1696080u83;
import X.C1696230u8I;
import X.C1697760uAl;
import X.C21629419e5;
import X.C2264931DeC;
import X.C510670Jte;
import X.C545850LMe;
import X.C545860LMf;
import X.C550870LcI;
import X.C566100M2b;
import X.C817500VvN;
import X.C817510VvO;
import X.C8179031i;
import X.C8238033p;
import X.C833610WgG;
import X.C871930Y2i;
import X.C920003bv;
import X.InterfaceC1659530tB6;
import X.InterfaceC1670780tTF;
import X.InterfaceC1696780u9B;
import X.InterfaceC1698120uBL;
import X.InterfaceC2238708j8;
import X.InterfaceC566110M2c;
import X.InterfaceC928370a9o;
import X.InterfaceC928600aAB;
import X.RunnableC817520VvP;
import X.ViewTreeObserverOnGlobalLayoutListenerC1695930u7o;
import Y.ATListenerS620S0100000_13;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.bytedance.dux.gestureguide.GestureType;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.toast.ToastDialog;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayAutoPlayConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.pocket.PocketVideoListFragmentPanel;
import com.ss.android.ugc.aweme.entertainment.ab.PlayletStartOptExp;
import com.ss.android.ugc.aweme.exp.FeedPaymentIAASlideModeExp;
import com.ss.android.ugc.aweme.exp.PlayletPerfExp;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeVideoCalcOptExp;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.bottom.BottomSpace;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SupportSeekBarFrameLayout;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.payment.autounlock.IAPAutoUnlockViewModel;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieCardStep;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieXCardMonitor;
import com.ss.android.ugc.aweme.payment.trackevent.CeSaleType;
import com.ss.android.ugc.aweme.payment.trackevent.EntRightType;
import com.ss.android.ugc.aweme.platform.collect.api.ICollectService;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import com.ss.android.ugc.aweme.platform.collect.func.CollectServiceImp;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectEventManager;
import com.ss.android.ugc.aweme.playlet.event.SyncAwemeWhenQuitPinchInPlaylet;
import com.ss.android.ugc.aweme.playlet.exp.SeriesFoldAdaptionSetting;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesEnterGuideExperiment;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesInnerFirstFrameOptimizeExperiment;
import com.ss.android.ugc.aweme.playlet.feed.bottom.PlayletVideoViewHolder;
import com.ss.android.ugc.aweme.playlet.feed.bottom.PlayletViewHolderExt;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoListFragmentPanel;
import com.ss.android.ugc.aweme.playlet.schedule.PlayletBootSchedule;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import com.ss.android.ugc.aweme.playlet.setting.PlayletTwoRefreshSetting;
import com.ss.android.ugc.aweme.playlet.videodetail.enter.PlayletBottomBarEnterOptExperiment;
import com.ss.android.ugc.aweme.playlet.widget.PlayletAppWidgetGuideSource;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.playlet_incentive.PlayletIncentiveAb;
import com.ss.android.ugc.pendant_base.presenter.VideoCountPresenter;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.ItemEntRightDetail;
import com.ss.ugc.aweme.ItemEntRightInfo;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class SeriesVideoListFragmentPanel extends PocketVideoListFragmentPanel<SeriesFlowDataSet, SeriesViewModel> implements InterfaceC1698120uBL {
    public static final /* synthetic */ int w4 = 0;
    public boolean C3;
    public boolean G3;
    public boolean H3;
    public boolean P3;
    public final Lazy V3;
    public final Lazy b4;
    public C1681250tk8 k4;
    public int l4;
    public final Lazy m4;
    public Boolean n4;
    public final SeriesVideoPlayDetailPageFragment o3;
    public boolean o4;
    public C1693570u40 p4;
    public Boolean q4;
    public boolean r4;
    public ViewTreeObserverOnGlobalLayoutListenerC1695930u7o s4;
    public String t4;
    public boolean u4;
    public final Lazy v4;

    @Override // X.C0LMC
    public final boolean e() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isLiveMixAdaptEnable() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListFragmentPanel, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.C0LMC
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // X.C0LMC
    public final Boolean LLLZ() {
        return Boolean.valueOf(SeriesInnerFirstFrameOptimizeExperiment.LIZ().LIZLLL());
    }

    @Override // X.C0LMC
    public final FrameLayout LLLLII() {
        View viewLIZ = C1695920u7n.LIZ(getActivity(), R.layout.__res_0x7f0d0b48, "R.layout.detail_feed_seek_bar_and_mask_opt");
        if (viewLIZ instanceof FrameLayout) {
            return (FrameLayout) viewLIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListFragmentPanel
    public final boolean hasDialogShowing() {
        if (super.hasDialogShowing() || this.mDialogShowingManager.isPlayletDialogShowing(true)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isTwoRefreshResult() {
        Lazy lazy = PlayletTwoRefreshSetting.LIZ;
        if (((Boolean) PlayletTwoRefreshSetting.LIZ.getValue()).booleanValue() && this.u4) {
            return false;
        }
        return super.isTwoRefreshResult();
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListFragmentPanel, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC1696780u9B<Aweme, SeriesFlowDataSet, SeriesViewModel> pocketComponent = this.o3.getPocketComponent();
        if (pocketComponent != null) {
            pocketComponent.ts(this);
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean checkIfShouldNotResumePlay() {
        FragmentActivity fragmentActivity;
        if (FeedPaymentIAASlideModeExp.LIZ()) {
            Activity activity = getActivity();
            if (activity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) activity;
            } else {
                fragmentActivity = null;
            }
            if (FeedPaymentIAASlideModeExp.LIZJ(fragmentActivity, getAweme())) {
                return C1692520u2J.LIZIZ.LJFF(getAweme());
            }
        }
        return super.checkIfShouldNotResumePlay();
    }

    public final void y() {
        C1681250tk8 c1681250tk8;
        MutableLiveData<Boolean> mutableLiveData;
        if (C1691420u0X.LIZ(getEventType(), getCurrentAweme(), this.P2, getFragment(), 0) && (c1681250tk8 = this.k4) != null && (mutableLiveData = c1681250tk8.i) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            C(false);
        } else {
            C(true);
        }
    }

    public final void z() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o, R.id.tpc);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.epg);
        if (lottieAnimationView == null) {
            return;
        }
        lottieAnimationView.cancelAnimation();
    }

    public final boolean A() {
        String aid;
        Aweme aweme;
        String str;
        Aweme currentAweme = getCurrentAweme();
        String seriesId = null;
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        int indexByAid = getIndexByAid(aid);
        Aweme aweme2 = getAweme();
        if (aweme2 != null && aweme2.isAd()) {
            aweme = getItem(indexByAid - 1);
        } else {
            aweme = getAweme();
        }
        SeriesViewModel seriesViewModel = (SeriesViewModel) this.T2.getValue();
        if (seriesViewModel != null) {
            str = seriesViewModel.B;
        } else {
            str = null;
        }
        if (aweme != null) {
            seriesId = aweme.getSeriesId();
        }
        return !Intrinsics.areEqual(str, seriesId);
    }

    @Override // X.C0LMC
    public final C0LMT LLLLLJIL() {
        PlayletVideoParam playletVideoParam;
        if (((Boolean) PlayletStartOptExp.LJ.getValue()).booleanValue() && Intrinsics.areEqual(this.param.getPreviousPage(), "toufanglahuo")) {
            String name = PlayletViewHolderExt.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return new C545860LMf(name);
        }
        if (PlayletPerfExp.LIZ().LJIIJJI() && !this.o3.isShareViewModel()) {
            FeedParam param = this.param;
            Intrinsics.checkNotNullExpressionValue(param, "param");
            SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment = this.o3;
            if (seriesVideoPlayDetailPageFragment != null) {
                playletVideoParam = seriesVideoPlayDetailPageFragment.P0;
            } else {
                playletVideoParam = null;
            }
            if (C1696080u83.LIZ(param, playletVideoParam, (SeriesViewModel) this.T2.getValue()) == null) {
                String name2 = PlayletViewHolderExt.class.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                return new C545860LMf(name2);
            }
        }
        C545850LMe c545850LMe = C545850LMe.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(c545850LMe, "getPreloadViewHolderConfig(...)");
        return c545850LMe;
    }

    @Override // X.C0LMC
    public final void LLLLLLZ() {
        if (PlayletPerfExp.LIZ().LJIIIIZZ()) {
            DmtStatusView statusViewSafely = getStatusViewSafely(true);
            if (statusViewSafely instanceof C566100M2b) {
                C566100M2b lazyStatus = (C566100M2b) statusViewSafely;
                C1696010u7w.LIZ.getClass();
                Intrinsics.checkNotNullParameter(lazyStatus, "lazyStatus");
                final Context context = lazyStatus.getContext();
                Intrinsics.checkNotNull(context);
                lazyStatus.LIZ(new C550870LcI(context), new C0M2O(context), new InterfaceC566110M2c() { // from class: X.0M2N
                    @Override // X.InterfaceC566110M2c
                    public final View LIZ() {
                        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
                        builder.desc(R.string.__res_0x7f1150e1);
                        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
                        DmtDefaultView dmtDefaultView = new DmtDefaultView(context, null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtDefaultView, new FrameLayout.LayoutParams(-1, -1));
                        dmtDefaultView.setStatus(dmtDefaultStatusBuild);
                        return dmtDefaultView;
                    }
                });
                lazyStatus.updateColorMode(1);
                lazyStatus.setForceDarkTheme(Boolean.TRUE);
                lazyStatus.setUseScreenHeight(UtilityKotlinExtentionsKt.LJIIJ(52));
                C0LNK c0lnkLLLLJ = LLLLJ();
                DmtStatusView statusViewSafely2 = getStatusViewSafely(true);
                Intrinsics.checkNotNullExpressionValue(statusViewSafely2, "getStatusViewSafely(...)");
                c0lnkLLLLJ.initStatusView(statusViewSafely2);
                return;
            }
            super.LLLLLLZ();
            return;
        }
        super.LLLLLLZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleTopAndBottomSpace() {
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        if (this.mBottomSpace == null) {
            return;
        }
        super.handleTopAndBottomSpace();
        Boolean bool = this.q4;
        int i = 0;
        if (bool != null) {
            BottomSpace bottomSpace = this.mBottomSpace;
            if (bottomSpace != null) {
                if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    i = 8;
                }
                bottomSpace.setVisibility(i);
                return;
            }
            return;
        }
        if ((A() && (((aweme2 = getAweme()) != null && aweme2.isAd()) || ((aweme3 = getAweme()) != null && aweme3.playletCardType == 1))) || ((aweme = getAweme()) != null && aweme.getAwemeType() == 191)) {
            BottomSpace bottomSpace2 = this.mBottomSpace;
            if (bottomSpace2 != null) {
                ViewExtensionsKt.makeGone(bottomSpace2);
                return;
            }
            return;
        }
        BottomSpace bottomSpace3 = this.mBottomSpace;
        if (bottomSpace3 == null) {
            return;
        }
        ViewExtensionsKt.LJIIIIZZ(bottomSpace3);
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageSelected() {
        String desc;
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        super.onPageSelected();
        this.l4 = getCurrentIndex();
        getFeedContext();
        IFeedViewHolder currentViewHolderP = getCurrentViewHolderP();
        if (currentViewHolderP != null && (videoItemParams = currentViewHolderP.getVideoItemParams()) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected: ");
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            desc = currentAweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        Log.i("auto_slide_inner", StringBuilderCache.release(sb));
        this.o3.getViewModel().v2.setValue(getCurrentAwemeId());
        y();
        this.o3.V3.LJ(PlayletAppWidgetGuideSource.PLAYLET_SERIES_STAY_TIME_ENOUGH_WHEN_PLAY_COMPLETED, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onCurrentPageDataChanged() {
        String aid;
        Long lValueOf;
        String aid2;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        super.onCurrentPageDataChanged();
        String str = this.t4;
        if (str != null && str.length() != 0) {
            String str2 = this.t4;
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str2, aid)) {
                getFeedContext();
                IFeedViewHolder currentViewHolderP = getCurrentViewHolderP();
                if (currentViewHolderP != null) {
                    currentViewHolderP.onViewHolderSelected(getCurrentIndex());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCurrentPageDataChanged[");
                Aweme currentAweme2 = getCurrentAweme();
                if (currentAweme2 != null && (seriesStructV2 = currentAweme2.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                    lValueOf = Long.valueOf(seriesStatsStruct.currentEpisode);
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append("], panel");
                ALog.i("SeriesVideoListFragmentPanel", StringBuilderCache.release(sb));
                Aweme aweme = getAweme();
                if (aweme != null) {
                    aid2 = aweme.getAid();
                } else {
                    aid2 = null;
                }
                AutoOpenAnnieXCardMonitor.LIZIZ(aid2, AutoOpenAnnieCardStep.BEFORE_CHECK_AUTO_OPEN);
                C1692890u2u c1692890u2u = (C1692890u2u) this.v4.getValue();
                Aweme currentAweme3 = getCurrentAweme();
                getFeedContext();
                Activity activityP = getActivityP();
                getFeedContext();
                c1692890u2u.LIZ(currentAweme3, activityP, getParamP(), false, null, (IAPAutoUnlockViewModel) this.m4.getValue(), null, new ALambdaS864S0100000_33(this, 955));
                this.t4 = null;
            }
        }
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN
    public final void initPanel() {
        C1681250tk8 c1681250tk8;
        View view;
        final ViewStub viewStub;
        FragmentActivity activity;
        FragmentActivity activity2;
        ViewModelProvider viewModelProviderOf;
        FragmentActivity activity3;
        MutableLiveData<C1355740lH7> mutableLiveData;
        FragmentActivity activity4;
        MutableLiveData<Boolean> mutableLiveData2;
        Fragment fragment = getFragment();
        if (fragment != null && (activity4 = fragment.getActivity()) != null) {
            C1681250tk8 c1681250tk82 = (C1681250tk8) ViewModelProviders.of(activity4).get(C1681250tk8.class);
            this.k4 = c1681250tk82;
            if (c1681250tk82 != null && (mutableLiveData2 = c1681250tk82.i) != null) {
                mutableLiveData2.observe(getFragment(), new C510670Jte(new ALambdaS917S0100000_33(this, 566)));
            }
        }
        Fragment fragment2 = getFragment();
        if (fragment2 != null && (activity3 = fragment2.getActivity()) != null && (mutableLiveData = ((C1681230tk6) ViewModelProviders.of(activity3).get(C1681250tk8.class)).j) != null) {
            mutableLiveData.observe(activity3, new C510670Jte(new ALambdaS917S0100000_33(this, 567)));
        }
        super.initPanel();
        Fragment fragment3 = getFragment();
        C1693570u40 c1693570u40 = null;
        if (fragment3 != null && (activity2 = fragment3.getActivity()) != null && (viewModelProviderOf = ViewModelProviders.of(activity2)) != null) {
            c1681250tk8 = (C1681250tk8) viewModelProviderOf.get(C1681250tk8.class);
        } else {
            c1681250tk8 = null;
        }
        this.k4 = c1681250tk8;
        Fragment fragment4 = getFragment();
        if (fragment4 != null && (activity = fragment4.getActivity()) != null) {
            c1693570u40 = (C1693570u40) ViewModelProviders.of(activity).get(C1693570u40.class);
        }
        this.p4 = c1693570u40;
        if (C833610WgG.LIZ().getBoolean("shouldShowPlayletSwipeUpGuide", true) && ((Boolean) SeriesEnterGuideExperiment.LIZJ.getValue()).booleanValue() && (view = this.o) != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zai)) != null) {
            postDelayed(new Runnable() { // from class: X.0LNN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewInflate;
                    DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView;
                    final SeriesVideoListFragmentPanel seriesVideoListFragmentPanel = this.a;
                    ViewStub viewStub2 = viewStub;
                    VerticalViewPager verticalViewPager = seriesVideoListFragmentPanel.mViewPager;
                    if (verticalViewPager != null) {
                        verticalViewPager.LJFF(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0LNL
                            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                            public final void onPageScrolled(int i, float f, int i2) {
                                if (i != seriesVideoListFragmentPanel.mCurIndex) {
                                    C833610WgG.LIZ().edit().putBoolean("shouldShowPlayletSwipeUpGuide", false).apply();
                                    final SeriesVideoListFragmentPanel seriesVideoListFragmentPanel2 = seriesVideoListFragmentPanel;
                                    TimonTransmit.android_view_View_post(seriesVideoListFragmentPanel2.mViewPager, new Runnable() { // from class: X.0LNM
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            seriesVideoListFragmentPanel2.mViewPager.LJJIJIL(this);
                                        }
                                    });
                                }
                            }
                        });
                    }
                    if (seriesVideoListFragmentPanel.getActivity() != null && viewStub2 != null && (viewInflate = viewStub2.inflate()) != null && (duxGuestureGuideLottieAnimationView = (DuxGuestureGuideLottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.epg)) != null) {
                        duxGuestureGuideLottieAnimationView.LIZJ(GestureType.SwipeUp, DuxGuestureGuideLottieAnimationView.FromMode.Code);
                        duxGuestureGuideLottieAnimationView.playAnimation();
                        duxGuestureGuideLottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0LdC
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                seriesVideoListFragmentPanel.z();
                            }
                        });
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewInflate, new ATListenerS620S0100000_13(new GestureDetector(seriesVideoListFragmentPanel.getContext(), new GestureDetector.OnGestureListener() { // from class: X.0LNO
                            @Override // android.view.GestureDetector.OnGestureListener
                            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                                Intrinsics.checkNotNullParameter(e2, "e2");
                                return false;
                            }

                            @Override // android.view.GestureDetector.OnGestureListener
                            public final void onLongPress(MotionEvent e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                            }

                            @Override // android.view.GestureDetector.OnGestureListener
                            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                                Intrinsics.checkNotNullParameter(e2, "e2");
                                return false;
                            }

                            @Override // android.view.GestureDetector.OnGestureListener
                            public final void onShowPress(MotionEvent e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                            }

                            @Override // android.view.GestureDetector.OnGestureListener
                            public final boolean onSingleTapUp(MotionEvent e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                return false;
                            }

                            @Override // android.view.GestureDetector.OnGestureListener
                            public final boolean onDown(MotionEvent e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                seriesVideoListFragmentPanel.z();
                                return true;
                            }
                        }), 7));
                        C833610WgG.LIZ().edit().putBoolean("shouldShowPlayletSwipeUpGuide", false).apply();
                    }
                }
            }, 500L);
        }
        PlayletVideoParam playletVideoParam = this.o3.P0;
        if (playletVideoParam != null && playletVideoParam.isDoAdaptionWhenInit() && PlayletBottomBarEnterOptExperiment.LIZ()) {
            adaptation("init SeriesVideoListFragmentPanel transfer anim");
        } else if (PlayletPerfExp.LIZ().LIZIZ()) {
            FeedParam param = this.param;
            Intrinsics.checkNotNullExpressionValue(param, "param");
            SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment = this.o3;
            if (C1696080u83.LIZ(param, seriesVideoPlayDetailPageFragment.P0, seriesVideoPlayDetailPageFragment.getViewModel()) != null) {
                adaptation("init SeriesVideoListFragmentPanel cache enter");
            }
        }
        this.mLoadMoreLayout.setLoadMoreListener(new InterfaceC928370a9o() { // from class: X.0LNB
            @Override // X.InterfaceC928370a9o
            public final /* synthetic */ void Cc() {
            }

            @Override // X.InterfaceC928370a9o
            public final void onLoadMore() {
                SeriesVideoListFragmentPanel seriesVideoListFragmentPanel = this.a;
                if (!seriesVideoListFragmentPanel.mAdapter.f9770t && seriesVideoListFragmentPanel.mLoadMoreLayout != null && !seriesVideoListFragmentPanel.A()) {
                    this.a.mLoadMoreLayout.LJIIJJI();
                    return;
                }
                SeriesVideoListFragmentPanel seriesVideoListFragmentPanel2 = this.a;
                InterfaceC928370a9o interfaceC928370a9o = seriesVideoListFragmentPanel2.w;
                if (interfaceC928370a9o != null) {
                    seriesVideoListFragmentPanel2.a = true;
                    interfaceC928370a9o.onLoadMore();
                }
            }
        });
    }

    @Override // X.C0LMC
    public final void LLLLLLLZIL(ViewGroup viewGroup) throws Throwable {
        super.LLLLLLLZIL(viewGroup);
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void onVideoPlayerEvent(C871930Y2i c871930Y2i) {
        super.onVideoPlayerEvent(c871930Y2i);
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListFragmentPanel, X.InterfaceC1698140uBN
    public void onDialogEvent(boolean z) {
        this.mDialogShowingManager.setPlayletDialogShowing(z);
    }

    public final boolean D(Aweme aweme) {
        boolean z;
        int i = 1;
        if (getCurIndex() > this.l4) {
            z = true;
        } else {
            z = false;
        }
        String eventType = getEventType();
        C1691750u14 c1691750u14 = this.P2;
        Fragment fragment = getFragment();
        if (!z) {
            i = 2;
        }
        return C1691420u0X.LIZ(eventType, aweme, c1691750u14, fragment, i);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageScrollStateChanged(int i) {
        super.onPageScrollStateChanged(i);
        if (i == 0) {
            y();
        }
        this.o3.getViewModel().u2.setValue(Integer.valueOf(i));
    }

    public final void B(String str) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" aid = ");
        getFeedContext();
        FeedParam feedParamP = getFeedParamP();
        String previousPage = null;
        if (feedParamP != null) {
            aid = feedParamP.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append("  previous page = ");
        PlayletVideoParam playletVideoParam = this.o3.P0;
        if (playletVideoParam != null) {
            previousPage = playletVideoParam.getPreviousPage();
        }
        sb.append(previousPage);
        ALog.i("PlayletBarEnter", StringBuilderCache.release(sb));
    }

    public final void C(boolean z) {
        MutableLiveData<C1355740lH7> mutableLiveData;
        String desc;
        MutableLiveData<Boolean> mutableLiveData2;
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        if (!fragmentActivity.isDestroyed() && (mutableLiveData = ((C1681230tk6) ViewModelProviders.of(fragmentActivity).get(C1681250tk8.class)).j) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("page select ");
            Aweme currentAweme = getCurrentAweme();
            Boolean value = null;
            if (currentAweme != null) {
                desc = currentAweme.getDesc();
            } else {
                desc = null;
            }
            sb.append(desc);
            sb.append(" isBlock:");
            C1681250tk8 c1681250tk8 = this.k4;
            if (c1681250tk8 != null && (mutableLiveData2 = c1681250tk8.i) != null) {
                value = mutableLiveData2.getValue();
            }
            sb.append(value);
            sb.append(" stop:");
            sb.append(D(getCurrentAweme()));
            mutableLiveData.setValue(new C1355740lH7(StringBuilderCache.release(sb), z, true));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0004  */
    @Override // X.C0LMC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LLLLLZIL(android.view.ViewGroup r6) {
        /*
            r5 = this;
            r3 = 0
            if (r6 == 0) goto L4
            goto L6
        L4:
            r2 = 0
            goto L2c
        L6:
            r0 = 2131392862(0x7f0a795e, float:1.8406364E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)     // Catch: java.lang.Throwable -> L34
            com.ss.android.ugc.aweme.feed.ui.seekbar.SupportSeekBarFrameLayout r0 = (com.ss.android.ugc.aweme.feed.ui.seekbar.SupportSeekBarFrameLayout) r0     // Catch: java.lang.Throwable -> L34
            r2 = 1
            if (r0 == 0) goto L4
            X.0VvR r0 = com.ss.android.ugc.aweme.playlet.experiment.SeriesInnerFirstFrameOptimizeExperiment.LIZ()     // Catch: java.lang.Throwable -> L34
            boolean r0 = r0.LIZJ()     // Catch: java.lang.Throwable -> L34
            if (r0 == 0) goto L4
            com.bytedance.nita.Nita r0 = com.bytedance.nita.Nita.INSTANCE     // Catch: java.lang.Throwable -> L34
            java.lang.String r1 = "SeriesInnerNitaView"
            r0.getClass()     // Catch: java.lang.Throwable -> L34
            r0 = 2131561288(0x7f0d0b48, float:1.8747972E38)
            boolean r0 = com.bytedance.nita.Nita.LJIIJJI(r0, r3, r1)     // Catch: java.lang.Throwable -> L34
            if (r0 == 0) goto L4
        L2c:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L34
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L34
            goto L47
        L34:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pla2.poc.ser23"
            java.lang.String r2 = "isbas3seebarnivava"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        L47:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L50
            r2 = r1
        L50:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoListFragmentPanel.LLLLLZIL(android.view.ViewGroup):boolean");
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListFragmentPanel, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        InterfaceC1696780u9B<Aweme, SeriesFlowDataSet, SeriesViewModel> pocketComponent = this.o3.getPocketComponent();
        if (pocketComponent != null) {
            pocketComponent.sx0(this);
        }
        this.o3.getViewModel().v.observe(getFragment(), new C510670Jte(new ALambdaS917S0100000_33(this, 568)));
        if (((Boolean) SeriesFoldAdaptionSetting.LIZ.getValue()).booleanValue() && IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            int i = C14HE.LJIIL;
            this.n4 = Boolean.valueOf(C920003bv.LIZ.LJIIIIZZ);
        }
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onPinchModelExit(C8179031i event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!SyncAwemeWhenQuitPinchInPlaylet.LIZ()) {
            return;
        }
        Aweme aweme = event.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceive PlayletPinchModeExitEvent, exit_aid=");
        Long lValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(",  exit_episode_rank=");
        if (aweme != null) {
            lValueOf = Long.valueOf(aweme.getSeriesCurrentEpisode());
        }
        sb.append(lValueOf);
        ALog.i("SeriesVideoListFragmentPanel", StringBuilderCache.release(sb));
        if (aweme == null) {
            return;
        }
        x(aweme, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.0u7o, android.view.ViewTreeObserver$OnGlobalLayoutListener] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0u7p, java.lang.Runnable] */
    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void invokeSelectCallback(int i) {
        PlayletVideoParam playletVideoParam;
        final View videoView;
        InterfaceC1670780tTF interfaceC1670780tTF;
        super.invokeSelectCallback(i);
        PlayletVideoParam playletVideoParam2 = this.o3.P0;
        if (playletVideoParam2 != null && playletVideoParam2.isFeedPlayletBar()) {
            PlayletVideoParam playletVideoParam3 = this.o3.P0;
            if ((playletVideoParam3 != null && playletVideoParam3.getOuterVideoViewTop() == Integer.MIN_VALUE) || !PlayletBottomBarEnterOptExperiment.LIZ() || LandscapeVideoCalcOptExp.LIZ() || this.o4) {
                return;
            }
            this.o4 = true;
            final IFeedViewHolder curFeedViewHolder = getCurFeedViewHolder();
            if (curFeedViewHolder == null || (playletVideoParam = this.o3.P0) == null) {
                return;
            }
            int outerVideoViewTop = playletVideoParam.getOuterVideoViewTop();
            IFeedPlayerView feedPlayerView = curFeedViewHolder.getFeedPlayerView();
            if (feedPlayerView == null || (videoView = feedPlayerView.getVideoView()) == 0) {
                return;
            }
            int top = outerVideoViewTop - videoView.getTop();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("transY = ");
            sb.append(top);
            B(StringBuilderCache.release(sb));
            if (Math.abs(top) <= 0) {
                return;
            }
            float f = top;
            if ((videoView instanceof InterfaceC1670780tTF) && (interfaceC1670780tTF = (InterfaceC1670780tTF) videoView) != null) {
                interfaceC1670780tTF.Rd(f, "playlet smooth enter detail");
            }
            final ?? r3 = new Runnable() { // from class: X.0u7p
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view;
                    ViewTreeObserver viewTreeObserver;
                    InterfaceC1670780tTF interfaceC1670780tTF2;
                    if (this.a.getFragment().getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                        KeyEvent.Callback callback = videoView;
                        if (callback != null) {
                            this.a.getClass();
                            if ((callback instanceof InterfaceC1670780tTF) && (interfaceC1670780tTF2 = (InterfaceC1670780tTF) callback) != null) {
                                interfaceC1670780tTF2.Rd(0.0f, "playlet smooth enter detail");
                            }
                        }
                        this.a.B("abnormal reset transY");
                        ViewTreeObserverOnGlobalLayoutListenerC1695930u7o viewTreeObserverOnGlobalLayoutListenerC1695930u7o = this.a.s4;
                        if (viewTreeObserverOnGlobalLayoutListenerC1695930u7o != null && (view = videoView) != null && (viewTreeObserver = view.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC1695930u7o);
                        }
                        this.a.s4 = null;
                    }
                }
            };
            ?? r2 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0u7o
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    FeedItemFragmentVM feedVM;
                    MutableLiveData<Boolean> mutableLiveData;
                    View view;
                    ViewTreeObserver viewTreeObserver;
                    InterfaceC1670780tTF interfaceC1670780tTF2;
                    IFeedViewHolder iFeedViewHolder = curFeedViewHolder;
                    if (iFeedViewHolder != null && (feedVM = iFeedViewHolder.getFeedVM()) != null && (mutableLiveData = feedVM.R6) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                        View view2 = videoView;
                        if (view2 != null) {
                            TimonTransmit.android_view_View_removeCallbacks(view2, r3);
                        }
                        KeyEvent.Callback callback = videoView;
                        if (callback != null) {
                            this.getClass();
                            if ((callback instanceof InterfaceC1670780tTF) && (interfaceC1670780tTF2 = (InterfaceC1670780tTF) callback) != null) {
                                interfaceC1670780tTF2.Rd(0.0f, "playlet smooth enter detail");
                            }
                        }
                        ViewTreeObserverOnGlobalLayoutListenerC1695930u7o viewTreeObserverOnGlobalLayoutListenerC1695930u7o = this.s4;
                        if (viewTreeObserverOnGlobalLayoutListenerC1695930u7o != null && (view = videoView) != null && (viewTreeObserver = view.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC1695930u7o);
                        }
                        SeriesVideoListFragmentPanel seriesVideoListFragmentPanel = this;
                        seriesVideoListFragmentPanel.s4 = null;
                        seriesVideoListFragmentPanel.B("reset transY  ");
                    }
                }
            };
            ViewTreeObserver viewTreeObserver = videoView.getViewTreeObserver();
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, r2);
            }
            this.s4 = r2;
            TimonTransmit.android_view_View_postDelayed(videoView, r3, 2000L);
        }
    }

    @Subscribe
    public final void onFreeBtnCacheUpdateEvent(C1695980u7t event) {
        String aid;
        IFeedViewHolder curViewHolder;
        FeedItemFragmentVM feedVM;
        QLiveData<VideoItemParams> qLiveData;
        ICollectService iCollectServiceLIZJ;
        AwemeCollectEventManager awemeCollectEventManagerLIZ;
        ICollectEventManager.CollectEventReason collectEventReason;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme currentAweme = getCurrentAweme();
        VideoItemParams videoItemParams = null;
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, event.LIZ.getAid())) {
            if ((event.LIZIZ || event.LIZJ) && (curViewHolder = getCurViewHolder()) != null && (feedVM = curViewHolder.getFeedVM()) != null && (qLiveData = feedVM.D) != null) {
                IFeedViewHolder curFeedViewHolder = getCurFeedViewHolder();
                if (curFeedViewHolder != null) {
                    videoItemParams = curFeedViewHolder.getVideoItemParams();
                }
                qLiveData.postValue(videoItemParams);
            }
            if (event.LJ) {
                EventBusWrapper.post(new C21629419e5(14, event.LIZ.getAid()));
            }
            if (event.LIZLLL && (iCollectServiceLIZJ = CollectServiceImp.LIZJ()) != null && (awemeCollectEventManagerLIZ = iCollectServiceLIZJ.LIZ()) != null) {
                C1341050ktQ c1341050ktQ = new C1341050ktQ(event.LIZ);
                if (getAweme().isCollected()) {
                    collectEventReason = ICollectEventManager.CollectEventReason.COLLECT;
                } else {
                    collectEventReason = ICollectEventManager.CollectEventReason.UN_COLLECT;
                }
                awemeCollectEventManagerLIZ.LIZIZ(c1341050ktQ, collectEventReason, "playlet_freebtn_cache_update");
            }
        }
    }

    public final void E(Boolean bool) {
        BottomSpace bottomSpace;
        Aweme aweme;
        boolean z;
        Aweme aweme2;
        Aweme aweme3;
        if (C8238033p.LIZ != 0 && (bottomSpace = this.mBottomSpace) != null) {
            int i = 8;
            Integer numValueOf = null;
            if (bool != null) {
                if (bool.booleanValue()) {
                    i = 0;
                }
                bottomSpace.setVisibility(i);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("target: ");
                sb.append(bool);
                sb.append(' ');
                BottomSpace bottomSpace2 = this.mBottomSpace;
                if (bottomSpace2 != null) {
                    numValueOf = Integer.valueOf(bottomSpace2.getVisibility());
                }
                sb.append(numValueOf);
                Log.i("updateTopAndBottomSpace", StringBuilderCache.release(sb));
                handleTopAndBottomSpace();
                VerticalViewPager viewPager = getViewPager();
                if (viewPager != null) {
                    viewPager.requestLayout();
                }
                this.q4 = bool;
                if (((Boolean) SeriesFoldAdaptionSetting.LIZ.getValue()).booleanValue() && IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
                    Boolean bool2 = this.n4;
                    if (bool2 != null) {
                        boolean zBooleanValue = bool2.booleanValue();
                        int i2 = C14HE.LJIIL;
                        C920003bv.LIZ.LJIL(zBooleanValue);
                        return;
                    }
                    return;
                }
                int i3 = C14HE.LJIIL;
                C920003bv.LIZ.LJIL(true);
                return;
            }
            this.q4 = null;
            Aweme aweme4 = getAweme();
            if ((((aweme4 == null || !aweme4.isAd()) && ((aweme = getAweme()) == null || aweme.playletCardType != 1)) || A()) && ((aweme3 = getAweme()) == null || aweme3.getAwemeType() != 191)) {
                i = 0;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("target: ");
            sb2.append(i);
            Log.i("updateTopAndBottomSpace", StringBuilderCache.release(sb2));
            BottomSpace bottomSpace3 = this.mBottomSpace;
            if (bottomSpace3 != null && i == bottomSpace3.getVisibility()) {
                z = true;
            } else {
                z = false;
            }
            if (!z || ((aweme2 = getAweme()) != null && aweme2.playletCardType == 1 && A())) {
                BottomSpace bottomSpace4 = this.mBottomSpace;
                if (bottomSpace4 != null) {
                    bottomSpace4.setVisibility(i);
                }
                y();
                VerticalViewPager viewPager2 = getViewPager();
                if (viewPager2 != null) {
                    viewPager2.requestLayout();
                }
                if (PlayletPerfExp.LIZ().LJII()) {
                    adaptation("reset");
                }
            }
            if (!PlayletPerfExp.LIZ().LJII()) {
                adaptation("reset");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListFragmentPanel
    public final void w(float f) {
        int size;
        Video video;
        Window window;
        WindowManager.LayoutParams attributes;
        Long lValueOf;
        Long lValueOf2;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        SeriesStructV2 seriesStructV22;
        SeriesStatsStruct seriesStatsStruct2;
        Video video2;
        Aweme aweme;
        String aid;
        if (!this.o3.isAdded()) {
            return;
        }
        Aweme aweme2 = getAweme();
        if (aweme2 != null && aweme2.isSeriesAweme() && (aweme = getAweme()) != null && (aid = aweme.getAid()) != null) {
            PlayletTabService.LJJIJIIJI().LJJIIZ((long) f, aid);
        }
        if (getCurIndex() + 1 == getAdapter().getCount() || getViewPager().getScrollState() != 0) {
            return;
        }
        Aweme aweme3 = getAweme();
        if (aweme3 != null && (video2 = aweme3.getVideo()) != null && Float.valueOf(video2.getDuration() * (f / 100)) != null) {
            SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment = this.o3;
            seriesVideoPlayDetailPageFragment.p2 = seriesVideoPlayDetailPageFragment.f9320X;
        }
        if (this.mDialogShowingManager.isPlayletDialogShowing(true)) {
            return;
        }
        Fragment fragment = getFragment();
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        if (u(fragment) || getAdapter().getItems() == null) {
            return;
        }
        List<Aweme> items = getAdapter().getItems();
        if (items != null) {
            size = items.size();
        } else {
            size = 0;
        }
        if (size > getCurIndex()) {
            Aweme aweme4 = getAdapter().getItems().get(getCurIndex());
            if (aweme4 != null && (seriesStructV22 = aweme4.seriesInfo) != null && (seriesStatsStruct2 = seriesStructV22.stats) != null) {
                lValueOf = Long.valueOf(seriesStatsStruct2.currentEpisode);
            } else {
                lValueOf = null;
            }
            Aweme aweme5 = getAdapter().getItems().get(getCurIndex());
            if (aweme5 != null && (seriesStructV2 = aweme5.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                lValueOf2 = Long.valueOf(seriesStatsStruct.updatedToEpisode);
            } else {
                lValueOf2 = null;
            }
            if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                return;
            }
        }
        C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
        if (!c1697760uAl.LJIIZILJ(getAweme()) || !c1697760uAl.LJI(getAweme())) {
            C1694520u5X c1694520u5X = C1694520u5X.LIZIZ;
            if (!c1694520u5X.LJIIJJI(getAweme()) || !c1694520u5X.LJIIIIZZ(getAweme())) {
                C1692490u2G c1692490u2G = C1692490u2G.LIZIZ;
                if (!c1692490u2G.LJIIIZ(getAweme()) || !c1692490u2G.LJIIJJI(getAweme())) {
                    IAPAutoUnlockViewModel iAPAutoUnlockViewModel = (IAPAutoUnlockViewModel) this.m4.getValue();
                    if (iAPAutoUnlockViewModel != null && iAPAutoUnlockViewModel.Yk1(getAweme())) {
                        return;
                    }
                    Aweme aweme6 = getAweme();
                    if (aweme6 != null && (video = aweme6.getVideo()) != null) {
                        if (Integer.valueOf(video.getDuration()).intValue() >= 5000) {
                            Float fValueOf = Float.valueOf((r2.intValue() * (100.0f - f)) / 100.0f);
                            float fFloatValue = fValueOf.floatValue();
                            if (fFloatValue < 5000.0f && fFloatValue > 0.0f) {
                                fValueOf.floatValue();
                                if (!this.G3) {
                                    if (this.H2 == null) {
                                        PopupToast popupToast = new PopupToast(getContext(), LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2848, (ViewGroup) null));
                                        this.H2 = popupToast;
                                        ToastDialog toastDialog = popupToast.LIZLLL;
                                        if (toastDialog != null && (window = toastDialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
                                            attributes.y = (int) UIUtils.dip2Px(getContext(), 104.0f);
                                        }
                                        PopupToast popupToast2 = this.H2;
                                        if (popupToast2 != null) {
                                            popupToast2.showToast(0, 0, 48, popupToast2.LIZ);
                                        }
                                    }
                                    PopupToast popupToast3 = this.H2;
                                    if (popupToast3 != null) {
                                        popupToast3.showToast(0, 0, 48, popupToast3.LIZ);
                                    }
                                }
                                this.G3 = true;
                                return;
                            }
                            this.G3 = false;
                            return;
                        }
                    }
                    this.G3 = false;
                }
            }
        }
    }

    @Override // X.C0LMC
    public void onPlayerControllerRenderFirstFrameEvent(C1681590tkg c1681590tkg) throws Throwable {
        Aweme aweme;
        String aid;
        VideoViewHolder videoViewHolder;
        Long lValueOf;
        long jLongValue;
        String originPlayletId;
        String value;
        boolean z;
        boolean z2;
        String str;
        int i;
        List<ItemEntRightDetail> list;
        String str2 = "";
        if (this.C3) {
            ColdStartManager.LJIIJJI = true;
            C1696230u8I c1696230u8ILIZIZ = C1298800jnH.LIZIZ(this.o3.V0, "series_play_page");
            if (c1696230u8ILIZIZ != null) {
                c1696230u8ILIZIZ.LJIILIIL();
                Aweme currentAweme = getCurrentAweme();
                if (currentAweme != null) {
                    c1696230u8ILIZIZ.LJIIJJI = C1693080u3D.LIZLLL(currentAweme) ? 1 : 0;
                    ArrayList arrayList = new ArrayList();
                    if (C1693080u3D.LJIILL(currentAweme)) {
                        arrayList.add(CeSaleType.SERIES_VIP.getValue());
                    }
                    AdChargeConfig adChargeConfig = currentAweme.adChargeConfig;
                    if (adChargeConfig != null && adChargeConfig.strategyType == 1 && !C1693080u3D.LJIIIZ(currentAweme)) {
                        value = CeSaleType.IAP2IAA.getValue();
                    } else if (C1693080u3D.LIZLLL(currentAweme)) {
                        value = CeSaleType.IAP.getValue();
                    } else if (C1693080u3D.LIZJ(currentAweme)) {
                        value = CeSaleType.IAA.getValue();
                    } else if (C1693080u3D.LJIILJJIL(currentAweme)) {
                        value = CeSaleType.PLAY_AHEAD.getValue();
                    } else {
                        value = CeSaleType.FREE.getValue();
                    }
                    arrayList.add(value);
                    c1696230u8ILIZIZ.LJIIL = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    ItemEntRightInfo itemEntRightInfo = currentAweme.entRightInfo;
                    if (itemEntRightInfo != null && (list = itemEntRightInfo.entRights) != null) {
                        z = false;
                        z2 = false;
                        for (ItemEntRightDetail itemEntRightDetail : list) {
                            if (itemEntRightDetail.rightType == EntRightType.AD_CHARGE.getValue()) {
                                if (itemEntRightDetail.rightStatus == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else if (itemEntRightDetail.rightType == EntRightType.SERIES_VIP.getValue()) {
                                if (itemEntRightDetail.rightStatus == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                        }
                    } else {
                        z = false;
                        z2 = false;
                    }
                    String str3 = "0";
                    if (z) {
                        if (z2) {
                            str = "4";
                        } else {
                            str = ProfileManager.VERSION;
                        }
                    } else if (!z2) {
                        str = "0";
                    } else {
                        str = "3";
                    }
                    c1696230u8ILIZIZ.LJIILIIL = str;
                    if (!C1693090u3E.LJIIIIZZ(currentAweme)) {
                        str3 = "";
                    } else if (C1693090u3E.LJIIJ(currentAweme)) {
                        str3 = ProfileManager.VERSION;
                    }
                    c1696230u8ILIZIZ.LJIILJJIL = str3;
                    if (C1693090u3E.LJIIIIZZ(currentAweme) && !C1693090u3E.LJIIJ(currentAweme)) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    c1696230u8ILIZIZ.LJIILL = 1 ^ i;
                }
                if (c1696230u8ILIZIZ.LJJIJIL > 0 || Intrinsics.areEqual(c1696230u8ILIZIZ.LIZJ, "playlet_detail")) {
                    c1696230u8ILIZIZ.LIZ();
                }
            }
            if (!((Boolean) PlayletStartOptExp.LJIIIZ.getValue()).booleanValue()) {
                PlayletVideoParam playletVideoParam = this.o3.P0;
                if (playletVideoParam != null) {
                    originPlayletId = playletVideoParam.getOriginPlayletId();
                } else {
                    originPlayletId = null;
                }
                ColdStartManager.LIZ.LJIIIZ(this.param.getPreviousPage(), this.param.getEventType(), "playlet_first_frame", ColdStartManager.LJI(originPlayletId));
            }
            String previousPage = this.param.getPreviousPage();
            PlayletVideoParam playletVideoParam2 = this.o3.P0;
            if (playletVideoParam2 != null && (lValueOf = Long.valueOf(playletVideoParam2.getStartTimeStamp())) != null && lValueOf.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (lValueOf != null) {
                    jLongValue = lValueOf.longValue();
                } else {
                    jLongValue = 0;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", previousPage);
                eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis - jLongValue);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_launch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.PlayletMonitorUtil", "com.ss.android.ugc.aweme.playlet.PlayletMonitorUtil", "reportPlayletLauncherTimeEvent", "(Ljava/lang/String;Ljava/lang/Long;)V", "0");
            }
            this.C3 = false;
        }
        getFeedContext();
        IFeedViewHolder currentViewHolderP = getCurrentViewHolderP();
        if ((currentViewHolderP instanceof PlayletVideoViewHolder) && (videoViewHolder = (VideoViewHolder) currentViewHolderP) != null) {
            AsyncQUIManager asyncQUIManager = videoViewHolder.f9781X;
            Intrinsics.checkNotNull(asyncQUIManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.playlet.optimize.PlayletAsyncQUIManager");
            C817500VvN c817500VvN = (C817500VvN) asyncQUIManager;
            if (TextUtils.equals(c817500VvN.LIZJ, "playlet") && SeriesInnerFirstFrameOptimizeExperiment.LIZ().LJFF()) {
                C817510VvO c817510VvO = c817500VvN.LJIILIIL;
                if (!c817510VvO.LIZIZ) {
                    c817510VvO.LJ = 0L;
                } else {
                    RunnableC817520VvP runnableC817520VvP = c817510VvO.LIZJ;
                    if (runnableC817520VvP != null) {
                        QmiHandler.removeCallbacksAndMessages2(c817510VvO.LIZLLL, null);
                        c817510VvO.LIZJ = null;
                        c817510VvO.LIZLLL.postDelayed(runnableC817520VvP, 0L);
                    }
                }
            }
        }
        MutableLiveData<Pair<Boolean, String>> mutableLiveData = this.o3.getViewModel().x2;
        Boolean bool = Boolean.TRUE;
        if (c1681590tkg != null && (aweme = c1681590tkg.LIZ) != null && (aid = aweme.getAid()) != null) {
            str2 = aid;
        }
        mutableLiveData.setValue(new Pair<>(bool, str2));
        super.onPlayerControllerRenderFirstFrameEvent(c1681590tkg);
        PlayletBootSchedule.LIZIZ();
    }

    @Override // X.C0LMC
    public final void LLJZIJLIL(View view, ViewGroup viewGroup) {
        Unit unit = null;
        if (viewGroup != null) {
            try {
                SupportSeekBarFrameLayout supportSeekBarFrameLayout = (SupportSeekBarFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.root_layout);
                if (supportSeekBarFrameLayout != null) {
                    supportSeekBarFrameLayout.addView(view);
                    unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.poc.ser23", "avtroo", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(unit);
    }

    @Override // X.C0LMC, X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
        super.onLoadMoreResult(list, z);
        if ((list instanceof List) && list != null) {
            for (Aweme aweme : list) {
                C1693570u40 c1693570u40 = this.p4;
                if (c1693570u40 != null) {
                    c1693570u40.Yk1(aweme);
                }
            }
        }
        if (A()) {
            this.mLoadMoreLayout.LJIIIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesVideoListFragmentPanel(SeriesVideoPlayDetailPageFragment pocketFragment, FeedParam feedParam) {
        super(pocketFragment, feedParam);
        Intrinsics.checkNotNullParameter(pocketFragment, "pocketFragment");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.o3 = pocketFragment;
        this.C3 = true;
        this.H3 = true;
        this.V3 = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(this, feedParam, 49));
        this.b4 = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 614));
        this.m4 = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 613));
        this.r4 = true;
        this.v4 = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 954));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c4  */
    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean checkCanPlay(com.ss.android.ugc.aweme.feed.model.Aweme r6, int r7) {
        /*
            r5 = this;
            boolean r0 = com.ss.android.ugc.aweme.exp.FeedPaymentIAASlideModeExp.LIZ()
            r2 = 0
            if (r0 == 0) goto Lca
            androidx.fragment.app.Fragment r0 = r5.getFragment()
            if (r0 != 0) goto L23
            boolean r1 = super.checkCanPlay(r6, r7)
        L11:
            boolean r0 = r5.r4
            if (r0 == 0) goto L22
            if (r1 != 0) goto L22
            com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment r0 = r5.o3
            X.0uCC r0 = r0.vW()
            r0.LIZIZ()
            r5.r4 = r2
        L22:
            return r1
        L23:
            boolean r0 = r0.isDetached()
            if (r0 == 0) goto L2e
            boolean r1 = super.checkCanPlay(r6, r7)
            goto L11
        L2e:
            androidx.fragment.app.Fragment r0 = r5.getFragment()
            r3 = 0
            if (r0 == 0) goto Lc1
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
        L39:
            boolean r4 = com.ss.android.ugc.aweme.exp.FeedPaymentIAASlideModeExp.LIZJ(r0, r6)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "canPlay: "
            r1.append(r0)
            boolean r0 = r5.D(r6)
            r1.append(r0)
            java.lang.String r0 = " open:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " slide:"
            r1.append(r0)
            java.lang.String r4 = r5.getEventType()
            java.lang.String r0 = "play_video_method"
            java.lang.String r0 = com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain.Companion.LJI(r4, r0)
            r1.append(r0)
            java.lang.String r0 = "  "
            r1.append(r0)
            if (r6 == 0) goto Lbf
            java.lang.String r0 = r6.getDesc()
        L72:
            r1.append(r0)
            r0 = 32
            r1.append(r0)
            if (r6 == 0) goto Lbd
            boolean r0 = X.C1692800u2l.LIZLLL(r6)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L84:
            r1.append(r0)
            java.lang.String r0 = " complete:"
            r1.append(r0)
            X.0u14 r0 = r5.P2
            if (r0 == 0) goto Lbb
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Boolean> r0 = r0.i
            if (r0 == 0) goto Lbb
            if (r6 == 0) goto L9a
            java.lang.String r3 = r6.getAid()
        L9a:
            java.lang.Object r0 = r0.get(r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto Lbb
            boolean r0 = r0.booleanValue()
        La6:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "auto_slide_inner"
            com.bytedance.android.ug.Log.i(r0, r1)
            boolean r0 = r5.D(r6)
            if (r0 == 0) goto Lc4
            r1 = 0
            goto L11
        Lbb:
            r0 = 0
            goto La6
        Lbd:
            r0 = r3
            goto L84
        Lbf:
            r0 = r3
            goto L72
        Lc1:
            r0 = r3
            goto L39
        Lc4:
            boolean r1 = super.checkCanPlay(r6, r7)
            goto L11
        Lca:
            boolean r1 = super.checkCanPlay(r6, r7)
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoListFragmentPanel.checkCanPlay(com.ss.android.ugc.aweme.feed.model.Aweme, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0169  */
    @Override // X.C0LMC, X.C0XH9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRefreshResult(java.util.List<java.lang.Object> r21, boolean r22) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoListFragmentPanel.onRefreshResult(java.util.List, boolean):void");
    }

    @Override // X.InterfaceC1698120uBL
    public final void LJZI(int i, String str, String seriesId) {
        Aweme next;
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        if (str != null) {
            SeriesViewModel viewModel = this.o3.getViewModel();
            Integer value = viewModel.G.getValue();
            if (value == null || value.intValue() != i || !Intrinsics.areEqual(viewModel.Pl1(), seriesId)) {
                this.t4 = str;
                this.u4 = true;
                viewModel.em1(i, seriesId);
            }
            Iterator<Aweme> it = viewModel.Ol1().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getAid(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Aweme aweme = next;
            if (aweme != null) {
                aweme.setPlaySlideMethod("click_panel");
                MobTracker mobTracker = MobTracker.INSTANCE;
                String eventType = getEventType();
                if (eventType == null) {
                    eventType = "";
                }
                mobTracker.getClass();
                MobTracker.LIZJ(eventType, "play_video_method", "click_panel");
                x(aweme, true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListFragmentPanel
    public final void v(Aweme aweme, String str, int i, FeedPlayCompletedParam feedPlayCompletedParam) throws Resources.NotFoundException {
        VideoCountPresenter videoCountPresenter;
        C1131800fRv c1131800fRv;
        String aid;
        if (PlayletIncentiveAb.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPlayCompleted: PlayletIncentiveAb, aid= ");
            String aid2 = null;
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            sb.append(aid2);
            ALog.i("SeriesVideoListFragmentPanel", StringBuilderCache.release(sb));
            IVideoPendant iVideoPendantLIZIZ = PendantFactoryImpl.LJII().LIZIZ();
            if ((iVideoPendantLIZIZ instanceof VideoCountPresenter) && (videoCountPresenter = (VideoCountPresenter) iVideoPendantLIZIZ) != null && (c1131800fRv = videoCountPresenter.q) != null) {
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                c1131800fRv.LJJLIIJ(aid);
            }
        }
        IPinchViewModel iPinchViewModel = (IPinchViewModel) this.V3.getValue();
        if (iPinchViewModel != null && iPinchViewModel.XA0()) {
            return;
        }
        IPinchViewModel iPinchViewModel2 = (IPinchViewModel) this.V3.getValue();
        if (iPinchViewModel2 != null && iPinchViewModel2.Eg1()) {
            return;
        }
        C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
        if (c1697760uAl.LJIIZILJ(aweme) && c1697760uAl.LJI(aweme)) {
            return;
        }
        C1694520u5X c1694520u5X = C1694520u5X.LIZIZ;
        if (c1694520u5X.LJIIJJI(aweme) && c1694520u5X.LJIIIIZZ(aweme)) {
            return;
        }
        C1692490u2G c1692490u2G = C1692490u2G.LIZIZ;
        if (c1692490u2G.LJIIIZ(aweme) && c1692490u2G.LJIIJJI(aweme)) {
            return;
        }
        this.o3.V3.LJFF = true;
        IAPAutoUnlockViewModel iAPAutoUnlockViewModel = (IAPAutoUnlockViewModel) this.m4.getValue();
        if (iAPAutoUnlockViewModel != null && iAPAutoUnlockViewModel.Yk1(aweme)) {
            return;
        }
        if (BgAudioPlayAutoPlayConfig.LIZIZ() && ((feedPlayCompletedParam != null && (feedPlayCompletedParam.LJI() || feedPlayCompletedParam.LJIIJJI())) || AppMonitor.INSTANCE.isAppBackground())) {
            return;
        }
        super.v(aweme, str, i, feedPlayCompletedParam);
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListFragmentPanel, X.InterfaceC1362450lRw
    public final void VN(View view, Aweme item, String label, Map<String, ? extends Object> map, Aweme aweme) {
        String aid;
        C094F viewModel;
        C2264931DeC c2264931DeCLJIJJ;
        Aweme currentItem;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(label, "label");
        ICastService.Companion companion = ICastService.LIZ;
        ICastService companion2 = companion.getInstance();
        getFeedContext();
        IFeedDataContext iFeedDataContextFeedDataContext = feedDataContext();
        if (iFeedDataContextFeedDataContext != null && (currentItem = iFeedDataContextFeedDataContext.getCurrentItem()) != null) {
            aid = currentItem.getAid();
        } else {
            aid = null;
        }
        if (companion2.LJIIL(aid) && (viewModel = companion.getInstance().getViewModel()) != null && (c2264931DeCLJIJJ = viewModel.LJIJJ()) != null) {
            c2264931DeCLJIJJ.setValue(Boolean.TRUE);
        }
        SeriesViewModel viewModel2 = this.o3.getViewModel();
        if (!viewModel2.Vl1()) {
            this.t4 = item.getAid();
            this.u4 = true;
            viewModel2.dm1();
        }
        item.setPlaySlideMethod("click_panel");
        MobTracker mobTracker = MobTracker.INSTANCE;
        String eventType = getEventType();
        if (eventType == null) {
            eventType = "";
        }
        mobTracker.getClass();
        MobTracker.LIZJ(eventType, "play_video_method", "click_panel");
        super.VN(view, item, label, map, aweme);
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final AbstractFeedAdapter createFeedPagerAdapter(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay) {
        AbstractFeedAdapter abstractFeedAdapterCreateFeedPagerAdapter;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        if (SeriesInnerFirstFrameOptimizeExperiment.LIZ().LJIIJ()) {
            abstractFeedAdapterCreateFeedPagerAdapter = new SeriesVideoFeedAdapter(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
        } else {
            abstractFeedAdapterCreateFeedPagerAdapter = super.createFeedPagerAdapter(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
        }
        if (!abstractFeedAdapterCreateFeedPagerAdapter.C && PlayletPerfExp.LIZ().LJIIJ()) {
            abstractFeedAdapterCreateFeedPagerAdapter.C = true;
        }
        Intrinsics.checkNotNull(abstractFeedAdapterCreateFeedPagerAdapter);
        return abstractFeedAdapterCreateFeedPagerAdapter;
    }
}
