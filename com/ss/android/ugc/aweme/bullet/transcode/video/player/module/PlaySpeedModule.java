package com.ss.android.ugc.aweme.bullet.transcode.video.player.module;

import X.C850710XIs;
import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.transcode.video.player.module.PlaySpeed;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class PlaySpeedModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PlaySpeedModule";
    }

    public PlaySpeedModule() {
        super(R.id.ti8);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new BaseVideoPlayerPresenter() { // from class: X.0Y0Z
            @Override // com.ss.android.ugc.aweme.bullet.transcode.video.player.module.BaseVideoPlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                C09DR player;
                super.onBind(qModel);
                InterfaceC1684230tow interfaceC1684230tow = this.a;
                if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                    player.LJLZ(new InterfaceC1689750txq() { // from class: X.0Y0X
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

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onSpeedChanged(String str, float f) {
                            ImageView imageView;
                            PlaySpeed playSpeed;
                            View view = getView();
                            if ((view instanceof ImageView) && (imageView = (ImageView) view) != null) {
                                PlaySpeed.Companion.getClass();
                                PlaySpeed[] playSpeedArrValues = PlaySpeed.values();
                                int length = playSpeedArrValues.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        playSpeed = playSpeedArrValues[i];
                                        if (playSpeed.getSpeed() == f) {
                                            break;
                                        } else {
                                            i++;
                                        }
                                    } else {
                                        playSpeed = PlaySpeed.X1_00;
                                        break;
                                    }
                                }
                                imageView.setImageResource(playSpeed.getSource());
                            }
                        }
                    });
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS58S0100000_21(this, 9));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        ImageView imageView = new ImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams((int) C850710XIs.LIZIZ(20), (int) C850710XIs.LIZIZ(20)));
        imageView.setImageResource(R.drawable.__res_0x7f08307d);
        return imageView;
    }
}
