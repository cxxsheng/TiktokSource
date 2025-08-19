package com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.ui;

import X.C047S;
import X.C1024360ced;
import X.C1080450e76;
import X.C1093670eSQ;
import X.C1231970i3U;
import X.C14HE;
import X.C1654410t2q;
import X.C1671620tUb;
import X.C1679210tgq;
import X.C1679780thl;
import X.C1680020ti9;
import X.C1690690tzM;
import X.C21629419e5;
import X.C920003bv;
import X.InterfaceC1659530tB6;
import X.InterfaceC2238708j8;
import X.InterfaceC928600aAB;
import Y.AObjectS170S0100000_33;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.innerflow.di.IECInnerFlowService;
import com.bytedance.android.ec.innerflow.di.InnerFlowClose;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorInnerFlowService;
import com.bytedance.android.shopping.feed.model.FullProductFlowConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.presenter.FullProductFlowPageAdapter;
import com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.ui.FullProductFlowPanel;
import com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.widget.FullProductGuideSlideView;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.maintab.FeedVideoSeekBarControlDelegate;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ui.RoundImageView;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FullProductFlowPanel extends C1231970i3U {
    public View C2;
    public boolean C3;
    public View G2;
    public final List<Function1<Boolean, Unit>> G3;
    public CustomizedUISeekBar H2;
    public FeedVideoSeekBarControlDelegate H3;
    public QPlayVM P2;
    public boolean T2;
    public int V2;
    public C1679210tgq b2;
    public final boolean g2;
    public View o3;
    public View p2;
    public View u2;
    public View v2;
    public FullProductGuideSlideView x2;
    public View y2;

    @Override // X.C1231970i3U
    public final boolean LLL() {
        return true;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean checkIfShouldNotResumePlay() {
        return false;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final DmtStatusView getStatusViewSafely(boolean z) {
        return null;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isUnderMainTab() {
        return true;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.C1231970i3U
    public final void LLLLLLZZ() {
        super.LLLLLLZZ();
    }

    public final boolean LLLZZIL() {
        return this.mCommentDialogShowing;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final IFeedViewHolder getCurViewHolder() {
        return super.getCurViewHolder();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleTopAndBottomSpace() {
        this.mBottomSpace.LIZIZ(8, "fullProductFlow, handleTopAndBottomSpace");
    }

    public final void LLLZLZ() {
        if (this.mCommentDialogShowing) {
            C1093670eSQ c1093670eSQ = this.mDialogController;
            c1093670eSQ.getClass();
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJLL(c1093670eSQ.a);
        }
    }

    public final FullProductFlowPageAdapter LLLZZ() {
        PagerAdapter adapter = getViewPager().getAdapter();
        if (adapter instanceof FullProductFlowPageAdapter) {
            return (FullProductFlowPageAdapter) adapter;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean canAdaptViewPager() {
        int i = C14HE.LJIIL;
        C920003bv.LIZ.LJIL(true);
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || currentAweme.getAwemeType() != 101) {
            return false;
        }
        return super.canAdaptViewPager();
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        int i = C14HE.LJIIL;
        C920003bv.LIZ.LJIL(this.g2);
        super.onDestroy();
        FeedVideoSeekBarControlDelegate feedVideoSeekBarControlDelegate = this.H3;
        if (feedVideoSeekBarControlDelegate != null) {
            feedVideoSeekBarControlDelegate.LIZIZ();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageSelected() {
        Integer numValueOf;
        VideoViewHolder videoViewHolder;
        FrameLayout frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Aweme currentAweme;
        Aweme currentAweme2;
        super.onPageSelected();
        View view = this.G2;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mockLiveCloseView");
            view = null;
        }
        view.setVisibility(8);
        if (this.V2 != 0 && (((currentAweme = getCurrentAweme()) == null || currentAweme.getAwemeType() != 0) && ((currentAweme2 = getCurrentAweme()) == null || currentAweme2.getAwemeType() != 101))) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
        }
        Aweme currentAweme3 = getCurrentAweme();
        if (currentAweme3 != null) {
            numValueOf = Integer.valueOf(currentAweme3.getAwemeType());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() != 157 && numValueOf.intValue() != 145) {
                if (numValueOf.intValue() == 0) {
                    View view3 = this.y2;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("closeView");
                        view3 = null;
                    }
                    view3.setVisibility(0);
                    View view4 = this.o3;
                    if (view4 != null) {
                        view4.setVisibility(8);
                    }
                    this.mTopSpace.setVisibility(0);
                    IFeedViewHolder curViewHolder = super.getCurViewHolder();
                    if ((curViewHolder instanceof VideoViewHolder) && (videoViewHolder = (VideoViewHolder) curViewHolder) != null && (frameLayout = videoViewHolder.C) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.jm)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, 0);
                    }
                    CustomizedUISeekBar customizedUISeekBar = this.H2;
                    if (customizedUISeekBar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoSeekBar");
                    } else {
                        view2 = customizedUISeekBar;
                    }
                    IMExtKt.setBottomMargin(view2, C047S.LIZ(1));
                    return;
                }
                if (numValueOf.intValue() == 101) {
                    View view5 = this.y2;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("closeView");
                        view5 = null;
                    }
                    view5.setVisibility(8);
                    View view6 = this.o3;
                    if (view6 != null) {
                        view6.setVisibility(8);
                    }
                    FullProductFlowConfig fullProductFlowConfig = this.b2.LIZJ;
                    if (fullProductFlowConfig == null || !fullProductFlowConfig.isActivityMode()) {
                        View view7 = this.G2;
                        if (view7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mockLiveCloseView");
                        } else {
                            view2 = view7;
                        }
                        view2.setVisibility(0);
                    }
                    this.mTopSpace.setVisibility(0);
                    return;
                }
            } else {
                if (this.C3) {
                    View view8 = this.y2;
                    if (view8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("closeView");
                    } else {
                        view2 = view8;
                    }
                    view2.setVisibility(0);
                } else {
                    View view9 = this.y2;
                    if (view9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("closeView");
                    } else {
                        view2 = view9;
                    }
                    view2.setVisibility(8);
                }
                View view10 = this.o3;
                if (view10 != null) {
                    view10.setVisibility(0);
                }
                this.mTopSpace.setVisibility(8);
                return;
            }
        }
        View view11 = this.y2;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeView");
        } else {
            view2 = view11;
        }
        view2.setVisibility(8);
        View view12 = this.o3;
        if (view12 != null) {
            view12.setVisibility(8);
        }
        super.handleTopAndBottomSpace();
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // X.C1231970i3U
    public final void onResumeVideoPlay(C1080450e76 c1080450e76) {
        super.onResumeVideoPlay(c1080450e76);
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void showLoadError(Exception exc) {
        super.showLoadError(exc);
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleVideoEvent(C21629419e5 c21629419e5) {
        super.handleVideoEvent(c21629419e5);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleVideoEvent ");
        sb.append(Integer.valueOf(c21629419e5.LIZ));
        StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void tryResumePlay(Aweme aweme, boolean z) {
        super.tryResumePlay(aweme, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullProductFlowPanel(C1679210tgq productFlowParam, FeedParam param) {
        super(param);
        Intrinsics.checkNotNullParameter(productFlowParam, "productFlowParam");
        Intrinsics.checkNotNullParameter(param, "param");
        this.b2 = productFlowParam;
        int i = C14HE.LJIIL;
        this.g2 = C920003bv.LIZ.LJIIIIZZ;
        ScreenUtils.getScreenHeight(getContext());
        this.T2 = true;
        this.G3 = new ArrayList();
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        View eCInflowCartView;
        IECAnchorInnerFlowService anchorInnerService;
        C1680020ti9 c1680020ti9;
        FullProductFlowSeekBarFrameLayout fullProductFlowSeekBarFrameLayout;
        Intrinsics.checkNotNull(view);
        this.u2 = view;
        Activity activity = getActivity();
        if ((activity instanceof FragmentActivity) && activity != null) {
            this.P2 = (QPlayVM) ViewModelProviders.of(getFragment()).get(QPlayVM.class);
        }
        super.onViewCreated(view, bundle);
        EventBusWrapper.register(this);
        View view2 = this.u2;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view2 = null;
        }
        if ((view2 instanceof FullProductFlowSeekBarFrameLayout) && (fullProductFlowSeekBarFrameLayout = (FullProductFlowSeekBarFrameLayout) view2) != null) {
            fullProductFlowSeekBarFrameLayout.setRadius(DimensUtilKt.LIZIZ(20));
        }
        getViewPager().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        View view3 = this.u2;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view3 = null;
        }
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.zd_), "findViewById(...)");
        View view4 = this.u2;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._4d5_res_0x7f0ac54e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.p2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view5 = this.u2;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ke7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.x2 = (FullProductGuideSlideView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view6 = this.u2;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.jnj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.C2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view7 = this.u2;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view7 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.rg6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.G2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.mRefreshLayout;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setCanTouch(false);
        }
        View view8 = this.u2;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view8 = null;
        }
        if (view8 != null) {
            View view9 = this.u2;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                view9 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id._4i__res_0x7f0ac61d);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            this.H2 = (CustomizedUISeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            View view10 = this.u2;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                view10 = null;
            }
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id._4i__res_0x7f0ac61e);
            View view11 = this.u2;
            if (view11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                view11 = null;
            }
            RoundImageView roundImageView = (RoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id._4j7_res_0x7f0ac642);
            CustomizedUISeekBar customizedUISeekBar = this.H2;
            if (customizedUISeekBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoSeekBar");
                customizedUISeekBar = null;
            }
            ViewGroup.LayoutParams layoutParams = customizedUISeekBar.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(view8.getContext(), 1.0f);
            CustomizedUISeekBar customizedUISeekBar2 = this.H2;
            if (customizedUISeekBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoSeekBar");
                customizedUISeekBar2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(customizedUISeekBar2, marginLayoutParams);
            CustomizedUISeekBar customizedUISeekBar3 = this.H2;
            if (customizedUISeekBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoSeekBar");
                customizedUISeekBar3 = null;
            }
            Intrinsics.checkNotNull(linearLayout);
            FeedVideoSeekBarControlDelegate feedVideoSeekBarControlDelegate = new FeedVideoSeekBarControlDelegate(new C1671620tUb(customizedUISeekBar3, linearLayout, roundImageView));
            feedVideoSeekBarControlDelegate.LIZ(false);
            VideoSeekBarControlV1 videoSeekBarControlV1 = feedVideoSeekBarControlDelegate.LIZIZ;
            if (videoSeekBarControlV1 != null) {
                videoSeekBarControlV1.C1 = true;
                C1679780thl c1679780thlLJIJ = videoSeekBarControlV1.LJIJ();
                if (c1679780thlLJIJ != null) {
                    c1679780thlLJIJ.d = true;
                }
            }
            this.H3 = feedVideoSeekBarControlDelegate;
        }
        QPlayVM qPlayVM = this.P2;
        if (qPlayVM != null && (c1680020ti9 = qPlayVM.g) != null) {
            c1680020ti9.observe(getFragment().getViewLifecycleOwner(), new AObjectS170S0100000_33(this, 73));
        }
        ECSdk eCSdk = ECSdk.INSTANCE;
        IECInnerFlowService iECInnerFlowService = (IECInnerFlowService) eCSdk.getService(IECInnerFlowService.class);
        if (iECInnerFlowService != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            eCInflowCartView = iECInnerFlowService.getECInflowCartView(context);
        } else {
            eCInflowCartView = null;
        }
        this.o3 = eCInflowCartView;
        View view12 = this.u2;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view12 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id._0vi_res_0x7f0aaed9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.v2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        ViewExKt.LIZJ(C047S.LIZ(10), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        View view13 = this.u2;
        if (view13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view13 = null;
        }
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id._0vm_res_0x7f0aaedd)).addView(this.o3);
        View view14 = this.u2;
        if (view14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view14 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view14, R.id._0vl_res_0x7f0aaedc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.y2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(8);
        View view15 = this.y2;
        if (view15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeView");
            view15 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view15, new View.OnClickListener() { // from class: X.04u1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view16) {
                ViewEventTracker.onViewClick(view16);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view16);
                } else {
                    OperateMonitor.onClick(view16, ViewOnClickListenerC1287004u1.class.getName());
                    LIZ(this, view16);
                }
            }

            public static void LIZ(ViewOnClickListenerC1287004u1 viewOnClickListenerC1287004u1, View view16) {
                String simpleName;
                viewOnClickListenerC1287004u1.getClass();
                EventBusWrapper.post(new InnerFlowClose());
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1287004u1.toString());
                        sb.append(',');
                        if (view16 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view16.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ful4.ui.FullProductFlowPanel$updateTopArea$1", "com_ss_android_ugc_aweme_commerce_sdk_fullproductflow_ui_FullProductFlowPanel$updateTopArea$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        View view16 = this.G2;
        if (view16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mockLiveCloseView");
            view16 = null;
        }
        IMExtKt.LJIILL(view16, ScreenUtils.getStatusBarHeight() + C047S.LIZ(8));
        View view17 = this.G2;
        if (view17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mockLiveCloseView");
            view17 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view17, new View.OnClickListener() { // from class: X.04u2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view18) {
                ViewEventTracker.onViewClick(view18);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view18);
                } else {
                    OperateMonitor.onClick(view18, ViewOnClickListenerC1287104u2.class.getName());
                    LIZ(this, view18);
                }
            }

            public static void LIZ(ViewOnClickListenerC1287104u2 viewOnClickListenerC1287104u2, View view18) {
                String simpleName;
                viewOnClickListenerC1287104u2.getClass();
                EventBusWrapper.post(new InnerFlowClose());
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1287104u2.toString());
                        sb.append(',');
                        if (view18 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view18.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ful4.ui.FullProductFlowPanel$updateTopArea$2", "com_ss_android_ugc_aweme_commerce_sdk_fullproductflow_ui_FullProductFlowPanel$updateTopArea$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        int i = C14HE.LJIIL;
        C920003bv.LIZ.LJIL(true);
        FullProductGuideSlideView fullProductGuideSlideView = this.x2;
        if (fullProductGuideSlideView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guideView");
            fullProductGuideSlideView = null;
        }
        fullProductGuideSlideView.setSlideCallback(new ALambdaS864S0100000_33(this, 183));
        getViewPager().setEnableHideNextItem(false);
        getViewPager().LJFF(new ViewPager.OnPageChangeListener() { // from class: X.0tgm
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i2, float f, int i3) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i2) {
                View viewLJJLL;
                View viewLJJLL2;
                View viewLJJLL3;
                View viewLJJLL4;
                FullProductFlowPanel fullProductFlowPanel = this.a;
                if (fullProductFlowPanel.T2) {
                    fullProductFlowPanel.T2 = false;
                    FullProductGuideSlideView fullProductGuideSlideView2 = fullProductFlowPanel.x2;
                    if (fullProductGuideSlideView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("guideView");
                        fullProductGuideSlideView2 = null;
                    }
                    fullProductGuideSlideView2.setVisibility(8);
                }
                FullProductFlowPanel fullProductFlowPanel2 = this.a;
                fullProductFlowPanel2.V2 = i2;
                float fLJJLJLI = 0.0f;
                if (i2 < 1) {
                    FullProductFlowPageAdapter fullProductFlowPageAdapterLLLZZ = fullProductFlowPanel2.LLLZZ();
                    if (fullProductFlowPageAdapterLLLZZ != null && (viewLJJLL4 = fullProductFlowPageAdapterLLLZZ.LJJLL(i2)) != null) {
                        viewLJJLL4.setTranslationY(0.0f);
                        viewLJJLL4.setTranslationZ(0.0f);
                    }
                    FullProductFlowPageAdapter fullProductFlowPageAdapterLLLZZ2 = this.a.LLLZZ();
                    if (fullProductFlowPageAdapterLLLZZ2 != null && (viewLJJLL3 = fullProductFlowPageAdapterLLLZZ2.LJJLL(i2 - 1)) != null) {
                        viewLJJLL3.setTranslationY(0.0f);
                    }
                    FullProductFlowPageAdapter fullProductFlowPageAdapterLLLZZ3 = this.a.LLLZZ();
                    if (fullProductFlowPageAdapterLLLZZ3 != null && (viewLJJLL2 = fullProductFlowPageAdapterLLLZZ3.LJJLL(i2 + 1)) != null) {
                        FullProductFlowPageAdapter fullProductFlowPageAdapterLLLZZ4 = this.a.LLLZZ();
                        if (fullProductFlowPageAdapterLLLZZ4 != null) {
                            fLJJLJLI = fullProductFlowPageAdapterLLLZZ4.LJJLJLI();
                        }
                        viewLJJLL2.setTranslationY(-fLJJLJLI);
                        viewLJJLL2.setTranslationZ(1.0f);
                        return;
                    }
                    return;
                }
                FullProductFlowPageAdapter fullProductFlowPageAdapterLLLZZ5 = fullProductFlowPanel2.LLLZZ();
                if (fullProductFlowPageAdapterLLLZZ5 == null || (viewLJJLL = fullProductFlowPageAdapterLLLZZ5.LJJLL(i2)) == null) {
                    return;
                }
                viewLJJLL.setTranslationY(0.0f);
            }
        });
        IEShoppingService iEShoppingService = (IEShoppingService) eCSdk.getService(IEShoppingService.class);
        if (iEShoppingService != null && (anchorInnerService = iEShoppingService.getAnchorInnerService()) != null) {
            anchorInnerService.addFractionListener((AnonymousClass4) new Function2<String, Float, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.ui.FullProductFlowPanel.onViewCreated.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, Float f) {
                    f.floatValue();
                    return Unit.INSTANCE;
                }
            }, null, null);
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final AbstractFeedAdapter createFeedPagerAdapter(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        FullProductFlowPageAdapter fullProductFlowPageAdapter = new FullProductFlowPageAdapter(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FullProductFlowPanel_createFeedPagerAdapter");
        LLLLLILLIL(fullProductFlowPageAdapter, transmitHandler, C1654410t2q.LIZ());
        return fullProductFlowPageAdapter;
    }
}
