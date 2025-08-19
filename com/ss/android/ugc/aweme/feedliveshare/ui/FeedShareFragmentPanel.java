package com.ss.android.ugc.aweme.feedliveshare.ui;

import X.AbstractC21647719h2;
import X.AnonymousClass1470;
import X.AnonymousClass1477;
import X.AnonymousClass1478;
import X.AnonymousClass1487;
import X.C0G67;
import X.C1024360ced;
import X.C10LK;
import X.C10W6;
import X.C1231970i3U;
import X.C1300130jpQ;
import X.C1351460lAD;
import X.C147P;
import X.C147Q;
import X.C147T;
import X.C148Y;
import X.C14BS;
import X.C14GN;
import X.C1654410t2q;
import X.C1682060tlR;
import X.C1EY0;
import X.C202483144o;
import X.C202558147l;
import X.C202567147u;
import X.C2026907q4;
import X.C20991084c;
import X.C21621719cq;
import X.C21629419e5;
import X.C565630M0g;
import X.C871930Y2i;
import X.C903420ZPl;
import X.C927620a8b;
import X.C928050a9I;
import X.InterfaceC1091230eOU;
import X.InterfaceC1093990eSw;
import X.InterfaceC1277160jEN;
import X.InterfaceC1659530tB6;
import X.InterfaceC1817030xH8;
import X.InterfaceC202542146v;
import X.InterfaceC202564147r;
import X.InterfaceC202594148v;
import X.InterfaceC21587719Ts;
import X.InterfaceC2238708j8;
import X.InterfaceC2287261EXx;
import X.InterfaceC928600aAB;
import X.RunnableC1354470lF4;
import Y.ADListenerS713S0100000_29;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.event.RefreshFragmentType;
import com.ss.android.ugc.aweme.feed.experiments.LiveShareVoipBugfix;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.PageDataParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IFsMonitorService;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.feedliveshare.model.FirstInsertAwemeEvent;
import com.ss.android.ugc.aweme.feedliveshare.sync.notifier.OperatorSyncNotifier;
import com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareKevaHelper;
import com.ss.android.ugc.aweme.feedliveshare.viewmodel.FeedShareCommandViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS483S0000000_22;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public class FeedShareFragmentPanel extends C1231970i3U implements C0G67, InterfaceC202594148v, InterfaceC2287261EXx, C1EY0 {
    public boolean C2;
    public InterfaceC1093990eSw C3;
    public C21629419e5 G2;
    public int G3;
    public boolean H2;
    public final C148Y P2;
    public final Function0<Unit> T2;
    public InterfaceC1091230eOU V2;
    public InterfaceC1817030xH8 b2;
    public Aweme g2;
    public Dialog o3;
    public boolean p2;
    public Function1<? super Boolean, Unit> u2;
    public String v2;
    public AnonymousClass1470 x2;
    public FeedShareCommandViewModel y2;

    @Override // X.C1EY0
    public final void LJLILLLLZI(int i) {
    }

    @Override // X.C1231970i3U
    public final boolean LLLIIIL() {
        return false;
    }

    public void LLLZZIL(Aweme aweme) {
    }

    public void LLZ() {
    }

    public void LLZILL() {
    }

    @Override // X.InterfaceC2287261EXx
    public final /* synthetic */ void RR() {
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isUnderMainTab() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean observePlayStateChangeByUser() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onCurrentPageDataChanged() {
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final /* synthetic */ void onPageSelected(int i) {
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onResume() {
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void pausePlayOnEarphoneUnplug() {
        super.pausePlayOnEarphoneUnplug();
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean checkIfShouldNotResumePlay() {
        if (this.p2) {
            this.mStoryFeedViewModel.UJ0(true);
            return true;
        }
        return super.checkIfShouldNotResumePlay();
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean interceptDiggAnim() {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        return C14BS.LIZIZ.LJII().LLLFFI(AnonymousClass1477.d);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void showIvWhenPause() {
        if (!C10LK.LJI(getCurrentAweme())) {
            super.showIvWhenPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void showIvWhenPlay() {
        if (!C10LK.LJI(getCurrentAweme())) {
            super.showIvWhenPlay();
        }
    }

    public final void LLLZZ() {
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.mRefreshLayout;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setRefreshing(false);
        }
        LoadMoreFrameLayout loadMoreLayout = getLoadMoreLayout();
        if (loadMoreLayout != null) {
            loadMoreLayout.LJIIIZ();
        }
    }

    public final void LLZL() {
        DmtStatusView statusViewSafely = getStatusViewSafely(true);
        TimonTransmit.android_view_View_removeCallbacks(statusViewSafely, new RunnableC1354470lF4(this.T2));
        if (statusViewSafely != null) {
            statusViewSafely.setVisibility(8);
            statusViewSafely.reset();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void pauseCurrentPlayerWithListener() {
        pausePlayerWithListener();
        if (!((Boolean) LiveShareVoipBugfix.LIZ.getValue()).booleanValue()) {
            C927620a8b.LIZ().LIZJ();
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onDestroy() {
        BizMsgSynchronizer bizMsgSynchronizer;
        super.onDestroy();
        this.G2 = null;
        BusinessComponentServiceUtils.getAppStateReporter().LIZ(this.P2);
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if ((anonymousClass1478 == null || !anonymousClass1478.LJ()) && (bizMsgSynchronizer = AnonymousClass1477.f4143m) != null) {
            bizMsgSynchronizer.LJIIJJI();
        }
        this.y2 = null;
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void showLoading() throws Resources.NotFoundException {
        int dimensionPixelSize;
        this.P0 = false;
        Context context = getContext();
        if (context != null) {
            DmtStatusView statusViewSafely = getStatusViewSafely(true);
            if (C903420ZPl.LIZ(getActivity())) {
                dimensionPixelSize = ScreenUtils.getScreenHeight(context) - ScreenUtils.getScreenWidth(context);
            } else {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c);
            }
            if (statusViewSafely != null) {
                statusViewSafely.setUseScreenHeight(dimensionPixelSize);
            }
        }
        super.showLoading();
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onStop() {
        String simpleName;
        super.onStop();
        C21629419e5 c21629419e5 = this.G2;
        if (c21629419e5 != null && c21629419e5.LIZ == 44) {
            Activity activityLIZIZ = ActivityUtil.INSTANCE.LIZIZ();
            if (activityLIZIZ != null) {
                simpleName = activityLIZIZ.getClass().getSimpleName();
            } else {
                simpleName = null;
            }
            if (!Intrinsics.areEqual(simpleName, "BulletContainerActivity") && !AppMonitor.INSTANCE.isAppBackground()) {
                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
                if (anonymousClass1478 != null && anonymousClass1478.LJ()) {
                    return;
                }
                super.handleVideoEvent(c21629419e5);
            }
        }
    }

    public final void LLZLI() {
        final Context context = getContext();
        if (!FeedShareKevaHelper.LIZ().getBoolean("key_swap_up_once", true) || IPadCommonServiceDelegate.INSTANCE.isPad() || this.mDialogShowingManager.isSwipeUpGuideShowing(true)) {
            return;
        }
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null && !anonymousClass1478.LJIIZILJ()) {
            return;
        }
        InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
        if ((interfaceC202542146v != null && !interfaceC202542146v.LJIIIIZZ()) || !(!C10LK.LJI(getCurrentAweme())) || context == null) {
            return;
        }
        if (!this.mDialogShowingManager.isSharePanelShowing(true) && !this.mDialogShowingManager.isCommentPanelShowing(true) && !this.mDialogShowingManager.isLoginPanelShowing(true)) {
            FeedShareKevaHelper.LIZ().storeBoolean("key_swap_up_once", false);
            showStrengthenGuideInternal(7);
            setSwipeUpGuideText(context.getString(R.string.__res_0x7f11340c));
            return;
        }
        this.mDialogShowingManager.addOnLoginPanelShowingListener(new DialogShowingManager.OnGuideShowingListener() { // from class: X.147m
            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideShow() {
            }

            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideHide() {
                FeedShareKevaHelper.LIZ().storeBoolean("key_swap_up_once", false);
                this.a.showStrengthenGuideInternal(7);
                this.a.setSwipeUpGuideText(context.getString(R.string.__res_0x7f11340c));
            }
        });
    }

    public final void LLZLL() {
        String aid;
        String aid2;
        List<Aweme> listLJJJLIIL;
        if (!AnonymousClass1477.a.LJII()) {
            return;
        }
        Aweme aweme = this.g2;
        String desc = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(aid, this.v2) || this.v2 == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("出现了客态瞬时不一致:客态「");
        Aweme aweme2 = this.g2;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        sb.append(aid2);
        sb.append('\n');
        Aweme aweme3 = this.g2;
        if (aweme3 != null) {
            desc = aweme3.getDesc();
        }
        sb.append(desc);
        sb.append("」\n主态：");
        sb.append(this.v2);
        IMLog.i("MsgLogger", sb.toString());
        try {
            AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
            if (abstractFeedAdapter != null && (listLJJJLIIL = abstractFeedAdapter.LJJJLIIL()) != null) {
                int i = 0;
                for (Object obj : listLJJJLIIL) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (TextUtils.equals(this.v2, ((Aweme) obj).getAid())) {
                        VerticalViewPager verticalViewPager = this.mViewPager;
                        if (verticalViewPager != null) {
                            verticalViewPager.LJJIL(i, false);
                        }
                        IMLog.i("MsgLogger", "thread：" + ThreadMethodProxy.currentThread() + " mViewPager?.setCurrentItem：" + i);
                        return;
                    }
                    i = i2;
                }
            }
            IMLog.e("MsgLogger", "no findIdx!");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.ui.fee299", "syplpos1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("MsgLogger", "e:" + e.getMessage());
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageSelected() {
        Integer numValueOf;
        IBaseStreamUrl streamUrl;
        IStreamUrlExtra extra;
        IBaseStreamUrl streamUrl2;
        IStreamUrlExtra extra2;
        int i = this.G3;
        if (i == 0) {
            return;
        }
        Integer numValueOf2 = null;
        if ((i & 4) != 4 && (i & 1) == 1) {
            AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
            BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
            if (bizMsgSynchronizer != null) {
                bizMsgSynchronizer.LJIIJ(new C202558147l(null, Boolean.TRUE, null, 5));
            }
            if (anonymousClass1477.LJII()) {
                LLZILL();
            }
        }
        this.G3 |= 4;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            IRoom liveRoom = currentAweme.getLiveRoom();
            if (liveRoom != null && (streamUrl2 = liveRoom.getStreamUrl()) != null && (extra2 = streamUrl2.getExtra()) != null) {
                numValueOf = Integer.valueOf((int) extra2.getWidthFlex());
            } else {
                numValueOf = null;
                if (currentAweme == null) {
                    return;
                }
            }
            IRoom liveRoom2 = currentAweme.getLiveRoom();
            if (liveRoom2 != null && (streamUrl = liveRoom2.getStreamUrl()) != null && (extra = streamUrl.getExtra()) != null) {
                numValueOf2 = Integer.valueOf((int) extra.getHeightFlex());
            }
            if (currentAweme.isLive()) {
                if (numValueOf != null && numValueOf2 != null) {
                    AnonymousClass1477 anonymousClass14772 = AnonymousClass1477.a;
                    AnonymousClass1477.A = C202483144o.LIZ(numValueOf.intValue(), numValueOf2.intValue());
                    return;
                } else if (currentAweme == null) {
                    return;
                }
            }
            Video video = currentAweme.getVideo();
            if (video == null) {
                return;
            }
            AnonymousClass1477 anonymousClass14773 = AnonymousClass1477.a;
            AnonymousClass1477.A = C202483144o.LIZ(video.getWidth(), video.getHeight());
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void invokeSelectCallback(int i) {
        super.invokeSelectCallback(i);
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageSelectVisible(Aweme aweme) {
        super.onPageSelectVisible(aweme);
        LLLZLZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onStoryPageSelectVisible(Aweme aweme) {
        super.onStoryPageSelectVisible(aweme);
        LLLZLZ(aweme);
    }

    @Override // X.C0G67
    public final void LJJJJL(PageDataParam pageDataParam) {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
        if (bizMsgSynchronizer != null) {
            bizMsgSynchronizer.LJIILIIL(pageDataParam);
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void handleVideoEvent(C21629419e5 c21629419e5) {
        this.G2 = c21629419e5;
        if (c21629419e5 != null && c21629419e5.LIZ != 44) {
            super.handleVideoEvent(c21629419e5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.148Y] */
    public FeedShareFragmentPanel(FeedParam param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        this.H2 = true;
        this.P2 = new InterfaceC1277160jEN() { // from class: X.148Y
            @Override // X.InterfaceC1277160jEN
            public final void onMainActivityResumed() {
            }

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterBackGround() {
                this.a.getClass();
            }

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterForeground() {
                this.a.getClass();
            }
        };
        this.T2 = new ALambdaS871S0100000_40(this, 155);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void simplePlayStateChangeByUser(boolean z) {
        BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
        if (bizMsgSynchronizer != null) {
            bizMsgSynchronizer.LJIIJ(new C202558147l(Boolean.valueOf(z), null, null, 6));
        }
    }

    public final void LLLZLZ(Aweme aweme) {
        String aid;
        if (C21621719cq.LJJIFFI(aweme)) {
            Aweme aweme2 = this.g2;
            String aid2 = null;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            if (!TextUtils.equals(aid, aid2)) {
                this.g2 = aweme;
                InterfaceC1817030xH8 interfaceC1817030xH8 = this.b2;
                if (interfaceC1817030xH8 != null) {
                    interfaceC1817030xH8.LIZ(new C20991084c("on_play_next_video", aweme));
                }
                LLLZZIL(this.g2);
            }
        }
    }

    @Subscribe
    public final void handleLiveVideoEvent(C928050a9I event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == 0) {
            if (C21621719cq.LJJIFFI(this.g2)) {
                LLZ();
            }
            BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
            if (bizMsgSynchronizer != null && (bizMsgSynchronizer.LIZIZ instanceof OperatorSyncNotifier)) {
                bizMsgSynchronizer.LJIILJJIL(new C202558147l(Boolean.TRUE, null, null, 6));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPageScrollStateChanged(int i) {
        AnonymousClass1470 anonymousClass1470;
        AnonymousClass1470 anonymousClass14702;
        super.onPageScrollStateChanged(i);
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    int i2 = this.G3;
                    if ((i2 & 1) == 1 && (i2 & 2) != 2 && (anonymousClass14702 = this.x2) != null) {
                        AnonymousClass1470.Yk1(anonymousClass14702, 2, 2);
                    }
                    this.G3 |= 2;
                    return;
                }
                return;
            }
            if (this.G3 == 0 && (anonymousClass1470 = this.x2) != null) {
                AnonymousClass1470.Yk1(anonymousClass1470, 2, 1);
            }
            this.G3 |= 1;
            return;
        }
        this.G3 = 0;
    }

    @Override // X.C1231970i3U
    public final void LLLLJ(DeleteAwemeEvent deleteAwemeEvent) {
        String aid;
        Aweme aweme;
        String aid2 = null;
        if (deleteAwemeEvent != null && (aweme = deleteAwemeEvent.LIZ) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = this.g2;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        if (Intrinsics.areEqual(aid, aid2)) {
            if (getAdapter().getCount() - 1 == getViewPager().getCurrentItem()) {
                this.mLoadMoreLayout.LJFF();
                return;
            }
            getViewPager().LJJIL(getViewPager().getCurrentItem() + 1, false);
            C147Q.LJ(C147Q.LIZIZ());
            BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
            if (bizMsgSynchronizer == null) {
                return;
            }
            bizMsgSynchronizer.LJ(Boolean.TRUE);
        }
    }

    public final void LLZLLIL(String aid) {
        String aid2;
        List<Aweme> listLJJJLIIL;
        VerticalViewPager verticalViewPager;
        Intrinsics.checkNotNullParameter(aid, "aid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPlaySupposeAid, aid = ");
        sb.append(aid);
        C147P.LIZLLL(StringBuilderCache.release(sb));
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid2 = currentAweme.getAid();
        } else {
            aid2 = null;
        }
        if (TextUtils.equals(aid, aid2)) {
            return;
        }
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (abstractFeedAdapter != null && (listLJJJLIIL = abstractFeedAdapter.LJJJLIIL()) != null) {
            int i = 0;
            for (Object obj : listLJJJLIIL) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (TextUtils.equals(aid, ((Aweme) obj).getAid()) && (verticalViewPager = this.mViewPager) != null) {
                    verticalViewPager.LJJIL(i, false);
                }
                i = i2;
            }
        }
        BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
        if (bizMsgSynchronizer != null) {
            bizMsgSynchronizer.LJIIJ(new C202558147l(Boolean.TRUE, null, null, 6));
        }
    }

    @Override // X.C1231970i3U
    @Subscribe
    public void onDislikeAwemeEvent(C1351460lAD event) {
        String string;
        FeedLiveShareParams feedLiveShareParamsNT;
        String aid;
        Integer numValueOf;
        String enterFrom;
        String watchType;
        String roomId;
        String anchorId;
        String coPlayOperateUser;
        String coPlayUserType;
        String privacyStatus;
        User author;
        InterfaceC202564147r interfaceC202564147r;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onDislikeAwemeEvent(event);
        Aweme currentAweme = getCurrentAweme();
        if (getActivity() != null && event.LJ == getActivity().hashCode() && !C2026907q4.LIZIZ(currentAweme)) {
            if (currentAweme != null && currentAweme.isPaidLiveVideo()) {
                return;
            }
            if (!PadLongPressSpeedExperiment.LIZ().LJ() && C903420ZPl.LIZ(getActivity())) {
                return;
            }
            boolean z = event.LIZ;
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c565630M0g.getClass();
            C565630M0g.LIZ((FragmentActivity) activity).Ol1("FeedShareFragmentPanel#onDislikeAwemeEvent", !z);
            if (event.LJFF == 0 && z) {
                LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
                builder.LIZJ(getCurrentAweme());
                builder.LJII(getEventType());
                builder.LJJLIIIJL(getPreviousPage());
                builder.LJJLIIIJJI(AFLambdaS483S0000000_22.get$arr$(17));
                String str = "";
                if (getArguments() == null) {
                    string = "";
                } else {
                    string = getArguments().getString(Scene.SCENE_SERVICE, "");
                }
                builder.LJJLIIIJLJLI(string);
                builder.LIZIZ(event.LJIIL);
                LongPressDialogConfig longPressDialogConfig = new LongPressDialogConfig(builder);
                ADListenerS713S0100000_29 aDListenerS713S0100000_29 = new ADListenerS713S0100000_29(this, 6);
                Fragment fragment = getFragment();
                LongPressPanelParams.Companion.StyleMode styleMode = LongPressPanelParams.b1;
                String uid = null;
                LongPressPanelParams longPressPanelParamsLIZ = LongPressPanelParams.Companion.LIZ(longPressDialogConfig, null);
                longPressPanelParamsLIZ.l = aDListenerS713S0100000_29;
                longPressPanelParamsLIZ.f9893m = new ALambdaS924S0100000_40(this, 142);
                if (!LongPressPanelLauncher.launch(fragment, longPressPanelParamsLIZ, (InterfaceC2238708j8<C21629419e5>) null)) {
                    Dialog dialogNewOptionsDialog = BusinessComponentServiceUtils.newOptionsDialog(getContext(), longPressDialogConfig);
                    this.o3 = dialogNewOptionsDialog;
                    if (dialogNewOptionsDialog != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogNewOptionsDialog, aDListenerS713S0100000_29);
                    }
                    Dialog dialog = this.o3;
                    if (dialog != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
                    }
                }
                ActivityResultCaller fragment2 = getFragment();
                if ((fragment2 instanceof InterfaceC202564147r) && (interfaceC202564147r = (InterfaceC202564147r) fragment2) != null) {
                    feedLiveShareParamsNT = interfaceC202564147r.NT();
                } else {
                    feedLiveShareParamsNT = null;
                }
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                if (currentAweme == null || (aid = currentAweme.getAid()) == null) {
                    aid = "";
                }
                eventMapBuilder.appendParam("group_id", aid);
                if (currentAweme != null) {
                    numValueOf = Integer.valueOf(currentAweme.getAwemeType());
                } else {
                    numValueOf = null;
                }
                eventMapBuilder.appendParam("aweme_type", numValueOf);
                if (feedLiveShareParamsNT != null) {
                    enterFrom = feedLiveShareParamsNT.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                eventMapBuilder.appendParam("enter_from", enterFrom);
                if (currentAweme != null && (author = currentAweme.getAuthor()) != null) {
                    uid = author.getUid();
                }
                eventMapBuilder.appendParam("author_id", uid);
                if (feedLiveShareParamsNT == null || (watchType = feedLiveShareParamsNT.getWatchType()) == null) {
                    watchType = "";
                }
                eventMapBuilder.appendParam("watch_type", watchType);
                if (feedLiveShareParamsNT == null || (roomId = feedLiveShareParamsNT.getRoomId()) == null) {
                    roomId = "";
                }
                eventMapBuilder.appendParam("co_play_room_id", roomId);
                if (feedLiveShareParamsNT == null || (anchorId = feedLiveShareParamsNT.getAnchorId()) == null) {
                    anchorId = "";
                }
                eventMapBuilder.appendParam("co_play_anchor_id", anchorId);
                if (feedLiveShareParamsNT == null || (coPlayOperateUser = feedLiveShareParamsNT.getCoPlayOperateUser()) == null) {
                    coPlayOperateUser = "";
                }
                eventMapBuilder.appendParam("co_play_operate_user", coPlayOperateUser);
                if (feedLiveShareParamsNT == null || (coPlayUserType = feedLiveShareParamsNT.getCoPlayUserType()) == null) {
                    coPlayUserType = "";
                }
                eventMapBuilder.appendParam("co_play_user_type", coPlayUserType);
                if (feedLiveShareParamsNT != null && (privacyStatus = feedLiveShareParamsNT.getPrivacyStatus()) != null) {
                    str = privacyStatus;
                }
                eventMapBuilder.appendParam("co_play_privacy_status", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_trans_layer", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "clickTransLayer", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feedliveshare/model/FeedLiveShareParams;)V", "0");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FeedShareFragmentPanel event:enterFrom = ");
            sb.append(event.LIZIZ);
            sb.append(" isEnter = ");
            sb.append(event.LIZ);
            sb.append(" type = ");
            sb.append(event.LJFF);
            CrashlyticsWrapper.log(4, "DislikeAwemeEvent", StringBuilderCache.release(sb));
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public void onVideoPlayerEvent(C871930Y2i c871930Y2i) throws JSONException {
        Aweme originalAweme;
        Integer numValueOf;
        String aid;
        String aid2;
        Integer numValueOf2;
        String aid3;
        InterfaceC1817030xH8 interfaceC1817030xH8;
        super.onVideoPlayerEvent(c871930Y2i);
        IFeedViewHolder curFeedViewHolder = getCurFeedViewHolder();
        String roomId = null;
        Integer numValueOf3 = null;
        if (curFeedViewHolder != null) {
            originalAweme = curFeedViewHolder.getOriginalAweme();
        } else {
            originalAweme = null;
        }
        this.g2 = originalAweme;
        if (c871930Y2i != null && (numValueOf = Integer.valueOf(c871930Y2i.LIZJ)) != null) {
            if (numValueOf.intValue() == 2) {
                if (!C147P.c) {
                    C147P.h = SystemClock.elapsedRealtime();
                }
                LLZLI();
                return;
            }
            if (numValueOf.intValue() == 0) {
                LLZLI();
                return;
            }
            if (numValueOf.intValue() == 4) {
                if (TextUtils.isEmpty(c871930Y2i.LJFF)) {
                    return;
                }
                Aweme aweme = this.g2;
                if (aweme != null) {
                    aid3 = aweme.getAid();
                } else {
                    aid3 = null;
                }
                if (!TextUtils.equals(aid3, c871930Y2i.LJFF) || (interfaceC1817030xH8 = this.b2) == null) {
                    return;
                }
                interfaceC1817030xH8.LIZ(new C20991084c("on_pause_play", null));
                return;
            }
            if (numValueOf.intValue() == 3) {
                InterfaceC1817030xH8 interfaceC1817030xH82 = this.b2;
                if (interfaceC1817030xH82 == null) {
                    return;
                }
                interfaceC1817030xH82.LIZ(new C20991084c("on_resume_play", null));
                return;
            }
            if (numValueOf.intValue() == 7) {
                InterfaceC1817030xH8 interfaceC1817030xH83 = this.b2;
                if (interfaceC1817030xH83 != null) {
                    interfaceC1817030xH83.LIZ(new C20991084c("on_play_complete", null));
                }
                Aweme currentAweme = getCurrentAweme();
                if (currentAweme != null) {
                    aid2 = currentAweme.getAid();
                } else {
                    aid2 = null;
                }
                if (!TextUtils.equals(aid2, c871930Y2i.LJFF)) {
                    return;
                }
                Aweme currentAweme2 = getCurrentAweme();
                if (currentAweme2 != null) {
                    numValueOf2 = Integer.valueOf(currentAweme2.getAwemeType());
                } else {
                    numValueOf2 = null;
                }
                if (!C10LK.LJII(numValueOf2)) {
                    return;
                }
                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                String str = c871930Y2i.LJFF;
                Aweme currentAweme3 = getCurrentAweme();
                if (currentAweme3 != null) {
                    numValueOf3 = Integer.valueOf(currentAweme3.getAwemeType());
                }
                AnonymousClass1477.LJIILJJIL(0, numValueOf3, str);
                return;
            }
            if (numValueOf.intValue() != 5) {
                return;
            }
            if (C21621719cq.LJJIFFI(this.g2)) {
                InterfaceC1817030xH8 interfaceC1817030xH84 = this.b2;
                if (interfaceC1817030xH84 != null) {
                    interfaceC1817030xH84.LIZ(new C20991084c("on_render_first_frame", this.g2));
                }
                Aweme aweme2 = this.g2;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
                if (anonymousClass1478 != null) {
                    roomId = anonymousClass1478.getRoomId();
                }
                Fragment fragment = getFragment();
                Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
                C147T c147t = new C147T();
                c147t.LIZIZ(fragment);
                c147t.LIZJ("fs_video_play_first_frame");
                c147t.LIZ("play", "event_type");
                c147t.LIZ("audio_pointer", "event_module");
                c147t.LIZ(C10W6.LIZJ().getUid(), "user_id");
                c147t.LIZ(roomId, "room_id");
                c147t.LIZ(aid, "cur_aid");
                IFsMonitorService iFsMonitorServiceLJI = FeedLiveShareServiceImpl.LJIIL().LJI();
                if (iFsMonitorServiceLJI != null) {
                    iFsMonitorServiceLJI.monitor(c147t);
                }
                Intrinsics.checkNotNullExpressionValue(getFragment(), "getFragment(...)");
                if (!C147P.c) {
                    C147P.c = true;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    long j = jElapsedRealtime - C147P.b;
                    String strLIZ = C202567147u.LIZ(AnonymousClass1477.d);
                    long jMax = Math.max(C147P.e - C147P.d, 0L);
                    long jMax2 = Math.max(C147P.g - C147P.f, 0L);
                    long jMax3 = Math.max(jElapsedRealtime - C147P.h, 0L);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("co_play_type", strLIZ);
                    eventMapBuilderNewBuilder.appendParam("start_co_play_duration", j);
                    eventMapBuilderNewBuilder.appendParam("first_video_first_frame_duration", jMax3);
                    eventMapBuilderNewBuilder.appendParam("apply_duration", jMax);
                    eventMapBuilderNewBuilder.appendParam("data_fetch_duration", jMax2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("co_play_quality", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.util.FeedShareLog", "com.ss.android.ugc.aweme.feedliveshare.util.FeedShareLog", "fsFirstFrame", "(Landroidx/fragment/app/Fragment;)V", "0");
                }
            }
            LLZLI();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void onPerformBigDiggViewClick(MotionEvent motionEvent, Aweme aweme) {
        super.onPerformBigDiggViewClick(motionEvent, aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handleMaskLayer(boolean z, boolean z2) {
        super.handleMaskLayer(z, z2);
        Function1<? super Boolean, Unit> function1 = this.u2;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final void handlePageChange(Aweme aweme, int i) {
        super.handlePageChange(aweme, i);
        if (aweme != null && !aweme.isCanPlay() && aweme.getVideo() == null && AnonymousClass1477.a.LJII() && AnonymousClass1477.d != 10 && getContext() != null) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f11302b).show();
        }
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xr/innerpush/fs, onLoadMoreResult ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.i(StringBuilderCache.release(sb));
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        AnonymousClass1477.LIZJ(list);
        super.onLoadMoreResult(list, z);
        IMLog.i("MsgLogger", "onLoadMoreResult:syncPlayPos");
        LLZLL();
        if (this.mAdapter.getItems().size() > 0 || (list != null && !list.isEmpty())) {
            LLZL();
        }
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null && anonymousClass1478.LJIJJ()) {
            if (!z) {
                this.mLoadMoreLayout.LJIIJJI();
            } else {
                LLLZZ();
            }
        }
    }

    @Override // X.C1231970i3U, X.C0XH9
    public void onRefreshResult(List<Aweme> list, boolean z) {
        Integer numValueOf;
        Aweme aweme;
        int size;
        List<Aweme> items;
        Aweme aweme2;
        Aweme aweme3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xr/innerpush/fs, onRefreshResult ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.i(StringBuilderCache.release(sb));
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        AnonymousClass1477.LIZJ(list);
        int awemeType = -1;
        if (anonymousClass1477.LJIIIIZZ()) {
            AnonymousClass1487 anonymousClass1487 = AnonymousClass1477.r;
            if (anonymousClass1487 != null) {
                if (list != null && (aweme3 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                    awemeType = aweme3.getAwemeType();
                }
                anonymousClass1487.LIZLLL(awemeType);
            }
            if (list != null && (aweme2 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                EventBusWrapper.post(new FirstInsertAwemeEvent(aweme2));
            }
        } else {
            AnonymousClass1487 anonymousClass14872 = AnonymousClass1477.r;
            if (anonymousClass14872 != null) {
                if (list != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                    awemeType = aweme.getAwemeType();
                }
                anonymousClass14872.LJ(awemeType);
            }
        }
        super.onRefreshResult(list, z);
        IMLog.i("MsgLogger", "onRefreshResult:syncPlayPos");
        LLZLL();
        AbstractFeedAdapter abstractFeedAdapter = this.mAdapter;
        if (abstractFeedAdapter != null && (items = abstractFeedAdapter.getItems()) != null) {
            size = items.size();
        } else {
            size = 0;
        }
        if (size > 0 || (list != null && !list.isEmpty())) {
            LLZL();
        }
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null && anonymousClass1478.LJIJJ()) {
            if (!z) {
                this.mLoadMoreLayout.LJIIJJI();
            } else {
                LLLZZ();
            }
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onViewCreated(view, bundle);
        Fragment fragment = getFragment();
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        this.x2 = C1300130jpQ.LIZ(fragment);
        this.y2 = AnonymousClass1477.n;
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i1f);
            ViewGroup.LayoutParams layoutParams = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                doubleColorBallAnimationView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.pxs);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id._22b_res_0x7f0abc83);
            } else {
                doubleColorBallAnimationView = null;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            int statusBarHeight = UIUtils.getStatusBarHeight(getContext());
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin += statusBarHeight;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams2);
            this.mRefreshLayout.setOnSwipeChangeListener(new C14GN(doubleColorBallAnimationView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, null, null, null, null, null, RefreshFragmentType.OTHER));
        }
        BusinessComponentServiceUtils.getAppStateReporter().LIZJ(this.P2);
        AnonymousClass1477.a.LJI(new C1682060tlR(this));
        this.mViewPager.LJIIIZ(this);
        this.mViewPager.LJIIJJI(new InterfaceC21587719Ts() { // from class: X.146y
            @Override // X.InterfaceC21587719Ts
            public final void onTouch(MotionEvent motionEvent) {
                AnonymousClass1478 anonymousClass1478;
                FeedShareFragmentPanel feedShareFragmentPanel = this.a;
                Intrinsics.checkNotNull(motionEvent);
                feedShareFragmentPanel.getClass();
                if (motionEvent.getAction() == 0) {
                    feedShareFragmentPanel.H2 = true;
                    return;
                }
                if (motionEvent.getAction() != 2 || !feedShareFragmentPanel.H2 || (anonymousClass1478 = AnonymousClass1477.f4144t) == null || anonymousClass1478.LJIIZILJ()) {
                    return;
                }
                feedShareFragmentPanel.H2 = false;
                String uid = C10W6.LIZJ().getUid();
                Lazy lazy = FeedShareKevaHelper.LIZ;
                if (uid != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(uid);
                    sb.append("_key_share_feed_scroll_guide");
                    if (FeedShareKevaHelper.LIZ().getInt(StringBuilderCache.release(sb), 0) < 1) {
                        AnonymousClass1478 anonymousClass14782 = AnonymousClass1477.f4144t;
                        if (anonymousClass14782 != null) {
                            anonymousClass14782.LJIJ();
                        }
                        if (uid == null) {
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(uid);
                        sb2.append("_key_share_feed_scroll_guide");
                        String strRelease = StringBuilderCache.release(sb2);
                        FeedShareKevaHelper.LIZ().storeInt(strRelease, FeedShareKevaHelper.LIZ().getInt(strRelease, 0) + 1);
                        return;
                    }
                }
                if (uid == null) {
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(uid);
                sb3.append("_key_share_feed_scroll_guide_from_scroll");
                if (FeedShareKevaHelper.LIZ().getInt(StringBuilderCache.release(sb3), 0) >= 3) {
                    return;
                }
                DmtToast.makeNeutralToast(feedShareFragmentPanel.getActivity(), R.string.__res_0x7f11340d).show();
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_co_play_share_slide_toast", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel", "com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel", "showShareFeedScrollGuide", "(Landroid/view/MotionEvent;)V", "0");
                if (uid == null) {
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(uid);
                sb4.append("_key_share_feed_scroll_guide_from_scroll");
                String strRelease2 = StringBuilderCache.release(sb4);
                FeedShareKevaHelper.LIZ().storeInt(strRelease2, FeedShareKevaHelper.LIZ().getInt(strRelease2, 0) + 1);
            }
        });
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("is_switch");
        } else {
            z = false;
        }
        this.C2 = z;
        if (z && view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0lFV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FeedItemFragmentVM feedVM;
                    QLiveData<String> hideCover;
                    IFeedViewHolder curViewHolder = this.a.getCurViewHolder();
                    if (curViewHolder != null && (feedVM = curViewHolder.getFeedVM()) != null && (hideCover = feedVM.getHideCover()) != null) {
                        hideCover.postValue("FeedSharePanel fromWindow hideCover");
                    }
                }
            }, 1000L);
        }
    }

    @Override // X.InterfaceC202594148v
    public final void LJIJ(int i, List list, boolean z) {
        onRefreshResult(list, z);
        VerticalViewPager verticalViewPager = this.mViewPager;
        if (verticalViewPager != null) {
            verticalViewPager.setCurrentItem(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC928600aAB
    public final void handlePlay(Aweme aweme, boolean z, boolean z2) {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null && !anonymousClass1478.LJIIZILJ()) {
            return;
        }
        super.handlePlay(aweme, z, z2);
        this.p2 = false;
        if (z2 && getPlayStatus() == 2) {
            this.p2 = true;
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
        FeedShareFullFeedPagerAdapter feedShareFullFeedPagerAdapter = new FeedShareFullFeedPagerAdapter(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedShareFragmentPanel_createFeedPagerAdapter");
        LLLLLILLIL(feedShareFullFeedPagerAdapter, transmitHandler, C1654410t2q.LIZ());
        return feedShareFullFeedPagerAdapter;
    }
}
