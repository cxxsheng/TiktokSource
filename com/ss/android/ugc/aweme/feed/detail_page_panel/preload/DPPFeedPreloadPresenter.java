package com.ss.android.ugc.aweme.feed.detail_page_panel.preload;

import X.C03VX;
import X.C1025120cfr;
import X.C1229360hzH;
import X.C1229410hzM;
import X.C1229530hzY;
import X.C1232400i4B;
import X.C1399210mPE;
import X.C1688950twY;
import X.C1700210uEi;
import X.C818150VwQ;
import X.InterfaceC1121400fB9;
import X.InterfaceC1659530tB6;
import X.RunnableC1399220mPF;
import Y.AObjectS166S0100000_29;
import android.app.Activity;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.awemeservice.AwemeCollectEventDispatcherServiceImp;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.detail_page_panel.preload.DPPFeedPreloadPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.preload.DetailPagePanelDataPreloader;
import com.ss.android.ugc.aweme.feed.detail_page_panel.preload.SingleColumnFeedPreloadOptAB;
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
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS177S0101000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DPPFeedPreloadPresenter extends C818150VwQ {
    public C1229530hzY a;
    public FeedItemFragmentVM b;
    public String c;
    public final TransmitHandler d;
    public Disposable e;
    public boolean f;
    public final RunnableC1399220mPF g;
    public final C1399210mPE h;
    public final Lazy i;
    public final C1688950twY j;
    public final AObjectS166S0100000_29 k;

    public final boolean U() {
        Aweme aweme;
        String eventType;
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null) {
            return false;
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null && (c1025120cfr = videoItemParams2.feedItemFragment) != null && !c1025120cfr.isAdded()) {
            return false;
        }
        VideoItemParams videoItemParams3 = this.videoItemParams;
        if (videoItemParams3 != null) {
            eventType = videoItemParams3.getEventType();
        } else {
            eventType = null;
        }
        if (!DetailPagePanelProxy.LJII(aweme, eventType) || C03VX.LIZ(aweme)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0mPF] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0mPE] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0twY] */
    public DPPFeedPreloadPresenter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DPPFeedPreloadPresenter_<init>_mainHandler");
        this.d = transmitHandler;
        this.g = new Runnable() { // from class: X.0mPF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String aid;
                DPPFeedPreloadPresenter dPPFeedPreloadPresenter = this.a;
                VideoItemParams videoItemParams = dPPFeedPreloadPresenter.videoItemParams;
                if (videoItemParams != null && dPPFeedPreloadPresenter.c != null) {
                    Aweme aweme = videoItemParams.getAweme();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(aid, this.a.c)) {
                        DPPFeedPreloadPresenter dPPFeedPreloadPresenter2 = this.a;
                        dPPFeedPreloadPresenter2.T(0, dPPFeedPreloadPresenter2.videoItemParams);
                    }
                }
            }
        };
        this.h = new FeedPlayContextObserver() { // from class: X.0mPE
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.FLAG_RenderFirstFrame;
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

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam param) {
                String aid;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(param, "param");
                if (param.getId() == null) {
                    return;
                }
                String id = param.getId();
                VideoItemParams videoItemParams = this.a.videoItemParams;
                if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(id, aid) && this.a.U()) {
                    this.a.c = param.getId();
                    DPPFeedPreloadPresenter dPPFeedPreloadPresenter = this.a;
                    TransmitHandler transmitHandler2 = dPPFeedPreloadPresenter.d;
                    RunnableC1399220mPF runnableC1399220mPF = dPPFeedPreloadPresenter.g;
                    Lazy lazy = SingleColumnFeedPreloadOptAB.LIZIZ;
                    transmitHandler2.postDelayed(runnableC1399220mPF, ((C1700210uEi) lazy.getValue()).LIZ());
                    DPPFeedPreloadPresenter dPPFeedPreloadPresenter2 = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRenderFirstFrame: 首帧播放，发起延时预加载任务，延时时间 ");
                    sb.append(((C1700210uEi) lazy.getValue()).LIZ());
                    StringBuilderCache.release(sb);
                    dPPFeedPreloadPresenter2.getClass();
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
        this.i = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(this, 299));
        this.j = new InterfaceC1121400fB9() { // from class: X.0twY
            @Override // X.InterfaceC1121400fB9
            public final void po(IAwemeCollectEventDispatcher.CollectEventReason collectEventReason, Aweme aweme, boolean z) {
                String aid;
                Aweme aweme2;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                String aid2 = aweme.getAid();
                VideoItemParams videoItemParams = this.a.videoItemParams;
                if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid2, aid) && z && this.a.U()) {
                    DPPFeedPreloadPresenter dPPFeedPreloadPresenter = this.a;
                    dPPFeedPreloadPresenter.T(4, dPPFeedPreloadPresenter.videoItemParams);
                }
            }
        };
        this.k = new AObjectS166S0100000_29(this, 128);
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData2;
        QmiHandler.removeCallbacks2(this.d, this.g);
        FeedItemFragmentVM feedItemFragmentVM2 = this.b;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.V) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE) && (feedItemFragmentVM = this.b) != null && (qLiveData2 = feedItemFragmentVM.V) != null) {
            qLiveData2.setValue(Boolean.FALSE);
        }
        this.a = null;
        this.b = null;
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.e;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.e = null;
        }
        if (this.f) {
            C1229360hzH.LIZ(QPresenterKt.getActivity(this), true);
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        if (fragment == null) {
            return;
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.observer(fragment, this.h);
        }
        FeedItemFragmentVM feedItemFragmentVM = this.b;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, this.k);
        }
        AwemeCollectEventDispatcherServiceImp.LIZJ().LIZ(this.j, fragment);
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams == null || (c1025120cfr = videoItemParams.feedItemFragment) == null || !U()) {
            return;
        }
        this.a = C1229410hzM.LIZLLL(c1025120cfr);
        this.b = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
        this.e = C1232400i4B.LIZ.observe((Consumer) this.i.getValue());
    }

    public final void V(int i, VideoItemParams videoItemParams) {
        Activity activityP;
        if (videoItemParams == null) {
            return;
        }
        DetailPagePanelDataPreloader.LIZJ(DetailPagePanelDataPreloader.PreloadSource.ON_SMART, QPresenterKt.getActivity(this), videoItemParams);
        this.f = true;
        InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 != null && (activityP = interfaceC1659530tB6.getActivityP()) != null) {
            C1229360hzH.LIZLLL(activityP, "smart_preload");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T(final int i, VideoItemParams videoItemParams) {
        Aweme aweme;
        int iAreEqual;
        boolean z;
        QLiveData<Boolean> qLiveData;
        QLiveData<DetailPagePanelFlow> qLiveData2;
        DetailPagePanelFlow value;
        MutableLiveData<Boolean> mutableLiveData;
        QLiveData<Boolean> qLiveData3;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = this.b;
        if (feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.V) != null) {
            iAreEqual = Intrinsics.areEqual(qLiveData3.getValue(), Boolean.TRUE);
        } else {
            iAreEqual = 0;
        }
        Lazy lazy = SingleColumnFeedPreloadOptAB.LIZIZ;
        List<Integer> listLIZLLL = ((C1700210uEi) lazy.getValue()).LIZLLL();
        if (listLIZLLL == null) {
            listLIZLLL = CollectionsKt__CollectionsKt.arrayListOf(0);
        }
        if (!listLIZLLL.contains(Integer.valueOf(i))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("相关推荐预加载检测不通过，不允许的触发类型=");
            sb.append(i);
            StringBuilderCache.release(sb);
            return;
        }
        if (((C1700210uEi) lazy.getValue()).LIZJ() && iAreEqual == 0) {
            return;
        }
        C1229530hzY c1229530hzY = this.a;
        Boolean value2 = null;
        if (c1229530hzY != null && (qLiveData2 = c1229530hzY.l) != null && (value = qLiveData2.getValue()) != null) {
            if (!((ArrayList) value.nl1()).isEmpty()) {
                return;
            }
            BaseDataFlowViewModel<T, K>.a aVar = value.f10126t;
            if (aVar != null && (mutableLiveData = BaseDataFlowViewModel.this.c) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                return;
            }
        }
        SmartService service = SmartServiceManager.Companion.instance().getService("smart_related_rec_preload");
        if (service != null && service.enable()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("端智能 service 是否可用 ");
        sb2.append(z);
        StringBuilderCache.release(sb2);
        if (z) {
            SmartInputData smartInputData = new SmartInputData(0, 1, null);
            Map<String, Object> mapImportantMap = smartInputData.importantMap();
            smartInputData.LJII = aweme;
            String eventType = videoItemParams.getEventType();
            if (eventType == null) {
                eventType = "";
            }
            mapImportantMap.put("enter_from", eventType);
            mapImportantMap.put("trigger_type", Integer.valueOf(i));
            mapImportantMap.put("title_spread", Integer.valueOf(iAreEqual));
            final String aid = aweme.getAid();
            if (service != null) {
                service.runAsync(smartInputData, new SmartService.Callback() { // from class: X.0uEh
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        Float value3;
                        Float f;
                        Aweme aweme2;
                        DPPFeedPreloadPresenter dPPFeedPreloadPresenter = this.LIZ;
                        String str = aid;
                        int i2 = i;
                        dPPFeedPreloadPresenter.getClass();
                        if (smartOutputData != null && smartOutputData.success()) {
                            VideoItemParams videoItemParams2 = dPPFeedPreloadPresenter.videoItemParams;
                            String aid2 = null;
                            if (videoItemParams2 != null && (aweme2 = videoItemParams2.getAweme()) != null) {
                                aid2 = aweme2.getAid();
                            }
                            if (Intrinsics.areEqual(str, aid2) && (value3 = smartOutputData.getValue()) != null) {
                                float fFloatValue = value3.floatValue();
                                Object extData = smartOutputData.getExtData("threshold");
                                if ((extData instanceof Float) && (f = (Float) extData) != null) {
                                    float fFloatValue2 = f.floatValue();
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("端智能预测结果 score：");
                                    sb3.append(fFloatValue);
                                    sb3.append(" threshold：");
                                    sb3.append(fFloatValue2);
                                    sb3.append(" triggerType：");
                                    sb3.append(i2);
                                    StringBuilderCache.release(sb3);
                                    if (fFloatValue >= fFloatValue2) {
                                        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                                            dPPFeedPreloadPresenter.V(i2, dPPFeedPreloadPresenter.videoItemParams);
                                        } else {
                                            NoticeSessionUtilsKt.runOnMain(dPPFeedPreloadPresenter, new ALambdaS177S0101000_33(dPPFeedPreloadPresenter, i2, 1));
                                        }
                                    }
                                }
                            }
                        }
                    }
                });
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("发起端智能预加载 triggerType ");
            sb3.append(i);
            sb3.append(" 描述区是否有展开按钮 ");
            FeedItemFragmentVM feedItemFragmentVM2 = this.b;
            if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.V) != null) {
                value2 = qLiveData.getValue();
            }
            sb3.append(value2);
            StringBuilderCache.release(sb3);
        }
    }
}
