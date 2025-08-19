package com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.widgetguide;

import X.C08P5;
import X.C0XNL;
import X.C1117180f4L;
import X.C1120290f9M;
import X.C1120300f9N;
import X.C19591011e5;
import X.C2165608Tr;
import X.InterpolatorC827910WTa;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS62S0100000_25;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.floatwindow.FloatWinMgr;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMWidgetManager;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.utils.IMResManager;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.widgetguide.IMFloatGuideVideoPlayerManager;
import com.ss.android.ugc.aweme.im.sdk.module.widget.utils.ResFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttvideoengine.TTVideoEngine;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class IMFloatGuideVideoPlayerManager {
    public static final /* synthetic */ int LJJIFFI = 0;
    public final Context LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public C1120290f9M LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public ISimPlayer LJI;
    public final C08P5 LJII;
    public FloatWinMgr LJIIIIZZ;
    public AudioManager LJIIIZ;
    public AudioFocusRequest LJIIJ;
    public final C1117180f4L LJIIJJI;
    public WeakReference<View> LJIIL;
    public WeakReference<Surface> LJIILIIL;
    public WeakReference<AppCompatSeekBar> LJIILJJIL;
    public WeakReference<View> LJIILL;
    public int LJIILLIIL;
    public ValueAnimator LJIIZILJ;
    public final int LJIJ;
    public final ACListenerS41S0100000_3 LJIJI;
    public final IMFloatGuideVideoPlayerManager$backAction$1 LJIJJ;
    public final ACListenerS62S0100000_25 LJIJJLI;
    public final ACListenerS41S0100000_3 LJIL;
    public final ACListenerS41S0100000_3 LJJ;
    public Long LJJI;

    public final boolean LJFF() {
        FloatWinMgr floatWinMgr = this.LJIIIIZZ;
        if (floatWinMgr == null || !floatWinMgr.LJ()) {
            return false;
        }
        return true;
    }

    public final void LIZJ() {
        View view;
        LJIIJJI();
        LJIIL();
        WeakReference<View> weakReference = this.LJIILL;
        if (weakReference != null && (view = weakReference.get()) != null) {
            view.setAlpha(1.0f);
        }
    }

    public final boolean LJI() {
        ISimPlayer.IPlayState playState;
        ISimPlayer iSimPlayer = this.LJI;
        if (iSimPlayer == null || (playState = iSimPlayer.getPlayState()) == null || !playState.isPlaying()) {
            return false;
        }
        return true;
    }

    public final void LJIIJJI() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.LJIIZILJ;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.LJIIZILJ) != null) {
            valueAnimator.cancel();
        }
    }

    public final void LJIIL() {
        QmiHandler.removeMessages2(this.LJII, this.LIZIZ);
        sendEmptyMessageDelayed(this.LIZIZ, PageSessionHandleDelay.DEFAULT);
    }

    public final C1120290f9M LJ() throws IllegalArgumentException {
        C1120290f9M c1120290f9M;
        int iLJIIZILJ;
        int iLJIIZILJ2;
        if (this.LIZLLL == null) {
            IMResManager iMResManager = IMResManager.LIZ;
            ResFetchScene resFetchScene = ResFetchScene.WIDGET;
            iMResManager.getClass();
            String strLIZIZ = IMResManager.LIZIZ(resFetchScene, "guide.mp4");
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(strLIZIZ);
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9);
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 18);
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 19);
                if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 != null) {
                    iLJIIZILJ = IMExtKt.LJIIZILJ(-1, strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2);
                } else {
                    iLJIIZILJ = LivePhotoEditExperiments.DEFAULT;
                }
                if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 == null) {
                    iLJIIZILJ2 = 800;
                } else {
                    iLJIIZILJ2 = IMExtKt.LJIIZILJ(-1, strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3);
                }
                c1120290f9M = new C1120290f9M(iLJIIZILJ, iLJIIZILJ2, IMExtKt.LJIJ(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata), strLIZIZ, "");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ri.top2.wid5.imf8", "gflguvimod", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e(e);
                c1120290f9M = new C1120290f9M(strLIZIZ, 30);
            }
            this.LIZLLL = c1120290f9M;
        }
        C1120290f9M c1120290f9M2 = this.LIZLLL;
        Intrinsics.checkNotNull(c1120290f9M2);
        return c1120290f9M2;
    }

    public final void LJIIIZ() {
        final View view;
        WeakReference<View> weakReference = this.LJIILL;
        if (weakReference != null && (view = weakReference.get()) != null) {
            LJIIJJI();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(320L);
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC827910WTa(0.32f, 0.94f, 0.6f, 1.0f));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03b6
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    view.setVisibility(8);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    view.setVisibility(0);
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 175));
            valueAnimatorOfFloat.start();
            this.LJIIZILJ = valueAnimatorOfFloat;
        }
    }

    public final void LJIIJ() {
        Object systemService;
        AudioManager audioManager;
        Integer numValueOf;
        Context context = this.LIZ;
        if (context != null) {
            systemService = context.getSystemService("audio");
        } else {
            systemService = null;
        }
        if (systemService instanceof AudioManager) {
            audioManager = (AudioManager) systemService;
        } else {
            audioManager = null;
        }
        this.LJIIIZ = audioManager;
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest.Builder acceptsDelayedFocusGain = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(2).build()).setAcceptsDelayedFocusGain(true);
            C1117180f4L c1117180f4L = this.LJIIJJI;
            if (c1117180f4L != null) {
                CallbackContextCarrier.captureAndSet(c1117180f4L);
            }
            AudioFocusRequest audioFocusRequestBuild = acceptsDelayedFocusGain.setOnAudioFocusChangeListener(c1117180f4L).build();
            this.LJIIJ = audioFocusRequestBuild;
            AudioManager audioManager2 = this.LJIIIZ;
            if (audioManager2 == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager2, audioFocusRequestBuild) != 1) {
                return;
            }
        } else if (audioManager == null || (numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, this.LJIIJJI, 3, 1))) == null || numValueOf.intValue() != 1) {
            return;
        }
        if (LJFF()) {
            return;
        }
        int iLIZ = C1120300f9N.LIZ();
        this.LJIILLIIL = iLIZ;
        if (iLIZ == 1) {
            TTVideoEngine.setIntValue(961, 0);
        }
        ISimPlayer iSimPlayerCreatePlayer = ISimPlayerService.Companion.get().createPlayer();
        this.LJI = iSimPlayerCreatePlayer;
        if (iSimPlayerCreatePlayer != null) {
            iSimPlayerCreatePlayer.setLoop(true);
        }
        ISimPlayer iSimPlayer = this.LJI;
        if (iSimPlayer != null) {
            iSimPlayer.setOnUIPlayListener(new OnUIPlayListener() { // from class: X.0XyK
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                    return OnUIPlayListener.CC.$default$getWrapperedListener(this);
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

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPausePlay(String str) {
                    OnUIPlayListener.CC.$default$onPausePlay(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayCompleted(String str) {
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
                public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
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

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                    OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                    OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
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

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayPause(String str) {
                    this.a.LIZIZ(true);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayPrepare(String str) {
                    this.a.LIZIZ(true);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onResumePlay(String str) {
                    this.a.LIZIZ(true);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayFailed(String str, MediaError mediaError) {
                    this.a.LIZLLL(null);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                    OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                    this.a.LIZIZ(true);
                    TrackerAttributionWrapper.LIZLLL("close_friends_widget_guide_video_play", "com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.widgetguide.IMFloatGuideVideoPlayerManager", "com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.widgetguide.IMFloatGuideVideoPlayerManager$playFloatGuideVideo$1", "onRenderFirstFrame", "(Ljava/lang/String;Lcom/ss/android/ugc/playerkit/model/PlayerFirstFrameEvent;)V", "0");
                }
            });
        }
        C2165608Tr c2165608Tr = new C2165608Tr();
        c2165608Tr.LJIIJJI = true;
        c2165608Tr.LJIIL = 2000L;
        C1120290f9M c1120290f9MLJ = LJ();
        int i = c1120290f9MLJ.LIZJ;
        int i2 = c1120290f9MLJ.LIZLLL;
        float f = 1.0f;
        float f2 = (i * 1.0f) / i2;
        if (i2 > i) {
            f = 0.45f;
        }
        int iMin = Math.min((int) (f * ((Number) this.LJ.getValue()).intValue()), ((Number) this.LJ.getValue()).intValue() - (((Number) this.LJFF.getValue()).intValue() * 2));
        Pair pair = new Pair(Integer.valueOf(iMin), Integer.valueOf((int) (iMin / f2)));
        c2165608Tr.LJI = new Triple<>(pair.getFirst(), pair.getSecond(), null);
        c2165608Tr.LIZ = new ALambdaS856S0100000_25(this, 201);
        c2165608Tr.LJIILIIL = new ALambdaS909S0100000_25(this, 128);
        c2165608Tr.LIZLLL = new ACListenerS42S0100000_4(this, 359);
        c2165608Tr.LIZIZ = new ALambdaS856S0100000_25(this, 202);
        c2165608Tr.LIZJ = new Function1<Bundle, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.widgetguide.IMFloatGuideVideoPlayerManager$playFloatGuideVideo$config$1$5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                AudioManager audioManager3;
                if (this.this$0.LJIILLIIL == 1) {
                    TTVideoEngine.setIntValue(961, 1);
                }
                IMFloatGuideVideoPlayerManager.LJIIIIZZ(this.this$0, false, 2);
                ISimPlayer iSimPlayer2 = this.this$0.LJI;
                if (iSimPlayer2 != null) {
                    iSimPlayer2.release();
                }
                IMFloatGuideVideoPlayerManager iMFloatGuideVideoPlayerManager = this.this$0;
                if (Build.VERSION.SDK_INT >= 26) {
                    AudioFocusRequest audioFocusRequest = iMFloatGuideVideoPlayerManager.LJIIJ;
                    if (audioFocusRequest != null && (audioManager3 = iMFloatGuideVideoPlayerManager.LJIIIZ) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocusRequest(audioManager3, audioFocusRequest);
                    }
                } else {
                    C1117180f4L c1117180f4L2 = iMFloatGuideVideoPlayerManager.LJIIJJI;
                    AudioManager audioManager4 = iMFloatGuideVideoPlayerManager.LJIIIZ;
                    if (audioManager4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager4, c1117180f4L2);
                    }
                }
                return Unit.INSTANCE;
            }
        };
        this.LJIIIIZZ = new FloatWinMgr(c2165608Tr);
        Context context2 = this.LIZ;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setFlags(268435456);
        intent.addCategory("android.intent.category.HOME");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent);
        FloatWinMgr floatWinMgr = this.LJIIIIZZ;
        if (floatWinMgr != null) {
            floatWinMgr.LJIIIIZZ();
        }
    }

    public final void LIZLLL(Bundle bundle) {
        View view;
        WeakReference<View> weakReference = this.LJIIL;
        if (weakReference != null && (view = weakReference.get()) != null) {
            view.setVisibility(8);
        }
        FloatWinMgr floatWinMgr = this.LJIIIIZZ;
        if (floatWinMgr != null) {
            floatWinMgr.LIZIZ(bundle, null);
        }
        IMWidgetManager.LIZIZ = null;
    }

    public final void LIZIZ(boolean z) {
        int i;
        View view;
        if (z) {
            postDelayed(new Runnable() { // from class: X.0f2E
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(false);
                }
            }, 100L);
            return;
        }
        if (LJI()) {
            i = R.drawable.__res_0x7f081556;
        } else {
            i = R.drawable.__res_0x7f081557;
        }
        WeakReference<View> weakReference = this.LJIILL;
        ImageView imageView = null;
        if (weakReference != null && (view = weakReference.get()) != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ep);
        }
        if (!(imageView instanceof ImageView) || imageView == null) {
            return;
        }
        imageView.setImageResource(i);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0f4L] */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.widgetguide.IMFloatGuideVideoPlayerManager$backAction$1] */
    public IMFloatGuideVideoPlayerManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = 10;
        this.LIZJ = 20;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(497));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 336));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: X.08P5
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    int i = msg.what;
                    IMFloatGuideVideoPlayerManager iMFloatGuideVideoPlayerManager = this.r;
                    if (i == iMFloatGuideVideoPlayerManager.LIZIZ) {
                        iMFloatGuideVideoPlayerManager.LJIIIZ();
                    } else if (i == iMFloatGuideVideoPlayerManager.LIZJ) {
                        iMFloatGuideVideoPlayerManager.LJIILIIL(false);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "IMFloatGuideVideoPlayerManager_<init>_H");
        this.LJII = (C08P5) transmitHandler;
        this.LJIIJJI = new AudioManager.OnAudioFocusChangeListener() { // from class: X.0f4L
            public AsyncContext _async_context;

            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                if (i != 1) {
                    try {
                        IMFloatGuideVideoPlayerManager.LJIIIIZZ(this.a, true, 2);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            }
        };
        this.LJIILLIIL = -1;
        this.LJIJ = 15;
        this.LJIJI = new ACListenerS41S0100000_3(this, 349);
        this.LJIJJ = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.widgetguide.IMFloatGuideVideoPlayerManager$backAction$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PendingIntent.CanceledException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, IMFloatGuideVideoPlayerManager$backAction$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(IMFloatGuideVideoPlayerManager$backAction$1 iMFloatGuideVideoPlayerManager$backAction$1, View view) throws PendingIntent.CanceledException {
                iMFloatGuideVideoPlayerManager$backAction$1.a.LIZJ();
                C19591011e5.LJ(AppContextManager.INSTANCE.getApplicationContext(), new ALambdaS835S0100000_4(iMFloatGuideVideoPlayerManager$backAction$1.a, 335));
                String simpleName = null;
                iMFloatGuideVideoPlayerManager$backAction$1.a.LIZLLL(null);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(iMFloatGuideVideoPlayerManager$backAction$1.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ri.top2.wid5.IMFloatGuideVideoPlayerManager$backAction$1", "com_ss_android_ugc_aweme_im_sdk_chat_rips_topbar_widgetguide_IMFloatGuideVideoPlayerManager$backAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        this.LJIJJLI = new ACListenerS62S0100000_25(this, 21);
        this.LJIL = new ACListenerS41S0100000_3(this, 350);
        this.LJJ = new ACListenerS41S0100000_3(this, 348);
    }

    public final void LJII(int i) {
        long currentPosition;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        int i2 = i * 1000;
        long j = LJ().LJ;
        ISimPlayer iSimPlayer = this.LJI;
        if (iSimPlayer != null && (videoInfoProvider = iSimPlayer.getVideoInfoProvider()) != null) {
            currentPosition = videoInfoProvider.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        long j2 = j - currentPosition;
        if (i2 > 0) {
            if (j2 >= i2) {
                ISimPlayer iSimPlayer2 = this.LJI;
                if (iSimPlayer2 != null) {
                    iSimPlayer2.seek(((currentPosition + r7) * 100.0f) / j);
                    return;
                }
                return;
            }
            ISimPlayer iSimPlayer3 = this.LJI;
            if (iSimPlayer3 == null) {
                return;
            }
            iSimPlayer3.seek(0.0f);
            return;
        }
        if (i2 >= 0) {
            return;
        }
        if (currentPosition >= Math.abs(i2)) {
            ISimPlayer iSimPlayer4 = this.LJI;
            if (iSimPlayer4 == null) {
                return;
            }
            iSimPlayer4.seek(((currentPosition + i2) * 100.0f) / j);
            return;
        }
        ISimPlayer iSimPlayer5 = this.LJI;
        if (iSimPlayer5 == null) {
            return;
        }
        iSimPlayer5.seek(0.0f);
    }

    public final void LJIILIIL(boolean z) {
        WeakReference<AppCompatSeekBar> weakReference;
        AppCompatSeekBar appCompatSeekBar;
        long currentPosition;
        long jLongValue;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        FloatWinMgr floatWinMgr = this.LJIIIIZZ;
        if (floatWinMgr != null && floatWinMgr.LJ() && (weakReference = this.LJIILJJIL) != null && (appCompatSeekBar = weakReference.get()) != null) {
            sendEmptyMessageDelayed(this.LIZJ, 300L);
            if (z) {
                appCompatSeekBar.setProgress(100);
                return;
            }
            if (this.LJJI == null) {
                this.LJJI = Long.valueOf(LJ().LJ);
            }
            ISimPlayer iSimPlayer = this.LJI;
            if (iSimPlayer != null && (videoInfoProvider = iSimPlayer.getVideoInfoProvider()) != null) {
                currentPosition = videoInfoProvider.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            Long l = this.LJJI;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 1;
            }
            appCompatSeekBar.setProgress((int) (((0 + currentPosition) * 100.0f) / Math.max(jLongValue, 1L)));
        }
    }

    public static void LIZ(ViewGroup viewGroup, int i, View.OnClickListener onClickListener) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, onClickListener);
        }
    }

    public static void LJIIIIZZ(IMFloatGuideVideoPlayerManager iMFloatGuideVideoPlayerManager, boolean z, int i) {
        ISimPlayer iSimPlayer;
        if (((i & 1) == 0 && z && !iMFloatGuideVideoPlayerManager.LJFF()) || (iSimPlayer = iMFloatGuideVideoPlayerManager.LJI) == null) {
            return;
        }
        iSimPlayer.pause();
    }
}
