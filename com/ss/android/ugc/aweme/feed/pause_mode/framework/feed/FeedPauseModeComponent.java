package com.ss.android.ugc.aweme.feed.pause_mode.framework.feed;

import X.C1043940dAD;
import X.C1328480kZ9;
import X.C1400200mQp;
import X.C1400210mQq;
import X.C1BN0;
import X.C1BTI;
import X.C1D5G;
import X.C20199513u2;
import X.C2372109Bc;
import X.InterfaceC1234520i7b;
import X.InterfaceC1400190mQo;
import X.InterfaceC1659530tB6;
import X.InterfaceC20106713f4;
import Y.AObjectS166S0100000_29;
import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.api.FeedC2RecommendService;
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
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.FeedPauseModeComponent;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ab.FeedPauseModeAsyncInit;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.seekbar.PlayerControllerVideoStatusEvent;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes24.dex */
public final class FeedPauseModeComponent extends AbsFeedComponent {
    public final Lazy j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9920m;
    public final C1400210mQq n;
    public final Lazy o;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedPauseModeComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
    }

    public final InterfaceC1400190mQo LJL() {
        return (InterfaceC1400190mQo) this.f9920m.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        ComponentActivity componentActivity;
        C1BN0 mPFTabChangeAbility;
        super.onDestroyView();
        Activity activityP = this.a.getActivityP();
        if ((activityP instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activityP) != null && (mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(componentActivity)) != null) {
            mPFTabChangeAbility.bH0(this.n);
        }
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZLLL(InterfaceC20106713f4.class, (C1400200mQp) this.o.getValue());
        }
        LJL().release();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handleDislikeEvent(C2372109Bc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJL().LJ("dislike", false);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        LJL().LJ("page_select", false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCommentDialogEvent(C1043940dAD event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (1 == i) {
            z = true;
        } else {
            z = false;
        }
        this.l = z;
        if (1 == i) {
            IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
            if (iFoldCommonServiceDelegate.isFoldDevice() && iFoldCommonServiceDelegate.getFoldStatus() == 3) {
                LJL().LJ(UGCMonitor.EVENT_COMMENT, false);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPlayerControllerVideoStatusEvent(PlayerControllerVideoStatusEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZJ == 1) {
            Boolean bool = event.LJFF;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2) || !Intrinsics.areEqual(event.getIsFromUser(), bool2) || !Intrinsics.areEqual(event.LIZIZ, getEventType()) || !LJJZ(event.LIZ)) {
                return;
            }
            LJL().LIZLLL(event.LIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0mQq] */
    public FeedPauseModeComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 318));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(this, 205));
        this.f9920m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(feedContext, 206));
        this.n = new InterfaceC1234520i7b() { // from class: X.0mQq
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("observeTabChange tabId");
                sb.append(tabId);
                sb.append(", otherTabChangeInfo");
                C901903Xq.LIZ(StringBuilderCache.release(sb));
                this.a.LJL().LJ("tab_change", false);
            }
        };
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 319));
    }

    public final boolean LJJZ(Aweme aweme) {
        String aid;
        IPinchViewModel iPinchViewModel;
        PreviewState value;
        MutableStateFlow<PreviewState> mutableStateFlow;
        if (aweme == null || (aid = aweme.getAid()) == null || aid.length() == 0 || ((iPinchViewModel = (IPinchViewModel) this.j.getValue()) != null && iPinchViewModel.Eg1())) {
            return false;
        }
        IPinchViewModel iPinchViewModel2 = (IPinchViewModel) this.j.getValue();
        if (iPinchViewModel2 != null && iPinchViewModel2.XA0()) {
            return false;
        }
        IPinchViewModel iPinchViewModel3 = (IPinchViewModel) this.j.getValue();
        if ((iPinchViewModel3 != null && iPinchViewModel3.YM0()) || FeedC2RecommendService.INSTANCE.isPinchingToC2Feed()) {
            return false;
        }
        C2PreviewViewModel c2PreviewViewModel = (C2PreviewViewModel) this.k.getValue();
        C20199513u2 c20199513u2V01 = null;
        if (c2PreviewViewModel != null && (mutableStateFlow = c2PreviewViewModel.e) != null) {
            value = mutableStateFlow.getValue();
        } else {
            value = null;
        }
        if (!Intrinsics.areEqual(value, PreviewState.NORMAL.INSTANCE)) {
            return false;
        }
        IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
        if (iFoldCommonServiceDelegate.isFoldDevice() && iFoldCommonServiceDelegate.getFoldStatus() == 3 && this.l) {
            return false;
        }
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            c20199513u2V01 = mPFHomeTabBubbleAbility.V01();
        }
        if (c20199513u2V01 instanceof C1BTI) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        ComponentActivity componentActivity;
        LifecycleCoroutineScope lifecycleScope;
        EventBusWrapper.register(this);
        Activity activityP = this.a.getActivityP();
        if ((activityP instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activityP) != null) {
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(componentActivity);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.kf1(this.n);
            }
            this.a.feedPlayerContext().observer(componentActivity, new FeedPlayContextObserver() { // from class: X.0mOK
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_Playing | FeedPlayContextObserver.FLAG_RenderFirstFrame;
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
                public final void Na(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                    LIZ(param.getId());
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void eN(FeedPlayingParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onPlaying(this, param);
                    LIZ(param.getId());
                }

                public final void LIZ(String str) {
                    String value;
                    FeedItemFragmentVM feedVM;
                    MutableLiveData<String> mutableLiveData;
                    IFeedViewHolder currentViewHolderP = this.a.a.getCurrentViewHolderP();
                    if (currentViewHolderP != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (mutableLiveData = feedVM.q6) != null) {
                        value = mutableLiveData.getValue();
                    } else {
                        value = null;
                    }
                    if (Intrinsics.areEqual(str, value)) {
                        return;
                    }
                    this.a.LJL().LJ("resume", true);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                    if (((Boolean) FeedPauseModeAsyncInit.LIZ.getValue()).booleanValue()) {
                        Handler mainThreadHandler = GoldBoosterKtxKt.getMainThreadHandler();
                        final FeedPauseModeComponent feedPauseModeComponent = this.a;
                        mainThreadHandler.post(new Runnable() { // from class: X.0mOL
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                feedPauseModeComponent.LJL().LIZJ();
                            }
                        });
                        return;
                    }
                    this.a.LJL().LIZJ();
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
            IPinchViewModel iPinchViewModel = (IPinchViewModel) this.j.getValue();
            if (iPinchViewModel != null) {
                iPinchViewModel.TI0(getFragment(), new AObjectS166S0100000_29(this, 131));
            }
            IPinchViewModel iPinchViewModel2 = (IPinchViewModel) this.j.getValue();
            if (iPinchViewModel2 != null) {
                iPinchViewModel2.V30(getFragment(), new AObjectS166S0100000_29(this, 132));
            }
            Fragment fragment = getFragment();
            if (fragment != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) != null) {
                lifecycleScope.launchWhenCreated(new FeedPauseModeComponent$onViewCreated$1$4(this, null));
            }
            LJL().LJFF();
        }
        Fragment fragment2 = getFragment();
        if (fragment2 != null) {
            C1328480kZ9.LIZ(fragment2).LIZIZ(InterfaceC20106713f4.class, (C1400200mQp) this.o.getValue());
        }
    }
}
