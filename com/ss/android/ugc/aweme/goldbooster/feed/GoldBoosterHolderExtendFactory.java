package com.ss.android.ugc.aweme.goldbooster.feed;

import X.C1384410m1M;
import X.InterfaceC1652660t01;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory;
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
import com.ss.android.ugc.aweme.goldbooster.feed.GoldBoosterVideoDelegate;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GoldBoosterHolderExtendFactory implements FeedViewHolderExtendFactory {
    public static volatile GoldBoosterHolderExtendFactory LIZ;

    public static GoldBoosterHolderExtendFactory LIZJ() {
        if (LIZ == null) {
            synchronized (GoldBoosterHolderExtendFactory.class) {
                if (LIZ == null) {
                    LIZ = new GoldBoosterHolderExtendFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory
    public final boolean LIZ(int i, VideoViewHolderProducerParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory
    public final InterfaceC1652660t01 LIZIZ(final VideoViewHolderProducerParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return new C1384410m1M(param) { // from class: X.0fru
            public GoldBoosterVideoDelegate a;
            public final C1397140mLt b;

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void onViewHolderUnSelected() {
                GoldBoosterVideoDelegate goldBoosterVideoDelegate = this.a;
                if (goldBoosterVideoDelegate != null) {
                    goldBoosterVideoDelegate.LJ = false;
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void onRecycle() {
                if (ViewLeakFixV3.LIZ()) {
                    this.a = null;
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void onDestroy() {
                GoldBoosterVideoDelegate goldBoosterVideoDelegate = this.a;
                if (goldBoosterVideoDelegate != null) {
                    goldBoosterVideoDelegate.LIZ();
                }
                if (ViewLeakFixV3.LIZ()) {
                    this.a = null;
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void onViewHolderSelected(int i) {
                GoldBoosterVideoDelegate goldBoosterVideoDelegate = this.a;
                if (goldBoosterVideoDelegate != null) {
                    goldBoosterVideoDelegate.LIZIZ();
                }
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [X.0mLt] */
            {
                Intrinsics.checkNotNullParameter(param, "param");
                this.b = new FeedPlayContextObserver(this) { // from class: X.0mLt
                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                    public final long getFeedPlayerContextFlags() {
                        return FeedPlayContextObserver.C0;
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
                    public final void I1(FeedTryPreRenderParam param2) {
                        Intrinsics.checkNotNullParameter(param2, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void In(FeedPlayReadyParam param2) {
                        Intrinsics.checkNotNullParameter(param2, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void Ks(FeedSeekStartParam param2) {
                        Intrinsics.checkNotNullParameter(param2, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void OG(FeedPlayReadyParam param2) {
                        Intrinsics.checkNotNullParameter(param2, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void PJ(FeedSeekEndParam param2) {
                        Intrinsics.checkNotNullParameter(param2, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void SL(FeedSubtitleInfoParam param2) {
                        Intrinsics.checkNotNullParameter(param2, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void a4(FeedPlayStopParam param2) {
                        Intrinsics.checkNotNullParameter(param2, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void yD(FeedResumePlayParam param2) {
                        Intrinsics.checkNotNullParameter(param2, "param");
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void Pz(FeedPlayProgressParam param2) {
                        Intrinsics.checkNotNullParameter(param2, "param");
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult().value = Unit.INSTANCE;
                        }
                        callScope.getCallResult();
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void Xu(FeedPlayProgressParam param2, String str, boolean z) {
                        Intrinsics.checkNotNullParameter(param2, "param");
                    }
                };
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final boolean LJIIIZ(int i, Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                GoldBoosterVideoDelegate goldBoosterVideoDelegate = this.a;
                if (goldBoosterVideoDelegate != null) {
                    goldBoosterVideoDelegate.LIZJ = aweme;
                    return false;
                }
                return false;
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LJIILL(C1025120cfr itemFragment, VideoItemParams videoItemParams, InterfaceC1384330m1E ability, IFeedViewHolder holder) {
                Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                Intrinsics.checkNotNullParameter(ability, "ability");
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.a = new GoldBoosterVideoDelegate(videoItemParams.fragment.getView(), videoItemParams.fragment, holder);
                if (ViewLeakFixV3.LIZ()) {
                    videoItemParams.mFeedContext.feedPlayerContext().observer(itemFragment, this.b);
                } else {
                    videoItemParams.mFeedContext.feedPlayerContext().observerForever(this.b);
                }
            }
        };
    }
}
