package com.ss.android.ugc.aweme.payment.qpresenter.base;

import X.AbstractC1321470kNq;
import X.C09EF;
import X.C1025120cfr;
import X.C1075890dzk;
import X.C1348700l5l;
import X.C1655810t56;
import X.C1685280tqd;
import X.C1685290tqe;
import X.C1685300tqf;
import X.C1685310tqg;
import X.InterfaceC1659530tB6;
import X.InterfaceC1685330tqi;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class AbsPreviewListenerPresenter extends C1348700l5l implements InterfaceC1685330tqi, FeedPlayContextObserver {
    public boolean A;
    public Aweme B;
    public boolean D;
    public final Lazy E;
    public final Lazy F;
    public final C1685290tqe G;
    public final C1685280tqd H;
    public final C1685310tqg I;
    public int v;
    public int w;
    public long x;
    public long y;
    public String u = "";
    public boolean z = true;
    public State C = State.NONE;

    public abstract boolean LJJJJJL();

    public boolean LJJJJL() {
        return false;
    }

    public abstract long LJJJJLL();

    public abstract long LJJJJZ();

    public boolean LJJJLL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
    public final long getFeedPlayerContextFlags() {
        return FeedPlayContextObserver.D0;
    }

    public final FeedItemFragmentVM LJJJJIZL() {
        return (FeedItemFragmentVM) this.E.getValue();
    }

    @Override // X.C1348700l5l
    public void LJJIZ() {
        FeedPlayerContext feedPlayerContext;
        ALog.i("AbsPreviewListenerPresenter", "UnBind 移除播放器回调");
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.g.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(this);
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 794));
        this.z = true;
        this.B = null;
    }

    public final String LJJJJI() {
        String eventType;
        FeedParam feedParamLJJ;
        FeedParam feedParamLJJ2;
        StringBuilder sb = StringBuilderCache.get();
        VideoItemParams videoItemParams = this.g;
        String previousPage = null;
        if (videoItemParams != null && (feedParamLJJ2 = videoItemParams.LJJ()) != null) {
            eventType = feedParamLJJ2.getEventType();
        } else {
            eventType = null;
        }
        sb.append(eventType);
        sb.append('_');
        VideoItemParams videoItemParams2 = this.g;
        if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
            previousPage = feedParamLJJ.getPreviousPage();
        }
        sb.append(previousPage);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0tqd] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0tqg] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0tqe] */
    public AbsPreviewListenerPresenter() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "AbsPreviewListenerPresenter_<init>_uiHandler");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.E = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 793));
        this.F = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 792));
        this.G = new AbstractC1321470kNq<Boolean>() { // from class: X.0tqe
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                if (bool.booleanValue()) {
                    this.a.LJJJIL();
                } else {
                    this.a.LJJJJ();
                }
            }
        };
        this.H = new AbstractC1321470kNq<C1075890dzk>() { // from class: X.0tqd
            @Override // X.AbstractC1321470kNq
            public final void LIZ(C1075890dzk c1075890dzk) {
                C1075890dzk event = c1075890dzk;
                Intrinsics.checkNotNullParameter(event, "event");
                if (Intrinsics.areEqual(event.LIZ, "on_page_selected")) {
                    this.a.LJJJIL();
                } else {
                    if (!Intrinsics.areEqual(event.LIZ, "on_page_unselected")) {
                        return;
                    }
                    this.a.LJJJJ();
                }
            }
        };
        this.I = new AbstractC1321470kNq<Boolean>() { // from class: X.0tqg
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                if (bool.booleanValue()) {
                    this.a.LJJJIL();
                }
            }
        };
    }

    public void LJJJIL() {
        FeedPlayerContext feedPlayerContext;
        FeedPlayerContext feedPlayerContext2;
        this.A = false;
        this.v = 0;
        this.w = 0;
        this.x = LJJJJZ();
        this.y = LJJJJLL();
        LJJJLIIL(State.NONE);
        this.D = false;
        if (LJJJJJL()) {
            ALog.i("AbsPreviewListenerPresenter", "onPageSelected 添加播放器回调");
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.g.mFeedContext;
            if (interfaceC1659530tB6 != null && (feedPlayerContext2 = interfaceC1659530tB6.feedPlayerContext()) != null) {
                feedPlayerContext2.observerForever(this);
                return;
            }
            return;
        }
        ALog.i("AbsPreviewListenerPresenter", "onPageSelected 移除播放器回调");
        InterfaceC1659530tB6 interfaceC1659530tB62 = this.g.mFeedContext;
        if (interfaceC1659530tB62 == null || (feedPlayerContext = interfaceC1659530tB62.feedPlayerContext()) == null) {
            return;
        }
        feedPlayerContext.removeObserverForever(this);
    }

    public void LJJJJ() {
        FeedPlayerContext feedPlayerContext;
        ALog.i("AbsPreviewListenerPresenter", "onPageUnSelected 移除播放器回调");
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.g.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(this);
        }
        this.z = true;
        String aid = this.h.getAid();
        if (aid == null) {
            aid = "";
        }
        Map<String, C1685300tqf> map = FeedPaymentTrackUtil.LIZJ;
        C1685300tqf c1685300tqf = (C1685300tqf) ((LinkedHashMap) map).get(aid);
        if (c1685300tqf != null && Intrinsics.areEqual(c1685300tqf.LIZIZ, LJJJJI())) {
            map.remove(aid);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPageUnSelected remove item ");
            sb.append(c1685300tqf);
            sb.append(" from TrackUtil");
            ALog.d("AbsPreviewListenerPresenter", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void LI(FeedPausePlayParam feedPausePlayParam) {
        FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
        FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Na(FeedResumePlayParam feedResumePlayParam) {
        FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
        FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void eN(FeedPlayingParam feedPlayingParam) {
        FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
        FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
        FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
        FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
        FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
        FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
        FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
        FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void wm(FeedResumeParam feedResumeParam) {
        FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void yF(boolean z) {
        FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void I1(FeedTryPreRenderParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void In(FeedPlayReadyParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Ks(FeedSeekStartParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public void LJJIFFI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void OG(FeedPlayReadyParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void PJ(FeedSeekEndParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void SL(FeedSubtitleInfoParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void a4(FeedPlayStopParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void yD(FeedResumePlayParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.C1348700l5l
    public void LJJIJLIJ(Fragment fragment) {
        Context context;
        FragmentActivity fragmentActivityTryAsFragmentActivity;
        IPinchViewModel pinchViewModel;
        C1655810t56 c1655810t56;
        QArchLiveData<C1075890dzk> qArchLiveData;
        QContext qContext = getQContext();
        if (qContext != null && (context = qContext.context()) != null && (fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context)) != null && (pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(fragmentActivityTryAsFragmentActivity, this.i)) != null && pinchViewModel.Eg1() && fragment != null && (c1655810t56 = (C1655810t56) this.F.getValue()) != null && (qArchLiveData = c1655810t56.s) != null) {
            qArchLiveData.observe(fragment, this.H, true);
        }
    }

    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        String operatorClzName;
        IFeedViewHolder currentViewHolderP;
        Aweme originalAweme;
        FeedParam feedParamLJJ;
        if (C09EF.LIZIZ(this.i)) {
            VideoItemParams videoItemParams2 = this.g;
            Aweme aweme = null;
            if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
                operatorClzName = feedParamLJJ.getOperatorClzName();
            } else {
                operatorClzName = null;
            }
            if (Intrinsics.areEqual(operatorClzName, "ExtDetailChatOperator")) {
                InterfaceC1659530tB6 interfaceC1659530tB6 = this.g.mFeedContext;
                if (interfaceC1659530tB6 != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (originalAweme = currentViewHolderP.getOriginalAweme()) != null && originalAweme.isForwardAweme()) {
                    aweme = originalAweme;
                }
                this.B = aweme;
            }
        }
        FeedItemFragmentVM feedItemFragmentVMLJJJJIZL = LJJJJIZL();
        if (feedItemFragmentVMLJJJJIZL != null && (qLiveData2 = feedItemFragmentVMLJJJJIZL.b) != null) {
            C1025120cfr feedItemFragment = this.g.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            qLiveData2.observe(feedItemFragment, this.G);
        }
        FeedItemFragmentVM feedItemFragmentVMLJJJJIZL2 = LJJJJIZL();
        if (feedItemFragmentVMLJJJJIZL2 != null && (qLiveData = feedItemFragmentVMLJJJJIZL2.d) != null) {
            C1025120cfr feedItemFragment2 = this.g.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
            qLiveData.observe(feedItemFragment2, this.I);
        }
    }

    public final void LJJJLIIL(State value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.C = value;
        Aweme aweme = this.h;
        if (aweme != null) {
            Map<String, C1685300tqf> map = FeedPaymentTrackUtil.LIZJ;
            String aid = aweme.getAid();
            String str = "";
            if (aid == null) {
                aid = "";
            }
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Object c1685300tqf = linkedHashMap.get(aid);
            if (c1685300tqf == null) {
                c1685300tqf = new C1685300tqf();
                linkedHashMap.put(aid, c1685300tqf);
            }
            C1685300tqf c1685300tqf2 = (C1685300tqf) c1685300tqf;
            String aid2 = aweme.getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            c1685300tqf2.LIZ = aid2;
            String strLJJJJI = LJJJJI();
            Intrinsics.checkNotNullParameter(strLJJJJI, "<set-?>");
            c1685300tqf2.LIZIZ = strLJJJJI;
            c1685300tqf2.LIZJ = this.D;
            String aid3 = aweme.getAid();
            if (aid3 != null) {
                str = aid3;
            }
            map.put(str, c1685300tqf2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateState2Track put ");
            sb.append(c1685300tqf2);
            ALog.d("AbsPreviewListenerPresenter", StringBuilderCache.release(sb));
        }
    }

    @Override // X.C1348700l5l
    public void LJJIL(View view, VideoItemParams videoItemParams) {
        String aid;
        Aweme aweme = this.h;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        this.u = aid;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void VC(FeedPlayProgressParam param, String str) {
        int duration;
        boolean z;
        int duration2;
        Video video;
        Video video2;
        Aweme aweme;
        String aid = str;
        Intrinsics.checkNotNullParameter(param, "param");
        if (!Intrinsics.areEqual(aid, this.u) && (aweme = this.B) != null && Intrinsics.areEqual(aweme.getAid(), aid)) {
            aid = this.h.getAid();
        }
        if (Intrinsics.areEqual(aid, this.u) && this.h != null && !LJJJLL() && !this.A) {
            if (LJJJJL()) {
                this.A = true;
                this.w++;
                Aweme aweme2 = this.h;
                Intrinsics.checkNotNull(aweme2);
                param.LJ();
                LJJIFFI(aweme2);
                return;
            }
            if (this.z) {
                Aweme mAweme = this.h;
                Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
                this.z = false;
            }
            long j = this.y;
            Aweme aweme3 = this.h;
            if (aweme3 != null && (video2 = aweme3.getVideo()) != null) {
                duration = video2.getDuration();
            } else {
                duration = 0;
            }
            if (j > duration) {
                Aweme aweme4 = this.h;
                if (aweme4 != null && (video = aweme4.getVideo()) != null) {
                    duration2 = video.getDuration();
                } else {
                    duration2 = 0;
                }
                this.y = duration2;
            }
            long jLJ = param.LJ();
            long j2 = this.x;
            if (jLJ < j2) {
                State state = this.C;
                if (state == State.PREVIEWING || state == State.NONE) {
                    this.D = true;
                    LJJJLIIL(State.BEFORE_PREVIEW);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPlayProgressChanged 刚刚进入试看区间前: endPreviewCount=");
                    sb.append(this.w);
                    ALog.i("AbsPreviewListenerPresenter", StringBuilderCache.release(sb));
                    this.w++;
                    Aweme aweme5 = this.h;
                    Intrinsics.checkNotNull(aweme5);
                    LJJIFFI(aweme5);
                }
                this.D = true;
                LJJJLIIL(State.BEFORE_PREVIEW);
                return;
            }
            long j3 = this.y;
            long jLJ2 = param.LJ();
            if (j2 <= jLJ2 && jLJ2 <= j3) {
                State state2 = this.C;
                State state3 = State.PREVIEWING;
                if (state2 != state3) {
                    LJJJLIIL(state3);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onPlayProgressChanged 刚刚进入试看区间: startPreviewCount=");
                    sb2.append(this.v);
                    ALog.i("AbsPreviewListenerPresenter", StringBuilderCache.release(sb2));
                    int i = this.v + 1;
                    this.v = i;
                    if (i == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Aweme aweme6 = this.h;
                    Intrinsics.checkNotNull(aweme6);
                    LJJJJLI(z, aweme6, param, param.LJ() - this.x);
                }
                LJJJLIIL(state3);
                Aweme aweme7 = this.h;
                Intrinsics.checkNotNull(aweme7);
                Intrinsics.checkNotNullParameter(aweme7, "aweme");
                return;
            }
            if (param.LJ() > this.y) {
                State state4 = this.C;
                if (state4 == State.PREVIEWING || state4 == State.NONE) {
                    State state5 = State.BEFORE_PREVIEW;
                    this.D = true;
                    LJJJLIIL(State.AFTER_PREVIEW);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onPlayProgressChanged 刚刚超过试看区间: endPreviewCount=");
                    sb3.append(this.w);
                    ALog.i("AbsPreviewListenerPresenter", StringBuilderCache.release(sb3));
                    this.w++;
                    Aweme aweme8 = this.h;
                    Intrinsics.checkNotNull(aweme8);
                    LJJIFFI(aweme8);
                }
                this.D = true;
                LJJJLIIL(State.AFTER_PREVIEW);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public void LJJJJLI(boolean z, Aweme aweme, FeedPlayProgressParam param, long j) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(param, "param");
    }
}
