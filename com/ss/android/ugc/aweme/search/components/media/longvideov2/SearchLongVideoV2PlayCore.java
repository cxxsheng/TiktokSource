package com.ss.android.ugc.aweme.search.components.media.longvideov2;

import X.C09DR;
import X.C0XNL;
import X.C0Y11;
import X.C0Y4L;
import X.C0Y4M;
import X.C0Y4O;
import X.C0Y4Z;
import X.C1689470txO;
import X.C1689490txQ;
import X.C1693080u3D;
import X.C1697760uAl;
import X.C1IUN;
import X.C20106213ez;
import X.C870990XzS;
import X.InterfaceC1685040tqF;
import X.InterfaceC1689750txq;
import X.InterfaceC872300Y3t;
import X.InterfaceC873680Y9b;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DashVideoInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.partshow.SearchPartShowService;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.absettings.SearchPaymentSegmentDistribute;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.PayInfo;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchLongVideoV2PlayCore extends FrameLayout implements InterfaceC1689750txq, InterfaceC873680Y9b {
    public static final /* synthetic */ int c = 0;
    public final Lazy a;
    public boolean b;

    @Override // X.InterfaceC1689750txq
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1689750txq
    public final void LJIJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return this;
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

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC1689750txq
    public final void LLILZ(long j, long j2) {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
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

    public final boolean getHasReady() {
        return this.b;
    }

    private final boolean getAttached() {
        return getDataProvider().LJIILIIL;
    }

    private final C09DR getMPlayer() {
        return getDataProvider().LJFF;
    }

    public final C0Y11 getMPlayVideoObserver() {
        return getDataProvider().LIZ;
    }

    public final a0 getMScrollStateManager() {
        return getDataProvider().LIZJ;
    }

    public final ScrollStateObserver getMScrollStateObserver() {
        return getDataProvider().LIZLLL;
    }

    public final C0Y4O getMobEventHelper() {
        return getDataProvider().LIZIZ;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setAttached(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        C09DR mPlayer = getMPlayer();
        if (mPlayer != null) {
            mPlayer.pause();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        C09DR mPlayer = getMPlayer();
        if (mPlayer != null) {
            mPlayer.pause();
        }
    }

    public final C0Y4M getDataProvider() {
        return (C0Y4M) this.a.getValue();
    }

    private final Boolean getPreviewEnd() {
        C870990XzS c870990XzS = getDataProvider().LJIIZILJ;
        if (c870990XzS != null) {
            return Boolean.valueOf(c870990XzS.LJII);
        }
        return null;
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        C09DR mPlayer = getMPlayer();
        if (mPlayer != null) {
            mPlayer.LLJIJIL(this);
        }
        C09DR mPlayer2 = getMPlayer();
        if (mPlayer2 != null) {
            mPlayer2.pause();
        }
        C09DR mPlayer3 = getMPlayer();
        if (mPlayer3 != null) {
            mPlayer3.LJJIIZ();
        }
    }

    public final boolean LIZ() {
        InterfaceC872300Y3t interfaceC872300Y3t;
        InterfaceC872300Y3t interfaceC872300Y3t2;
        if (!getAttached() || (interfaceC872300Y3t = getDataProvider().LJIJI) == null || !interfaceC872300Y3t.isActive() || ((interfaceC872300Y3t2 = getDataProvider().LJIJI) != null && !interfaceC872300Y3t2.M())) {
            return false;
        }
        if (SearchPaymentSegmentDistribute.LIZIZ() && C0Y4Z.LIZLLL(getDataProvider().LJII)) {
            return false;
        }
        return true;
    }

    public final void LIZJ() {
        if (Intrinsics.areEqual(getPreviewEnd(), Boolean.TRUE) && SearchPaymentSegmentDistribute.LIZ()) {
            C09DR mPlayer = getMPlayer();
            if (mPlayer != null) {
                mPlayer.resume();
            }
            C09DR mPlayer2 = getMPlayer();
            if (mPlayer2 != null) {
                mPlayer2.pause();
                return;
            }
            return;
        }
        C09DR mPlayer3 = getMPlayer();
        if (mPlayer3 == null) {
            return;
        }
        mPlayer3.resume();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        C09DR mPlayer;
        C09DR mPlayer2;
        C1689490txQ playInfo;
        String strLJZI;
        String aid;
        C1689490txQ playInfo2;
        if (SearchPaymentSegmentDistribute.LIZIZ() && (mPlayer2 = getMPlayer()) != null && (playInfo = mPlayer2.getPlayInfo()) != null) {
            long currentPosition = playInfo.getCurrentPosition();
            C09DR mPlayer3 = getMPlayer();
            if (mPlayer3 != null && (playInfo2 = mPlayer3.getPlayInfo()) != null) {
                strLJZI = playInfo2.LJZI();
            } else {
                strLJZI = null;
            }
            Aweme aweme = getDataProvider().LJII;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (StringsKt__StringsJVMKt.equals$default(aid, strLJZI, false, 2, null)) {
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("playTime", Long.valueOf(currentPosition)));
                Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = getDataProvider().LJIIL;
                if (function2 != null) {
                    function2.invoke("timeupdate", mapHashMapOf);
                }
                C870990XzS c870990XzS = getDataProvider().LJIIZILJ;
                if (c870990XzS != null) {
                    c870990XzS.LJ(currentPosition, new ALambdaS905S0100000_21(this, 179));
                }
            } else {
                C870990XzS c870990XzS2 = getDataProvider().LJIIZILJ;
                if (c870990XzS2 != null) {
                    c870990XzS2.LIZJ();
                }
            }
        }
        if (LIZ() && getDataProvider().LJIILL && (mPlayer = getMPlayer()) != null) {
            mPlayer.resume();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008f  */
    @Override // X.InterfaceC873680Y9b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJLJLI() {
        /*
            r6 = this;
            boolean r0 = r6.LIZ()
            if (r0 != 0) goto L7
            return
        L7:
            X.0Y4M r0 = r6.getDataProvider()
            boolean r0 = r0.LJIILL
            if (r0 != 0) goto L10
            return
        L10:
            X.0Y4M r0 = r6.getDataProvider()
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.LJII
            if (r4 == 0) goto L48
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchLongVideoPlaySettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r5 = 0
            if (r0 == 0) goto L4d
            X.0Y4M r0 = r6.getDataProvider()
            boolean r0 = r0.LJIIIIZZ
            if (r0 == 0) goto L49
            X.0Y4M r0 = r6.getDataProvider()
            r0.LJIIIIZZ = r5
            r6.LIZIZ(r4)
        L38:
            com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter r0 = com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter.LIZ
            com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter.LIZLLL(r6)
            X.0Y4M r0 = r6.getDataProvider()
            X.0Y11 r0 = r0.LIZ
            if (r0 == 0) goto L48
            r0.IU(r4)
        L48:
            return
        L49:
            r6.LIZJ()
            goto L38
        L4d:
            X.09DR r0 = r6.getMPlayer()
            r3 = 0
            if (r0 == 0) goto L8d
            com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r1 = r0.getPlayerState()
        L58:
            com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r0 = com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState.STATE_PAUSED
            if (r1 == r0) goto L6a
            X.09DR r0 = r6.getMPlayer()
            if (r0 == 0) goto L8b
            com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r1 = r0.getPlayerState()
        L66:
            com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r0 = com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState.STATE_PLAYING
            if (r1 != r0) goto L8f
        L6a:
            X.09DR r0 = r6.getMPlayer()
            if (r0 == 0) goto L89
            X.0txQ r0 = r0.getPlayInfo()
            if (r0 == 0) goto L89
            java.lang.String r2 = r0.LJZI()
        L7a:
            java.lang.String r1 = r4.getAid()
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.equals$default(r2, r1, r5, r0, r3)
            if (r0 == 0) goto L8f
            r6.LIZJ()
            goto L38
        L89:
            r2 = r3
            goto L7a
        L8b:
            r1 = r3
            goto L66
        L8d:
            r1 = r3
            goto L58
        L8f:
            r6.LIZIZ(r4)
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.components.media.longvideov2.SearchLongVideoV2PlayCore.LJJLIIIJLJLI():void");
    }

    @Override // X.InterfaceC1689750txq
    public final void onRenderFirstFrame() {
        Aweme aweme;
        IResolution[] iResolutionArrLIZ;
        String string;
        Aweme aweme2;
        C1689490txQ playInfo;
        C1689490txQ playInfo2;
        IResolution currentResolution;
        C1689470txO videoInfo;
        C0Y4M dataProvider = getDataProvider();
        if (dataProvider != null && (aweme = dataProvider.LJII) != null && aweme.isCopyRightLongVideo()) {
            IRelatedVideoService.Companion companion = IRelatedVideoService.Companion;
            IRelatedVideoService iRelatedVideoService = companion.get();
            C09DR mPlayer = getMPlayer();
            IResolution currentResolution2 = null;
            if (mPlayer != null && (videoInfo = mPlayer.getVideoInfo()) != null) {
                iResolutionArrLIZ = videoInfo.LIZ();
            } else {
                iResolutionArrLIZ = null;
            }
            IResolution lastSelectResolution = iRelatedVideoService.getLastSelectResolution(iResolutionArrLIZ);
            if (lastSelectResolution != null) {
                C09DR mPlayer2 = getMPlayer();
                if (mPlayer2 != null && (playInfo2 = mPlayer2.getPlayInfo()) != null && (currentResolution = playInfo2.getCurrentResolution()) != null) {
                    string = currentResolution.toString();
                } else {
                    string = null;
                }
                if (!TextUtils.equals(string, lastSelectResolution.toString())) {
                    IRelatedVideoService iRelatedVideoService2 = companion.get();
                    C0Y4M dataProvider2 = getDataProvider();
                    if (dataProvider2 != null) {
                        aweme2 = dataProvider2.LJII;
                    } else {
                        aweme2 = null;
                    }
                    C09DR mPlayer3 = getMPlayer();
                    if (mPlayer3 != null && (playInfo = mPlayer3.getPlayInfo()) != null) {
                        currentResolution2 = playInfo.getCurrentResolution();
                    }
                    iRelatedVideoService2.logChangeResolutionByRecord(aweme2, currentResolution2, lastSelectResolution, "general_search", "");
                    C09DR mPlayer4 = getMPlayer();
                    if (mPlayer4 != null) {
                        mPlayer4.LJIL(lastSelectResolution);
                    }
                }
            }
        }
    }

    public final void setHasReady(boolean z) {
        this.b = z;
    }

    private final void setAttached(boolean z) {
        getDataProvider().LJIILIIL = z;
    }

    private final void setMPlayer(C09DR c09dr) {
        getDataProvider().LJFF = c09dr;
    }

    @Override // X.InterfaceC1689750txq
    public final void Ya(DPlayerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
    }

    public final void setMPlayVideoObserver(C0Y11 c0y11) {
        getDataProvider().LIZ = c0y11;
    }

    public final void setMScrollStateManager(a0 a0Var) {
        getDataProvider().LIZJ = a0Var;
    }

    public final void setMScrollStateObserver(ScrollStateObserver scrollStateObserver) {
        getDataProvider().LIZLLL = scrollStateObserver;
    }

    public final void setMobEventHelper(C0Y4O c0y4o) {
        getDataProvider().LIZIZ = c0y4o;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.med.longvideov2.SearchLongVideoV2PlayCore", "com_ss_android_ugc_aweme_search_components_media_longvideov2_SearchLongVideoV2PlayCore_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(Aweme aweme) {
        DashVideoInfo dashVideoInfo;
        String str;
        String str2;
        EpisodeInfoStructNew episodeInfoStructNew;
        PayInfo payInfo;
        EpisodeInfoStructNew episodeInfoStructNew2;
        String str3;
        AlbumInfoStruct albumInfoStruct;
        if (aweme.getAid() == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playMedia aid");
        sb.append(aweme.getAid());
        sb.append(" dashVideoInfo: ");
        Video video = aweme.getVideo();
        Integer numValueOf = null;
        if (video != null) {
            dashVideoInfo = video.getDashVideoInfo();
        } else {
            dashVideoInfo = null;
        }
        sb.append(dashVideoInfo);
        sb.append(" startPosition:");
        sb.append(getDataProvider().LJIIIZ);
        StringBuilderCache.release(sb);
        C09DR mPlayer = getMPlayer();
        if (mPlayer != null) {
            mPlayer.LJLZ(this);
        }
        C09DR mPlayer2 = getMPlayer();
        if (mPlayer2 != null) {
            C20106213ez c20106213ezLIZIZ = InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, null);
            c20106213ezLIZIZ.LJJJJL(getDataProvider().LJIIIZ);
            c20106213ezLIZIZ.setLoop(getDataProvider().LJIILJJIL);
            if (C1693080u3D.LIZLLL(aweme)) {
                str = "long_video_iap";
            } else if (C1693080u3D.LJIIJ(aweme)) {
                str = "long_video_iaa";
            } else {
                str = "long_video";
            }
            c20106213ezLIZIZ.setTag(str);
            c20106213ezLIZIZ.setSubTag("search_long_video");
            HashMap<String, Object> map = new HashMap<>();
            map.put("enter_from", "general_search");
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
                str2 = albumInfoStruct.albumId;
            } else {
                str2 = null;
            }
            String str4 = "";
            if (str2 == null) {
                str2 = "";
            }
            map.put("album_id", str2);
            LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
            if (lVideoBriefStruct2 != null && (episodeInfoStructNew2 = lVideoBriefStruct2.episodeInfo) != null && (str3 = episodeInfoStructNew2.episodeId) != null) {
                str4 = str3;
            }
            map.put("episode_id", str4);
            LVideoBriefStruct lVideoBriefStruct3 = aweme.lvideoBrief;
            if (lVideoBriefStruct3 != null && (episodeInfoStructNew = lVideoBriefStruct3.episodeInfo) != null && (payInfo = episodeInfoStructNew.payInfo) != null) {
                numValueOf = Integer.valueOf(payInfo.payType);
            }
            map.put("lvideo_payment_type", String.valueOf(numValueOf));
            map.put("is_charge_content", Integer.valueOf(C1697760uAl.LIZIZ.LJIIL(aweme) ? 1 : 0));
            c20106213ezLIZIZ.LJJIFFI(map);
            SearchPartShowService searchPartShowServiceD = C1IUN.LIZJ.D();
            if (searchPartShowServiceD != null) {
                searchPartShowServiceD.setWhenPlay(getContext(), c20106213ezLIZIZ);
            }
            mPlayer2.LJJLJ(c20106213ezLIZIZ);
        }
        C870990XzS c870990XzS = getDataProvider().LJIIZILJ;
        if (c870990XzS != null) {
            c870990XzS.LJII = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLongVideoV2PlayCore(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(498));
        C0Y4M dataProvider = getDataProvider();
        dataProvider.LJIJJ = this;
        C0Y4L c0y4l = dataProvider.LJIJJLI;
        if (c0y4l != null) {
            c0y4l.LIZ = this;
        }
    }
}
