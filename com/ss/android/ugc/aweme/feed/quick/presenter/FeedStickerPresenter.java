package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.AbstractC1665450tKe;
import X.C02WC;
import X.C03HC;
import X.C1093580eSH;
import X.C1223410hpg;
import X.C1328620kZN;
import X.C1665280tKN;
import X.C1665440tKd;
import X.C1690690tzM;
import X.C1972707hK;
import X.C2021907pG;
import X.C20279914Gs;
import X.C21621719cq;
import X.C418520GMl;
import X.C514230JzO;
import X.C792950Uws;
import X.C882420Ycn;
import X.InterfaceC1328610kZM;
import X.InterfaceC1655280t4F;
import X.InterfaceC1666610tMW;
import X.InterfaceC773400UFj;
import X.InterfaceC818090VwK;
import X.InterfaceC861103Hy;
import Y.ACallableS420S0100000_33;
import Y.AContinuationS678S0100000_33;
import Y.AObjectS170S0100000_33;
import Y.AObserverS263S0100000_33;
import Y.AObserverS397S0200000_33;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter;
import com.ss.android.ugc.aweme.feed.helper.FeedScreenAdaptVn;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeManager;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.StickerWidgetDegradeExpr;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.pad_api.experiment.PadFeedAllScreenExperiment;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.setting.StickerContainerOptResize;
import com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.widget.InteractStickerWidget;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StickerUtils;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS144S0110000_33;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes28.dex */
public final class FeedStickerPresenter extends IExtendBusinessFeedSyncPresenter<InterfaceC861103Hy, InterfaceC1655280t4F> {
    public final LegacyParams d;
    public final View e;
    public Aweme f;
    public FeedItemFragmentVM g;
    public FrameLayout h;
    public FrameLayout i;
    public final C20279914Gs j;
    public final C1328620kZN k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS170S0100000_33 f10049m;
    public final AObjectS170S0100000_33 n;
    public WidgetManager o;
    public C1665440tKd p;
    public FeedInteractStickerManager q;

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final Class<InterfaceC861103Hy> U() {
        return InterfaceC861103Hy.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final Class<InterfaceC1655280t4F> W() {
        return InterfaceC1655280t4F.class;
    }

    public final C20279914Gs Z() {
        InterfaceC1666610tMW interfaceC1666610tMW = this.videoItemParams.feedShareComponent;
        boolean z = false;
        if (interfaceC1666610tMW != null && interfaceC1666610tMW.r3()) {
            z = true;
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && videoItemParams.mFeedAllScreenHelper != null && z) {
            C20279914Gs c20279914Gs = videoItemParams.mFeedAllScreenHelper;
            Intrinsics.checkNotNull(c20279914Gs);
            return c20279914Gs;
        }
        return this.j;
    }

    public final void c0() {
        List<InterfaceC1655280t4F> listX = X();
        if (!(listX instanceof Collection) || !listX.isEmpty()) {
            Iterator<T> it = listX.iterator();
            while (it.hasNext()) {
                if (((InterfaceC1655280t4F) it.next()).LJIIL()) {
                    d0(4);
                    return;
                }
            }
        }
        d0(0);
    }

    public final C1665280tKN a0() {
        String authorUid;
        String aid;
        FeedParam feedParamLJJ = this.videoItemParams.LJJ();
        Intrinsics.checkNotNullExpressionValue(feedParamLJJ, "getFeedParam(...)");
        C1665280tKN c1665280tKN = new C1665280tKN();
        Aweme aweme = this.f;
        String requestId = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1665280tKN.LIZIZ = authorUid;
        c1665280tKN.LIZ = this.videoItemParams.getEventType();
        Aweme aweme2 = this.f;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        c1665280tKN.LIZJ = aid;
        c1665280tKN.LJ = feedParamLJJ.getAidFromCommentReply();
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme3 = this.f;
        if (aweme3 != null) {
            requestId = aweme3.getRequestId();
        }
        c1665280tKN.LIZLLL = c882420Ycn.LIZIZ(requestId);
        c1665280tKN.LJFF = feedParamLJJ.getTracker();
        c1665280tKN.LJI = feedParamLJJ.getEntranceInfo();
        c1665280tKN.LJII = feedParamLJJ.getPreviousPage();
        return c1665280tKN;
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        boolean z;
        super.unBindSafe();
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FeedStickerPresenter#unBindSafe] mFeedInteractStickerManager != null ");
        if (this.q != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ToolsLogUtil.e(c418520GMl, StringBuilderCache.release(sb));
        FeedInteractStickerManager feedInteractStickerManager = this.q;
        if (feedInteractStickerManager != null) {
            feedInteractStickerManager.LIZJ();
        }
        EventBusWrapper.unregister(this);
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        if (c1093580eSH.LIZLLL().isContinuePlayEnable(this.f, null)) {
            c1093580eSH.LIZLLL().removePlayRecord(this.f);
        }
    }

    public final int[] b0() {
        View videoView;
        boolean zLJIIL;
        BaseFeedPlayerView baseFeedPlayerView;
        BaseFeedPlayerView baseFeedPlayerView2;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (baseFeedPlayerView2 = videoItemParams.mBaseFeedPlayerView) != null) {
            videoView = baseFeedPlayerView2.getVideoView();
        } else {
            videoView = null;
        }
        if (videoView != null && this.f != null) {
            FeedScreenAdaptVn feedScreenAdaptVn = FeedScreenAdaptVn.LJII;
            FeedScreenAdaptVn feedScreenAdaptVn2 = FeedScreenAdaptVn.LJII;
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null && (baseFeedPlayerView = videoItemParams2.mBaseFeedPlayerView) != null) {
                zLJIIL = baseFeedPlayerView.LJIIL();
            } else {
                zLJIIL = false;
            }
            Aweme aweme = this.f;
            Intrinsics.checkNotNull(aweme);
            String eventType = this.videoItemParams.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            int[] iArrLJFF = feedScreenAdaptVn2.LJFF(videoView, aweme, eventType, zLJIIL);
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[FeedStickerPresenter#getVideoRecSize] sticker position, area=");
            sb.append(iArrLJFF[0]);
            sb.append(", ");
            sb.append(iArrLJFF[1]);
            sb.append(", ");
            sb.append(iArrLJFF[2]);
            sb.append(", ");
            sb.append(iArrLJFF[3]);
            ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
            return iArrLJFF;
        }
        ToolsLogUtil.d(C418520GMl.LIZIZ, "[FeedStickerPresenter#getVideoRecSize] sticker position, videoView is null");
        return new int[]{0, 0, ScreenUtils.getScreenWidth(this.e.getContext()), ScreenUtils.getScreenHeight(this.e.getContext())};
    }

    public final void d0(int i) {
        ViewGroup viewGroup;
        FrameLayout frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        try {
            View view = this.e;
            ViewParent parent = null;
            if (view != null) {
                parent = view.getParent();
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                Iterator<View> it = new C02WC(viewGroup).iterator();
                while (it.hasNext()) {
                    View next = it.next();
                    if (next != null && (frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(next, R.id.l3o)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, 0)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(i);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee122", "sestivis1", "java/lang/Exception", ProfileManager.VERSION);
            ToolsLogUtil.e(C418520GMl.LIZIZ, "FeedStickerPresenter.kt setStickerVisibility error, mRootView=" + this.e + ",mRootView.parent=" + this.e.getParent() + ", msg=" + e.getMessage());
        }
    }

    public final void f0(boolean z) {
        Z().LJIJJLI(getQContext().context(), this.f, this.i, VideoViewHolder.LJJJZ(this.videoItemParams), VideoViewHolder.LJJLIIIIJ(this.videoItemParams), this.videoItemParams.getEventType());
        FrameLayout frameLayout = this.i;
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
        if (z) {
            ToolsLogUtil.d(C418520GMl.LIZIZ, "[FeedStickerPresenter.kt#tryResizeView] sticker position, setGlobalContainerBottom, feed上下滑动");
            FeedInteractStickerManager feedInteractStickerManager = this.q;
            if (feedInteractStickerManager != null) {
                int[] videoRecLocation = b0();
                Integer numValueOf = Integer.valueOf(VideoViewHolder.LJJJZ(this.videoItemParams));
                Aweme aweme = this.f;
                Intrinsics.checkNotNullParameter(videoRecLocation, "videoRecLocation");
                AbstractC1665450tKe abstractC1665450tKe = feedInteractStickerManager.LJIILIIL;
                if (abstractC1665450tKe != null) {
                    abstractC1665450tKe.LJJIJ(videoRecLocation, 0, numValueOf, aweme);
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void hideCover(C2021907pG c2021907pG) {
        String aid;
        String aid2;
        Aweme aweme;
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedStickerPresenter hideCover event.aid = ");
        Aweme aweme2 = null;
        if (c2021907pG != null && (aweme = c2021907pG.LIZ) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", mAweme.aid = ");
        Aweme aweme3 = this.f;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        } else {
            aid2 = null;
        }
        sb.append(aid2);
        ALog.i(strLIZIZ, StringBuilderCache.release(sb));
        if (c2021907pG != null) {
            aweme2 = c2021907pG.LIZ;
        }
        if (Intrinsics.areEqual(aweme2, this.f)) {
            this.videoItemParams.mIsCoverEnabled = false;
        }
    }

    public final void e0(boolean z) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        boolean z2;
        Integer numValueOf4;
        Integer numValueOf5;
        Integer numValueOf6;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        Integer numValueOf7 = null;
        if (StickerContainerOptResize.isOpen()) {
            FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.l3n);
            this.i = frameLayout;
            if (frameLayout == null) {
                FeedInteractStickerManager feedInteractStickerManager = this.q;
                if (feedInteractStickerManager != null) {
                    feedInteractStickerManager.LJIIJ(new ALambdaS144S0110000_33(this, z, 5));
                    return;
                }
                return;
            }
            f0(z);
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[FeedStickerPresenter.kt#tryResizeView] sticker position,InterStickerContainer对齐素材容器, is null=");
            if (this.i == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb.append(z2);
            sb.append(", containerWidth=");
            FrameLayout frameLayout2 = this.i;
            if (frameLayout2 != null) {
                numValueOf4 = Integer.valueOf(frameLayout2.getWidth());
            } else {
                numValueOf4 = null;
            }
            sb.append(numValueOf4);
            sb.append(", containerHeight=");
            FrameLayout frameLayout3 = this.i;
            if (frameLayout3 != null) {
                numValueOf5 = Integer.valueOf(frameLayout3.getHeight());
            } else {
                numValueOf5 = null;
            }
            sb.append(numValueOf5);
            sb.append(", layoutParamsWidth=");
            FrameLayout frameLayout4 = this.i;
            if (frameLayout4 != null && (layoutParams4 = frameLayout4.getLayoutParams()) != null) {
                numValueOf6 = Integer.valueOf(layoutParams4.width);
            } else {
                numValueOf6 = null;
            }
            sb.append(numValueOf6);
            sb.append(", layoutParamsHeight=");
            FrameLayout frameLayout5 = this.i;
            if (frameLayout5 != null && (layoutParams3 = frameLayout5.getLayoutParams()) != null) {
                numValueOf7 = Integer.valueOf(layoutParams3.height);
            }
            sb.append(numValueOf7);
            ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
            return;
        }
        Z().LJIJJLI(getQContext().context(), this.f, this.h, VideoViewHolder.LJJJZ(this.videoItemParams), VideoViewHolder.LJJLIIIIJ(this.videoItemParams), this.videoItemParams.getEventType());
        C418520GMl c418520GMl2 = C418520GMl.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[FeedStickerPresenter.kt#tryResizeView] sticker position, interact_stickers对齐素材容器, containerWidth=");
        FrameLayout frameLayout6 = this.h;
        if (frameLayout6 != null) {
            numValueOf = Integer.valueOf(frameLayout6.getWidth());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(", containerHeight=");
        FrameLayout frameLayout7 = this.i;
        if (frameLayout7 != null) {
            numValueOf2 = Integer.valueOf(frameLayout7.getHeight());
        } else {
            numValueOf2 = null;
        }
        sb2.append(numValueOf2);
        sb2.append("layoutParamsWidth=");
        FrameLayout frameLayout8 = this.h;
        if (frameLayout8 != null && (layoutParams2 = frameLayout8.getLayoutParams()) != null) {
            numValueOf3 = Integer.valueOf(layoutParams2.width);
        } else {
            numValueOf3 = null;
        }
        sb2.append(numValueOf3);
        sb2.append(", layoutParamsHeight=");
        FrameLayout frameLayout9 = this.i;
        if (frameLayout9 != null && (layoutParams = frameLayout9.getLayoutParams()) != null) {
            numValueOf7 = Integer.valueOf(layoutParams.height);
        }
        sb2.append(numValueOf7);
        sb2.append(", ");
        ToolsLogUtil.d(c418520GMl2, StringBuilderCache.release(sb2));
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Fragment fragment2;
        FeedItemFragmentVM feedItemFragmentVM;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        QLiveData<String> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM2;
        QLiveData<Rect> qLiveData2;
        QLiveData<Integer> doAdaptation;
        QLiveData<Boolean> qLiveData3;
        QArchLiveData<Boolean> qArchLiveData;
        boolean z;
        QLiveData<C1223410hpg> qLiveData4;
        QLiveData<PlayerEvent> qLiveData5;
        QLiveData<Integer> qLiveData6;
        QLiveData<Integer> qLiveData7;
        QLiveData<Integer> qLiveData8;
        QLiveData<Integer> qLiveData9;
        QLiveData<Boolean> qLiveData10;
        QLiveData<Boolean> qLiveData11;
        QLiveData<Pair<Boolean, Integer>> qLiveData12;
        super.observeVM(fragment);
        if (fragment == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.g;
        if (feedItemFragmentVM3 != null && (qLiveData12 = feedItemFragmentVM3.Q4) != null) {
            qLiveData12.observe(fragment, new Observer() { // from class: X.0t5I
                /* JADX WARN: Removed duplicated region for block: B:37:0x00a5  */
                @Override // androidx.lifecycle.Observer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onChanged(java.lang.Object r6) {
                    /*
                        r5 = this;
                        kotlin.Pair r6 = (kotlin.Pair) r6
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        X.0eSH r0 = X.C1093580eSH.LIZIZ
                        X.0tYD r2 = r0.LIZIZ()
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter r0 = r5.a
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
                        com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getAweme()
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter r0 = r5.a
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
                        java.lang.String r0 = r0.getEventType()
                        boolean r0 = r2.LJIIIIZZ(r1, r0)
                        if (r0 != 0) goto L82
                        com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService r4 = com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService.INSTANCE
                        X.0tR7 r0 = r4.getSpeedService()
                        boolean r0 = r0.LIZ()
                        r3 = 0
                        if (r0 == 0) goto La5
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter r0 = r5.a
                        com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r0.getQContext()
                        android.content.Context r1 = r0.context()
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter r0 = r5.a
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
                        if (r0 == 0) goto La3
                        java.lang.String r0 = r0.getEventType()
                    L44:
                        boolean r0 = r4.isPinchStableView(r1, r0)
                        if (r0 != 0) goto La5
                        r2 = 1
                    L4b:
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter r0 = r5.a
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
                        androidx.fragment.app.Fragment r0 = r0.fragment
                        if (r0 == 0) goto La1
                        androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
                    L57:
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter r0 = r5.a
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
                        if (r0 == 0) goto L61
                        java.lang.String r3 = r0.getEventType()
                    L61:
                        boolean r1 = r4.isPinchStableView(r1, r3)
                        java.lang.Object r0 = r6.getFirst()
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 != 0) goto L83
                        if (r1 != 0) goto L83
                        if (r2 != 0) goto L93
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter r0 = r5.a
                        com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager r2 = r0.q
                        if (r2 == 0) goto L82
                        java.lang.String r1 = "NORMAL"
                        boolean r0 = r0.l
                        r2.LJIILIIL(r1, r0)
                    L82:
                        return
                    L83:
                        if (r2 != 0) goto L93
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter r0 = r5.a
                        com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager r2 = r0.q
                        if (r2 == 0) goto L82
                        java.lang.String r1 = "PINCH"
                        boolean r0 = r0.l
                        r2.LJIILIIL(r1, r0)
                        return
                    L93:
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter r0 = r5.a
                        com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager r2 = r0.q
                        if (r2 == 0) goto L82
                        java.lang.String r1 = "FAST_SPEED"
                        boolean r0 = r0.l
                        r2.LJIILIIL(r1, r0)
                        return
                    La1:
                        r1 = r3
                        goto L57
                    La3:
                        r0 = r3
                        goto L44
                    La5:
                        r2 = 0
                        goto L4b
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1655930t5I.onChanged(java.lang.Object):void");
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.g;
        if (feedItemFragmentVM4 != null && (qLiveData11 = feedItemFragmentVM4.v6) != null) {
            qLiveData11.observe(fragment, new Observer() { // from class: X.0t5J
                /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
                @Override // androidx.lifecycle.Observer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onChanged(java.lang.Object r7) {
                    /*
                        r6 = this;
                        java.lang.Boolean r7 = (java.lang.Boolean) r7
                        boolean r5 = r7.booleanValue()
                        X.0eSH r0 = X.C1093580eSH.LIZIZ
                        X.0tYD r2 = r0.LIZIZ()
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter r0 = r6.a
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
                        com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getAweme()
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter r0 = r6.a
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
                        java.lang.String r0 = r0.getEventType()
                        boolean r0 = r2.LJIIIIZZ(r1, r0)
                        if (r0 != 0) goto L77
                        com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService r4 = com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService.INSTANCE
                        X.0tR7 r0 = r4.getSpeedService()
                        boolean r0 = r0.LIZ()
                        r3 = 0
                        if (r0 == 0) goto L9a
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter r0 = r6.a
                        com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r0.getQContext()
                        android.content.Context r1 = r0.context()
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter r0 = r6.a
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
                        if (r0 == 0) goto L98
                        java.lang.String r0 = r0.getEventType()
                    L43:
                        boolean r0 = r4.isPinchStableView(r1, r0)
                        if (r0 != 0) goto L9a
                        r2 = 1
                    L4a:
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter r0 = r6.a
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
                        androidx.fragment.app.Fragment r0 = r0.fragment
                        if (r0 == 0) goto L96
                        androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
                    L56:
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter r0 = r6.a
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
                        if (r0 == 0) goto L60
                        java.lang.String r3 = r0.getEventType()
                    L60:
                        boolean r0 = r4.isPinchStableView(r1, r3)
                        if (r5 != 0) goto L78
                        if (r0 != 0) goto L78
                        if (r2 != 0) goto L88
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter r0 = r6.a
                        com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager r2 = r0.q
                        if (r2 == 0) goto L77
                        java.lang.String r1 = "NORMAL"
                        boolean r0 = r0.l
                        r2.LJIILIIL(r1, r0)
                    L77:
                        return
                    L78:
                        if (r2 != 0) goto L88
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter r0 = r6.a
                        com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager r2 = r0.q
                        if (r2 == 0) goto L77
                        java.lang.String r1 = "PINCH"
                        boolean r0 = r0.l
                        r2.LJIILIIL(r1, r0)
                        return
                    L88:
                        com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter r0 = r6.a
                        com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager r2 = r0.q
                        if (r2 == 0) goto L77
                        java.lang.String r1 = "FAST_SPEED"
                        boolean r0 = r0.l
                        r2.LJIILIIL(r1, r0)
                        return
                    L96:
                        r1 = r3
                        goto L56
                    L98:
                        r0 = r3
                        goto L43
                    L9a:
                        r2 = 0
                        goto L4a
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1655940t5J.onChanged(java.lang.Object):void");
                }
            });
        }
        if (ViewLeakFixV3.LIZ()) {
            fragment2 = fragment;
        } else {
            fragment2 = this.videoItemParams.fragment;
        }
        CleanModeExecutor cleanModeExecutor = CleanModeExecutor.INSTANCE;
        cleanModeExecutor.observeHolderClean(fragment2, this.videoItemParams.getEventType(), this.f10049m);
        if (!FeedVideoPlayerCtrlModeManager.LJ(this.videoItemParams.getAweme(), this.videoItemParams.getEventType())) {
            cleanModeExecutor.observeHolderClean(fragment2, this.videoItemParams.getEventType(), this.n);
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.g;
        if (feedItemFragmentVM5 != null && (qLiveData10 = feedItemFragmentVM5.n4) != null) {
            qLiveData10.observe(fragment, new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0t1I
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    FeedInteractStickerManager feedInteractStickerManager = this.a.q;
                    if (feedInteractStickerManager != null) {
                        boolean zAreEqual = Intrinsics.areEqual(obj, Boolean.TRUE);
                        AbstractC1665450tKe abstractC1665450tKe = feedInteractStickerManager.LJIILIIL;
                        if (abstractC1665450tKe != null) {
                            abstractC1665450tKe.LJJIJIIJI(zAreEqual);
                        }
                    }
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM6 = this.g;
        if (feedItemFragmentVM6 != null && (qLiveData9 = feedItemFragmentVM6.y5) != null) {
            qLiveData9.observe(fragment, new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0t1H
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) throws Throwable {
                    FeedStickerPresenter feedStickerPresenter = this.a;
                    feedStickerPresenter.getClass();
                    if (StickerWidgetDegradeExpr.LIZ()) {
                        FeedStickerPresenter.Y(feedStickerPresenter.videoItemParams.LJJJIL(), feedStickerPresenter.f, feedStickerPresenter.q);
                        return;
                    }
                    if (NunkiOptAB.LIZ()) {
                        ALambdaS864S0100000_33 aLambdaS864S0100000_33 = new ALambdaS864S0100000_33(feedStickerPresenter, 405);
                        Nunki nunki = C818850VxY.LIZ;
                        if (nunki.LJIIIIZZ && nunki.LJII) {
                            C1277010jE8.LIZLLL(aLambdaS864S0100000_33, new ALambdaS209S1100000_33("enable_feed_stickers_degrade", aLambdaS864S0100000_33, 16));
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("nunki is not working!!!hasInit:");
                        sb.append(nunki.LJII);
                        NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                        aLambdaS864S0100000_33.invoke();
                        return;
                    }
                    if (BizDegradeStrategy.LIZ("enable_feed_stickers_degrade") || VideoViewHolder.LJJLIIJ()) {
                        return;
                    }
                    FeedStickerPresenter.Y(feedStickerPresenter.videoItemParams.LJJJIL(), feedStickerPresenter.f, feedStickerPresenter.q);
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM7 = this.g;
        if (feedItemFragmentVM7 != null && (qLiveData8 = feedItemFragmentVM7.z5) != null) {
            qLiveData8.observe(fragment, new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0t1J
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    AbstractC1665450tKe abstractC1665450tKe;
                    FeedInteractStickerManager feedInteractStickerManager = this.a.q;
                    if (feedInteractStickerManager != null && (abstractC1665450tKe = feedInteractStickerManager.LJIILIIL) != null) {
                        abstractC1665450tKe.LJJII();
                    }
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM8 = this.g;
        if (feedItemFragmentVM8 != null && (qLiveData7 = feedItemFragmentVM8.A5) != null) {
            qLiveData7.observe(fragment, new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0t1K
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    AbstractC1665450tKe abstractC1665450tKe;
                    FeedInteractStickerManager feedInteractStickerManager = this.a.q;
                    if (feedInteractStickerManager != null && (abstractC1665450tKe = feedInteractStickerManager.LJIILIIL) != null) {
                        abstractC1665450tKe.LJJIFFI();
                    }
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM9 = this.g;
        if (feedItemFragmentVM9 != null && (qLiveData6 = feedItemFragmentVM9.B5) != null) {
            qLiveData6.observe(fragment, new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0t32
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    AbstractC1665450tKe abstractC1665450tKe;
                    FeedInteractStickerManager feedInteractStickerManager = this.a.q;
                    if (feedInteractStickerManager != null && (abstractC1665450tKe = feedInteractStickerManager.LJIILIIL) != null) {
                        ((InteractStickerWidget) abstractC1665450tKe).LJJJJI();
                    }
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM10 = this.g;
        if (feedItemFragmentVM10 != null && (qLiveData5 = feedItemFragmentVM10.p1) != null) {
            qLiveData5.observe(fragment, new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0tMx
                /* JADX WARN: Removed duplicated region for block: B:407:0x06e8  */
                /* JADX WARN: Removed duplicated region for block: B:410:0x06ef  */
                /* JADX WARN: Removed duplicated region for block: B:413:0x06fa  */
                /* JADX WARN: Removed duplicated region for block: B:422:0x072d  */
                /* JADX WARN: Removed duplicated region for block: B:423:0x072f  */
                /* JADX WARN: Removed duplicated region for block: B:424:0x0731  */
                @Override // androidx.lifecycle.Observer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onChanged(java.lang.Object r32) {
                    /*
                        Method dump skipped, instructions count: 2780
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1666880tMx.onChanged(java.lang.Object):void");
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM11 = this.g;
        if (feedItemFragmentVM11 != null && (qLiveData4 = feedItemFragmentVM11.C5) != null) {
            qLiveData4.observe(fragment, new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0tKM
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C1223410hpg c1223410hpg = (C1223410hpg) obj;
                    C418520GMl c418520GMl = C418520GMl.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[FeedStickerPresenter.kt observeVM] sticker position, updateStickerLayoutParams, setGlobalContainerBottom, bottomMargin=");
                    sb.append(c1223410hpg.LIZIZ);
                    sb.append(", flash text=");
                    StickerUtils stickerUtils = StickerUtils.INSTANCE;
                    Aweme aweme = this.a.f;
                    stickerUtils.getClass();
                    sb.append(StickerUtils.LIZIZ(aweme));
                    sb.append(", hashtag text=");
                    sb.append(StickerUtils.LJFF(this.a.f));
                    ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
                    if (StickerContainerOptResize.isOpen()) {
                        FeedStickerPresenter feedStickerPresenter = this.a;
                        if (feedStickerPresenter.i == null) {
                            feedStickerPresenter.i = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedStickerPresenter.e, R.id.l3n);
                        }
                        FrameLayout frameLayout = this.a.i;
                        Intrinsics.checkNotNull(c1223410hpg);
                        FeedStickerPresenter.i0(frameLayout, c1223410hpg);
                        FeedStickerPresenter feedStickerPresenter2 = this.a;
                        FeedInteractStickerManager feedInteractStickerManager = feedStickerPresenter2.q;
                        if (feedInteractStickerManager != null) {
                            int[] videoRecLocation = feedStickerPresenter2.b0();
                            int i = c1223410hpg.LIZIZ;
                            Integer numValueOf = Integer.valueOf(VideoViewHolder.LJJJZ(this.a.videoItemParams));
                            Aweme aweme2 = this.a.f;
                            Intrinsics.checkNotNullParameter(videoRecLocation, "videoRecLocation");
                            AbstractC1665450tKe abstractC1665450tKe = feedInteractStickerManager.LJIILIIL;
                            if (abstractC1665450tKe != null) {
                                abstractC1665450tKe.LJJIJ(videoRecLocation, i, numValueOf, aweme2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    FrameLayout frameLayout2 = this.a.h;
                    Intrinsics.checkNotNull(c1223410hpg);
                    FeedStickerPresenter.i0(frameLayout2, c1223410hpg);
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM12 = this.g;
        if (feedItemFragmentVM12 != null && (qArchLiveData = feedItemFragmentVM12.C3) != null) {
            InterfaceC818090VwK componentContext = getComponentContext();
            AObjectS170S0100000_33 aObjectS170S0100000_33 = new AObjectS170S0100000_33(this, 211);
            if (qArchLiveData.getValue() != null && componentContext != null) {
                z = true;
            } else {
                z = false;
            }
            qArchLiveData.observe(fragment, aObjectS170S0100000_33, z);
        }
        FeedItemFragmentVM feedItemFragmentVM13 = this.g;
        if (feedItemFragmentVM13 != null && (qLiveData3 = feedItemFragmentVM13.b) != null) {
            C792950Uws.LIZIZ(qLiveData3, fragment, getComponentContext(), new AObserverS397S0200000_33(this, fragment, 6));
        }
        FeedItemFragmentVM feedItemFragmentVM14 = this.g;
        if (feedItemFragmentVM14 != null && (doAdaptation = feedItemFragmentVM14.getDoAdaptation()) != null) {
            doAdaptation.observe(fragment, new AObjectS170S0100000_33(this, 212));
        }
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        C03HC.LIZ().LIZIZ.observe(fragment, new C514230JzO(new ALambdaS917S0100000_33(this, 298)), false);
        if (PadFeedAllScreenExperiment.LIZ() && (feedItemFragmentVM2 = this.g) != null && (qLiveData2 = feedItemFragmentVM2.C6) != null) {
            qLiveData2.observe(fragment, new AObjectS170S0100000_33(this, 213), true);
        }
        FeedItemFragmentVM feedItemFragmentVM15 = this.g;
        if (feedItemFragmentVM15 != null && (qLiveData = feedItemFragmentVM15.k) != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, BuildConfig.VERSION_CODE));
        }
        if (ViewLeakFixV3.LIZ() && (feedItemFragmentVM = this.g) != null && (mutableLiveDataYk1 = feedItemFragmentVM.Yk1()) != null) {
            mutableLiveDataYk1.observe(fragment, new C514230JzO(new ALambdaS917S0100000_33(this, 299)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011b  */
    /* JADX WARN: Type inference failed for: r2v102, types: [X.0tKd] */
    @Override // X.C818150VwQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1143
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter.onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0kZN] */
    public FeedStickerPresenter(View mRootView, LegacyParams mLegacyParams) {
        Intrinsics.checkNotNullParameter(mLegacyParams, "mLegacyParams");
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        this.d = mLegacyParams;
        this.e = mRootView;
        mLegacyParams.LIZJ.add(new InterfaceC773400UFj() { // from class: X.0tKR
            @Override // X.InterfaceC773400UFj
            public final void onDestroyView() {
                AbstractC1665450tKe abstractC1665450tKe;
                FeedInteractStickerManager feedInteractStickerManager = this.LIZ.q;
                if (feedInteractStickerManager != null && (abstractC1665450tKe = feedInteractStickerManager.LJIILIIL) != null) {
                    InteractStickerWidget interactStickerWidget = (InteractStickerWidget) abstractC1665450tKe;
                    Iterator<C2405221Iyz> it = interactStickerWidget.y.iterator();
                    if (!it.hasNext()) {
                        ((ArrayDeque) interactStickerWidget.p).clear();
                    } else {
                        it.next().getClass();
                        throw null;
                    }
                }
            }
        });
        this.j = new C20279914Gs();
        this.k = new InterfaceC1328610kZM() { // from class: X.0kZN
            @Override // X.InterfaceC1328610kZM
            public final long getCurPosition() {
                return ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
            }
        };
        this.l = true;
        this.f10049m = new AObjectS170S0100000_33(this, 232);
        this.n = new AObjectS170S0100000_33(this, 233);
    }

    public static void i0(FrameLayout frameLayout, C1223410hpg c1223410hpg) {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2 = null;
        if (frameLayout != null) {
            layoutParams = frameLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        }
        if (c1223410hpg.LIZ == 80) {
            if (layoutParams2 != null) {
                layoutParams2.gravity = 80;
                layoutParams2.bottomMargin = c1223410hpg.LIZIZ;
            }
        } else if (layoutParams2 != null) {
            layoutParams2.gravity = 17;
            layoutParams2.bottomMargin = c1223410hpg.LIZIZ;
        }
        if (frameLayout != null && layoutParams2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
            frameLayout.invalidate();
        }
    }

    public static void Y(int i, Aweme aweme, FeedInteractStickerManager feedInteractStickerManager) {
        if (C21621719cq.LJIL(i)) {
            return;
        }
        IPlayerManager iPlayerManagerLIZJ = C1690690tzM.LIZJ();
        if (feedInteractStickerManager != null) {
            feedInteractStickerManager.LJIIJJI(aweme);
            feedInteractStickerManager.LJFF = iPlayerManagerLIZJ;
            String aid = null;
            if (feedInteractStickerManager != null) {
                feedInteractStickerManager.LJI = null;
                C418520GMl c418520GMl = C418520GMl.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[FeedInteractStickerManager#bindVideoStickersData] aweme id: ");
                Aweme aweme2 = feedInteractStickerManager.LIZIZ;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                }
                sb.append(aid);
                ToolsLogUtil.e(c418520GMl, StringBuilderCache.release(sb));
                Aweme aweme3 = feedInteractStickerManager.LIZIZ;
                if (aweme3 != null && aweme3.isProhibited()) {
                    return;
                }
                Task.callInBackground(new ACallableS420S0100000_33(feedInteractStickerManager, 3)).continueWith(new AContinuationS678S0100000_33(feedInteractStickerManager, 2), Task.UI_THREAD_EXECUTOR);
            }
        }
    }
}
