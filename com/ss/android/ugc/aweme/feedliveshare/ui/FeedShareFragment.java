package com.ss.android.ugc.aweme.feedliveshare.ui;

import X.AbstractC202569147w;
import X.AbstractC21647719h2;
import X.AnonymousClass1470;
import X.AnonymousClass1471;
import X.AnonymousClass1472;
import X.AnonymousClass1473;
import X.AnonymousClass1474;
import X.AnonymousClass1477;
import X.AnonymousClass1478;
import X.C05KT;
import X.C0M4G;
import X.C1012910cMA;
import X.C10LK;
import X.C10LS;
import X.C10W6;
import X.C1234090i6u;
import X.C1300020jpF;
import X.C1300030jpG;
import X.C1300130jpQ;
import X.C1384070m0o;
import X.C140Z;
import X.C147C;
import X.C147H;
import X.C147O;
import X.C147P;
import X.C148Q;
import X.C148S;
import X.C14K1;
import X.C1658120t8p;
import X.C1671620tUb;
import X.C1679660thZ;
import X.C1681580tkf;
import X.C1681600tkh;
import X.C1682060tlR;
import X.C202541146u;
import X.C202543146w;
import X.C202550147d;
import X.C202556147j;
import X.C202557147k;
import X.C202558147l;
import X.C2209211BRs;
import X.C2209381BSj;
import X.C2209551BTa;
import X.C565630M0g;
import X.InterfaceC1093990eSw;
import X.InterfaceC1403770mWa;
import X.InterfaceC1668730tPw;
import X.InterfaceC202542146v;
import X.InterfaceC202564147r;
import X.InterfaceC21013084y;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS62S0100000_25;
import Y.AObjectS175S0100000_38;
import Y.AObjectS177S0100000_40;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedSharePlayerViewModel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.presenter.FeedFetchPresenter;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ui.RoundImageView;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareCommandParams;
import com.ss.android.ugc.aweme.feedliveshare.experiment.XrFixCoPlayEnterFromEventExp;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.feedliveshare.sync.notifier.OperatorSyncNotifier;
import com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragment;
import com.ss.android.ugc.aweme.feedliveshare.viewmodel.FeedShareCommandViewModel;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS28S1101000_40;
import kotlin.jvm.internal.ALambdaS53S0001000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public abstract class FeedShareFragment extends C140Z<BaseListPresenter<?>> implements C148Q, InterfaceC202564147r, InterfaceC21013084y<Aweme> {
    public Integer A;
    public boolean B;
    public FeedShareCommandViewModel C;
    public C1300030jpG D;
    public boolean E;
    public AnonymousClass1472 F;
    public C202541146u G;
    public final C202543146w H;
    public final FeedShareFragmentPanel I;
    public View v;
    public ViewGroup w;
    public AbstractC21647719h2 x;
    public final AnonymousClass1473 y;
    public AnonymousClass1470 z;

    @Override // X.InterfaceC21013084y
    public final /* synthetic */ InsertResult Ja(InsertParam insertParam) {
        return null;
    }

    @Override // X.InterfaceC202564147r
    public boolean LLLLIIIILLL() {
        return this instanceof FeedVoipShareFragment;
    }

    public abstract String UV();

    public void aW(User user) {
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feedliveshare/ui/FeedShareFragment";
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FeedShareFragment";
    }

    @Override // X.InterfaceC202564147r
    public void hv(String str) {
    }

    @Override // X.InterfaceC1700890uFo
    public final void onHide() {
    }

    @Override // X.InterfaceC202564147r, X.C148R
    public abstract /* synthetic */ void onSlidingChangeEvent();

    @Override // X.InterfaceC202564147r
    public final C202543146w RJ() {
        return this.H;
    }

    public FeedShareFragmentPanel TV() {
        return this.I;
    }

    @Override // X.InterfaceC202564147r
    public FeedLiveShareParams NT() {
        return new FeedLiveShareParams();
    }

    public FeedShareCommandParams SV() {
        return new FeedShareCommandParams();
    }

    @Override // X.InterfaceC202564147r
    public final int n3() {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        return AnonymousClass1477.d;
    }

    @Override // X.C148Q
    public final AbstractC202569147w<?, ?> He() {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        C147O c147o = AnonymousClass1477.g;
        if (c147o != null) {
            return c147o.LIZIZ();
        }
        return null;
    }

    @Override // X.InterfaceC1681770tky
    public final IFeedViewHolder getViewHolder() {
        return TV().getCurFeedViewHolder();
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        C1681580tkf c1681580tkf;
        super.onDestroy();
        AnonymousClass1473 anonymousClass1473 = this.y;
        if (anonymousClass1473 != null && (c1681580tkf = anonymousClass1473.LIZIZ) != null) {
            c1681580tkf.onDestroy();
        }
    }

    @Override // X.InterfaceC202564147r
    public final boolean yn() {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
        if (bizMsgSynchronizer == null || !(bizMsgSynchronizer.LIZIZ instanceof OperatorSyncNotifier)) {
            return false;
        }
        return true;
    }

    @Override // X.C140Z
    public final boolean BV() {
        if (!super.BV()) {
            return false;
        }
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
        if (interfaceC202542146v == null || !interfaceC202542146v.LIZIZ()) {
            return false;
        }
        return true;
    }

    @Override // X.C140Z
    public final BaseListPresenter<?> GV() {
        BaseListPresenter<?> baseListPresenterLIZ;
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
        if (interfaceC202542146v == null || (baseListPresenterLIZ = interfaceC202542146v.LIZ()) == null) {
            return new FeedFetchPresenter();
        }
        return baseListPresenterLIZ;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        sparseArrayRegisterComponents.append(C1012910cMA.LIZJ, TV());
        return sparseArrayRegisterComponents;
    }

    @Override // X.C140Z
    public final boolean NV() {
        C202556147j c202550147d;
        if (C147H.LIZ.LLLIIIIL(AnonymousClass1477.d)) {
            c202550147d = new C202557147k();
        } else {
            c202550147d = new C202550147d();
        }
        c202550147d.LIZ = 4;
        c202550147d.LIZIZ = true;
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
        if (interfaceC202542146v != null) {
            interfaceC202542146v.LJIIIZ(4, c202550147d, true);
        }
        return true;
    }

    @Override // X.InterfaceC928370a9o
    public final void onLoadMore() {
        C202556147j c202550147d;
        if (C147H.LIZ.LLLIIIIL(AnonymousClass1477.d)) {
            c202550147d = new C202557147k();
        } else {
            c202550147d = new C202550147d();
        }
        c202550147d.LIZ = 4;
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
        if (interfaceC202542146v != null) {
            interfaceC202542146v.LJIIIZ(4, c202550147d, true);
        }
    }

    public FeedShareFragment() {
        String str;
        FragmentActivity activity;
        C147P.c = false;
        C147P.b = SystemClock.elapsedRealtime();
        this.y = new AnonymousClass1473();
        this.F = new AnonymousClass1472();
        new C1234090i6u();
        this.H = new C202543146w(this);
        FeedParam feedParam = new FeedParam();
        if (XrFixCoPlayEnterFromEventExp.LIZ()) {
            str = "co_play_watch";
        } else {
            str = "homepage_hot";
        }
        feedParam.setEventType(str);
        feedParam.setPageType(0);
        feedParam.setInFsMode(true);
        feedParam.setScene("feed_share_scene_name");
        FeedShareFragmentPanel feedShareFragmentPanel = new FeedShareFragmentPanel(feedParam);
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        IPlayerManager iPlayerManager = C1681600tkh.LIZ;
        if (iPlayerManager != null && (activity = getActivity()) != null) {
            FeedSharePlayerViewModel.Companion.getClass();
            FeedSharePlayerViewModel.Companion.LIZIZ(activity).bl1(iPlayerManager);
        }
        this.I = feedShareFragmentPanel;
    }

    public final void VV() {
        C147O c147o;
        C147H c147h = C147H.LIZ;
        int i = AnonymousClass1477.d;
        c147h.getClass();
        int iLIZ = C147H.LIZ(i);
        this.A = Integer.valueOf(iLIZ);
        AnonymousClass1477.d = iLIZ;
        C1300030jpG c1300030jpG = this.D;
        if (c1300030jpG != null) {
            c1300030jpG.b = iLIZ;
        }
        FeedShareFragmentPanel feedShareFragmentPanelTV = TV();
        AbstractFeedAdapter abstractFeedAdapter = feedShareFragmentPanelTV.mAdapter;
        if (abstractFeedAdapter != null) {
            abstractFeedAdapter.setData(CollectionsKt__CollectionsKt.emptyList());
        }
        AbstractFeedAdapter abstractFeedAdapter2 = feedShareFragmentPanelTV.mAdapter;
        if (abstractFeedAdapter2 != null) {
            abstractFeedAdapter2.LJJIII();
        }
        AnonymousClass1477.a.LJI(new C1682060tlR(feedShareFragmentPanelTV));
        feedShareFragmentPanelTV.showLoading();
        XV();
        if (!TextUtils.equals(AccountProxyService.userService().getCurUserId(), null) && (c147o = AnonymousClass1477.g) != null) {
            c147o.LIZ.clear();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
    public final void XV() {
        C10LS c10ls;
        C147O c147o;
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
        if (interfaceC202542146v != null) {
            if ((interfaceC202542146v instanceof AbstractC202569147w) && (c147o = AnonymousClass1477.g) != null) {
                AbstractC202569147w<?, ?> operator = (AbstractC202569147w) interfaceC202542146v;
                Intrinsics.checkNotNullParameter(operator, "operator");
                if (c147o.LIZ.isEmpty() && operator.LJII()) {
                    c147o.LIZ.push(operator);
                }
            }
            interfaceC202542146v.onDestroyView();
        }
        FeedShareCommandViewModel feedShareCommandViewModel = AnonymousClass1477.n;
        InterfaceC202542146v<?> interfaceC202542146vLIZ = null;
        if (feedShareCommandViewModel != null) {
            c10ls = feedShareCommandViewModel.c;
        } else {
            c10ls = null;
        }
        C147O c147o2 = AnonymousClass1477.g;
        if (c147o2 != null) {
            interfaceC202542146vLIZ = c147o2.LIZ(AnonymousClass1477.d, c10ls);
        }
        AnonymousClass1477.l = interfaceC202542146vLIZ;
        if (interfaceC202542146vLIZ != null) {
            interfaceC202542146vLIZ.LIZLLL(TV(), true);
            interfaceC202542146vLIZ.apply();
            this.r = interfaceC202542146vLIZ.LIZ();
        }
        cW();
    }

    public final void cW() {
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null && anonymousClass1478.LJIJJ()) {
            InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
            if (interfaceC202542146v != null && interfaceC202542146v.LJIIIIZZ()) {
                TV().LLLZZ();
            } else {
                TV().mLoadMoreLayout.LJIIJJI();
            }
            InterfaceC202542146v<?> interfaceC202542146v2 = AnonymousClass1477.l;
            if (interfaceC202542146v2 != null && !interfaceC202542146v2.LIZJ()) {
                this.o.setCanTouch(false);
                return;
            } else {
                this.o.setCanTouch(true);
                return;
            }
        }
        this.o.setCanTouch(true);
        TV().LLLZZ();
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Keva keva = AnonymousClass1474.LIZ;
        String uid = C10W6.LIZJ().getUid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uid);
        sb.append('_');
        sb.append("timeWhenCreateFsRoom");
        String strRelease = StringBuilderCache.release(sb);
        Keva keva2 = AnonymousClass1474.LIZ;
        if (keva2 != null) {
            keva2.storeLong(strRelease, System.currentTimeMillis());
        }
        T t2 = this.r;
        if (t2 != 0) {
            t2.unBindView();
        }
        TV().onDestroyView();
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 == null || !anonymousClass1478.LJ()) {
            C14K1 c14k1 = C14K1.a;
            String str = AnonymousClass1477.b;
            c14k1.getClass();
            AnonymousClass1471.LIZ(c14k1, str);
        }
        EventBusWrapper.unregister(this);
        C147C c147c = AnonymousClass1477.f;
        if (c147c != null) {
            c147c.LJ(this.G);
        }
    }

    @Override // X.InterfaceC202564147r
    public final void LLJLILLLLZIIL(InterfaceC1093990eSw interfaceC1093990eSw) {
        TV().C3 = interfaceC1093990eSw;
    }

    @Override // X.InterfaceC21013084y
    public final void LLZZLLIL(InsertParam<Aweme> insertParam) {
        InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
        if (interfaceC202542146v != null) {
            interfaceC202542146v.LLZZLLIL(insertParam);
        }
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        TV().setUserVisibleHint(z);
    }

    @Override // X.C1B2O
    public final void initArguments(Bundle bundle) {
        super.initArguments(bundle);
        FeedShareFragmentPanel feedShareFragmentPanelTV = TV();
        FeedParam feedParam = new FeedParam();
        feedParam.setEventType(this.d);
        feedShareFragmentPanelTV.setParam(feedParam);
        YV(bundle);
    }

    @Subscribe
    public final void onEvent(C2209551BTa event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null) {
            anonymousClass1478.onEnterCleanModeEvent(!event.LIZ);
        }
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        EventBusWrapper.post(new C1679660thZ(2, TV().getCurrentAweme(), TV()));
        EventBusWrapper.post(new C1384070m0o(2, TV().getCurrentAweme()));
        TV().handlePageStop(z);
    }

    @Subscribe
    public final void onEvent(C1658120t8p event) {
        BizMsgSynchronizer bizMsgSynchronizer;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.E) {
            return;
        }
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        AnonymousClass1477.E = event.LIZ;
        BizMsgSynchronizer bizMsgSynchronizer2 = AnonymousClass1477.f4143m;
        if (bizMsgSynchronizer2 != null) {
            bizMsgSynchronizer2.LJIILJJIL(new C202558147l(Boolean.TRUE, null, null, 6));
        }
        if (event.LIZIZ && (bizMsgSynchronizer = AnonymousClass1477.f4143m) != null) {
            bizMsgSynchronizer.LJ(Boolean.TRUE);
        }
    }

    @Override // X.C140Z
    public final DmtStatusView EV(Context context) {
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        DmtStatusView dmtStatusView = new DmtStatusView(context2);
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 2197);
        FeedNetworkStateManager.LIZ.getClass();
        ACListenerS62S0100000_25 aCListenerS62S0100000_25LJFF = FeedNetworkStateManager.LJFF(aCListenerS40S0100000_2);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        Intrinsics.checkNotNull(aCListenerS62S0100000_25LJFF);
        builder.button(buttonStyle, R.string.__res_0x7f11b495, aCListenerS62S0100000_25LJFF);
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setColorMode(1);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        Context context3 = getContext();
        Intrinsics.checkNotNull(context3);
        dmtStatusView.setUseScreenHeight(context3.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
        dmtStatusView.setForceDarkTheme(Boolean.TRUE);
        return dmtStatusView;
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        if (getUserVisibleHint() && isViewValid()) {
            super.handlePageResume(z);
            EventBusWrapper.post(new C1679660thZ(1, TV().getCurrentAweme(), TV()));
            EventBusWrapper.post(new C1384070m0o(1, TV().getCurrentAweme()));
            if (z) {
                TV().tryResumePlay();
            } else {
                TV().handlePageResume();
            }
            xV();
            IFeedViewHolder viewHolder = getViewHolder();
            if (viewHolder != null) {
                viewHolder.onPanelHandlePageResume();
                Aweme aweme = viewHolder.getAweme();
                if (aweme.isLive() && aweme.isAd()) {
                    viewHolder.onHolderResume(2);
                }
                InterfaceC1668730tPw commerceDelegate = viewHolder.getCommerceDelegate();
                if (commerceDelegate != null) {
                    commerceDelegate.LLLL();
                    commerceDelegate.LLLLII();
                    getChildFragmentManager();
                    viewHolder.getVideoPlayerView();
                    commerceDelegate.LLLLIL();
                }
            }
        }
    }

    @Override // X.InterfaceC202564147r
    public final void t8(Float f) {
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        float speed = 1.0f;
        String string = null;
        View view = null;
        if (AnonymousClass1477.x) {
            float fLIZJ = C10LK.LIZJ(f);
            IPlayerManager iPlayerManager = C1681600tkh.LIZ;
            if (iPlayerManager != null && (iSimPlayerLLIIJLIL = iPlayerManager.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                speed = videoInfoProvider.getSpeed();
            }
            if (Math.abs(fLIZJ - speed) < 0.01f) {
                return;
            }
            IPlayerManager iPlayerManager2 = C1681600tkh.LIZ;
            if (iPlayerManager2 != null) {
                iPlayerManager2.setSpeed(fLIZJ);
            }
            View view2 = this.v;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            } else {
                view = view2;
            }
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.146W
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Boolean boolValueOf;
                    ISimPlayer iSimPlayerLLIIJLIL2;
                    ISimPlayer.IPlayState playState;
                    AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                    IPlayerManager iPlayerManager3 = C1681600tkh.LIZ;
                    if (iPlayerManager3 != null && (iSimPlayerLLIIJLIL2 = iPlayerManager3.LLIIJLIL()) != null && (playState = iSimPlayerLLIIJLIL2.getPlayState()) != null) {
                        boolValueOf = Boolean.valueOf(playState.isPlaying());
                    } else {
                        boolValueOf = null;
                    }
                    BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
                    if (bizMsgSynchronizer != null) {
                        bizMsgSynchronizer.LJIIJ(new C202558147l(boolValueOf, null, null, 6));
                    }
                }
            }, 100L);
            return;
        }
        if (f != null) {
            f.floatValue();
            if (Math.abs(f.floatValue() - 1.0f) < 0.01f) {
                return;
            }
        }
        FragmentActivity activity = getActivity();
        Context context = getContext();
        if (context != null) {
            string = context.getString(R.string.__res_0x7f11340b);
        }
        DmtToast.makeNeutralToast(activity, string).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.146u, X.148S] */
    public void YV(Bundle bundle) {
        int i;
        C147C c147c;
        AnonymousClass1470 anonymousClass1470LIZ = C1300130jpQ.LIZ(this);
        int iIntValue = 0;
        if (bundle != null) {
            i = bundle.getInt("room_type", 6);
        } else {
            i = 0;
        }
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        AnonymousClass1477.d = i;
        anonymousClass1470LIZ.b.observe(this, new AObjectS175S0100000_38(this, 34));
        anonymousClass1470LIZ.c.observe(this, new C05KT(new ALambdaS924S0100000_40(this, 140)));
        this.z = anonymousClass1470LIZ;
        anonymousClass1477.LJIIIIZZ();
        FeedShareCommandViewModel feedShareCommandViewModel = new FeedShareCommandViewModel(this);
        AnonymousClass1477.n = feedShareCommandViewModel;
        this.C = feedShareCommandViewModel;
        FeedShareCommandParams params = AnonymousClass1477.o;
        if (params == null) {
            params = SV();
        }
        Intrinsics.checkNotNullParameter(params, "params");
        feedShareCommandViewModel.d = params;
        AnonymousClass1477.o = params;
        feedShareCommandViewModel.e.observe(this, new AObjectS177S0100000_40(this, 52));
        C1300020jpF c1300020jpF = C1300030jpG.d;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            activity = new FragmentActivity();
        }
        c1300020jpF.getClass();
        C1300030jpG c1300030jpGLIZ = C1300020jpF.LIZ(activity);
        Integer num = this.A;
        if (num != null) {
            iIntValue = num.intValue();
        }
        c1300030jpGLIZ.b = iIntValue;
        this.D = c1300030jpGLIZ;
        if (!isDetached() && isAdded() && (c147c = AnonymousClass1477.f) != null && AnonymousClass1477.b != null) {
            AnonymousClass1477.f = c147c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AnonymousClass1477.LIZLLL());
            sb.append('_');
            sb.append(AnonymousClass1477.b);
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                C147C.h.put(strRelease, new WeakReference<>(c147c));
            }
            ?? r1 = new C148S() { // from class: X.146u
                /* JADX WARN: Removed duplicated region for block: B:210:0x0496  */
                @Override // X.C148S
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJII(com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg r20) {
                    /*
                        Method dump skipped, instructions count: 1276
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C202541146u.LJII(com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg):void");
                }
            };
            this.G = r1;
            C147C c147c2 = AnonymousClass1477.f;
            if (c147c2 != 0) {
                c147c2.LIZJ(-4, r1);
                c147c2.LIZJ(-3, this.G);
                c147c2.LIZJ(-6, this.G);
                c147c2.LIZJ(-7, this.G);
                c147c2.LIZJ(-5, this.G);
                c147c2.LIZJ(-8, this.G);
                c147c2.LIZJ(-9, this.G);
                c147c2.LIZJ(-11, this.G);
                c147c2.LIZJ(6, this.G);
                c147c2.LIZJ(8, this.G);
            }
        }
        AnonymousClass1473 anonymousClass1473 = this.y;
        anonymousClass1473.getClass();
        anonymousClass1473.LIZ = this;
        C1300130jpQ.LIZ(this);
    }

    public void WV(User user, Boolean bool) {
        aW(user);
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        FragmentActivity activity;
        CustomizedUISeekBar customizedUISeekBar;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = this.w;
        if (viewGroup != null && (customizedUISeekBar = (CustomizedUISeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4i__res_0x7f0ac61d)) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4i__res_0x7f0ac61e);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x2x);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            AnonymousClass1473 anonymousClass1473 = this.y;
            C1671620tUb c1671620tUb = new C1671620tUb(customizedUISeekBar, (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (RoundImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            FeedShareFragmentPanel feedShareFragmentPanelTV = TV();
            anonymousClass1473.getClass();
            C1681580tkf c1681580tkf = new C1681580tkf(c1671620tUb, feedShareFragmentPanelTV);
            anonymousClass1473.LIZIZ = c1681580tkf;
            Fragment fragment = anonymousClass1473.LIZ;
            if (fragment != null) {
                fragment.getLifecycle().addObserver(c1681580tkf);
                c1681580tkf.C3 = C1300130jpQ.LIZ(fragment);
                c1681580tkf.LJJJJ();
            }
        }
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        IPlayerManager iPlayerManager = C1681600tkh.LIZ;
        if (iPlayerManager != null && (activity = getActivity()) != null) {
            FeedSharePlayerViewModel.Companion.getClass();
            FeedSharePlayerViewModel.Companion.LIZIZ(activity).bl1(iPlayerManager);
        }
        TV().onViewCreated(view, bundle);
        TV().LLLLLLZ(this);
        TV().setCheckLoadMoreListener(this);
        TV().setDeleteItemListener(this);
        TV().setInsertItemListener(this);
        this.o.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.146s
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() throws Resources.NotFoundException {
                Window window;
                C202556147j c202550147d;
                FragmentActivity activity2 = this.a.getActivity();
                if (activity2 != null && (window = activity2.getWindow()) != null) {
                    FeedShareFragment feedShareFragment = this.a;
                    InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
                    if (interfaceC202542146v != null && !interfaceC202542146v.LIZJ()) {
                        feedShareFragment.s.setRefreshing(false);
                        feedShareFragment.o.setCanTouch(false);
                        return;
                    }
                    AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
                    if (anonymousClass1478 != null && !anonymousClass1478.LJIIZILJ()) {
                        feedShareFragment.s.setRefreshing(false);
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getResources(), R.color.ConstBGInverse);
                    if (!NetworkUtils.isNetworkAvailable(feedShareFragment.getActivity())) {
                        DmtToast.makeNeutralToast(feedShareFragment.getActivity(), R.string.network_unavailable).show();
                        feedShareFragment.s.setRefreshing(false);
                        return;
                    }
                    if (C147H.LIZ.LLLIIIIL(AnonymousClass1477.d)) {
                        c202550147d = new C202557147k();
                    } else {
                        c202550147d = new C202550147d();
                    }
                    c202550147d.LIZ = 1;
                    InterfaceC202542146v<?> interfaceC202542146v2 = AnonymousClass1477.l;
                    if (interfaceC202542146v2 != null) {
                        interfaceC202542146v2.LJIIIZ(1, c202550147d, true);
                    }
                }
            }
        });
        TV().addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0uGy
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageSelected position: ");
                sb.append(i);
                C147P.LIZ("FeedShareFragment", StringBuilderCache.release(sb));
            }
        });
        FragmentActivity activity2 = getActivity();
        List<Aweme> items = null;
        if (activity2 != null) {
            this.o.setCanTouch(true);
            C1681580tkf c1681580tkf2 = this.y.LIZIZ;
            if (c1681580tkf2 != null) {
                c1681580tkf2.LJJJJ();
            }
            AbstractC21647719h2.w.getClass();
            this.x = C565630M0g.LIZ(activity2);
            if (AnonymousClass1477.d == 10) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                FragmentActivity activity3 = getActivity();
                Intrinsics.checkNotNull(activity3);
                C2209381BSj c2209381BSj = C2209211BRs.LIZ(activity3).g;
                c2209381BSj.LIZ("page_root");
                c2209381BSj.LIZIZ(-1, "page_root", "page_feed", true, true);
                c2209381BSj.LIZLLL(this, "page_feed");
            }
            AbstractC21647719h2 abstractC21647719h2 = this.x;
            if (abstractC21647719h2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mScrollSwitchStateManager");
                abstractC21647719h2 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FeedShareFragment_onViewCreated_");
            sb.append(activity2.getClass().getSimpleName());
            abstractC21647719h2.Il1("page_feed", new TabRouteConfig("fragment_create", "fragment_create", StringBuilderCache.release(sb), 0));
            C0M4G.LIZ(activity2).Zk1(this.d);
        }
        IPlayerManager iPlayerManager2 = C1681600tkh.LIZ;
        if (iPlayerManager2 != null) {
            AnonymousClass1473 anonymousClass14732 = this.y;
            anonymousClass14732.getClass();
            C1681580tkf c1681580tkf3 = anonymousClass14732.LIZIZ;
            if (c1681580tkf3 != null) {
                c1681580tkf3.y1 = iPlayerManager2;
            }
        }
        setUserVisibleHint(true);
        TV().u2 = new ALambdaS924S0100000_40(this, 141);
        if (this.B) {
            InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
            if (interfaceC202542146v instanceof AbstractC202569147w) {
                Intrinsics.checkNotNull(interfaceC202542146v, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedliveshare.operators.HostFeedOperatorBase<*, *>");
                ((AbstractC202569147w) interfaceC202542146v).LIZ.LIZJ = null;
            }
        }
        InterfaceC202542146v<?> interfaceC202542146v2 = AnonymousClass1477.l;
        if (interfaceC202542146v2 != null) {
            interfaceC202542146v2.LIZLLL(TV(), true ^ this.B);
        }
        if (this.B) {
            InterfaceC202542146v<?> interfaceC202542146v3 = AnonymousClass1477.l;
            if (interfaceC202542146v3 instanceof AbstractC202569147w) {
                Intrinsics.checkNotNull(interfaceC202542146v3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedliveshare.operators.HostFeedOperatorBase<*, *>");
                if (((AbstractC202569147w) interfaceC202542146v3).LIZ.LIZ != AwemeListPanelParams.ShareFeedStreamType.RECOMMEND) {
                    FeedShareFragmentPanel feedShareFragmentPanelTV2 = TV();
                    InterfaceC202542146v<?> interfaceC202542146v4 = AnonymousClass1477.l;
                    if (interfaceC202542146v4 != null) {
                        items = interfaceC202542146v4.getItems();
                    }
                    feedShareFragmentPanelTV2.onRefreshResult(items, false);
                }
            }
        }
        if (AnonymousClass1477.z != 0) {
            FeedShareFragmentPanel feedShareFragmentPanelTV3 = TV();
            int i = AnonymousClass1477.z;
            feedShareFragmentPanelTV3.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("syncPlayPos position: ");
            sb2.append(i);
            C147P.LIZ("FeedSharePanel", StringBuilderCache.release(sb2));
            VerticalViewPager verticalViewPager = feedShareFragmentPanelTV3.mViewPager;
            if (verticalViewPager != null) {
                verticalViewPager.LJJIL(i, false);
            }
        }
        cW();
        CleanModeExecutor.INSTANCE.observeNonHolderClean(this, this.d, new AObjectS177S0100000_40(this, 53));
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewParent parent;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d128b, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewGroup != null) {
            parent = viewGroup.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) parent;
        } else {
            viewGroup2 = null;
        }
        if (viewGroup2 == null) {
            View view = this.v;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                return null;
            }
            return view;
        }
        this.w = viewGroup2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d338a, viewGroup2, true);
        EventBusWrapper.register(this);
        View view2 = this.v;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            return null;
        }
        return view2;
    }

    public final void RV(String insertAid, int i, int i2, Aweme aweme) {
        Intrinsics.checkNotNullParameter(insertAid, "insertAid");
        if (aweme == null) {
            FeedShareCommandViewModel feedShareCommandViewModel = this.C;
            if (feedShareCommandViewModel != null) {
                feedShareCommandViewModel.al1(new FeedShareAwemeSimpleInfo(Long.valueOf(Long.parseLong(insertAid)), i), UV(), new ALambdaS28S1101000_40(this, i2, insertAid, 0));
                return;
            }
            return;
        }
        TV().insertItem(aweme, i2);
        FeedShareFragmentPanel feedShareFragmentPanelTV = TV();
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        feedShareFragmentPanelTV.LLZLLIL(aid);
    }

    public final void ZV(String fromAwemeId, Aweme aweme, String toAwemeId, int i, int i2) {
        Intrinsics.checkNotNullParameter(fromAwemeId, "fromAwemeId");
        Intrinsics.checkNotNullParameter(toAwemeId, "toAwemeId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position: ");
        sb.append(i);
        sb.append(", fromAwemeId: ");
        sb.append(fromAwemeId);
        sb.append(", toAwemeId: ");
        sb.append(toAwemeId);
        C147P.LIZ("FeedShareFragment replaceAweme", StringBuilderCache.release(sb));
        if (aweme == null) {
            FeedShareCommandViewModel feedShareCommandViewModel = this.C;
            if (feedShareCommandViewModel != null) {
                feedShareCommandViewModel.al1(new FeedShareAwemeSimpleInfo(Long.valueOf(Long.parseLong(toAwemeId)), i2), UV(), new ALambdaS53S0001000_40(i, 1));
                return;
            }
            return;
        }
        InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
        if (interfaceC202542146v != null) {
            interfaceC202542146v.LJIIJ(i, aweme);
        }
        BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
        if (bizMsgSynchronizer == null) {
            return;
        }
        bizMsgSynchronizer.LJIIJ(new C202558147l(Boolean.TRUE, null, null, 6));
    }
}
