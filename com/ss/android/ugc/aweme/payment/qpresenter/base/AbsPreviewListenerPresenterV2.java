package com.ss.android.ugc.aweme.payment.qpresenter.base;

import X.AbstractC1321470kNq;
import X.C09EF;
import X.C1025120cfr;
import X.C1075890dzk;
import X.C1348700l5l;
import X.C1655810t56;
import X.C1684710tpi;
import X.C1685300tqf;
import X.C1685340tqj;
import X.C1685360tql;
import X.C1685370tqm;
import X.C1694220u53;
import X.C1694230u54;
import X.C1695330u6q;
import X.C1CZ5;
import X.C960790b06;
import X.C960800b07;
import X.C964790b6Y;
import X.InterfaceC1659530tB6;
import X.InterfaceC1685090tqK;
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
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentPreviewAutoOpenPageFixAB;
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
public abstract class AbsPreviewListenerPresenterV2 extends C1348700l5l implements C1CZ5, FeedPlayContextObserver {
    public final C1685370tqm A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean u = true;
    public final TransmitHandler v;
    public final Lazy w;
    public final Lazy x;
    public final C1685360tql y;
    public final C1685340tqj z;

    @Override // X.C1CZ5
    public final void LJI(Long l) {
    }

    @Override // X.C1CZ5
    public final void LJIJI() {
    }

    public abstract boolean LJJJJIZL();

    public boolean LJJJJJL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    public long getFeedPlayerContextFlags() {
        return FeedPlayContextObserver.D0;
    }

    public final FeedItemFragmentVM LJJJJI() {
        return (FeedItemFragmentVM) this.w.getValue();
    }

    public final boolean LJJJJL() {
        return Intrinsics.areEqual(this.g.LJJ().getPreviousPage(), "gold_page");
    }

    public final boolean LJJJJLI() {
        return Intrinsics.areEqual(this.g.LJJ().getEventType(), "playlet");
    }

