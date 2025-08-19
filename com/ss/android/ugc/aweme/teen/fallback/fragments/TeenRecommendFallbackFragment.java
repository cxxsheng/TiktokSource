package com.ss.android.ugc.aweme.teen.fallback.fragments;

import X.C06S7;
import X.C1300330jpk;
import X.C1308390k2k;
import X.C1316504ym;
import X.InterfaceC1305120jxT;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.teen.fallback.feed.TeenFallbackPlayerImpl;
import com.ss.android.ugc.aweme.teen.fallback.feed.TeenFeedFallbackPresenter;
import com.ss.android.ugc.aweme.teen.fallback.feed.ui.FallbackLoadMoreFrameLayout;
import com.ss.android.ugc.aweme.teen.fallback.feed.ui.FallbackVerticalViewPager;
import com.ss.android.ugc.aweme.teen.fallback.feed.ui.TeenFallbackFeedPanel;
import com.ss.android.ugc.aweme.teen.fallback.feed.ui.TeenFallbackFeedViewHolder;
import com.ss.android.ugc.aweme.teen.fallback.fragments.TeenRecommendFallbackFragment;
import com.ss.android.ugc.aweme.teen.host.utils.TeenPluginManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenRecommendFallbackFragment extends TeenBaseFallbackFragment implements WeakHandler.IHandler {
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12976m;
    public FeedSwipeRefreshLayout n;
    public FallbackLoadMoreFrameLayout o;
    public DmtStatusView p;
    public final WeakHandler q;
    public final Lazy r;

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/fallback/fragments/TeenRecommendFallbackFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenRecommendFallbackFragment";
    }

    public final TeenFallbackFeedPanel AV() {
        return (TeenFallbackFeedPanel) this.r.getValue();
    }

    public final C1300330jpk zV() {
        return (C1300330jpk) this.k.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        TeenFallbackPlayerImpl teenFallbackPlayerImpl;
        super.onDestroy();
        TeenFallbackFeedPanel teenFallbackFeedPanelAV = AV();
        if (!teenFallbackFeedPanelAV.o && (teenFallbackPlayerImpl = teenFallbackFeedPanelAV.LIZLLL().a) != null) {
            teenFallbackPlayerImpl.b.stop();
        }
    }

    public final void tryLoadMore() {
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            DmtToast.makeNeutralToast(getActivity(), getString(R.string.__res_0x7f11880f)).show();
        } else {
            ((TeenFeedFallbackPresenter) this.l.getValue()).LIZIZ();
        }
    }

    public TeenRecommendFallbackFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 804));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 802));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 801));
        this.f12976m = true;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "TeenRecommendFallbackFragment_<init>_weakHandler");
        this.q = weakHandler;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 803));
    }

    public final void LLILZLL() {
        DmtStatusView dmtStatusView = null;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = null;
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            DmtToast.makeNeutralToast(getActivity(), getString(R.string.__res_0x7f11880f)).show();
            FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = this.n;
            if (feedSwipeRefreshLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
                feedSwipeRefreshLayout2 = null;
            }
            if (feedSwipeRefreshLayout2.isRefreshing()) {
                FeedSwipeRefreshLayout feedSwipeRefreshLayout3 = this.n;
                if (feedSwipeRefreshLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
                } else {
                    feedSwipeRefreshLayout = feedSwipeRefreshLayout3;
                }
                feedSwipeRefreshLayout.setRefreshing(false);
                return;
            }
            return;
        }
        DmtStatusView dmtStatusView2 = this.p;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        if (!dmtStatusView2.isLoading()) {
            DmtStatusView dmtStatusView3 = this.p;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView3;
            }
            dmtStatusView.showLoading();
        }
        ((TeenFeedFallbackPresenter) this.l.getValue()).LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        TeenFallbackFeedViewHolder teenFallbackFeedViewHolder;
        super.onDestroyView();
        TeenFallbackFeedPanel teenFallbackFeedPanelAV = AV();
        FallbackVerticalViewPager fallbackVerticalViewPager = teenFallbackFeedPanelAV.g;
        if (fallbackVerticalViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            fallbackVerticalViewPager = null;
        }
        for (int childCount = fallbackVerticalViewPager.getChildCount() - 1; -1 < childCount; childCount--) {
            FallbackVerticalViewPager fallbackVerticalViewPager2 = teenFallbackFeedPanelAV.g;
            if (fallbackVerticalViewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                fallbackVerticalViewPager2 = null;
            }
            Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(fallbackVerticalViewPager2, childCount).getTag(R.id.z70);
            if ((tag instanceof TeenFallbackFeedViewHolder) && (teenFallbackFeedViewHolder = (TeenFallbackFeedViewHolder) tag) != null) {
                teenFallbackFeedViewHolder.LIZJ();
            }
        }
        QmiHandler.removeMessages2(this.q, 1);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        FragmentActivity activity = getActivity();
        if (activity != null && ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            String str = TeenPluginManager.LIZ;
            TeenPluginManager.LIZ(activity, new ALambdaS501S0200000_28(activity, this, 91));
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TeenFallbackFeedPanel teenFallbackFeedPanelAV = AV();
        C1308390k2k c1308390k2k = teenFallbackFeedPanelAV.f12973m;
        FragmentActivity activity = teenFallbackFeedPanelAV.a.getActivity();
        c1308390k2k.getClass();
        try {
            UIUtils.getStatusBarHeight(activity);
            ScreenUtils.getNavigationBarHeight();
            C1308390k2k.LIZ(activity);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.fal.f.ui.fal4", "inscrmet2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment
    public final void wV(View view, Bundle bundle) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.n = (FeedSwipeRefreshLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie__res_0x7f0a3a5a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.o = (FallbackLoadMoreFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ie__res_0x7f0a3a5c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.p = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.n;
        DmtStatusView dmtStatusView = null;
        if (feedSwipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            feedSwipeRefreshLayout = null;
        }
        feedSwipeRefreshLayout.setEnabled(false);
        FallbackLoadMoreFrameLayout fallbackLoadMoreFrameLayout = this.o;
        if (fallbackLoadMoreFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadMoreLayout");
            fallbackLoadMoreFrameLayout = null;
        }
        fallbackLoadMoreFrameLayout.setLoadMoreListener(new C06S7() { // from class: X.0jyY
            @Override // X.C06S7
            public final void onLoadMore() {
                this.LIZ.tryLoadMore();
            }
        });
        DmtStatusView statusView = this.p;
        if (statusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            statusView = null;
        }
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        Context context = statusView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840bf));
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 4153));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        DmtDefaultView dmtDefaultView = new DmtDefaultView(statusView.getContext(), null);
        dmtDefaultView.setStatus(dmtDefaultStatusBuild);
        DmtLoadingLayout dmtLoadingLayout = new DmtLoadingLayout(statusView.getContext());
        dmtLoadingLayout.setBackground(ContextCompat.getDrawable(statusView.getContext(), R.drawable.__res_0x7f085e1b));
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        builderCreateDefaultBuilder.LIZ(R.string.__res_0x7f112b49);
        builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
        builderCreateDefaultBuilder.LJIIIZ(dmtLoadingLayout);
        statusView.setBuilder(builderCreateDefaultBuilder);
        statusView.onColorModeChange(1);
        statusView.setUseScreenHeight((int) UIUtils.dip2Px(statusView.getContext(), 52.0f));
        statusView.setForceDarkTheme(Boolean.TRUE);
        DmtStatusView dmtStatusView2 = this.p;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView2;
        }
        dmtStatusView.showOnRefresh(false);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(false);
        immersionBarWith.init();
        zV().c.observe(this, new C1316504ym(new ALambdaS912S0100000_28(this, 473)));
        zV().b.observe(this, new C1316504ym(new ALambdaS912S0100000_28(this, 474)));
        zV().e.observe(this, new AObjectS165S0100000_28(this, 178));
        zV().f.observe(this, new C1316504ym(new ALambdaS912S0100000_28(this, 475)));
        AV().LJ(view, bundle);
        this.f12976m = true;
        InterfaceC1305120jxT interfaceC1305120jxT = new InterfaceC1305120jxT() { // from class: X.0jyZ
            @Override // X.InterfaceC1305120jxT
            public final void S2(boolean z) {
                if (z) {
                    TeenRecommendFallbackFragment teenRecommendFallbackFragment = this.a;
                    if (teenRecommendFallbackFragment.f12976m) {
                        teenRecommendFallbackFragment.f12976m = false;
                        ((TeenFeedFallbackPresenter) teenRecommendFallbackFragment.l.getValue()).LIZJ();
                        FragmentActivity activity = teenRecommendFallbackFragment.getActivity();
                        if (activity != null && ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                            String str = TeenPluginManager.LIZ;
                            TeenPluginManager.LIZ(activity, new ALambdaS501S0200000_28(activity, teenRecommendFallbackFragment, 91));
                        }
                    }
                    TeenRecommendFallbackFragment teenRecommendFallbackFragment2 = this.a;
                    if (teenRecommendFallbackFragment2.f) {
                        TeenFallbackFeedPanel teenFallbackFeedPanelAV = teenRecommendFallbackFragment2.AV();
                        TeenFallbackPlayerImpl teenFallbackPlayerImpl = teenFallbackFeedPanelAV.LIZLLL().a;
                        if (teenFallbackPlayerImpl != null) {
                            teenFallbackPlayerImpl.b.resume();
                        }
                        TeenFallbackFeedViewHolder teenFallbackFeedViewHolderLIZIZ = teenFallbackFeedPanelAV.LIZIZ();
                        if (teenFallbackFeedViewHolderLIZIZ != null) {
                            if (!teenFallbackFeedViewHolderLIZIZ.f12975t) {
                                TeenFallbackFeedViewHolder.LIZIZ(teenFallbackFeedViewHolderLIZIZ, teenFallbackFeedViewHolderLIZIZ.u);
                                return;
                            }
                            C1311620k7x c1311620k7x = teenFallbackFeedViewHolderLIZIZ.q;
                            c1311620k7x.a.b.resume();
                            ISimPlayer.IVideoInfoProvider videoInfoProvider = c1311620k7x.a.b.getVideoInfoProvider();
                            if (videoInfoProvider != null) {
                                videoInfoProvider.LIZIZ(300);
                            }
                            c1311620k7x.b = 2;
                            return;
                        }
                        return;
                    }
                    return;
                }
                TeenFallbackPlayerImpl teenFallbackPlayerImpl2 = this.a.AV().LIZLLL().a;
                if (teenFallbackPlayerImpl2 == null) {
                    return;
                }
                teenFallbackPlayerImpl2.b.pause();
            }
        };
        if (this.h == null) {
            this.h = new ArrayList();
        }
        List<InterfaceC1305120jxT> list = this.h;
        if (list != null) {
            ((ArrayList) list).add(interfaceC1305120jxT);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d368a, viewGroup, false);
    }
}
