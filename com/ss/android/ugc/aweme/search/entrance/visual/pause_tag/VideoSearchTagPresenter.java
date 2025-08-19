package com.ss.android.ugc.aweme.search.entrance.visual.pause_tag;

import X.AbstractC21647719h2;
import X.C039M;
import X.C03HC;
import X.C0K2W;
import X.C0US9;
import X.C1025120cfr;
import X.C1223320hpX;
import X.C1223350hpa;
import X.C1223360hpb;
import X.C1223370hpc;
import X.C1223410hpg;
import X.C1223420hph;
import X.C1351460lAD;
import X.C1398280mNj;
import X.C1679780thl;
import X.C1IUN;
import X.C20279914Gs;
import X.C3271018o;
import X.C565630M0g;
import X.C818150VwQ;
import X.InterfaceC1659530tB6;
import X.InterfaceC1666610tMW;
import Y.AContinuationS310S0200000_26;
import Y.AObjectS164S0100000_26;
import Y.AObserverS256S0100000_26;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.desc.VideoDescConstants$Status;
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
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feed.vm.SearchVTagViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.land.IHomePageTabsChangeService;
import com.ss.android.ugc.aweme.homepage.landing.listen.HomePageTabsOnSelectDelegte;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.VideoSearchTagPresenter;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagExitUtil;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagContainerFixAB;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagDefaultTagEnable;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagOptimizeAB;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagOptimizeV2AB;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagPitayaConfig;
import com.ss.android.ugc.aweme.search.tag.helper.TagOriginHelper;
import com.ss.android.ugc.aweme.search.tag.mob.SearchVisionVideoTagMonitorEvent;
import com.ss.android.ugc.aweme.search.tag.network.model.request.SearchVTagRequest;
import com.ss.android.ugc.aweme.search.tag.network.model.response.SearchVTagResponse;
import com.ss.android.ugc.aweme.search.tag.network.repo.SearchVTagRepository;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.TagCoordination;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ugc.aweme.VSearchTagStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS139S0110000_26;
import kotlin.jvm.internal.ALambdaS28S0600000_26;
import kotlin.jvm.internal.ALambdaS51S0210000_26;
import kotlin.jvm.internal.ALambdaS58S0500000_26;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class VideoSearchTagPresenter extends C818150VwQ implements ByteXGenericLifecycleObserver {
    public volatile String a;
    public boolean b;
    public C1679780thl c;
    public FeedItemFragmentVM d;
    public NextLiveData<Pair<String, Boolean>> e;
    public FrameLayout g;
    public List<SearchTagView> i;
    public IHomePageTabsChangeService l;

    /* renamed from: m, reason: collision with root package name */
    public int f12116m;
    public AbstractC21647719h2 n;
    public String o;
    public String p;
    public boolean q;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(747));
    public float h = -1.0f;
    public final C20279914Gs j = new C20279914Gs();
    public ArrayList<SearchVTagInfo> k = new ArrayList<>();
    public final C1398280mNj r = new FeedPlayContextObserver() { // from class: X.0mNj
        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
        public final long getFeedPlayerContextFlags() {
            return FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.C0 | FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_RenderFirstFrame;
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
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
            Intrinsics.checkNotNullParameter(param, "param");
            this.a.i0();
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Na(FeedResumePlayParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            if (!this.a.f0() || this.a.Z()) {
                return;
            }
            this.a.i0();
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void LI(FeedPausePlayParam param) throws JSONException {
            Intrinsics.checkNotNullParameter(param, "param");
            if (!this.a.e0() || this.a.Z() || Intrinsics.areEqual(param.isPauseCompleted(), Boolean.TRUE)) {
                return;
            }
            VideoSearchTagPresenter videoSearchTagPresenter = this.a;
            Long lLIZJ = param.LIZJ();
            Integer num = (Integer) videoSearchTagPresenter.videoItemParams.mFeedContext.feedPlayerContext().LJIIJ().execCommand(PlayerCommand.Getter.PlayTimeSync.INSTANCE);
            if (num != null && num.intValue() > 0) {
                videoSearchTagPresenter.h = num.intValue();
            } else if (lLIZJ != null && lLIZJ.longValue() > 0) {
                videoSearchTagPresenter.h = lLIZJ.longValue();
            }
            if (videoSearchTagPresenter.f12116m == 0) {
                videoSearchTagPresenter.W("pause", new ALambdaS139S0110000_26(videoSearchTagPresenter, false, 6));
            } else {
                videoSearchTagPresenter.T(false);
            }
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Pz(FeedPlayProgressParam param) throws JSONException {
            Aweme aweme;
            VSearchTagStruct vSearchTagStruct;
            Intrinsics.checkNotNullParameter(param, "param");
            if (!this.a.f0() || this.a.Z()) {
                return;
            }
            this.a.h = (param.LIZLLL() * param.LJFF()) / 100;
            VideoItemParams videoItemParams = this.a.videoItemParams;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (vSearchTagStruct = aweme.vtagSearch) != null) {
                int i = vSearchTagStruct.vtagDelayTs;
                VideoSearchTagPresenter videoSearchTagPresenter = this.a;
                if (videoSearchTagPresenter.f12116m == 0 && videoSearchTagPresenter.h > i) {
                    videoSearchTagPresenter.W("auto", null);
                }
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

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    public final C1223350hpa X() {
        return (C1223350hpa) this.f.getValue();
    }

    public final boolean Z() {
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM = this.d;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE) && q0()) {
            return false;
        }
        return true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        this.q = true;
        List<SearchTagView> list = this.i;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((SearchTagView) it.next()).LIZIZ();
            }
        }
    }

    public final void Y() {
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        List<SearchTagView> list = this.i;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((SearchTagView) it.next()).LIZIZ();
            }
        }
        this.a = null;
        this.b = false;
    }

    public final boolean e0() {
        Aweme aweme;
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 == null || (aweme = videoItemParams2.getAweme()) == null || (videoItemParams = this.videoItemParams) == null || (interfaceC1659530tB6 = videoItemParams.mFeedContext) == null || (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) == null || !feedPlayerContext.LJIJI(aweme)) {
            return false;
        }
        return true;
    }

    public final boolean f0() {
        Aweme aweme;
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 == null || (aweme = videoItemParams2.getAweme()) == null || (videoItemParams = this.videoItemParams) == null || (interfaceC1659530tB6 = videoItemParams.mFeedContext) == null || (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) == null || !feedPlayerContext.LJIJJLI(aweme)) {
            return false;
        }
        return true;
    }

    public final void i0() {
        List<SearchTagView> list = this.i;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((SearchTagView) it.next()).LIZIZ();
            }
        }
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        this.i = null;
        this.a = null;
        this.b = false;
    }

    public final void n0() {
        String eventType;
        if (this.i != null && (!r0.isEmpty())) {
            VideoItemParams videoItemParams = this.videoItemParams;
            Aweme aweme = null;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null) {
                aweme = videoItemParams2.getAweme();
            }
            C039M.LIZ(aweme, Integer.valueOf((int) this.h), eventType);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        List<SearchTagView> list;
        this.q = false;
        FrameLayout frameLayout = this.g;
        if (frameLayout != null && frameLayout.getVisibility() == 0 && (list = this.i) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((SearchTagView) it.next()).LJI();
            }
        }
    }

    public final void p0() {
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        List<SearchTagView> list = this.i;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((SearchTagView) it.next()).LJI();
            }
        }
    }

    public final boolean q0() {
        String strBl1;
        AbstractC21647719h2 abstractC21647719h2 = this.n;
        String str = null;
        if (abstractC21647719h2 != null) {
            strBl1 = abstractC21647719h2.bl1();
        } else {
            strBl1 = null;
        }
        if (Intrinsics.areEqual(strBl1, this.o)) {
            AbstractC21647719h2 abstractC21647719h22 = this.n;
            if (abstractC21647719h22 != null) {
                str = abstractC21647719h22.j;
            }
            if (Intrinsics.areEqual(str, this.p)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void k0() {
        C20279914Gs c20279914Gs;
        InterfaceC1666610tMW interfaceC1666610tMW = this.videoItemParams.feedShareComponent;
        boolean z = false;
        if (interfaceC1666610tMW != null && interfaceC1666610tMW.r3()) {
            z = true;
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && videoItemParams.mFeedAllScreenHelper != null && z) {
            c20279914Gs = videoItemParams.mFeedAllScreenHelper;
        } else {
            c20279914Gs = this.j;
        }
        c20279914Gs.LJIJJLI(getQContext().context(), this.videoItemParams.getAweme(), this.g, VideoViewHolder.LJJJZ(this.videoItemParams), VideoViewHolder.LJJLIIIIJ(this.videoItemParams), this.videoItemParams.getEventType());
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        Fragment fragment;
        FragmentActivity activity;
        Lifecycle lifecycle;
        String aid;
        Aweme aweme;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(this.r);
        }
        IHomePageTabsChangeService iHomePageTabsChangeService = this.l;
        if (iHomePageTabsChangeService != null) {
            iHomePageTabsChangeService.removeAllHomePageTabsChangeListener();
        }
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        this.n = null;
        this.o = null;
        this.p = null;
        NextLiveData<Pair<String, Boolean>> nextLiveData = this.e;
        if (nextLiveData != null) {
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 == null || (aweme = videoItemParams2.getAweme()) == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            nextLiveData.setValue(new Pair<>(aid, Boolean.TRUE));
        }
        VideoItemParams videoItemParams3 = this.videoItemParams;
        if (videoItemParams3 != null && (fragment = videoItemParams3.fragment) != null && (activity = fragment.getActivity()) != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        this.a = null;
        this.b = false;
    }

    @Subscribe
    public final void onEvent(C1223420hph c1223420hph) {
        if (c1223420hph != null && c1223420hph.LIZ) {
            i0();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAutoScanWhenPausedEvent(C0US9 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            p0();
        } else {
            Y();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDislikeAwemeEvent(C1351460lAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            Y();
        } else {
            p0();
        }
    }

    public final PointF V(TagCoordination tagCoordination) {
        Float f;
        if (tagCoordination != null && (f = tagCoordination.x) != null) {
            float fFloatValue = f.floatValue();
            Float f2 = tagCoordination.y;
            if (f2 != null) {
                float fFloatValue2 = f2.floatValue();
                FrameLayout frameLayout = this.g;
                if (frameLayout != null) {
                    int width = frameLayout.getWidth();
                    if (this.g != null) {
                        return new PointF(width * fFloatValue, r0.getHeight() * fFloatValue2);
                    }
                }
            }
        }
        return null;
    }

    public final void a0(boolean z) throws JSONException {
        String aid;
        Aweme aweme;
        JSONObject jSONObject = new JSONObject();
        VideoItemParams videoItemParams = this.videoItemParams;
        Boolean boolValueOf = null;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        jSONObject.put("aweme_id", aid);
        jSONObject.put(Scene.SCENE_SERVICE, UGCMonitor.TYPE_VIDEO);
        jSONObject.put("model_timeout", Intrinsics.areEqual(this.a, "timeout"));
        if (this.i != null) {
            boolValueOf = Boolean.valueOf(!r0.isEmpty());
        }
        jSONObject.put("tag_show", boolValueOf);
        jSONObject.put("pause_time", Float.valueOf(this.h));
        jSONObject.put("is_model_result", z);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("visual_search_pause_default_tag_show", jSONObject, "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.VideoSearchTagPresenter", "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.VideoSearchTagPresenter", "performPauseDefaultTagMobAction", "(Z)V", "0");
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Fragment fragment2;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Float> mutableLiveData2;
        QLiveData<Integer> doAdaptation;
        QLiveData<C1223410hpg> qLiveData;
        QLiveData<Boolean> qLiveData2;
        MutableLiveData<Pair<VideoDescConstants$Status, Integer>> mutableLiveData3;
        QLiveData<Boolean> qLiveData3;
        super.observeVM(fragment);
        if (fragment == null) {
            return;
        }
        if (ViewLeakFixV3.LIZ()) {
            fragment2 = fragment;
        } else {
            fragment2 = this.videoItemParams.fragment;
        }
        CleanModeExecutor.INSTANCE.observeHolderClean(fragment2, this.videoItemParams.getEventType(), new AObjectS164S0100000_26(this, 155));
        NextLiveData<Pair<String, Boolean>> nextLiveData = this.e;
        if (nextLiveData != null) {
            nextLiveData.observe(fragment, new C0K2W(new ALambdaS910S0100000_26(this, 531)));
        }
        FeedItemFragmentVM feedItemFragmentVM = this.d;
        if (feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.b) != null) {
            qLiveData3.observe(fragment, new AObserverS256S0100000_26(this, 90));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.d;
        if (feedItemFragmentVM2 != null && (mutableLiveData3 = feedItemFragmentVM2.L5) != null) {
            mutableLiveData3.observe(fragment, new C0K2W(new ALambdaS910S0100000_26(this, 532)));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.d;
        if (feedItemFragmentVM3 != null && (qLiveData2 = feedItemFragmentVM3.R4) != null) {
            qLiveData2.observe(fragment, new AObserverS256S0100000_26(this, 91));
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.d;
        if (feedItemFragmentVM4 != null && (qLiveData = feedItemFragmentVM4.C5) != null) {
            qLiveData.observe(fragment, new AObserverS256S0100000_26(this, 92));
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.d;
        if (feedItemFragmentVM5 != null && (doAdaptation = feedItemFragmentVM5.getDoAdaptation()) != null) {
            doAdaptation.observe(fragment, new AObserverS256S0100000_26(this, 93));
        }
        C1679780thl c1679780thl = this.c;
        if (c1679780thl != null && (mutableLiveData2 = c1679780thl.n) != null) {
            mutableLiveData2.observe(fragment, new C0K2W(new ALambdaS908S0100000_24(this, 615)));
        }
        C1679780thl c1679780thl2 = this.c;
        if (c1679780thl2 != null && (mutableLiveData = c1679780thl2.o) != null) {
            mutableLiveData.observe(fragment, new C0K2W(new ALambdaS910S0100000_26(this, 533)));
        }
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        C03HC.LIZ().LIZIZ.observe(fragment, new C0K2W(new ALambdaS910S0100000_26(this, 529)), false);
        FeedItemFragmentVM feedItemFragmentVM6 = this.d;
        if (feedItemFragmentVM6 != null && (mutableLiveDataYk1 = feedItemFragmentVM6.Yk1()) != null) {
            mutableLiveDataYk1.observe(fragment, new C0K2W(new ALambdaS910S0100000_26(this, 530)));
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        C1025120cfr c1025120cfr;
        Fragment fragment;
        Lifecycle lifecycle;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        String strBl1;
        NextLiveData<Pair<String, Boolean>> searchVTagVisible;
        super.onBindSafe(qModel);
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (fragment = videoItemParams.fragment) != null) {
            if (this.g == null) {
                this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ij7);
            }
            k0();
            if (this.c == null) {
                this.c = (C1679780thl) ViewModelProviders.of(QPresenterKt.getActivity(this)).get(C1679780thl.class);
            }
            if (this.d == null) {
                this.d = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
            }
            String str = null;
            if (this.e == null) {
                SearchVTagViewModel searchVTagViewModel = SearchVTagViewModel.Companion.get(fragment);
                if (searchVTagViewModel != null) {
                    searchVTagVisible = searchVTagViewModel.getSearchVTagVisible();
                } else {
                    searchVTagVisible = null;
                }
                this.e = searchVTagVisible;
            }
            if (this.l == null) {
                this.l = HomePageTabsOnSelectDelegte.LIZ();
            }
            FragmentActivity activity = c1025120cfr.getActivity();
            if (activity != null) {
                AbstractC21647719h2.w.getClass();
                AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
                this.n = abstractC21647719h2LIZ;
                if (abstractC21647719h2LIZ != null) {
                    strBl1 = abstractC21647719h2LIZ.bl1();
                } else {
                    strBl1 = null;
                }
                this.o = strBl1;
                AbstractC21647719h2 abstractC21647719h2 = this.n;
                if (abstractC21647719h2 != null) {
                    str = abstractC21647719h2.j;
                }
                this.p = str;
            }
            if (!EventBusWrapper.isRegistered(this)) {
                EventBusWrapper.register(this);
            }
            IHomePageTabsChangeService iHomePageTabsChangeService = this.l;
            if (iHomePageTabsChangeService != null) {
                iHomePageTabsChangeService.registerHomePageTabsChangeListener(new ALambdaS910S0100000_26(this, 534));
            }
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                feedPlayerContext.observerForever(this.r);
            }
            FragmentActivity activity2 = fragment.getActivity();
            if (activity2 != null && (lifecycle = activity2.getLifecycle()) != null) {
                lifecycle.addObserver(this);
            }
        }
    }

    public final void T(boolean z) {
        boolean z2;
        Boolean boolValueOf;
        SearchVTagInfo next;
        SearchVTagInfo next2;
        Aweme aweme;
        Aweme aweme2;
        VSearchTagStruct vSearchTagStruct;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        SearchVTagInfo next3;
        int iIntValue;
        Integer numLIZIZ;
        String str;
        VideoItemParams videoItemParams;
        Aweme aweme3;
        String aid;
        Aweme aweme4;
        VSearchTagStruct vSearchTagStruct2;
        Aweme aweme5;
        VSearchTagStruct vSearchTagStruct3;
        Integer numLIZ;
        final VideoSearchTagPresenter videoSearchTagPresenter = this;
        if (!videoSearchTagPresenter.o0(true, z)) {
            return;
        }
        if (((Boolean) SearchVisionTagContainerFixAB.LIZ.getValue()).booleanValue()) {
            videoSearchTagPresenter.k0();
        }
        FrameLayout frameLayout = videoSearchTagPresenter.g;
        if (frameLayout != null) {
            videoSearchTagPresenter.i0();
            C1223360hpb c1223360hpb = (C1223360hpb) SearchVisionTagPitayaConfig.LIZIZ.getValue();
            if (c1223360hpb != null && (numLIZ = c1223360hpb.LIZ()) != null && numLIZ.intValue() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            String aid2 = null;
            Object obj = null;
            aid2 = null;
            if (z2) {
                Lazy lazy = SearchVisionTagDefaultTagEnable.LIZ;
                VideoItemParams videoItemParams2 = videoSearchTagPresenter.videoItemParams;
                if (videoItemParams2 != null && (aweme5 = videoItemParams2.getAweme()) != null && (vSearchTagStruct3 = aweme5.vtagSearch) != null) {
                    boolValueOf2 = Boolean.valueOf(vSearchTagStruct3.defaultVtagEnable);
                } else {
                    boolValueOf2 = null;
                }
                if (SearchVisionTagDefaultTagEnable.LIZ(boolValueOf2)) {
                    final ALambdaS51S0210000_26 aLambdaS51S0210000_26 = new ALambdaS51S0210000_26(videoSearchTagPresenter, z, frameLayout, 4);
                    FrameLayout frameLayout2 = videoSearchTagPresenter.g;
                    if (frameLayout2 != null) {
                        final ArrayList arrayList = new ArrayList();
                        final JSONObject jSONObject = new JSONObject();
                        final List<SearchVTagInfo> listD0 = videoSearchTagPresenter.d0(frameLayout2, arrayList, jSONObject);
                        if (SearchVisionTagDefaultTagEnable.LIZ(Boolean.TRUE) && (!arrayList.isEmpty())) {
                            videoSearchTagPresenter.c0(listD0, arrayList, jSONObject);
                            videoSearchTagPresenter.i = arrayList;
                            aLambdaS51S0210000_26.invoke(Boolean.FALSE);
                            return;
                        }
                        if (!SearchVisionTagDefaultTagEnable.LIZ(Boolean.TRUE)) {
                            return;
                        }
                        VideoItemParams videoItemParams3 = videoSearchTagPresenter.videoItemParams;
                        if (videoItemParams3 != null && (aweme4 = videoItemParams3.getAweme()) != null && (vSearchTagStruct2 = aweme4.vtagSearch) != null) {
                            boolValueOf3 = Boolean.valueOf(vSearchTagStruct2.defaultVtagEnable);
                        } else {
                            boolValueOf3 = null;
                        }
                        if (!SearchVisionTagDefaultTagEnable.LIZ(boolValueOf3) || !arrayList.isEmpty()) {
                            return;
                        }
                        Iterator<SearchVTagInfo> it = videoSearchTagPresenter.k.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next3 = it.next();
                                SearchVTagInfo searchVTagInfo = next3;
                                if (StringsKt__StringsJVMKt.equals$default(searchVTagInfo.tagUid, "search_same_item", false, 2, null) || StringsKt__StringsJVMKt.equals$default(searchVTagInfo.tagUid, "search_select_item", false, 2, null)) {
                                    break;
                                }
                            } else {
                                next3 = null;
                                break;
                            }
                        }
                        SearchVTagInfo searchVTagInfo2 = next3;
                        if (searchVTagInfo2 != null && (!Intrinsics.areEqual(searchVTagInfo2.tagUid, "search_select_item") || ((videoItemParams = videoSearchTagPresenter.videoItemParams) != null && (aweme3 = videoItemParams.getAweme()) != null && (aid = aweme3.getAid()) != null && SearchTagExitUtil.LIZ(aid)))) {
                            videoSearchTagPresenter.r0(searchVTagInfo2, frameLayout2, arrayList, jSONObject, 0);
                        }
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next4 = it2.next();
                            SearchVTagInfo tagInfo = ((SearchTagView) next4).getTagInfo();
                            if (tagInfo != null) {
                                str = tagInfo.tagUid;
                            } else {
                                str = null;
                            }
                            if (StringsKt__StringsJVMKt.equals$default(str, "search_same_item", false, 2, null)) {
                                obj = next4;
                                break;
                            }
                        }
                        SearchTagView searchTagView = (SearchTagView) obj;
                        if (searchTagView == null) {
                            videoSearchTagPresenter.c0(listD0, arrayList, jSONObject);
                            videoSearchTagPresenter.i = arrayList;
                            aLambdaS51S0210000_26.invoke(Boolean.FALSE);
                            return;
                        }
                        videoSearchTagPresenter.b = true;
                        C1223360hpb c1223360hpb2 = (C1223360hpb) SearchVisionTagPitayaConfig.LIZIZ.getValue();
                        if (c1223360hpb2 != null && (numLIZIZ = c1223360hpb2.LIZIZ()) != null) {
                            iIntValue = numLIZIZ.intValue();
                        } else {
                            iIntValue = CameraPositionSearchWaitTime.DEFAULT;
                        }
                        final long j = iIntValue;
                        CountDownTimer countDownTimer = new CountDownTimer(j, videoSearchTagPresenter, arrayList, listD0, jSONObject, aLambdaS51S0210000_26) { // from class: com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.VideoSearchTagPresenter$buildSafeTagViewsWithPitaya$1$timer$1
                            public final /* synthetic */ VideoSearchTagPresenter LIZ;
                            public final /* synthetic */ List<SearchTagView> LIZIZ;
                            public final /* synthetic */ List<SearchVTagInfo> LIZJ;
                            public final /* synthetic */ JSONObject LIZLLL;
                            public final /* synthetic */ Function1<Boolean, Unit> LJ;
                            public AsyncContext _async_context;

                            @Override // android.os.CountDownTimer
                            public final void onTick(long j2) {
                            }

                            @Override // android.os.CountDownTimer
                            public final void onFinish() {
                                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                try {
                                    VideoSearchTagPresenter videoSearchTagPresenter2 = this.LIZ;
                                    videoSearchTagPresenter2.m0("timeout", new ALambdaS58S0500000_26(videoSearchTagPresenter2, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, 1));
                                } finally {
                                    CallbackContextCarrier.restore(zReplay);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(j, j);
                                this.LIZ = videoSearchTagPresenter;
                                this.LIZIZ = arrayList;
                                this.LIZJ = listD0;
                                this.LIZLLL = jSONObject;
                                this.LJ = aLambdaS51S0210000_26;
                            }
                        };
                        CallbackContextCarrier.captureAndSet(countDownTimer);
                        countDownTimer.start();
                        ISearchService.LIZ.getClass();
                        if (ISearchService.Companion.LIZJ()) {
                            searchTagView.LIZJ(new ALambdaS28S0600000_26(videoSearchTagPresenter, (VideoSearchTagPresenter) arrayList, (List<SearchTagView>) jSONObject, (JSONObject) searchTagView, (SearchTagView) listD0, (List<SearchVTagInfo>) aLambdaS51S0210000_26, (Function1<? super Boolean, Unit>) 1));
                            return;
                        } else {
                            videoSearchTagPresenter.m0("plugin_error", new ALambdaS58S0500000_26(videoSearchTagPresenter, arrayList, listD0, jSONObject, aLambdaS51S0210000_26, 0));
                            return;
                        }
                    }
                    return;
                }
            }
            FrameLayout frameLayout3 = videoSearchTagPresenter.g;
            VideoSearchTagPresenter videoSearchTagPresenter2 = videoSearchTagPresenter;
            if (frameLayout3 != null) {
                ArrayList arrayList2 = new ArrayList();
                JSONObject jSONObject2 = new JSONObject();
                List<SearchVTagInfo> listD02 = videoSearchTagPresenter.d0(frameLayout3, arrayList2, jSONObject2);
                Lazy lazy2 = SearchVisionTagDefaultTagEnable.LIZ;
                VideoSearchTagPresenter videoSearchTagPresenter3 = videoSearchTagPresenter;
                if (SearchVisionTagDefaultTagEnable.LIZ(Boolean.TRUE)) {
                    VideoItemParams videoItemParams4 = videoSearchTagPresenter.videoItemParams;
                    if (videoItemParams4 != null && (aweme2 = videoItemParams4.getAweme()) != null && (vSearchTagStruct = aweme2.vtagSearch) != null) {
                        boolValueOf = Boolean.valueOf(vSearchTagStruct.defaultVtagEnable);
                    } else {
                        boolValueOf = null;
                    }
                    videoSearchTagPresenter3 = videoSearchTagPresenter;
                    if (SearchVisionTagDefaultTagEnable.LIZ(boolValueOf)) {
                        videoSearchTagPresenter3 = videoSearchTagPresenter;
                        if (arrayList2.isEmpty()) {
                            Iterator<SearchVTagInfo> it3 = videoSearchTagPresenter.k.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next = it3.next();
                                    if (StringsKt__StringsJVMKt.equals$default(next.tagUid, "search_same_item", false, 2, null)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            SearchVTagInfo searchVTagInfo3 = next;
                            if (searchVTagInfo3 != null) {
                                videoSearchTagPresenter.r0(searchVTagInfo3, frameLayout3, arrayList2, jSONObject2, 0);
                                videoSearchTagPresenter.a0(false);
                            }
                            Iterator<SearchVTagInfo> it4 = videoSearchTagPresenter.k.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    next2 = it4.next();
                                    if (StringsKt__StringsJVMKt.equals$default(next2.tagUid, "search_select_item", false, 2, null)) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            SearchVTagInfo searchVTagInfo4 = next2;
                            videoSearchTagPresenter3 = videoSearchTagPresenter;
                            if (searchVTagInfo4 != null) {
                                Lazy lazy3 = SearchTagExitUtil.LIZ;
                                VideoItemParams videoItemParams5 = videoSearchTagPresenter.videoItemParams;
                                if (videoItemParams5 != null && (aweme = videoItemParams5.getAweme()) != null) {
                                    aid2 = aweme.getAid();
                                }
                                videoSearchTagPresenter3 = videoSearchTagPresenter;
                                if (SearchTagExitUtil.LIZ(aid2)) {
                                    VideoSearchTagPresenter videoSearchTagPresenter4 = videoSearchTagPresenter;
                                    videoSearchTagPresenter4.r0(searchVTagInfo4, frameLayout3, arrayList2, jSONObject2, 0);
                                    videoSearchTagPresenter3 = videoSearchTagPresenter4;
                                }
                            }
                        }
                    }
                }
                videoSearchTagPresenter3.c0(listD02, arrayList2, jSONObject2);
                videoSearchTagPresenter3.i = arrayList2;
                videoSearchTagPresenter2 = videoSearchTagPresenter3;
            }
            List<SearchTagView> list = videoSearchTagPresenter2.i;
            if (list != null) {
                for (SearchTagView searchTagView2 : list) {
                    frameLayout.addView(searchTagView2);
                    FrameLayout frameLayout4 = videoSearchTagPresenter2.g;
                    if (frameLayout4 != null && frameLayout4.getVisibility() == 0) {
                        searchTagView2.LJI();
                    }
                    searchTagView2.LJFF(Float.valueOf(videoSearchTagPresenter2.h));
                }
            }
            videoSearchTagPresenter2.n0();
        }
    }

    public final synchronized void m0(String threadName, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.a == null && this.b) {
            this.a = threadName;
            callback.invoke();
        }
    }

    public final void b0(String str, C1223320hpX c1223320hpX) throws JSONException {
        Task<SearchVTagResponse> taskCall;
        String aid;
        String authorUid;
        Aweme aweme;
        VSearchTagStruct vSearchTagStruct;
        Aweme aweme2;
        Aweme aweme3;
        this.f12116m = 1;
        if (c1223320hpX.LIZJ) {
            SearchVTagRepository searchVTagRepository = SearchVTagRepository.INSTANCE;
            SearchVTagRequest searchVTagRequest = new SearchVTagRequest();
            VideoItemParams videoItemParams = this.videoItemParams;
            Integer numValueOf = null;
            if (videoItemParams != null && (aweme3 = videoItemParams.getAweme()) != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            searchVTagRequest.awemeId = aid;
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null && (aweme2 = videoItemParams2.getAweme()) != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            searchVTagRequest.authorId = authorUid;
            JSONObject jSONObject = new JSONObject();
            VideoItemParams videoItemParams3 = this.videoItemParams;
            if (videoItemParams3 != null && (aweme = videoItemParams3.getAweme()) != null && (vSearchTagStruct = aweme.vtagSearch) != null) {
                numValueOf = Integer.valueOf(vSearchTagStruct.vtagDelayTs);
            }
            jSONObject.put("vtag_delay_ts", numValueOf);
            jSONObject.put("ts", (int) this.h);
            jSONObject.put("vtag_req_type", str);
            searchVTagRequest.extraInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            taskCall = searchVTagRepository.fetchSearchVTag(searchVTagRequest);
        } else {
            taskCall = Task.call(new Callable() { // from class: X.0hhA
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new SearchVTagResponse();
                }
            });
        }
        taskCall.continueWith(new AContinuationS310S0200000_26(this, c1223320hpX, 5), Task.UI_THREAD_EXECUTOR);
    }

    public final void W(String str, Function0<Unit> function0) throws JSONException {
        VSearchTagStruct vSearchTagStruct = this.videoItemParams.getAweme().vtagSearch;
        Lazy lazy = SearchVisionTagDefaultTagEnable.LIZ;
        Boolean boolValueOf = null;
        if (vSearchTagStruct != null) {
            boolValueOf = Boolean.valueOf(vSearchTagStruct.defaultVtagEnable);
        }
        if (SearchVisionTagDefaultTagEnable.LIZ(boolValueOf)) {
            ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26(vSearchTagStruct, 528);
            if (SearchVisionTagDefaultTagEnable.LIZJ() == 1) {
                if (vSearchTagStruct != null && vSearchTagStruct.vtagEnable) {
                    C1223320hpX c1223320hpX = new C1223320hpX();
                    c1223320hpX.LIZ = function0;
                    c1223320hpX.LIZIZ = aLambdaS910S0100000_26;
                    b0(str, c1223320hpX);
                } else {
                    C1223320hpX c1223320hpX2 = new C1223320hpX();
                    c1223320hpX2.LIZ = function0;
                    c1223320hpX2.LIZIZ = aLambdaS910S0100000_26;
                    c1223320hpX2.LIZJ = false;
                    b0(str, c1223320hpX2);
                }
            }
            if (SearchVisionTagDefaultTagEnable.LIZJ() == 2 || SearchVisionTagDefaultTagEnable.LIZJ() == 3) {
                if (vSearchTagStruct != null && vSearchTagStruct.defaultVtagEnable && StringExtKt.isNotNullOrEmpty(vSearchTagStruct.defaultVtagData)) {
                    C1223320hpX c1223320hpX3 = new C1223320hpX();
                    c1223320hpX3.LIZ = function0;
                    c1223320hpX3.LIZIZ = aLambdaS910S0100000_26;
                    c1223320hpX3.LIZJ = false;
                    b0(str, c1223320hpX3);
                    return;
                }
                C1223320hpX c1223320hpX4 = new C1223320hpX();
                c1223320hpX4.LIZ = function0;
                b0(str, c1223320hpX4);
                return;
            }
            return;
        }
        C1223320hpX c1223320hpX5 = new C1223320hpX();
        c1223320hpX5.LIZ = function0;
        b0(str, c1223320hpX5);
    }

    public final boolean o0(boolean z, boolean z2) {
        String first;
        String aid;
        Fragment fragment;
        Aweme aweme;
        Aweme aweme2;
        NextLiveData<Pair<String, Boolean>> nextLiveData;
        Pair<String, Boolean> value;
        String first2;
        String aid2;
        Pair<String, Boolean> value2;
        Aweme aweme3;
        Pair<String, Boolean> value3;
        Aweme aweme4;
        Pair<String, Boolean> value4;
        QLiveData<Boolean> qLiveData;
        if (Z()) {
            return false;
        }
        if (!z2 && !e0()) {
            return false;
        }
        FeedItemFragmentVM feedItemFragmentVM = this.d;
        if ((feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.R4) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) || this.f12116m != 2) {
            return false;
        }
        NextLiveData<Pair<String, Boolean>> nextLiveData2 = this.e;
        String aid3 = null;
        second = null;
        Boolean second = null;
        aid3 = null;
        if (nextLiveData2 != null && (value4 = nextLiveData2.getValue()) != null) {
            first = value4.getFirst();
        } else {
            first = null;
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme4 = videoItemParams.getAweme()) != null) {
            aid = aweme4.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(first, aid) && (nextLiveData = this.e) != null && (value = nextLiveData.getValue()) != null && !value.getSecond().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isCurAid = ");
            NextLiveData<Pair<String, Boolean>> nextLiveData3 = this.e;
            if (nextLiveData3 != null && (value3 = nextLiveData3.getValue()) != null) {
                first2 = value3.getFirst();
            } else {
                first2 = null;
            }
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null && (aweme3 = videoItemParams2.getAweme()) != null) {
                aid2 = aweme3.getAid();
            } else {
                aid2 = null;
            }
            sb.append(Intrinsics.areEqual(first2, aid2));
            sb.append(", isCurAwemeVisible = ");
            NextLiveData<Pair<String, Boolean>> nextLiveData4 = this.e;
            if (nextLiveData4 != null && (value2 = nextLiveData4.getValue()) != null) {
                second = value2.getSecond();
            }
            sb.append(second);
            CrashlyticsWrapper.log(4, "VideoSearchTagPresenter", StringBuilderCache.release(sb));
            return false;
        }
        CleanModeService cleanModeService = CleanModeService.INSTANCE;
        VideoItemParams videoItemParams3 = this.videoItemParams;
        if (videoItemParams3 != null) {
            fragment = videoItemParams3.fragment;
        } else {
            fragment = null;
        }
        if (cleanModeService.isCleanModeOn(fragment, videoItemParams3.getEventType())) {
            CrashlyticsWrapper.log(4, "VideoSearchTagPresenter", "clean mode is enabled");
            if (C3271018o.LIZ && z) {
                SearchVisionVideoTagMonitorEvent searchVisionVideoTagMonitorEvent = new SearchVisionVideoTagMonitorEvent();
                VideoItemParams videoItemParams4 = this.videoItemParams;
                if (videoItemParams4 != null && (aweme2 = videoItemParams4.getAweme()) != null) {
                    aid3 = aweme2.getAid();
                }
                searchVisionVideoTagMonitorEvent.LIZLLL("aweme_id", aid3);
                searchVisionVideoTagMonitorEvent.LIZLLL(Scene.SCENE_SERVICE, UGCMonitor.TYPE_VIDEO);
                searchVisionVideoTagMonitorEvent.LIZLLL("type", "player_pure_mode");
                searchVisionVideoTagMonitorEvent.post();
            }
            return false;
        }
        VideoItemParams videoItemParams5 = this.videoItemParams;
        if (videoItemParams5 != null && (aweme = videoItemParams5.getAweme()) != null && PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
            CrashlyticsWrapper.log(4, "VideoSearchTagPresenter", "isPrivate video or photos");
            return false;
        }
        if (this.q) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c0(java.util.List<com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo> r20, java.util.List<com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView> r21, org.json.JSONObject r22) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.VideoSearchTagPresenter.c0(java.util.List, java.util.List, org.json.JSONObject):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo> d0(android.view.ViewGroup r22, java.util.List<com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView> r23, org.json.JSONObject r24) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.VideoSearchTagPresenter.d0(android.view.ViewGroup, java.util.List, org.json.JSONObject):java.util.List");
    }

    public final RectF U(SearchTagView searchTagView, SearchVTagInfo searchVTagInfo, int i, Float f, Float f2) {
        PointF pointFV = V(searchVTagInfo.tagCoordination);
        if (f != null && pointFV != null) {
            pointFV.x = f.floatValue();
        }
        if (f2 != null && pointFV != null) {
            pointFV.y = f2.floatValue();
        }
        if (!X().LIZIZ(pointFV)) {
            return null;
        }
        TagOriginHelper tagOriginHelper = TagOriginHelper.INSTANCE;
        int measuredWidth = searchTagView.getMeasuredWidth();
        int measuredHeight = searchTagView.getMeasuredHeight();
        tagOriginHelper.getClass();
        RectF rectFLIZ = TagOriginHelper.LIZ(measuredWidth, measuredHeight, i, pointFV);
        if (!X().LIZJ(rectFLIZ)) {
            return null;
        }
        return rectFLIZ;
    }

    public final boolean r0(SearchVTagInfo searchVTagInfo, ViewGroup viewGroup, List<SearchTagView> list, JSONObject jSONObject, int i) {
        Aweme aweme;
        Fragment fragment;
        View videoView;
        String eventType;
        Float fValueOf;
        BaseFeedPlayerView baseFeedPlayerView;
        SearchTagView searchTagView = new SearchTagView(QPresenterKt.getContext(this), viewGroup, searchVTagInfo);
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        searchTagView.setAweme(aweme);
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null) {
            fragment = videoItemParams2.fragment;
        } else {
            fragment = null;
        }
        searchTagView.setFragment(fragment);
        VideoItemParams videoItemParams3 = this.videoItemParams;
        if (videoItemParams3 != null && (baseFeedPlayerView = videoItemParams3.mBaseFeedPlayerView) != null) {
            videoView = baseFeedPlayerView.getVideoView();
        } else {
            videoView = null;
        }
        searchTagView.setVideoView(videoView);
        VideoItemParams videoItemParams4 = this.videoItemParams;
        if (videoItemParams4 != null) {
            eventType = videoItemParams4.getEventType();
        } else {
            eventType = null;
        }
        searchTagView.setEnterFrom(eventType);
        searchTagView.setItemPlayTime((int) this.h);
        searchTagView.LIZ();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        if (s0(searchTagView, iMakeMeasureSpec, iMakeMeasureSpec2, searchVTagInfo, list, jSONObject, i, null)) {
            return true;
        }
        if (((Boolean) SearchVisionTagOptimizeV2AB.LIZ.getValue()).booleanValue()) {
            C1223370hpc c1223370hpcLIZ = X().LIZ(searchTagView.getMeasuredHeight(), searchTagView.getMeasuredWidth(), V(searchVTagInfo.tagCoordination));
            if (c1223370hpcLIZ != null) {
                PointF pointF = c1223370hpcLIZ.LIZ;
                float f = pointF.x;
                float f2 = pointF.y;
                int i2 = c1223370hpcLIZ.LIZIZ;
                searchTagView.setDotPosition(i2);
                searchTagView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                RectF rectFU = U(searchTagView, searchVTagInfo, i2, Float.valueOf(f), Float.valueOf(f2));
                if (rectFU != null) {
                    searchTagView.setTranslationX(rectFU.left);
                    searchTagView.setTranslationY(rectFU.top);
                    ((ArrayList) list).add(searchTagView);
                    C1IUN.LIZJ.h().put(jSONObject, searchVTagInfo.tagUid, "0");
                    X().LIZJ.put(String.valueOf(i), rectFU);
                    return true;
                }
                searchTagView.setDotPosition(-1);
                C1IUN.LIZJ.h().put(jSONObject, searchVTagInfo.tagUid, ProfileManager.VERSION);
                return false;
            }
        } else if (((Boolean) SearchVisionTagOptimizeAB.LIZ.getValue()).booleanValue()) {
            PointF pointFV = V(searchVTagInfo.tagCoordination);
            C1223350hpa c1223350hpaX = X();
            int measuredHeight = searchTagView.getMeasuredHeight();
            if (pointFV == null) {
                c1223350hpaX.getClass();
            } else {
                RectF rectF = (RectF) ((LinkedHashMap) c1223350hpaX.LIZJ).get("pause_button");
                if (rectF != null) {
                    float f3 = rectF.top;
                    float f4 = rectF.bottom;
                    float f5 = pointFV.y;
                    if (f3 <= f5 && f5 <= f4) {
                        float f6 = (f3 + f4) / 2;
                        int i3 = measuredHeight / 2;
                        if (f5 <= f6) {
                            fValueOf = Float.valueOf((f3 - i3) - c1223350hpaX.LIZLLL);
                        } else if (f5 > f6) {
                            fValueOf = Float.valueOf(f4 + i3 + c1223350hpaX.LIZLLL);
                        }
                        if (fValueOf != null && !Intrinsics.areEqual(fValueOf, 0.0f)) {
                            return s0(searchTagView, iMakeMeasureSpec, iMakeMeasureSpec2, searchVTagInfo, list, jSONObject, i, fValueOf);
                        }
                    }
                }
            }
        }
        C1IUN.LIZJ.h().put(jSONObject, searchVTagInfo.tagUid, ProfileManager.VERSION);
        return false;
    }

    public final boolean s0(SearchTagView searchTagView, int i, int i2, SearchVTagInfo searchVTagInfo, List<SearchTagView> list, JSONObject jSONObject, int i3, Float f) {
        searchTagView.setDotPosition(0);
        searchTagView.measure(i, i2);
        RectF rectFU = U(searchTagView, searchVTagInfo, 0, null, f);
        if (rectFU != null) {
            searchTagView.setTranslationX(rectFU.left);
            searchTagView.setTranslationY(rectFU.top);
            ((ArrayList) list).add(searchTagView);
            C1IUN.LIZJ.h().put(jSONObject, searchVTagInfo.tagUid, "0");
            X().LIZJ.put(String.valueOf(i3), rectFU);
            return true;
        }
        searchTagView.setDotPosition(1);
        searchTagView.measure(i, i2);
        RectF rectFU2 = U(searchTagView, searchVTagInfo, 1, null, f);
        if (rectFU2 != null) {
            searchTagView.setTranslationX(rectFU2.left);
            searchTagView.setTranslationY(rectFU2.top);
            ((ArrayList) list).add(searchTagView);
            C1IUN.LIZJ.h().put(jSONObject, searchVTagInfo.tagUid, "0");
            X().LIZJ.put(String.valueOf(i3), rectFU2);
            return true;
        }
        searchTagView.setDotPosition(-1);
        C1IUN.LIZJ.h().put(jSONObject, searchVTagInfo.tagUid, ProfileManager.VERSION);
        return false;
    }
}
