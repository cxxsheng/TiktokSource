package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.audio;

import X.C1398530mO8;
import X.C1398540mO9;
import X.InterfaceC1400690mRc;
import X.InterfaceC1659530tB6;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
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
import com.ss.android.ugc.aweme.mute.api.IVoiceSceneService;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentAudioPlayStatePresenter extends MomentSyncPresenter implements FeedPlayContextObserver {
    public final Lazy n;
    public C1398530mO8 o;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    public MomentAudioPlayStatePresenter() {
        super(0);
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(76));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
    public final long getFeedPlayerContextFlags() {
        return FeedPlayContextObserver.FLAG_Playing | FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.M0 | FeedPlayContextObserver.I0 | FeedPlayContextObserver.F0;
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
    public final void Na(FeedResumePlayParam feedResumePlayParam) {
        FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
        FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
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

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        FeedPlayerContext feedPlayerContext;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1398540mO9.LIZ(fragment);
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.d.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.observer(fragment, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void j9(FeedFirstFrameParam param) {
        String strLJIIJJI;
        ISimPlayer iSimPlayerLLIIJLIL;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
        String id = param.getId();
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        if (interfaceC1400690mRc != null) {
            strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        if (Intrinsics.areEqual(id, strLJIIJJI) && (iSimPlayerLLIIJLIL = this.d.mFeedContext.feedPlayerContext().LJIIJ().LLIIJLIL()) != null) {
            iSimPlayerLLIIJLIL.setLoop(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void LI(FeedPausePlayParam param) {
        String strLJIIJJI;
        IVoiceSceneService iVoiceSceneService;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPausePlay(this, param);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPausePlay: playerId: ");
        sb.append(param.getId());
        sb.append(" presenterId: ");
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        String strLJIIJJI2 = null;
        if (interfaceC1400690mRc != null) {
            strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        sb.append(strLJIIJJI);
        StringBuilderCache.release(sb);
        String id = param.getId();
        InterfaceC1400690mRc interfaceC1400690mRc2 = this.a.LJI;
        if (interfaceC1400690mRc2 != null) {
            strLJIIJJI2 = interfaceC1400690mRc2.LJIIJJI();
        }
        if (Intrinsics.areEqual(id, strLJIIJJI2) && (iVoiceSceneService = (IVoiceSceneService) this.n.getValue()) != null) {
            iVoiceSceneService.LIZIZ(this.o);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void cI(FeedPlayFailedParam param) {
        String strLJIIJJI;
        IVoiceSceneService iVoiceSceneService;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, param);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayFailed: playerId: ");
        sb.append(param.getId());
        sb.append(" presenterId: ");
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        String strLJIIJJI2 = null;
        if (interfaceC1400690mRc != null) {
            strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        sb.append(strLJIIJJI);
        StringBuilderCache.release(sb);
        String id = param.getId();
        InterfaceC1400690mRc interfaceC1400690mRc2 = this.a.LJI;
        if (interfaceC1400690mRc2 != null) {
            strLJIIJJI2 = interfaceC1400690mRc2.LJIIJJI();
        }
        if (Intrinsics.areEqual(id, strLJIIJJI2) && (iVoiceSceneService = (IVoiceSceneService) this.n.getValue()) != null) {
            iVoiceSceneService.LIZIZ(this.o);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void eN(FeedPlayingParam param) {
        String strLJIIJJI;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPlaying(this, param);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlaying: playerId: ");
        sb.append(param.getId());
        sb.append(" presenterId: ");
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        String strLJIIJJI2 = null;
        if (interfaceC1400690mRc != null) {
            strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        sb.append(strLJIIJJI);
        StringBuilderCache.release(sb);
        String id = param.getId();
        InterfaceC1400690mRc interfaceC1400690mRc2 = this.a.LJI;
        if (interfaceC1400690mRc2 != null) {
            strLJIIJJI2 = interfaceC1400690mRc2.LJIIJJI();
        }
        if (!Intrinsics.areEqual(id, strLJIIJJI2)) {
            return;
        }
        if (this.o == null) {
            this.o = new C1398530mO8();
        }
        IVoiceSceneService iVoiceSceneService = (IVoiceSceneService) this.n.getValue();
        if (iVoiceSceneService != null) {
            iVoiceSceneService.LIZ(this.o);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void ip(FeedPlayCompletedParam param) {
        String strLJIIJJI;
        IVoiceSceneService iVoiceSceneService;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, param);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayCompleted: playerId: ");
        sb.append(param.getId());
        sb.append(" presenterId: ");
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        String strLJIIJJI2 = null;
        if (interfaceC1400690mRc != null) {
            strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        sb.append(strLJIIJJI);
        StringBuilderCache.release(sb);
        String id = param.getId();
        InterfaceC1400690mRc interfaceC1400690mRc2 = this.a.LJI;
        if (interfaceC1400690mRc2 != null) {
            strLJIIJJI2 = interfaceC1400690mRc2.LJIIJJI();
        }
        if (Intrinsics.areEqual(id, strLJIIJJI2) && (iVoiceSceneService = (IVoiceSceneService) this.n.getValue()) != null) {
            iVoiceSceneService.LIZIZ(this.o);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void nj(FeedPlayBufferingParam param) {
        String strLJIIJJI;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        FeedPlayerContext feedPlayerContext;
        FeedPlayerContext feedPlayerContext2;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onBuffering(this, param);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBuffering: playerId: ");
        sb.append(param.getId());
        sb.append(" presenterId: ");
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        String strLJIIJJI2 = null;
        if (interfaceC1400690mRc != null) {
            strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        sb.append(strLJIIJJI);
        sb.append(' ');
        sb.append(param.LIZJ());
        sb.append(" isPlaying: ");
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.d.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext2 = interfaceC1659530tB6.feedPlayerContext()) != null) {
            boolValueOf = Boolean.valueOf(feedPlayerContext2.LJIJJLI(this.l));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" isPaused: ");
        InterfaceC1659530tB6 interfaceC1659530tB62 = this.d.mFeedContext;
        if (interfaceC1659530tB62 != null && (feedPlayerContext = interfaceC1659530tB62.feedPlayerContext()) != null) {
            boolValueOf2 = Boolean.valueOf(feedPlayerContext.LJIJI(this.l));
        } else {
            boolValueOf2 = null;
        }
        sb.append(boolValueOf2);
        StringBuilderCache.release(sb);
        String id = param.getId();
        InterfaceC1400690mRc interfaceC1400690mRc2 = this.a.LJI;
        if (interfaceC1400690mRc2 != null) {
            strLJIIJJI2 = interfaceC1400690mRc2.LJIIJJI();
        }
        if (Intrinsics.areEqual(id, strLJIIJJI2) && !param.LIZJ()) {
            if (this.o == null) {
                this.o = new C1398530mO8();
            }
            IVoiceSceneService iVoiceSceneService = (IVoiceSceneService) this.n.getValue();
            if (iVoiceSceneService != null) {
                iVoiceSceneService.LIZ(this.o);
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
}
