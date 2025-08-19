package com.ss.android.ugc.aweme.ml.video.channel.card.playable.compilation;

import X.C09DR;
import X.C0M4N;
import X.C0YXE;
import X.C0YXH;
import X.C1699130uCy;
import X.InterfaceC1684230tow;
import X.InterfaceC1689750txq;
import Y.AConsumerS108S0100000_21;
import Y.AObjectS159S0100000_21;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.mix.api.MixDetailApi;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.compilation.PlayableCardCompilationPlayStatePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.compilation.CompilationDataStorage;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS158S1100000_33;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class PlayableCardCompilationPlayStatePresenter extends MLVideoChannelBaseQPresenter {
    public final C0M4N h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11331m;
    public final AObjectS159S0100000_21 n;
    public final AObjectS159S0100000_21 o;
    public final Lazy p;
    public final CompositeDisposable q;
    public final C0YXH r;

    public final Query Y() {
        return (Query) this.f11331m.getValue();
    }

    public final LottieAnimationView Z() {
        return (LottieAnimationView) this.k.getValue();
    }

    public final Query a0() {
        return (Query) this.l.getValue();
    }

    public final boolean b0() {
        QArchLiveData<Pair<String, Boolean>> qArchLiveData;
        Pair<String, Boolean> value;
        String aid;
        C0YXE c0yxe = (C0YXE) this.j.getValue();
        if (c0yxe != null && (qArchLiveData = c0yxe.h) != null && (value = qArchLiveData.getValue()) != null) {
            String first = value.getFirst();
            Aweme awemeU = U();
            if (awemeU != null) {
                aid = awemeU.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(first, aid) && value.getSecond().booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QArchLiveData<Pair<String, Boolean>> qArchLiveData;
        QArchLiveData<Pair<String, Boolean>> qArchLiveData2;
        C09DR player;
        super.onUnBind();
        InterfaceC1684230tow interfaceC1684230tow = this.e;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LLJIJIL(this.r);
        }
        C0YXE c0yxe = (C0YXE) this.i.getValue();
        if (c0yxe != null && (qArchLiveData2 = c0yxe.g) != null) {
            qArchLiveData2.removeObserver(this.n);
        }
        C0YXE c0yxe2 = (C0YXE) this.j.getValue();
        if (c0yxe2 != null && (qArchLiveData = c0yxe2.h) != null) {
            qArchLiveData.removeObserver(this.o);
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.0YXH] */
    public PlayableCardCompilationPlayStatePresenter(C0M4N c0m4n) {
        super(null);
        this.h = c0m4n;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 779));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 778));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 781));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 782));
        this.f11331m = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 780));
        this.n = new AObjectS159S0100000_21(this, 314);
        this.o = new AObjectS159S0100000_21(this, 315);
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(399));
        this.q = new CompositeDisposable();
        this.r = new InterfaceC1689750txq() { // from class: X.0YXH
            @Override // X.InterfaceC1689750txq
            public final void LJIILL() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJJZZIII(boolean z) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLJ(float f) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLLLLL(float f, int i) {
            }

            @Override // X.InterfaceC1689750txq
            public final void O0(BarrageMaskData barrageMaskData) {
            }

            @Override // X.InterfaceC1689750txq
            public final void X0() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // X.InterfaceC1689750txq
            public final void j1() {
            }

            @Override // X.InterfaceC1689750txq
            public final void jr(int i, long j) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPause() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepare(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayStop() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str) {
                OnUIPlayListener.CC.$default$onPlaying(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreRenderReady(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPrepared() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreparing() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onReplay() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // X.InterfaceC1689750txq
            public final void onRenderFirstFrame() {
                long jLJFF;
                this.a.a0().gone();
                PlayableCardCompilationPlayStatePresenter playableCardCompilationPlayStatePresenter = this.a;
                Aweme awemeU = playableCardCompilationPlayStatePresenter.U();
                if (awemeU != null) {
                    jLJFF = C1694890u68.LJFF(awemeU);
                } else {
                    jLJFF = 0;
                }
                playableCardCompilationPlayStatePresenter.c0(jLJFF);
            }

            @Override // X.InterfaceC1689750txq
            public final void onResume() {
                long jLJFF;
                PlayableCardCompilationPlayStatePresenter playableCardCompilationPlayStatePresenter = this.a;
                Aweme awemeU = playableCardCompilationPlayStatePresenter.U();
                if (awemeU != null) {
                    jLJFF = C1694890u68.LJFF(awemeU);
                } else {
                    jLJFF = 0;
                }
                playableCardCompilationPlayStatePresenter.c0(jLJFF);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayCompleted() {
                String mixId;
                C23529093s c23529093s;
                String aid;
                PlayableCardCompilationPlayStatePresenter playableCardCompilationPlayStatePresenter;
                C0M4N c0m4n2;
                QArchLiveData<Boolean> qArchLiveData;
                Aweme awemeU = this.a.U();
                if (awemeU != null && (mixId = awemeU.getMixId()) != null) {
                    if (!this.a.b0() && ((c23529093s = (C23529093s) this.a.getQContext().vmOfManager(C23529093s.class)) == null || (qArchLiveData = c23529093s.n) == null || !Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE))) {
                        Lazy lazy = CompilationDataStorage.LIZ;
                        Aweme awemeU2 = this.a.U();
                        String aid2 = null;
                        if (awemeU2 != null) {
                            aid = awemeU2.getAid();
                        } else {
                            aid = null;
                        }
                        Aweme awemeLIZ = CompilationDataStorage.LIZ(mixId, aid);
                        if (awemeLIZ != null && (c0m4n2 = (playableCardCompilationPlayStatePresenter = this.a).h) != null) {
                            Aweme awemeU3 = playableCardCompilationPlayStatePresenter.U();
                            if (awemeU3 != null) {
                                aid2 = awemeU3.getAid();
                            }
                            c0m4n2.wM(new C1686840tt9(playableCardCompilationPlayStatePresenter.getQContext().activity(), awemeLIZ, aid2));
                        }
                    }
                    this.a.Y().visible();
                    this.a.a0().gone();
                    LottieAnimationView lottieAnimationViewZ = this.a.Z();
                    if (lottieAnimationViewZ != null && !lottieAnimationViewZ.isAnimating()) {
                        lottieAnimationViewZ.playAnimation();
                    }
                }
            }

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }

            @Override // X.InterfaceC1689750txq
            public final void LLILZ(long j, long j2) {
                Aweme awemeU;
                String mixId;
                String aid;
                if (C1694890u68.LJFF(this.a.U()) < C1694890u68.LJI(this.a.U())) {
                    if (j2 - j <= 5000 && !this.a.b0() && (awemeU = this.a.U()) != null && (mixId = awemeU.getMixId()) != null) {
                        Lazy lazy = CompilationDataStorage.LIZ;
                        Aweme awemeU2 = this.a.U();
                        if (awemeU2 != null) {
                            aid = awemeU2.getAid();
                        } else {
                            aid = null;
                        }
                        if (CompilationDataStorage.LIZ(mixId, aid) != null) {
                            LottieAnimationView lottieAnimationViewZ = this.a.Z();
                            if (lottieAnimationViewZ != null && lottieAnimationViewZ.isAnimating()) {
                                lottieAnimationViewZ.pauseAnimation();
                            }
                            this.a.Y().gone();
                            PlayableCardCompilationPlayStatePresenter playableCardCompilationPlayStatePresenter = this.a;
                            playableCardCompilationPlayStatePresenter.a0().visible();
                            int iCeil = (int) Math.ceil(r9 / 1000.0f);
                            TextView textView = (TextView) playableCardCompilationPlayStatePresenter.a0().viewNullable();
                            if (textView != null) {
                                textView.setText(playableCardCompilationPlayStatePresenter.getQContext().context().getString(R.string.__res_0x7f115dc3, Integer.valueOf(iCeil)));
                            }
                        }
                    }
                }
            }
        };
    }

    public final void c0(long j) {
        String mixId;
        String aid;
        Aweme aweme;
        Aweme awemeU = U();
        if (awemeU != null && (mixId = awemeU.getMixId()) != null) {
            Boolean bool = (Boolean) ((Map) CompilationDataStorage.LIZIZ.getValue()).get(mixId);
            if (bool == null || bool.booleanValue()) {
                Lazy lazy = CompilationDataStorage.LIZ;
                List list = (List) ((Map) lazy.getValue()).get(mixId);
                if (list != null && !list.isEmpty()) {
                    Aweme awemeU2 = U();
                    String aid2 = null;
                    if (awemeU2 != null) {
                        aid = awemeU2.getAid();
                    } else {
                        aid = null;
                    }
                    List list2 = (List) ((Map) lazy.getValue()).get(mixId);
                    if (list2 != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.lastOrNull(list2)) != null) {
                        aid2 = aweme.getAid();
                    }
                    if (!Intrinsics.areEqual(aid2, aid)) {
                        return;
                    }
                }
                this.q.add(((MixDetailApi) this.p.getValue()).getMixListAweme(mixId, j, 3, 2, false, "app").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS108S0100000_21(new ALambdaS158S1100000_33(mixId, this, 5), 13), new AConsumerS108S0100000_21(AFLambdaS379S0000000_21.get$arr$(54), 13)));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Aweme awemeU;
        Aweme awemeU2;
        QArchLiveData<Pair<String, Boolean>> qArchLiveData;
        C09DR player;
        long j;
        QArchLiveData<Pair<String, Boolean>> qArchLiveData2;
        MixStatisStruct mixStatisStruct;
        MixStatisStruct mixStatisStruct2;
        super.onBind(qModel);
        Aweme awemeU3 = U();
        if ((awemeU3 != null && awemeU3.lvideoBrief != null) || (((awemeU = U()) != null && !awemeU.isMixAweme()) || ((awemeU2 = U()) != null && !C1699130uCy.LJ(awemeU2)))) {
            Y().gone();
            a0().gone();
            return;
        }
        Aweme awemeU4 = U();
        if (awemeU4 != null) {
            Query queryFind = getQuery().find(R.id.euc);
            queryFind.visible();
            StringBuilder sb = StringBuilderCache.get();
            MixStruct mixInfo = awemeU4.getMixInfo();
            long j2 = 1;
            if (mixInfo != null && (mixStatisStruct2 = mixInfo.statis) != null) {
                j = mixStatisStruct2.currentEpisode;
            } else {
                j = 1;
            }
            sb.append(j);
            sb.append('/');
            MixStruct mixInfo2 = awemeU4.getMixInfo();
            if (mixInfo2 != null && (mixStatisStruct = mixInfo2.statis) != null) {
                j2 = mixStatisStruct.updatedToEpisode;
            }
            sb.append(j2);
            queryFind.text(StringBuilderCache.release(sb));
            LottieAnimationView lottieAnimationViewZ = Z();
            if (lottieAnimationViewZ != null) {
                lottieAnimationViewZ.setImageAssetsFolder("mix_anim");
                lottieAnimationViewZ.setAnimation("mix_anim/mix_playing_dark.json");
            }
            Lazy lazy = CompilationDataStorage.LIZ;
            String mixId = awemeU4.getMixId();
            Intrinsics.checkNotNullExpressionValue(mixId, "getMixId(...)");
            CompilationDataStorage.LIZIZ(mixId, CollectionsKt__CollectionsJVMKt.listOf(awemeU4));
            C0YXE c0yxe = (C0YXE) this.j.getValue();
            if (c0yxe != null && (qArchLiveData2 = c0yxe.h) != null) {
                qArchLiveData2.observe(getQContext().lifecycleOwner(), this.o);
            }
        }
        InterfaceC1684230tow interfaceC1684230tow = this.e;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LJLZ(this.r);
        }
        C0YXE c0yxe2 = (C0YXE) this.i.getValue();
        if (c0yxe2 != null && (qArchLiveData = c0yxe2.g) != null) {
            qArchLiveData.observe(getQContext().lifecycleOwner(), this.n);
        }
    }
}
