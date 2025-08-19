package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter;

import X.C09DR;
import X.C1684550tpS;
import X.C1CZ5;
import X.C2305108tq;
import X.C509910JsQ;
import X.C778560UZf;
import X.C872390Y4c;
import X.InterfaceC1684230tow;
import X.InterfaceC1685090tqK;
import X.InterfaceC1689750txq;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class OPaymentPreviewVideoProgressPresenter extends C1684550tpS {
    public LandscapeFeedItem v;
    public Boolean w;
    public final C872390Y4c x;

    @Override // X.C1684550tpS, com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJJL() {
        super.LLJJL();
        Aweme aweme = null;
        this.w = null;
        C778560UZf c778560UZf = C778560UZf.LIZIZ;
        LandscapeFeedItem landscapeFeedItem = this.v;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        }
        c778560UZf.LIZIZ(aweme, new OPaymentPreviewVideoProgressPresenter$onPageSelected$1(this));
    }

    public final void LLLILZJ() {
        Aweme aweme;
        InterfaceC1684230tow interfaceC1684230tow;
        C09DR player;
        C09DR player2;
        int i = C2305108tq.LIZ;
        LandscapeFeedItem landscapeFeedItem = this.v;
        DPlayerState playerState = null;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        } else {
            aweme = null;
        }
        if (C2305108tq.LIZ(aweme)) {
            InterfaceC1684230tow interfaceC1684230tow2 = this.h;
            if (interfaceC1684230tow2 != null && (player2 = interfaceC1684230tow2.getPlayer()) != null) {
                playerState = player2.getPlayerState();
            }
            if (playerState == DPlayerState.STATE_PLAYING && (interfaceC1684230tow = this.h) != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                player.pause();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Y4c] */
    public OPaymentPreviewVideoProgressPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.x = new InterfaceC1689750txq() { // from class: X.0Y4c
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

            @Override // X.InterfaceC1689750txq
            public final void onPreparing() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onRenderFirstFrame() {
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

            @Override // X.InterfaceC1689750txq
            public final void onResume() {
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
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }

            /* JADX WARN: Removed duplicated region for block: B:44:0x0086  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x009f  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00ac  */
            /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
            @Override // X.InterfaceC1689750txq
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LLILZ(long r9, long r11) {
                /*
                    r8 = this;
                    X.0UZf r1 = X.C778560UZf.LIZIZ
                    com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OPaymentPreviewVideoProgressPresenter r0 = r8.a
                    com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r0.v
                    r5 = 0
                    if (r0 == 0) goto L2f
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
                Ld:
                    r1.LIZ(r0, r9)
                    com.ss.android.ugc.aweme.projectscreen_api.api.ICastService$Companion r0 = com.ss.android.ugc.aweme.projectscreen_api.api.ICastService.LIZ
                    com.ss.android.ugc.aweme.projectscreen_api.api.ICastService r1 = r0.getInstance()
                    com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OPaymentPreviewVideoProgressPresenter r0 = r8.a
                    com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r0.v
                    if (r0 == 0) goto L2d
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
                    if (r0 == 0) goto L2d
                    java.lang.String r0 = r0.getAid()
                L26:
                    boolean r0 = r1.LJIIL(r0)
                    if (r0 == 0) goto L31
                    return
                L2d:
                    r0 = r5
                    goto L26
                L2f:
                    r0 = r5
                    goto Ld
                L31:
                    X.0uAl r1 = X.C1697760uAl.LIZIZ
                    com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OPaymentPreviewVideoProgressPresenter r0 = r8.a
                    com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r0.v
                    if (r0 == 0) goto L44
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
                L3d:
                    boolean r0 = r1.LJI(r0)
                    if (r0 != 0) goto L46
                    return
                L44:
                    r0 = r5
                    goto L3d
                L46:
                    com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OPaymentPreviewVideoProgressPresenter r0 = r8.a
                    com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r0.v
                    if (r0 == 0) goto L50
                    com.ss.android.ugc.aweme.feed.model.Aweme r5 = r0.getAweme()
                L50:
                    r1 = -1
                    if (r5 == 0) goto Lb3
                    com.ss.ugc.aweme.PreviewConfig r0 = X.C1693090u3E.LIZIZ(r5)
                    if (r0 == 0) goto Lb3
                    long r3 = r0.startTime
                L5c:
                    com.ss.ugc.aweme.PreviewConfig r0 = X.C1693090u3E.LIZIZ(r5)
                    if (r0 == 0) goto L64
                    long r1 = r0.endTime
                L64:
                    int r0 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
                    r7 = 0
                    if (r0 > 0) goto L6e
                    int r0 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
                    if (r0 > 0) goto L6e
                    r7 = 1
                L6e:
                    r5 = 0
                    int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    if (r0 < 0) goto La4
                    int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
                    if (r0 < 0) goto La4
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r7)
                    com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OPaymentPreviewVideoProgressPresenter r0 = r8.a
                    java.lang.Boolean r0 = r0.w
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L9d
                    com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OPaymentPreviewVideoProgressPresenter r0 = r8.a
                    X.08uy r0 = r0.LLJZIJLIL()
                    androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.g2
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
                    r1.setValue(r0)
                    com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OPaymentPreviewVideoProgressPresenter r1 = r8.a
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
                    r1.w = r0
                L9d:
                    if (r7 != 0) goto La4
                    com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OPaymentPreviewVideoProgressPresenter r0 = r8.a
                    r0.LLLILZJ()
                La4:
                    com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OPaymentPreviewVideoProgressPresenter r0 = r8.a
                    X.0tqK r2 = r0.LLLILZ()
                    if (r2 == 0) goto Lb2
                    float r1 = (float) r9
                    float r0 = (float) r11
                    float r1 = r1 / r0
                    r2.LJIIIZ(r1, r9)
                Lb2:
                    return
                Lb3:
                    r3 = -1
                    if (r5 == 0) goto L64
                    goto L5c
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C872390Y4c.LLILZ(long, long):void");
            }
        };
    }

    @Override // X.C1684550tpS, com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        InterfaceC1685090tqK interfaceC1685090tqKLLLILZ;
        C09DR player;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LLLFZ(view, qModel);
        Aweme aweme = null;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.v = landscapeFeedItem;
            InterfaceC1684230tow interfaceC1684230tow = this.h;
            if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                player.LJLZ(this.x);
            }
            LLJZIJLIL().y2.observe(getQContext().lifecycleOwner(), new C509910JsQ(new ALambdaS905S0100000_21(this, 139)));
            LandscapeFeedItem landscapeFeedItem2 = this.v;
            if (landscapeFeedItem2 != null) {
                aweme = landscapeFeedItem2.getAweme();
            }
            if (LLLIL(aweme) && (interfaceC1685090tqKLLLILZ = LLLILZ()) != null) {
                interfaceC1685090tqKLLLILZ.LIZLLL(new C1CZ5() { // from class: X.0tlU
                    @Override // X.C1CZ5
                    public final void LJI(Long l) {
                    }

                    @Override // X.C1CZ5
                    public final void LJIJI() {
                    }

                    @Override // X.C1CZ5
                    public final void LJLJJI(C1670160tSF params) {
                        Intrinsics.checkNotNullParameter(params, "params");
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
                    public final void LJIIJ(C960800b07 params) {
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

                    @Override // X.C1CZ5
                    public final void LJJJLZIJ(C964790b6Y params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.C1CZ5
                    public final void LJIILIIL(C1684710tpi params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        this.a.LLJZIJLIL().g2.setValue(Boolean.FALSE);
                    }
                });
            }
        }
    }
}