    @Override // X.C1348700l5l
    public void LJJIZ() {
        FeedPlayerContext feedPlayerContext;
        ALog.i("AbsPreviewListenerPresenter", "UnBind 移除播放器回调");
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.g.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(this);
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 797));
        this.u = true;
    }

    public final InterfaceC1685090tqK LJJJZ() {
        String paymentEntranceKey = this.g.LJJ().getPaymentEntranceKey();
        IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
        String aid = null;
        if (iPaymentServiceLJIILJJIL == null) {
            return null;
        }
        Aweme aweme = this.h;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        Intrinsics.checkNotNull(paymentEntranceKey);
        return iPaymentServiceLJIILJJIL.LJI(aid, paymentEntranceKey);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0tqj] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0tqm] */
    public AbsPreviewListenerPresenterV2() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AbsPreviewListenerPresenterV2_<init>_uiHandler");
        this.v = transmitHandler;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 796));
        this.x = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 795));
        this.y = new C1685360tql(this);
        this.z = new AbstractC1321470kNq<C1075890dzk>() { // from class: X.0tqj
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
        this.A = new AbstractC1321470kNq<Boolean>() { // from class: X.0tqm
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                if (bool.booleanValue()) {
                    this.a.LJJJIL();
                }
            }
        };
        this.C = true;
        this.D = true;
    }

    public void LJJJIL() {
        FeedPlayerContext feedPlayerContext;
        FeedPlayerContext feedPlayerContext2;
        this.C = true;
        this.D = true;
        if (LJJJJIZL()) {
            ALog.i("AbsPreviewListenerPresenter", "onPageSelected 添加播放器回调");
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.g.mFeedContext;
            if (interfaceC1659530tB6 != null && (feedPlayerContext2 = interfaceC1659530tB6.feedPlayerContext()) != null) {
                feedPlayerContext2.observerForever(this);
            }
            InterfaceC1685090tqK interfaceC1685090tqKLJJJZ = LJJJZ();
            if (interfaceC1685090tqKLJJJZ != null) {
                interfaceC1685090tqKLJJJZ.LIZLLL(this);
            }
        } else {
            ALog.i("AbsPreviewListenerPresenter", "onPageSelected 移除播放器回调");
            InterfaceC1659530tB6 interfaceC1659530tB62 = this.g.mFeedContext;
            if (interfaceC1659530tB62 != null && (feedPlayerContext = interfaceC1659530tB62.feedPlayerContext()) != null) {
                feedPlayerContext.removeObserverForever(this);
            }
        }
        if (LJJJJJL()) {
            Aweme mAweme = this.h;
            Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
            LJJJJJL();
            boolean z = this.D;
        }
    }

    public void LJJJJ() {
        String eventType;
        FeedParam feedParamLJJ;
        FeedParam feedParamLJJ2;
        FeedPlayerContext feedPlayerContext;
        ALog.i("AbsPreviewListenerPresenter", "onPageUnSelected 移除播放器回调");
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.g.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(this);
        }
        this.u = true;
        String aid = this.h.getAid();
        if (aid == null) {
            aid = "";
        }
        Map<String, C1685300tqf> map = FeedPaymentTrackUtil.LIZJ;
        C1685300tqf c1685300tqf = (C1685300tqf) ((LinkedHashMap) map).get(aid);
        if (c1685300tqf != null) {
            String str = c1685300tqf.LIZIZ;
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
            if (Intrinsics.areEqual(str, StringBuilderCache.release(sb))) {
                map.remove(aid);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onPageUnSelected remove item ");
                sb2.append(c1685300tqf);
                sb2.append(" from TrackUtil");
                ALog.d("AbsPreviewListenerPresenter", StringBuilderCache.release(sb2));
            }
        }
        InterfaceC1685090tqK interfaceC1685090tqKLJJJZ = LJJJZ();
        if (interfaceC1685090tqKLJJJZ != null) {
            interfaceC1685090tqKLJJJZ.onHide();
        }
        this.D = true;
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

    public void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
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

    @Override // X.C1CZ5
    public final void LJFF(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJII(C960790b06 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJIILJJIL(C1695330u6q paymentData) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
    }

    @Override // X.C1CZ5
    public final void LJJ(C1694230u54 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJJI(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public void LJJJJLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // X.C1CZ5
    public final void LJJJLZIJ(C964790b6Y params) {
        Intrinsics.checkNotNullParameter(params, "params");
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

    @Override // X.C1CZ5
    public void LJIIJ(C960800b07 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!this.B) {
            boolean z = this.C;
            Aweme mAweme = this.h;
            Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
            LJJJLL(z, mAweme, params);
        }
        this.B = true;
        boolean z2 = this.C;
        Aweme mAweme2 = this.h;
        Intrinsics.checkNotNullExpressionValue(mAweme2, "mAweme");
        LJJJLIIL(z2, mAweme2, params);
    }

    @Override // X.C1CZ5
    public final void LJIILIIL(C1684710tpi params) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!((Boolean) FeedPaymentPreviewAutoOpenPageFixAB.LIZ.getValue()).booleanValue() || this.D || this.B) {
            boolean z2 = this.D;
            Aweme mAweme = this.h;
            Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
            Boolean boolValueOf = Boolean.valueOf(LJJJJJL());
            if (this.D && !this.B) {
                z = true;
            } else {
                z = false;
            }
            LJJJJZ(z2, mAweme, params, boolValueOf, Boolean.valueOf(z));
            Intrinsics.checkNotNullExpressionValue(this.h, "mAweme");
            LJJJJJL();
            boolean z3 = this.D;
        }
        this.D = false;
        this.B = false;
    }

    @Override // X.C1348700l5l
    public void LJJIJLIJ(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        C1655810t56 c1655810t56;
        QArchLiveData<C1075890dzk> qArchLiveData;
        Context context;
        FragmentActivity fragmentActivityTryAsFragmentActivity;
        QContext qContext = getQContext();
        IPinchViewModel pinchViewModel = null;
        if (qContext != null && (context = qContext.context()) != null && (fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context)) != null) {
            pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(fragmentActivityTryAsFragmentActivity, this.i);
        }
        boolean z = false;
        if (pinchViewModel != null && pinchViewModel.Eg1() && fragment != null && (c1655810t56 = (C1655810t56) this.x.getValue()) != null && (qArchLiveData = c1655810t56.s) != null) {
            qArchLiveData.observe(fragment, this.z, true);
        }
        if (this.f != null && fragment != null) {
            FeedItemFragmentVM feedItemFragmentVMLJJJJI = LJJJJI();
            if (feedItemFragmentVMLJJJJI != null && (qLiveData2 = feedItemFragmentVMLJJJJI.b) != null && qLiveData2.getValue() != null) {
                z = true;
            }
            FeedItemFragmentVM feedItemFragmentVMLJJJJI2 = LJJJJI();
            if (feedItemFragmentVMLJJJJI2 != null && (qLiveData = feedItemFragmentVMLJJJJI2.b) != null) {
                qLiveData.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.0tqk
                    @Override // X.AbstractC1321470kNq
                    public final void LIZ(Boolean bool) {
                        boolean zBooleanValue = bool.booleanValue();
                        if (this.a.hasBind()) {
                            C1685360tql c1685360tql = this.a.y;
                            if (zBooleanValue) {
                                c1685360tql.a.LJJJIL();
                            } else {
                                c1685360tql.a.LJJJJ();
                            }
                        }
                    }
                }, z);
            }
        }
    }

    @Override // X.C1348700l5l
    public void LJJJ(VideoItemParams videoItemParams) {
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedItemFragmentVMLJJJJI;
        QLiveData<Boolean> qLiveData2;
        String operatorClzName;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder currentViewHolderP;
        Aweme originalAweme;
        FeedParam feedParamLJJ;
        if (C09EF.LIZIZ(this.i)) {
            VideoItemParams videoItemParams2 = this.g;
            if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
                operatorClzName = feedParamLJJ.getOperatorClzName();
            } else {
                operatorClzName = null;
            }
            if (Intrinsics.areEqual(operatorClzName, "ExtDetailChatOperator") && (interfaceC1659530tB6 = this.g.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (originalAweme = currentViewHolderP.getOriginalAweme()) != null) {
                originalAweme.isForwardAweme();
            }
        }
        if (this.f == null && (feedItemFragmentVMLJJJJI = LJJJJI()) != null && (qLiveData2 = feedItemFragmentVMLJJJJI.b) != null) {
            C1025120cfr feedItemFragment = this.g.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            qLiveData2.observe(feedItemFragment, this.y);
        }
        FeedItemFragmentVM feedItemFragmentVMLJJJJI2 = LJJJJI();
        if (feedItemFragmentVMLJJJJI2 != null && (qLiveData = feedItemFragmentVMLJJJJI2.d) != null) {
            C1025120cfr feedItemFragment2 = this.g.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
            qLiveData.observe(feedItemFragment2, this.A);
        }
    }

    @Override // X.C1348700l5l
    public void LJJIL(View view, VideoItemParams videoItemParams) {
        Aweme aweme = this.h;
        if (aweme != null) {
            aweme.getAid();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void VC(FeedPlayProgressParam param, String str) {
        float duration;
        Video video;
        Intrinsics.checkNotNullParameter(param, "param");
        if (this.u) {
            Aweme mAweme = this.h;
            Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
            LJJJJLL(mAweme);
            this.u = false;
        }
        InterfaceC1685090tqK interfaceC1685090tqKLJJJZ = LJJJZ();
        if (interfaceC1685090tqKLJJJZ != null) {
            long jLJ = param.LJ();
            float fLJ = param.LJ();
            Aweme aweme = this.h;
            if (aweme != null && (video = aweme.getVideo()) != null) {
                duration = video.getDuration();
            } else {
                duration = 0.0f;
            }
            interfaceC1685090tqKLJJJZ.LJIIIZ(fLJ / duration, jLJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public void LJJJLIIL(boolean z, Aweme aweme, C960800b07 params) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public void LJJJLL(boolean z, Aweme aweme, C960800b07 params) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public void LJJJJZ(boolean z, Aweme aweme, C1684710tpi params, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
    }
}
