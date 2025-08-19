package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.loading;

import X.AbstractC2204171B8i;
import X.C09DR;
import X.C1684210tou;
import X.C944090aZA;
import X.InterfaceC1684230tow;
import X.InterfaceC1689750txq;
import android.view.View;
import android.view.animation.Animation;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.loading.LoadingPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.loading.LoadingPresenter$startJob$1;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LoadingPresenter extends AbstractC2204171B8i {
    public Job c;
    public final int a = 1;
    public final int b = 2;
    public final Lazy d = FeedDescExternalKt.LIZLLL(AFLambdaS299S0000000_3.get$arr$(437));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 666));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 767));
    public final C944090aZA g = new InterfaceC1689750txq() { // from class: X.0aZA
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
        public final void LLILZ(long j, long j2) {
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

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPausePlay(String str) {
            OnUIPlayListener.CC.$default$onPausePlay(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
        }

        @Override // X.InterfaceC1689750txq
        public final void onPlayCompleted() {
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
        public final void onPause() {
            this.a.LIZ();
        }

        @Override // X.InterfaceC1689750txq
        public final void onRenderFirstFrame() {
            this.a.LIZ();
        }

        @Override // X.InterfaceC1689750txq
        public final void onResume() {
            this.a.LIZ();
            if (!C1326220kVV.LIZ(this.a.getPageContext().getContext())) {
                LoadingPresenter loadingPresenter = this.a;
                loadingPresenter.LIZIZ(loadingPresenter.b);
            }
        }

        @Override // X.InterfaceC1689750txq
        public final void onPreparing() {
            this.a.LIZ();
            LoadingPresenter loadingPresenter = this.a;
            loadingPresenter.getClass();
            loadingPresenter.c = BuildersKt__Builders_commonKt.launch$default(loadingPresenter.getPageContext().LLJIJIL(), Dispatchers.getMain(), null, new LoadingPresenter$startJob$1(loadingPresenter, 0, null), 2, null);
        }

        @Override // X.InterfaceC1689750txq
        public final void Ya(DPlayerState newState) {
            Intrinsics.checkNotNullParameter(newState, "newState");
            if (newState == DPlayerState.STATE_PAUSED) {
                this.a.LIZ();
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onBuffering(boolean z) {
            this.a.LIZ();
            if (z) {
                LoadingPresenter loadingPresenter = this.a;
                loadingPresenter.c = BuildersKt__Builders_commonKt.launch$default(loadingPresenter.getPageContext().LLJIJIL(), Dispatchers.getMain(), null, new LoadingPresenter$startJob$1(loadingPresenter, loadingPresenter.a, null), 2, null);
                return;
            }
            LoadingPresenter loadingPresenter2 = this.a;
            View view = (View) loadingPresenter2.f.getValue();
            if (view != null) {
                view.clearAnimation();
            }
            View rootView = loadingPresenter2.getRootView();
            if (rootView == null) {
                return;
            }
            ViewExtensionsKt.makeGone(rootView);
        }
    };

    public final void LIZ() {
        Job job = this.c;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        View view = (View) this.f.getValue();
        if (view != null) {
            view.clearAnimation();
        }
        View rootView = getRootView();
        if (rootView != null) {
            ViewExtensionsKt.makeGone(rootView);
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewRecycled() {
        InterfaceC1684230tow interfaceC1684230towLJ;
        C09DR player;
        super.onViewRecycled();
        QUIManager qUIManager = (QUIManager) this.e.getValue();
        if (qUIManager != null && (interfaceC1684230towLJ = C1684210tou.LJ(qUIManager)) != null && (player = interfaceC1684230towLJ.getPlayer()) != null) {
            player.LLJIJIL(this.g);
        }
    }

    public final void LIZIZ(int i) {
        View rootView = getRootView();
        if (rootView != null) {
            ViewExtensionsKt.LJIIIIZZ(rootView);
        }
        View view = (View) this.f.getValue();
        if (view != null) {
            view.startAnimation((Animation) this.d.getValue());
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mediumvideo_playable_card_loading", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.loading.LoadingPresenter", "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.loading.LoadingPresenter", "mobLoadingShow", "(I)V", "0");
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        InterfaceC1684230tow interfaceC1684230towLJ;
        C09DR player;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        View rootView = getRootView();
        if (rootView != null) {
            ViewExtensionsKt.makeGone(rootView);
        }
        QUIManager qUIManager = (QUIManager) this.e.getValue();
        if (qUIManager != null && (interfaceC1684230towLJ = C1684210tou.LJ(qUIManager)) != null && (player = interfaceC1684230towLJ.getPlayer()) != null) {
            player.LJLZ(this.g);
        }
    }
}
