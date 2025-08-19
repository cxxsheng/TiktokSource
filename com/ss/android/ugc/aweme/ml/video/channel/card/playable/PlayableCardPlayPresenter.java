package com.ss.android.ugc.aweme.ml.video.channel.card.playable;

import X.C09DR;
import X.C0YXE;
import X.C1685210tqW;
import X.C1686390tsQ;
import X.C1686520tsd;
import X.C1BG0;
import X.C2384211IEu;
import X.InterfaceC1684230tow;
import X.InterfaceC1689750txq;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelSmallWindowExp;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.PlayableCardPlayPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.strategy.RecommendByPlayProgressStrategy;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class PlayableCardPlayPresenter extends MLVideoChannelBaseQPresenter {
    public long h;
    public final Lazy i;
    public final Lazy j;
    public final C1685210tqW k;

    public final C0YXE Z() {
        return (C0YXE) this.i.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0tqW] */
    public PlayableCardPlayPresenter() {
        super(null);
        this.i = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(this, 613));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 612));
        this.k = new InterfaceC1689750txq() { // from class: X.0tqW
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
                String strLJZI;
                this.a.h = System.currentTimeMillis();
                Aweme awemeU = this.a.U();
                C09DR c09dr = this.a.d;
                if (c09dr != null) {
                    strLJZI = c09dr.LJZI();
                } else {
                    strLJZI = null;
                }
                C1686520tsd.LJI(strLJZI, awemeU, 0);
                this.a.c0();
            }

            @Override // X.InterfaceC1689750txq
            public final void onResume() {
                String strLJZI;
                this.a.h = System.currentTimeMillis();
                Aweme awemeU = this.a.U();
                C09DR c09dr = this.a.d;
                if (c09dr != null) {
                    strLJZI = c09dr.LJZI();
                } else {
                    strLJZI = null;
                }
                C1686520tsd.LJI(strLJZI, awemeU, 1);
                this.a.c0();
            }

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) throws NumberFormatException {
                String strLJZI;
                String aid;
                Aweme aweme;
                String strLJZI2;
                C09DR player;
                C1689490txQ playInfo;
                C09DR player2;
                C1689470txO videoInfo;
                Intrinsics.checkNotNullParameter(newState, "newState");
                String strLJZI3 = null;
                if (newState == DPlayerState.STATE_PAUSED) {
                    Aweme awemeU = this.a.U();
                    C09DR c09dr = this.a.d;
                    if (c09dr != null) {
                        strLJZI2 = c09dr.LJZI();
                    } else {
                        strLJZI2 = null;
                    }
                    C1686520tsd.LJFF(awemeU, System.currentTimeMillis() - this.a.h, strLJZI2);
                    PlayableCardPlayPresenter playableCardPlayPresenter = this.a;
                    playableCardPlayPresenter.h = 0L;
                    playableCardPlayPresenter.b0();
                    InterfaceC1684230tow interfaceC1684230tow = this.a.e;
                    if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null && (playInfo = player.getPlayInfo()) != null) {
                        PlayableCardPlayPresenter playableCardPlayPresenter2 = this.a;
                        String strLJZI4 = playInfo.LJZI();
                        if (strLJZI4 == null) {
                            return;
                        }
                        long currentPosition = playInfo.getCurrentPosition();
                        C1686900ttF.LIZIZ((int) currentPosition, strLJZI4);
                        InterfaceC1684230tow interfaceC1684230tow2 = playableCardPlayPresenter2.e;
                        if (interfaceC1684230tow2 != null && (player2 = interfaceC1684230tow2.getPlayer()) != null && (videoInfo = player2.getVideoInfo()) != null) {
                            long duration = videoInfo.getDuration();
                            if (duration > 0) {
                                RecommendByPlayProgressStrategy.LIZJ((currentPosition * 1.0f) / duration, strLJZI4);
                            }
                        }
                    }
                }
                if (newState == DPlayerState.STATE_COMPLETED) {
                    Aweme awemeU2 = this.a.U();
                    C09DR c09dr2 = this.a.d;
                    if (c09dr2 != null) {
                        strLJZI = c09dr2.LJZI();
                    } else {
                        strLJZI = null;
                    }
                    C1686520tsd.LJ(awemeU2, strLJZI);
                    CoroutineScope coroutineScope = RecommendByPlayProgressStrategy.LIZ;
                    MLChannelPlayableCardModel mLChannelPlayableCardModel = this.a.f;
                    if (mLChannelPlayableCardModel != null && (aweme = mLChannelPlayableCardModel.a) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    RecommendByPlayProgressStrategy.LIZJ(1.0f, aid);
                }
                if (newState == DPlayerState.STATE_RELEASED) {
                    Aweme awemeU3 = this.a.U();
                    C09DR c09dr3 = this.a.d;
                    if (c09dr3 != null) {
                        strLJZI3 = c09dr3.LJZI();
                    }
                    C1686520tsd.LIZJ(awemeU3, strLJZI3);
                }
            }
        };
    }

    public final void Y() {
        OSeekBar oSeekBar = (OSeekBar) getQuery().find(R.id.srd).viewNullable();
        if (oSeekBar != null) {
            oSeekBar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        String strLJZI;
        C09DR player;
        super.onUnBind();
        InterfaceC1684230tow interfaceC1684230tow = this.e;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LLJIJIL(this.k);
        }
        getQuery().find(R.id.tjt).gone();
        if (this.h != 0) {
            Aweme awemeU = U();
            C09DR c09dr = this.d;
            if (c09dr != null) {
                strLJZI = c09dr.LJZI();
            } else {
                strLJZI = null;
            }
            C1686520tsd.LIZLLL(strLJZI, awemeU, 1);
            this.h = 0L;
        }
    }

    public final void a0() {
        Boolean value;
        Boolean value2;
        Aweme aweme;
        String str;
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData;
        MLChannelPlayableCardModel value3;
        QArchLiveData<Boolean> qArchLiveData2;
        QArchLiveData<Boolean> qArchLiveData3;
        if (C2384211IEu.LIZIZ.LJIJI()) {
            return;
        }
        C1686390tsQ c1686390tsQ = (C1686390tsQ) this.j.getValue();
        Aweme aweme2 = null;
        if (c1686390tsQ != null && (qArchLiveData3 = c1686390tsQ.d) != null) {
            value = qArchLiveData3.getValue();
        } else {
            value = null;
        }
        C0YXE c0yxeZ = Z();
        if (c0yxeZ != null && (qArchLiveData2 = c0yxeZ.j) != null) {
            value2 = qArchLiveData2.getValue();
        } else {
            value2 = null;
        }
        C0YXE c0yxeZ2 = Z();
        if (c0yxeZ2 != null && (qArchLiveData = c0yxeZ2.d) != null && (value3 = qArchLiveData.getValue()) != null) {
            aweme = value3.a;
        } else {
            aweme = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        MLChannelPlayableCardModel mLChannelPlayableCardModel = this.f;
        if (mLChannelPlayableCardModel != null) {
            aweme2 = mLChannelPlayableCardModel.a;
        }
        MLVideoCommonMobExtentionsKt.LIZ(aweme2, "homepage_mediumvideo", eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_mediumvideo");
        eventMapBuilderNewBuilder.appendParam("is_faker_landscape", LongerVideoSizeUtils.LIZ(aweme) ? 1 : 0);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value2, bool)) {
            if (Intrinsics.areEqual(value, bool)) {
                str = "auto_switch_to_page";
            } else {
                str = "switch_to_page";
            }
            eventMapBuilderNewBuilder.appendParam("small_window_enter_method", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("landscape_mode_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.card.playable.PlayableCardPlayPresenter", "com.ss.android.ugc.aweme.ml.video.channel.card.playable.PlayableCardPlayPresenter", "mobLandscapeEntranceShow", "()V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b0() {
        /*
            r4 = this;
            X.0YXE r0 = r4.Z()
            if (r0 == 0) goto Lf
            com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData<java.lang.Boolean> r1 = r0.c
            if (r1 == 0) goto Lf
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
        Lf:
            X.0YXE r0 = r4.Z()
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData<kotlin.Pair<java.lang.String, java.lang.Boolean>> r3 = r0.g
            if (r3 == 0) goto L2d
            kotlin.Pair r2 = new kotlin.Pair
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.U()
            if (r0 == 0) goto Lac
            java.lang.String r1 = r0.getAid()
        L25:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.<init>(r1, r0)
            r3.setValue(r2)
        L2d:
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r4.getQuery()
            r0 = 2131384461(0x7f0a588d, float:1.8389325E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            r0.gone()
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r4.getQuery()
            r0 = 2131384621(0x7f0a592d, float:1.838965E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            r0.gone()
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r4.getQuery()
            r0 = 2131394725(0x7f0a80a5, float:1.8410142E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            r0.gone()
            r4.Y()
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r4.getQuery()
            r0 = 2131394726(0x7f0a80a6, float:1.8410144E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            r0.gone()
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r4.getQuery()
            r0 = 2131393465(0x7f0a7bb9, float:1.8407587E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            r0.gone()
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r4.getQuery()
            r0 = 2131391394(0x7f0a73a2, float:1.8403386E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            r0.gone()
            com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel r0 = r4.f
            if (r0 == 0) goto Laa
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.a
            if (r0 == 0) goto Laa
            boolean r1 = X.C1699130uCy.LJ(r0)
            r0 = 1
            if (r1 != r0) goto Laa
        L93:
            r1 = 2131410913(0x7f0abfe1, float:1.8442976E38)
            if (r0 == 0) goto Laf
            boolean r0 = com.ss.android.ugc.aweme.ml.video.channel.experiment.CompilationDistributionStyleExperiment.LIZ()
            if (r0 == 0) goto Laf
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r4.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.find(r1)
            r0.gone()
            return
        Laa:
            r0 = 0
            goto L93
        Lac:
            r1 = 0
            goto L25
        Laf:
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r4.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.find(r1)
            r0.visible()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.card.playable.PlayableCardPlayPresenter.b0():void");
    }

    public void c0() {
        C0YXE c0yxeZ;
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData;
        MLChannelPlayableCardModel value;
        Aweme aweme;
        QArchLiveData<Pair<String, Boolean>> qArchLiveData2;
        String aid;
        QArchLiveData<Boolean> qArchLiveData3;
        C0YXE c0yxeZ2 = Z();
        if (c0yxeZ2 != null && (qArchLiveData3 = c0yxeZ2.c) != null) {
            qArchLiveData3.setValue(Boolean.TRUE);
        }
        C0YXE c0yxeZ3 = Z();
        if (c0yxeZ3 != null && (qArchLiveData2 = c0yxeZ3.g) != null) {
            Aweme awemeU = U();
            if (awemeU != null) {
                aid = awemeU.getAid();
            } else {
                aid = null;
            }
            qArchLiveData2.setValue(new Pair<>(aid, Boolean.TRUE));
        }
        getQuery().find(R.id.m76).visible();
        getQuery().find(R.id.m_5).visible();
        getQuery().find(R.id._3jp_res_0x7f0abfe1).gone();
        getQuery().find(R.id.tjs).visible();
        getQuery().find(R.id.tjt).visible();
        getQuery().find(R.id.srd).visible();
        if (((Boolean) MLChannelSmallWindowExp.LIZ.getValue()).booleanValue() && (c0yxeZ = Z()) != null && (qArchLiveData = c0yxeZ.d) != null && (value = qArchLiveData.getValue()) != null && (aweme = value.a) != null && !aweme.isCopyRightLongVideo()) {
            getQuery().find(R.id.rgj).visible();
        }
        a0();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        C09DR player;
        super.onBind(qModel);
        InterfaceC1684230tow interfaceC1684230tow = this.e;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LJLZ(this.k);
        }
        View viewViewNullable = getQuery().find(R.id.rgj).viewNullable();
        if (viewViewNullable != null) {
            C1BG0.LIZIZ(viewViewNullable);
        }
    }
}
