package com.ss.android.ugc.aweme.comment.ui.immersive;

import X.AnonymousClass1463;
import X.C1052020dNF;
import X.C1053000dOp;
import X.C1056810dUy;
import X.C1057280dVj;
import X.C1059240dYt;
import X.C1059960da3;
import X.C1068710doA;
import X.C1397340mMD;
import Y.AConsumerS111S0100000_24;
import android.content.Context;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment;
import com.ss.android.ugc.aweme.comment.ui.immersive.ImmersePauseWrapper;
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
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.metrics.ClickVideoPlayEvent;
import com.ss.android.ugc.aweme.metrics.VideoPauseEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayPauseEvent;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ImmersePauseWrapper {
    public Boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public FeedPlayerContext LIZLLL;
    public Disposable LJ;
    public CommentListPageFragment LJFF;
    public boolean LJII;
    public final boolean LJI = C1059240dYt.LIZ();
    public final C1397340mMD LJIIIIZZ = new FeedPlayContextObserver() { // from class: X.0mMD
        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void LI(FeedPausePlayParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Na(FeedResumePlayParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void eN(FeedPlayingParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
        public final long getFeedPlayerContextFlags() {
            return FeedPlayContextObserver.F0 | FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_Playing;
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
        public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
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
        public final void ip(FeedPlayCompletedParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            if (Intrinsics.areEqual(this.a.LIZ, Boolean.TRUE)) {
                ImmersePauseWrapper immersePauseWrapper = this.a;
                if (!immersePauseWrapper.LIZJ && !immersePauseWrapper.LJII) {
                    immersePauseWrapper.LIZJ = true;
                    immersePauseWrapper.LJ();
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

    public final Boolean LIZJ() {
        Aweme awemeLIZIZ;
        CommentRoot<?> commentRoot;
        Boolean boolValueOf = null;
        try {
            FeedPlayerContext feedPlayerContext = this.LIZLLL;
            if (feedPlayerContext != null) {
                CommentListPageFragment commentListPageFragment = this.LJFF;
                if (commentListPageFragment != null && (commentRoot = commentListPageFragment.g) != null) {
                    awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                } else {
                    awemeLIZIZ = null;
                }
                boolValueOf = Boolean.valueOf(feedPlayerContext.LJIJJLI(awemeLIZIZ));
                return boolValueOf;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.imm4.imm7", "ispla2", "java/lang/Exception", ProfileManager.VERSION);
            C1053000dOp.LJFF("feedContext isPlaying: " + e);
        }
        return boolValueOf;
    }

    public final void LIZLLL() {
        Aweme awemeLIZIZ;
        CommentRoot<?> commentRoot;
        Aweme awemeLIZIZ2;
        CommentRoot<?> commentRoot2;
        if (this.LIZIZ) {
            if (!Intrinsics.areEqual(this.LIZ, LIZJ())) {
                if (Intrinsics.areEqual(this.LIZ, Boolean.TRUE)) {
                    try {
                        FeedPlayerContext feedPlayerContext = this.LIZLLL;
                        if (feedPlayerContext != null) {
                            CommentListPageFragment commentListPageFragment = this.LJFF;
                            if (commentListPageFragment != null && (commentRoot2 = commentListPageFragment.g) != null) {
                                awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot2);
                            } else {
                                awemeLIZIZ2 = null;
                            }
                            feedPlayerContext.LJJIL(awemeLIZIZ2);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.imm4.imm7", "trres3", "java/lang/Exception", ProfileManager.VERSION);
                        C1053000dOp.LJFF("feedContext tryResume: " + e);
                    }
                    ClickVideoPlayEvent clickVideoPlayEvent = new ClickVideoPlayEvent();
                    CommentListPageFragment commentListPageFragment2 = this.LJFF;
                    if (commentListPageFragment2 != null && (commentRoot = commentListPageFragment2.g) != null) {
                        awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                    } else {
                        awemeLIZIZ = null;
                    }
                    clickVideoPlayEvent.LJIJJ = awemeLIZIZ;
                    clickVideoPlayEvent.LJIL = "full_comment";
                    clickVideoPlayEvent.post();
                } else if (Intrinsics.areEqual(this.LIZ, Boolean.FALSE)) {
                    LJ();
                }
            }
            Disposable disposable = this.LJ;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LIZ = null;
            this.LIZJ = false;
            this.LIZIZ = false;
        }
    }

    public final void LJ() {
        VideoCommentPageParam videoCommentPageParam;
        Aweme awemeLIZIZ;
        int pageType;
        String enterFrom;
        String enterFrom2;
        CommentRoot<?> commentRoot;
        CommentRoot<?> commentRoot2;
        Aweme awemeLIZIZ2;
        CommentRoot<?> commentRoot3;
        Aweme awemeLIZIZ3;
        CommentRoot<?> commentRoot4;
        Aweme awemeLIZIZ4 = null;
        try {
            FeedPlayerContext feedPlayerContext = this.LIZLLL;
            if (feedPlayerContext != null) {
                CommentListPageFragment commentListPageFragment = this.LJFF;
                if (commentListPageFragment != null && (commentRoot4 = commentListPageFragment.g) != null) {
                    awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRoot4);
                } else {
                    awemeLIZIZ3 = null;
                }
                feedPlayerContext.LJJIJIL(awemeLIZIZ3, true);
            }
            FeedPlayerContext feedPlayerContext2 = this.LIZLLL;
            if (feedPlayerContext2 != null) {
                CommentListPageFragment commentListPageFragment2 = this.LJFF;
                if (commentListPageFragment2 != null && (commentRoot3 = commentListPageFragment2.g) != null) {
                    awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot3);
                } else {
                    awemeLIZIZ2 = null;
                }
                feedPlayerContext2.LJIILL(awemeLIZIZ2, true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.imm4.imm7", "trpau", "java/lang/Exception", ProfileManager.VERSION);
            C1053000dOp.LJFF("feedContext tryPause: " + e);
        }
        CommentListPageFragment commentListPageFragment3 = this.LJFF;
        if (commentListPageFragment3 != null) {
            videoCommentPageParam = commentListPageFragment3.f;
        } else {
            videoCommentPageParam = null;
        }
        VideoPauseEvent videoPauseEvent = new VideoPauseEvent();
        CommentListPageFragment commentListPageFragment4 = this.LJFF;
        if (commentListPageFragment4 != null && (commentRoot2 = commentListPageFragment4.g) != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2);
        } else {
            awemeLIZIZ = null;
        }
        int pageType2 = 0;
        if (videoCommentPageParam != null) {
            pageType = videoCommentPageParam.getPageType();
        } else {
            pageType = 0;
        }
        videoPauseEvent.LJJJJIZL(pageType, awemeLIZIZ);
        String str = "";
        if (videoCommentPageParam == null || (enterFrom = videoCommentPageParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        videoPauseEvent.LJJJJZI = enterFrom;
        videoPauseEvent.LJJJZ = "full_comment";
        videoPauseEvent.post();
        VideoPlayPauseEvent videoPlayPauseEvent = new VideoPlayPauseEvent();
        CommentListPageFragment commentListPageFragment5 = this.LJFF;
        if (commentListPageFragment5 != null && (commentRoot = commentListPageFragment5.g) != null) {
            awemeLIZIZ4 = C1052020dNF.LIZIZ(commentRoot);
        }
        if (videoCommentPageParam != null) {
            pageType2 = videoCommentPageParam.getPageType();
        }
        videoPlayPauseEvent.LJJJJIZL(pageType2, awemeLIZIZ4);
        if (videoCommentPageParam != null && (enterFrom2 = videoCommentPageParam.getEnterFrom()) != null) {
            str = enterFrom2;
        }
        videoPlayPauseEvent.LJJJJZI = str;
        videoPlayPauseEvent.LJJJZ = "full_comment";
        videoPlayPauseEvent.post();
    }

    public final void LIZ(boolean z) {
        Context context;
        Object feedPlayerContext;
        VideoCommentPageParam videoCommentPageParam;
        Context context2;
        if (!z && !this.LJI) {
            CommentListPageFragment commentListPageFragment = this.LJFF;
            FeedPlayerContext feedPlayerContext2 = null;
            if (commentListPageFragment != null) {
                context = commentListPageFragment.getContext();
            } else {
                context = null;
            }
            if (!(context instanceof IMainActivity)) {
                CommentListPageFragment commentListPageFragment2 = this.LJFF;
                if (commentListPageFragment2 != null) {
                    context2 = commentListPageFragment2.getContext();
                } else {
                    context2 = null;
                }
                if (!(context2 instanceof AnonymousClass1463)) {
                    return;
                }
            }
            if (!C1068710doA.LIZIZ()) {
                try {
                    FeedPlayerContext feedPlayerContext3 = this.LIZLLL;
                    if (feedPlayerContext3 != null) {
                        feedPlayerContext3.removeObserverForever(this.LJIIIIZZ);
                    }
                    CommentListPageFragment commentListPageFragment3 = this.LJFF;
                    if (commentListPageFragment3 != null && (videoCommentPageParam = commentListPageFragment3.f) != null) {
                        feedPlayerContext = videoCommentPageParam.getFeedPlayerContext();
                    } else {
                        feedPlayerContext = null;
                    }
                    if (feedPlayerContext instanceof FeedPlayerContext) {
                        feedPlayerContext2 = (FeedPlayerContext) feedPlayerContext;
                    }
                    this.LIZLLL = feedPlayerContext2;
                    if (feedPlayerContext2 != null) {
                        CommentListPageFragment commentListPageFragment4 = this.LJFF;
                        Intrinsics.checkNotNull(commentListPageFragment4);
                        feedPlayerContext2.observer(commentListPageFragment4, this.LJIIIIZZ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.imm4.imm7", "chava", "java/lang/Exception", ProfileManager.VERSION);
                    this.LJ = Observable.timer(2000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 259), 17));
                }
            }
        }
    }

    public final void LIZIZ(CommentListPageFragment fragment, View rootView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LJFF = fragment;
        C1059960da3.LJ(fragment, C1056810dUy.class, new ALambdaS908S0100000_24(this, 260));
        C1059960da3.LIZIZ(fragment, C1057280dVj.class, new ALambdaS497S0200000_24(this, fragment, 52));
    }
}
