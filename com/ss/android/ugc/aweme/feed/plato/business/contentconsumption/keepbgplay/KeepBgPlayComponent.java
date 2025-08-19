package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.keepbgplay;

import X.C03B7;
import X.C08C6;
import X.C0HJW;
import X.C1079320e5H;
import X.C1092630eQk;
import X.C1093440eS3;
import X.C1328480kZ9;
import X.C1668630tPm;
import X.C1668670tPq;
import X.C1670510tSo;
import X.C1671240tTz;
import X.C1671290tU4;
import X.C1684370tpA;
import X.C1684430tpG;
import X.C1690660tzJ;
import X.C16EO;
import X.C1972707hK;
import X.C2062207vl;
import X.C21629519e6;
import X.C23684099r;
import X.C882420Ycn;
import X.C978530bSi;
import X.InterfaceC1067450dm8;
import X.InterfaceC1659530tB6;
import X.InterfaceC1671250tU0;
import X.InterfaceC20106713f4;
import Y.AConsumerS120S0100000_33;
import android.app.Activity;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.back_ground_play.datasource.BgPlayAwemeRecommendFlow;
import com.ss.android.ugc.aweme.back_ground_play.helper.BgPlayHelper;
import com.ss.android.ugc.aweme.back_ground_play.helper.BgPlaybackModeHelper;
import com.ss.android.ugc.aweme.back_ground_play.helper.PlaybackMode;
import com.ss.android.ugc.aweme.back_ground_play.model.BgPlayAbilityConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayAutoPlayConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayPhotoConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlaybackModeConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.experiments.PortraitSupportTimingCloseExp;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceSwitchExperiment;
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
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.keepbgplay.KeepBgPlayComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.vm.RevisitAutoPlayViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.VideoPlayManager;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class KeepBgPlayComponent extends AbsBgPlayComponent implements InterfaceC1067450dm8 {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final C1668670tPq D;
    public final C1671240tTz E;
    public final C1684370tpA F;
    public InterfaceC1671250tU0 k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C0HJW f9957m;
    public final CompositeDisposable n;
    public Boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public String f9958t;
    public float u;
    public boolean v;
    public final Lazy w;
    public RevisitAutoPlayViewModel x;
    public final KeepBgPlayComponent$handles$1 y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "KeepBgPlayComponent";
    }

    @Override // X.InterfaceC1067450dm8
    public final ITrackContext mh() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 referrerTrackNode() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        if (BgPIPPlayOptConfig.LIZ()) {
            Looper.myQueue().removeIdleHandler(this.y);
        }
    }

    public final boolean LJLLI() {
        if (BgAudioPlaybackModeConfig.LIZLLL()) {
            if (C1671290tU4.LJFF() && BgPlaybackModeHelper.LIZ()) {
                return true;
            }
            return false;
        }
        return LJLLJ();
    }

    public final int LLI() {
        if (this.a.feedPlayerContext().LJIIJ().isPlaying()) {
            return 3;
        }
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
        this.p = false;
        C1671290tU4.LIZ = false;
        BgPlayHelper.LIZ = false;
        this.n.clear();
        this.E.LJ();
        this.a.feedPlayerContext().removeObserverForever(this.F);
    }

    public final void LJZI() {
        Fragment fragmentP;
        if (BgAudioPlayPhotoConfig.LIZ() && C21629519e6.LJJJIL(getCurrentAweme()) && (fragmentP = this.a.getFragmentP()) != null) {
            C1668630tPm c1668630tPmLIZ = C08C6.LIZ(fragmentP);
            if (c1668630tPmLIZ == null || !c1668630tPmLIZ.e) {
                C1668630tPm c1668630tPmLIZ2 = C08C6.LIZ(fragmentP);
                if (c1668630tPmLIZ2 != null) {
                    c1668630tPmLIZ2.e = true;
                }
                this.a.feedMobContext().LJIJ();
            }
        }
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 parentTrackNode() {
        String eventType;
        VideoItemParams videoItemParams;
        Activity activityP = this.a.getActivityP();
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        String aid = null;
        if (currentViewHolder != null && (videoItemParams = currentViewHolder.getVideoItemParams()) != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        Aweme awemeLJLIL = LJLIL();
        if (awemeLJLIL != null) {
            aid = awemeLJLIL.getAid();
        }
        return C1079320e5H.LIZIZ(activityP, eventType, aid);
    }

    public final boolean LJLLJ() {
        String tabName;
        boolean z;
        AutoPlayViewModel autoPlayViewModel;
        RevisitAutoPlayViewModel revisitAutoPlayViewModel;
        QLiveData<Boolean> qLiveDataYk1;
        if (!BgAudioPlaybackModeConfig.LIZJ()) {
            return false;
        }
        String eventType = getEventType();
        FeedParam paramP = this.a.getParamP();
        if (paramP != null) {
            tabName = paramP.getTabName();
        } else {
            tabName = null;
        }
        if (C1671290tU4.LJIJ(eventType, tabName) && (((autoPlayViewModel = (AutoPlayViewModel) this.w.getValue()) != null && autoPlayViewModel.Zk1()) || ((revisitAutoPlayViewModel = this.x) != null && (qLiveDataYk1 = revisitAutoPlayViewModel.Yk1()) != null && Intrinsics.areEqual(qLiveDataYk1.getValue(), Boolean.TRUE)))) {
            z = true;
        } else {
            z = false;
        }
        boolean zAreEqual = Intrinsics.areEqual(getEventType(), "compilation_play");
        if (!C1671290tU4.LJFF()) {
            return false;
        }
        if (!z && !zAreEqual) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        this.n.dispose();
        C0HJW c0hjw = this.f9957m;
        if (c0hjw != null) {
            c0hjw.LIZ();
        }
        this.E.LJ();
        VideoPlayManager.LIZ.getClass();
        VideoPlayManager.LJFF = false;
        this.a.feedPlayerContext().removeObserverForever(this.F);
        this.a.feedPlayerContext().removeObserverForever((C1684430tpG) this.z.getValue());
        if (PortraitSupportTimingCloseExp.LIZ()) {
            ((LiveData) BgPlayHelper.LIZJ.getValue()).removeObserver((Observer) this.A.getValue());
            ((LiveData) BgPlayHelper.LIZLLL.getValue()).removeObserver((Observer) this.B.getValue());
        }
        if (this.l) {
            this.a.feedPlayerContext().LJJIII();
        }
        if (BgAudioPlayAutoPlayConfig.LIZIZ() || BgAudioPlaybackModeConfig.LIZIZ()) {
            Fragment fragment = getFragment();
            if (fragment != null) {
                C1328480kZ9.LIZ(fragment).LIZLLL(InterfaceC20106713f4.class, (C1670510tSo) this.C.getValue());
            }
            this.a.feedPlayerContext().LJIIJJI().setRadioModeEnable(false);
        }
        this.f9958t = null;
        if (this.j) {
            BgPlayAwemeRecommendFlow bgPlayAwemeRecommendFlow = BgPlayAwemeRecommendFlow.i;
            bgPlayAwemeRecommendFlow.h = false;
            ((ArrayList) bgPlayAwemeRecommendFlow.d).clear();
            this.j = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        Fragment fragmentP;
        C1668630tPm c1668630tPmLIZ;
        String tabName;
        Aweme awemeLJLIL;
        InterfaceC1671250tU0 interfaceC1671250tU0;
        Aweme awemeLJLIL2;
        InterfaceC1671250tU0 interfaceC1671250tU02;
        Aweme awemeLJLIL3;
        InterfaceC1671250tU0 interfaceC1671250tU03;
        Aweme awemeLJLIL4;
        InterfaceC1671250tU0 interfaceC1671250tU04;
        InterfaceC1671250tU0 interfaceC1671250tU05 = this.k;
        boolean z = true;
        boolean z2 = false;
        if (interfaceC1671250tU05 != null && interfaceC1671250tU05.LIZLLL() && C1671290tU4.LJIIIIZZ(LJLIL())) {
            if (BgAudioPlaybackModeConfig.LIZIZ()) {
                if (LJLLI() && !C1671290tU4.LJIIJ()) {
                    Aweme awemeLJLIL5 = LJLIL();
                    if (awemeLJLIL5 == null || LJL(awemeLJLIL5) <= 0) {
                        z = false;
                    }
                    InterfaceC1671250tU0 interfaceC1671250tU06 = this.k;
                    if (interfaceC1671250tU06 != null) {
                        boolean z3 = true;
                        interfaceC1671250tU06.LIZIZ(new BgPlayAbilityConfig(z3, z2, z2, z, z3, 6));
                    }
                    if (C1671290tU4.LJIIZILJ(LJLIL()) && !LJLLLL(LJLIL()) && (awemeLJLIL4 = LJLIL()) != null && (interfaceC1671250tU04 = this.k) != null) {
                        interfaceC1671250tU04.LJFF(awemeLJLIL4);
                    }
                } else {
                    InterfaceC1671250tU0 interfaceC1671250tU07 = this.k;
                    if (interfaceC1671250tU07 != null) {
                        boolean z4 = true;
                        z2 = false;
                        interfaceC1671250tU07.LIZIZ(new BgPlayAbilityConfig(z2, z4, z4, z2, z2, 24));
                    }
                    if (C1671290tU4.LJIIL(LJLIL()) && (awemeLJLIL3 = LJLIL()) != null && (interfaceC1671250tU03 = this.k) != null) {
                        interfaceC1671250tU03.LJFF(awemeLJLIL3);
                    }
                }
            } else {
                C2062207vl c2062207vl = BgAudioPlayAutoPlayConfig.LIZ;
                String eventType = getEventType();
                FeedParam paramP = this.a.getParamP();
                if (paramP == null || (tabName = paramP.getTabName()) == null) {
                    tabName = "";
                }
                if (BgAudioPlayAutoPlayConfig.LJ(eventType, tabName) && !C1671290tU4.LJIIJ()) {
                    Aweme awemeLJLIL6 = LJLIL();
                    if (awemeLJLIL6 == null || LJL(awemeLJLIL6) <= 0) {
                        z = false;
                    }
                    InterfaceC1671250tU0 interfaceC1671250tU08 = this.k;
                    if (interfaceC1671250tU08 != null) {
                        boolean z5 = true;
                        interfaceC1671250tU08.LIZIZ(new BgPlayAbilityConfig(z5, z2, z2, z, z5, 6));
                    }
                    if (C1671290tU4.LJIIZILJ(LJLIL()) && (awemeLJLIL2 = LJLIL()) != null && (interfaceC1671250tU02 = this.k) != null) {
                        interfaceC1671250tU02.LJFF(awemeLJLIL2);
                    }
                } else {
                    InterfaceC1671250tU0 interfaceC1671250tU09 = this.k;
                    if (interfaceC1671250tU09 != null) {
                        boolean z6 = true;
                        z2 = false;
                        interfaceC1671250tU09.LIZIZ(new BgPlayAbilityConfig(z2, z6, z6, z2, z2, 24));
                    }
                    if (C1671290tU4.LJIIL(LJLIL()) && (awemeLJLIL = LJLIL()) != null && (interfaceC1671250tU0 = this.k) != null) {
                        interfaceC1671250tU0.LJFF(awemeLJLIL);
                    }
                }
            }
        }
        if (BgAudioPlayPhotoConfig.LIZ() && (fragmentP = this.a.getFragmentP()) != null && (c1668630tPmLIZ = C08C6.LIZ(fragmentP)) != null) {
            c1668630tPmLIZ.e = z2;
        }
        this.q = z2;
        this.r = z2;
        this.v = z2;
        this.E.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f9957m = new C0HJW(LJJLIIJ(), new ALambdaS917S0100000_33(this, 277));
    }

    public final boolean LJLLLL(Aweme aweme) {
        String aid;
        if ((BgAudioPlaybackModeConfig.LIZIZ() && ((Boolean) BgAudioPlaybackModeConfig.LJFF.getValue()).booleanValue() && C21629519e6.LJJJIL(aweme)) || !C21629519e6.LJJJIL(aweme)) {
            return false;
        }
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        return !TextUtils.equals(aid, this.f9958t);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0tpA] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.keepbgplay.KeepBgPlayComponent$handles$1] */
    public KeepBgPlayComponent(InterfaceC1659530tB6 bgPlayContext) {
        super(bgPlayContext);
        Intrinsics.checkNotNullParameter(bgPlayContext, "bgPlayContext");
        this.n = new CompositeDisposable();
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 371));
        this.u = 1.0f;
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 364));
        this.y = new MessageQueue.IdleHandler() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.keepbgplay.KeepBgPlayComponent$handles$1
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                LifecycleCoroutineScope lifecycleScope;
                Fragment fragment = this.LIZ.getFragment();
                if (fragment != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) != null) {
                    lifecycleScope.launchWhenResumed(new KeepBgPlayComponent$handles$1$1$1(this.LIZ, null));
                    return false;
                }
                return false;
            }
        };
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 365));
        this.A = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 370));
        this.B = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 371));
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(328));
        this.D = new C1668670tPq(this);
        this.E = new C1671240tTz(this);
        this.F = new FeedPlayContextObserver() { // from class: X.0tpA
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.C0 | FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.B0 | FeedPlayContextObserver.F0 | FeedPlayContextObserver.G0;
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
            public final void LI(FeedPausePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, param);
                this.a.E.LIZJ();
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                this.a.E.LIZJ();
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, param);
                this.a.LJZI();
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, param);
                KeepBgPlayComponent keepBgPlayComponent = this.a;
                keepBgPlayComponent.q = true;
                keepBgPlayComponent.LLFZ(param);
                this.a.E.LIZJ();
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam param) {
                String eventType;
                InterfaceC1659530tB6 interfaceC1659530tB6;
                FeedPlayerContext feedPlayerContext;
                ISimPlayer iSimPlayerLJIIJJI;
                ISimPlayer.IVideoInfoProvider videoInfoProvider;
                int duration;
                InterfaceC1671250tU0 interfaceC1671250tU0;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                KeepBgPlayComponent keepBgPlayComponent = this.a;
                keepBgPlayComponent.getClass();
                AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
                FeedParam feedParamP = keepBgPlayComponent.a.getFeedParamP();
                if (feedParamP != null) {
                    eventType = feedParamP.getEventType();
                } else {
                    eventType = null;
                }
                if (anonymousClass1454.LJIIJJI(keepBgPlayComponent.getCurrentAweme(), eventType) && (interfaceC1659530tB6 = keepBgPlayComponent.a) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iSimPlayerLJIIJJI = feedPlayerContext.LJIIJJI()) != null && (videoInfoProvider = iSimPlayerLJIIJJI.getVideoInfoProvider()) != null && (duration = (int) videoInfoProvider.getDuration()) > 0 && (interfaceC1671250tU0 = keepBgPlayComponent.k) != null) {
                    interfaceC1671250tU0.LJ(duration);
                }
                if (BgAudioPlayPhotoConfig.LIZ() && C21629519e6.LJJJIL(this.a.getCurrentAweme())) {
                    if (param.LJFF() >= 90.0f) {
                        KeepBgPlayComponent keepBgPlayComponent2 = this.a;
                        if (!keepBgPlayComponent2.r) {
                            keepBgPlayComponent2.r = true;
                        }
                    }
                    if (param.LJFF() <= 5.0f) {
                        KeepBgPlayComponent keepBgPlayComponent3 = this.a;
                        if (keepBgPlayComponent3.r && !keepBgPlayComponent3.q) {
                            keepBgPlayComponent3.r = false;
                            keepBgPlayComponent3.LJZI();
                            this.a.LLFZ(null);
                        }
                    }
                }
                this.a.E.LIZJ();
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
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        C1668630tPm c1668630tPmLIZ;
        super.onPageSelected(i);
        if (BgPIPPlayOptConfig.LIZ() && C1671290tU4.LJIIJ() && !this.l && AppMonitor.INSTANCE.isAppBackground() && this.E.LIZ()) {
            Fragment fragmentP = this.a.getFragmentP();
            if (fragmentP != null && (c1668630tPmLIZ = C08C6.LIZ(fragmentP)) != null) {
                c1668630tPmLIZ.a = false;
            }
            this.a.feedMobContext().LJIIJJI(LJLIL());
            this.E.LIZIZ();
            this.l = true;
            C978530bSi.LIZ.getClass();
            C978530bSi.LIZIZ.post(new Runnable() { // from class: X.0tPn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1668630tPm c1668630tPmLIZ2;
                    Fragment fragmentP2 = this.a.a.getFragmentP();
                    if (fragmentP2 != null && (c1668630tPmLIZ2 = C08C6.LIZ(fragmentP2)) != null) {
                        c1668630tPmLIZ2.a = true;
                    }
                }
            });
        }
    }

    public final void LLD(int i) {
        Aweme awemeLJII;
        if (LJLJI() <= 0) {
            return;
        }
        Aweme awemeLJLIL = LJLIL();
        if (LJLJJLL()) {
            awemeLJII = (Aweme) CollectionsKt___CollectionsKt.getOrNull(BgPlayAwemeRecommendFlow.i.d, 0);
        } else {
            awemeLJII = this.a.feedViewPagerContext().LJII(0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("moveToNext = ");
        sb.append(0);
        sb.append(", aweme = ");
        sb.append(0);
        CrashlyticsWrapper.log(6, "KeepBgPlayComponent", StringBuilderCache.release(sb));
        if (C1671290tU4.LJIIZILJ(awemeLJII) && LJLL(0) && !LJLLLL(LJLIL())) {
            LJJZ();
            if (Intrinsics.areEqual(getEventType(), "compilation_play")) {
                this.a.feedPlayerContext().LJIIJJI().setSpeed(this.u);
            }
            ThreadExtensionKt.postOnUiThread(new ALambdaS864S0100000_33(this, 367));
            LJZ(awemeLJLIL, true);
            return;
        }
        LJZL(0, true, false);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        int i = params.LIZ;
        if (i == -1 || i == 1) {
            C1671240tTz c1671240tTz = this.E;
            c1671240tTz.getClass();
            try {
                AppMonitor appMonitor = AppMonitor.INSTANCE;
                Disposable disposableSubscribe = appMonitor.getAppEnterBackgroundOb().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS506S0200000_33(c1671240tTz.LIZ, c1671240tTz, 27), 42), new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(306), 42));
                Disposable disposableSubscribe2 = appMonitor.getActivityStartedOb().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(c1671240tTz.LIZ, 276), 42), new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(305), 42));
                c1671240tTz.LIZ.n.add(disposableSubscribe);
                c1671240tTz.LIZ.n.add(disposableSubscribe2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.con6.kee5.KeepBgPlayComponent$keepBgPlayAbilityProxy$1", "regobs1", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(th);
            }
        }
        BgPlayHelper.LIZIZ = null;
    }

    @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
    public final void w9(C03B7 params) {
        String requestId;
        String aid;
        Integer numValueOf;
        String aid2;
        String authorUid;
        String str;
        String mob;
        Intrinsics.checkNotNullParameter(params, "params");
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme awemeLJLIL = LJLIL();
        Integer numValueOf2 = null;
        if (awemeLJLIL != null) {
            requestId = awemeLJLIL.getRequestId();
        } else {
            requestId = null;
        }
        params.LIZJ(c882420Ycn.LIZIZ(requestId), "log_pb", false, "default");
        Aweme awemeLJLIL2 = LJLIL();
        if (awemeLJLIL2 != null) {
            aid = awemeLJLIL2.getAid();
        } else {
            aid = null;
        }
        params.LIZJ(aid, "aweme_id", false, "default");
        Aweme awemeLJLIL3 = LJLIL();
        if (awemeLJLIL3 != null) {
            numValueOf = Integer.valueOf(awemeLJLIL3.getAwemeType());
        } else {
            numValueOf = null;
        }
        params.LIZJ(numValueOf, "aweme_type", false, "default");
        params.LIZJ(getEventType(), "enter_from", false, "default");
        params.LIZJ(getEventType(), "enter_source", false, "default");
        params.LIZJ(C16EO.LJ(LJLIL()), "g_duration", false, "default");
        Aweme awemeLJLIL4 = LJLIL();
        if (awemeLJLIL4 != null) {
            aid2 = awemeLJLIL4.getAid();
        } else {
            aid2 = null;
        }
        params.LIZJ(aid2, "group_id", false, "default");
        Aweme awemeLJLIL5 = LJLIL();
        if (awemeLJLIL5 != null) {
            authorUid = awemeLJLIL5.getAuthorUid();
        } else {
            authorUid = null;
        }
        params.LIZJ(authorUid, "author_id", false, "default");
        Aweme awemeLJLIL6 = LJLIL();
        if (awemeLJLIL6 != null) {
            numValueOf2 = Integer.valueOf(awemeLJLIL6.getAwemeType());
        }
        params.LIZJ(numValueOf2, "aweme_type", false, "default");
        params.LIZJ(getEventType(), "previous_page", false, "default");
        if (C1671290tU4.LJIIJJI()) {
            str = "all_background_play_off";
        } else {
            str = "background_play";
        }
        params.LIZJ(str, "background_type", false, "default");
        if (C1671290tU4.LJFF() && BgAudioPlaybackModeConfig.LIZLLL()) {
            mob = BgPlaybackModeHelper.LIZIZ().getMob();
        } else {
            mob = "";
        }
        params.LIZJ(mob, "play_mode", false, "default");
    }

    public final void LLFZ(FeedPlayCompletedParam feedPlayCompletedParam) {
        String tabName;
        AutoPlayViewModel autoPlayViewModel;
        String tabName2;
        if (BgAudioPlaybackModeConfig.LIZIZ() && !C1671290tU4.LJIIJ() && C1671290tU4.LJFF()) {
            if (BgAudioPlaybackModeConfig.LIZLLL()) {
                if (BgPlaybackModeHelper.LIZIZ() == PlaybackMode.AUTO_NEXT && feedPlayCompletedParam != null && feedPlayCompletedParam.LJII() > 1) {
                    if (this.v) {
                        return;
                    } else {
                        this.v = true;
                    }
                }
                int i = C23684099r.LIZ[BgPlaybackModeHelper.LIZIZ().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            if (Intrinsics.areEqual(getEventType(), "compilation_play")) {
                                this.a.feedPlayerContext().LJJIJL(LJLIL(), true, getCurrentViewHolder());
                                FeedPlayerContext feedPlayerContext = this.a.feedPlayerContext();
                                if (feedPlayerContext != null) {
                                    feedPlayerContext.LJJIIZ(0.0f);
                                }
                                ThreadExtensionKt.postOnUiThread(new ALambdaS864S0100000_33(this, 368));
                                return;
                            }
                            FeedPlayerContext feedPlayerContext2 = this.a.feedPlayerContext();
                            if (feedPlayerContext2 != null) {
                                feedPlayerContext2.LJJIIZ(0.0f);
                                return;
                            }
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    if (LJLJL(LJLIL())) {
                        this.a.feedPlayerContext().LJJIII();
                        return;
                    } else {
                        this.a.feedPlayerContext().LJJIII();
                        this.D.LIZIZ(true);
                        return;
                    }
                }
                this.a.feedPlayerContext().LJJIII();
                return;
            }
            if (BgAudioPlaybackModeConfig.LIZJ()) {
                if (LJLLJ()) {
                    if (feedPlayCompletedParam != null && feedPlayCompletedParam.LJII() > 1) {
                        if (this.v) {
                            return;
                        } else {
                            this.v = true;
                        }
                    }
                    if (LJLJL(LJLIL())) {
                        this.a.feedPlayerContext().LJJIII();
                        return;
                    } else {
                        this.a.feedPlayerContext().LJJIII();
                        this.D.LIZIZ(true);
                        return;
                    }
                }
                if (Intrinsics.areEqual(getEventType(), "compilation_play")) {
                    this.a.feedPlayerContext().LJJIJL(LJLIL(), true, getCurrentViewHolder());
                    FeedPlayerContext feedPlayerContext3 = this.a.feedPlayerContext();
                    if (feedPlayerContext3 != null) {
                        feedPlayerContext3.LJJIIZ(0.0f);
                    }
                    ThreadExtensionKt.postOnUiThread(new ALambdaS864S0100000_33(this, 369));
                    return;
                }
                FeedPlayerContext feedPlayerContext4 = this.a.feedPlayerContext();
                if (feedPlayerContext4 != null) {
                    feedPlayerContext4.LJJIIZ(0.0f);
                    return;
                }
                return;
            }
            return;
        }
        C2062207vl c2062207vl = BgAudioPlayAutoPlayConfig.LIZ;
        String eventType = getEventType();
        FeedParam paramP = this.a.getParamP();
        String str = "";
        if (paramP == null || (tabName = paramP.getTabName()) == null) {
            tabName = "";
        }
        if (BgAudioPlayAutoPlayConfig.LJ(eventType, tabName) && this.a.feedViewPagerContext().LJIIIZ() && !C1671290tU4.LJIIJ()) {
            this.a.feedPlayerContext().LJJIII();
            return;
        }
        String eventType2 = getEventType();
        FeedParam paramP2 = this.a.getParamP();
        if (paramP2 != null && (tabName2 = paramP2.getTabName()) != null) {
            str = tabName2;
        }
        if (BgAudioPlayAutoPlayConfig.LJ(eventType2, str) && !this.a.feedViewPagerContext().LJIIIZ() && !C1671290tU4.LJIIJ()) {
            if (feedPlayCompletedParam != null && feedPlayCompletedParam.LJII() > 1) {
                return;
            }
            this.a.feedPlayerContext().LJJIII();
            this.D.LIZIZ(true);
            return;
        }
        if (BgPIPPlayOptConfig.LIZ()) {
            if (C1671290tU4.LJIIJ() && (((autoPlayViewModel = (AutoPlayViewModel) this.w.getValue()) != null && !autoPlayViewModel.Zk1()) || !C1093440eS3.LIZIZ(getEventType(), this.a.getFeedParamP().getTabName()))) {
                if (BgPIPPlayOptConfig.LIZIZ() == 2) {
                    this.a.feedPlayerContext().LJJIII();
                    return;
                }
                return;
            } else {
                if (!C1671290tU4.LJIIJ()) {
                    this.a.feedPlayerContext().LJJIII();
                    return;
                }
                return;
            }
        }
        this.a.feedPlayerContext().LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment;
        this.a.feedPlayerContext().observerForever((C1684430tpG) this.z.getValue());
        if (BgPIPPlayOptConfig.LIZ()) {
            Looper.myQueue().addIdleHandler(this.y);
        }
        if (FollowUpPlaybackSequenceSwitchExperiment.LIZ() || C1092630eQk.LIZ) {
            this.x = C1093440eS3.LIZ(getNullableActivity());
        }
        if ((BgAudioPlayAutoPlayConfig.LIZIZ() || BgAudioPlaybackModeConfig.LIZIZ()) && (fragment = getFragment()) != null) {
            C1328480kZ9.LIZ(fragment).LIZIZ(InterfaceC20106713f4.class, (C1670510tSo) this.C.getValue());
        }
    }

    public final void LJZ(Aweme aweme, boolean z) {
        String str;
        String requestId;
        String aid;
        Object objValueOf;
        String aid2;
        String authorUid;
        String str2;
        if (z) {
            str = "background_play_click_right";
        } else {
            str = "background_play_click_left";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme awemeLJLIL = LJLIL();
        Object objValueOf2 = null;
        if (awemeLJLIL != null) {
            requestId = awemeLJLIL.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilder.appendParam("aweme_id", aid);
        if (aweme != null) {
            objValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            objValueOf = null;
        }
        eventMapBuilder.appendParam("aweme_type", objValueOf);
        eventMapBuilder.appendParam("enter_from", getEventType());
        eventMapBuilder.appendParam("enter_source", getEventType());
        eventMapBuilder.appendParam("g_duration", C16EO.LJ(aweme));
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        eventMapBuilder.appendParam("group_id", aid2);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilder.appendParam("author_id", authorUid);
        if (aweme != null) {
            objValueOf2 = Integer.valueOf(aweme.getAwemeType());
        }
        eventMapBuilder.appendParam("aweme_type", objValueOf2);
        eventMapBuilder.appendParam("previous_page", this.a.getFeedParamP().getPreviousPage());
        if (C1671290tU4.LJIIJJI()) {
            str2 = "all_background_play_off";
        } else {
            str2 = "background_play";
        }
        eventMapBuilder.appendParam("background_type", str2);
        eventMapBuilder.appendParam("is_background_mode", AppMonitor.INSTANCE.isAppBackground() ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.keepbgplay.KeepBgPlayComponent", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.keepbgplay.KeepBgPlayComponent", "mobBgPlayClickEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Z)V", "0");
    }

    public final void LJZL(int i, boolean z, boolean z2) {
        int i2;
        Aweme awemeLJII;
        final String aid;
        Aweme awemeLJLIL;
        int iLJLJI = LJLJI();
        if (i >= iLJLJI) {
            return;
        }
        Aweme awemeLJLIL2 = LJLIL();
        if (z) {
            i2 = i + 1;
        } else {
            i2 = i - 1;
        }
        if (i2 >= 0 && i2 < iLJLJI) {
            if (LJLJJLL()) {
                awemeLJII = (Aweme) CollectionsKt___CollectionsKt.getOrNull(BgPlayAwemeRecommendFlow.i.d, i2);
            } else {
                awemeLJII = this.a.feedViewPagerContext().LJII(i2);
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("moveToNext = ");
                sb.append(i);
                sb.append(", aweme = ");
                sb.append(awemeLJII);
                CrashlyticsWrapper.log(6, "KeepBgPlayComponent", StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("moveToPre = ");
                sb2.append(i);
                sb2.append(", aweme = ");
                sb2.append(awemeLJII);
                CrashlyticsWrapper.log(6, "KeepBgPlayComponent", StringBuilderCache.release(sb2));
            }
            if (C1671290tU4.LJIIZILJ(awemeLJII) && LJLL(i2) && !LJLLLL(LJLIL())) {
                if (LJLJJLL() && (awemeLJLIL = LJLIL()) != null && LJL(awemeLJLIL) > LJLJI() - 3) {
                    BgPlayAwemeRecommendFlow.i.Yk1(null);
                }
                Aweme awemeLJLIL3 = LJLIL();
                if (LJLJJLL()) {
                    AwemeService.LJIJI().LLIIIZ(awemeLJLIL3);
                    if (awemeLJLIL3 != null && (aid = awemeLJLIL3.getAid()) != null && aid.length() > 0) {
                        int awemePosition = this.a.feedDataContext().getAwemePosition(aid);
                        if (awemePosition >= 0) {
                            this.a.feedViewPagerContext().LJIILJJIL(awemePosition);
                            this.a.feedPlayerContext().LJJIIJZLJL(aid);
                        } else {
                            int itemCount = this.a.feedDataContext().getItemCount();
                            Integer numValueOf = Integer.valueOf(LJJLIL());
                            if (numValueOf.intValue() < itemCount) {
                                itemCount = numValueOf.intValue() + 1;
                            }
                            this.a.feedDataContext().LJIILL("bg_Play_sync_feed", awemeLJLIL3, itemCount);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("insert status ");
                            sb3.append(aid);
                            ALog.d("AbsBgPlayComponent", StringBuilderCache.release(sb3));
                            this.a.feedPlayerContext().observerForever(new FeedPlayContextObserver() { // from class: X.0mNz
                                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i3) {
                                }

                                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i3) {
                                }

                                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                                public final long getFeedPlayerContextFlags() {
                                    return FeedPlayContextObserver.B0;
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
                                public final void yF(boolean z3) {
                                    FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z3);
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
                                public final void Na(FeedResumePlayParam param) {
                                    IFeedViewHolder currentViewHolder;
                                    ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
                                    Intrinsics.checkNotNullParameter(param, "param");
                                    FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("resume play ");
                                    sb4.append(param.getId());
                                    sb4.append(' ');
                                    sb4.append(aid);
                                    ALog.d("AbsBgPlayComponent", StringBuilderCache.release(sb4));
                                    if (Intrinsics.areEqual(param.getId(), aid) && (currentViewHolder = this.getCurrentViewHolder()) != null && (contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolder.getDelegateP(ContentConsumptionViewHolderDelegate.class)) != null) {
                                        contentConsumptionViewHolderDelegate.hideCover("bg_play");
                                    }
                                    this.a.feedPlayerContext().removeObserverForever(this);
                                }

                                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                                }

                                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                public final void Xu(FeedPlayProgressParam param, String str, boolean z3) {
                                    Intrinsics.checkNotNullParameter(param, "param");
                                }
                            });
                            int awemePosition2 = this.a.feedDataContext().getAwemePosition(aid);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("insert newPos === ");
                            sb4.append(itemCount);
                            sb4.append(' ');
                            sb4.append(awemePosition2);
                            ALog.d("AbsBgPlayComponent", StringBuilderCache.release(sb4));
                            this.a.feedViewPagerContext().LJIILJJIL(awemePosition2);
                            this.a.feedPlayerContext().LJJIIJZLJL(aid);
                            this.a.getFeedParamP().setEnterMethodValue("slide");
                        }
                    }
                }
                LJJZ();
                if (Intrinsics.areEqual(getEventType(), "compilation_play")) {
                    this.a.feedPlayerContext().LJIIJJI().setSpeed(this.u);
                }
                ThreadExtensionKt.postOnUiThread(new ALambdaS864S0100000_33(this, 366));
                if (!z2) {
                    LJZ(awemeLJLIL2, z);
                    return;
                }
                return;
            }
            if (i2 == iLJLJI - 1) {
                if (z2) {
                    this.a.feedPlayerContext().LJJIII();
                    return;
                } else {
                    LLD(0);
                    return;
                }
            }
            LJZL(i2, z, z2);
        }
    }
}
