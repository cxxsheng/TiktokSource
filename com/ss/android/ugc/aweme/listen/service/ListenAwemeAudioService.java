package com.ss.android.ugc.aweme.listen.service;

import X.BinderC20194313tC;
import X.C0YTB;
import X.C20140813kZ;
import X.C20210613vp;
import X.C2201471Az8;
import X.C2227308hI;
import X.InterfaceC1324110kS6;
import X.InterfaceC20206813vD;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.IBinder;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.BitmapSupplier;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.core.listener.IBitmapFactory;
import com.bytedance.lighten.core.listener.ITransform;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.listen.service.ListenAwemeAudioService;
import com.ss.android.ugc.aweme.listen.service.MediaSessionController;
import com.ss.android.ugc.aweme.listen.service.MediaSessionController.BackgroundAudioSessionCallback;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.util.PlayMethod;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.xiaomi.push.BuildConfig;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class ListenAwemeAudioService extends Service {
    public static BinderC20194313tC i;
    public ListenAwemeNewPlayer a;
    public MediaSessionController c;
    public C2201471Az8 d;
    public boolean e;
    public final TransmitHandler g;
    public InterfaceC20206813vD h;
    public final BinderC20194313tC b = new BinderC20194313tC(this);
    public final C0YTB f = new InterfaceC1324110kS6() { // from class: X.0YTB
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
        public final void LJLLLLLL(float f, int i2) {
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

        @Override // X.InterfaceC1324110kS6
        public final void jo(String str, PlayerFirstFrameEvent playerFirstFrameEvent, boolean z) {
        }

        @Override // X.InterfaceC1689750txq
        public final void jr(int i2, long j) {
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBufferedPercent(String str, long j, int i2) {
            OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i2);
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
        public final /* synthetic */ void onFrameAboutToBeRendered(int i2, long j, long j2, Map map) {
            OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i2, j, j2, map);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i2) {
            OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i2);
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

        @Override // X.InterfaceC1324110kS6, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayCompleted(String str) {
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompleted(String str, int i2) {
            OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i2);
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
        public final /* synthetic */ void onPlayerInternalEvent(String str, int i2, JSONObject jSONObject) {
            OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i2, jSONObject);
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
        public final /* synthetic */ void onSeekStart(String str, int i2, float f) {
            OnUIPlayListener.CC.$default$onSeekStart(this, str, i2, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSpeedChanged(String str, float f) {
            OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i2) {
            OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i2);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onVideoSizeChanged(String str, int i2, int i3) {
            OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i2, i3);
        }

        @Override // X.InterfaceC1689750txq
        public final void Ya(DPlayerState newState) {
            Intrinsics.checkNotNullParameter(newState, "newState");
        }

        @Override // X.InterfaceC1324110kS6
        public final void Ii(C20140813kZ c20140813kZ, C20140813kZ c20140813kZ2) {
            Aweme aweme;
            if (c20140813kZ2 != null) {
                aweme = c20140813kZ2.getAweme();
            } else {
                aweme = null;
            }
            if (C1670660tT3.LIZ(aweme)) {
                ListenAwemeAudioService listenAwemeAudioService = this.a;
                listenAwemeAudioService.getClass();
                if (c20140813kZ2 != null && !TextUtils.isEmpty(c20140813kZ2.getAweme().getAid())) {
                    try {
                        MediaSessionController mediaSessionController = listenAwemeAudioService.c;
                        if (mediaSessionController != null) {
                            mediaSessionController.LIZLLL(c20140813kZ2);
                        }
                        C2201471Az8 c2201471Az8 = listenAwemeAudioService.d;
                        if (c2201471Az8 != null) {
                            c2201471Az8.LIZJ(c20140813kZ2);
                        }
                        listenAwemeAudioService.LIZ(c20140813kZ2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.se.lis10", "uauit", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e, "BackgroundAudioService");
                    }
                }
            }
        }
    };

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.g.post(new Runnable() { // from class: X.13vt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ListenAwemeAudioService listenAwemeAudioService = this.a;
                listenAwemeAudioService.getClass();
                MediaSessionController mediaSessionController = new MediaSessionController(listenAwemeAudioService);
                listenAwemeAudioService.c = mediaSessionController;
                MediaSessionCompat mediaSessionCompat = new MediaSessionCompat(mediaSessionController.LIZ, "MediaSessionController");
                mediaSessionCompat.setFlags(3);
                mediaSessionCompat.setCallback(mediaSessionController.new BackgroundAudioSessionCallback());
                mediaSessionController.LIZJ = mediaSessionCompat;
                mediaSessionController.LIZJ(listenAwemeAudioService.a);
                MediaSessionCompat mediaSessionCompat2 = mediaSessionController.LIZJ;
                if (mediaSessionCompat2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaSession");
                    mediaSessionCompat2 = null;
                }
                MediaSessionCompat.Token sessionToken = mediaSessionCompat2.getSessionToken();
                Intrinsics.checkNotNullExpressionValue(sessionToken, "getSessionToken(...)");
                listenAwemeAudioService.d = new C2201471Az8(listenAwemeAudioService, sessionToken);
            }
        });
        C20210613vp.LIZ(null, "BackgroundAudioService service onCreate");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0YTB] */
    public ListenAwemeAudioService() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ListenAwemeAudioService_<init>_handler");
        this.g = transmitHandler;
    }

    public final void LIZIZ() {
        C2201471Az8 c2201471Az8;
        if (!this.e) {
            return;
        }
        C20210613vp.LIZ(null, "BackgroundAudioService stopForeground");
        this.e = false;
        stopForeground(true);
        if (Build.VERSION.SDK_INT < 33 || (c2201471Az8 = this.d) == null) {
            return;
        }
        NotificationManager notificationManager = c2201471Az8.LIZLLL;
        c2201471Az8.LJ.getClass();
        notificationManager.cancel(R.id.oy5);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        C20210613vp.LIZ(null, "BackgroundAudioService service onDestroy");
        ListenAwemeNewPlayer listenAwemeNewPlayer = this.a;
        if (listenAwemeNewPlayer != null) {
            listenAwemeNewPlayer.LJIIJ(this.f);
        }
        MediaSessionController mediaSessionController = this.c;
        if (mediaSessionController != null) {
            ListenAwemeNewPlayer listenAwemeNewPlayer2 = mediaSessionController.LIZIZ;
            if (listenAwemeNewPlayer2 != null) {
                listenAwemeNewPlayer2.LJIIJ(mediaSessionController.LJ);
            }
            MediaSessionCompat mediaSessionCompat = mediaSessionController.LIZJ;
            if (mediaSessionCompat != null) {
                mediaSessionCompat.setActive(false);
                mediaSessionCompat.setCallback(null);
                mediaSessionCompat.release();
            }
        }
        C2201471Az8 c2201471Az8 = this.d;
        if (c2201471Az8 != null) {
            ALog.i("NotificationController2", BuildConfig.BUILD_TYPE);
            ListenAwemeNewPlayer listenAwemeNewPlayer3 = c2201471Az8.LIZJ;
            if (listenAwemeNewPlayer3 != null) {
                listenAwemeNewPlayer3.LJIIJ(c2201471Az8.LJIIIIZZ);
            }
        }
        this.a = null;
        this.h = null;
        this.c = null;
        this.d = null;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        i = this.b;
        C20210613vp.LIZ(null, "BackgroundAudioService service onBind");
        return this.b;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        i = null;
        C20210613vp.LIZ(null, "BackgroundAudioService service onUnbind");
        return super.onUnbind(intent);
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    public final void LIZ(C20140813kZ c20140813kZ) {
        UrlModel cover;
        final Aweme aweme = c20140813kZ.getAweme();
        Video video = aweme.getVideo();
        if (video != null) {
            cover = video.getCover();
        } else {
            cover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
        lightenImageRequestBuilderLoad.with(this);
        lightenImageRequestBuilderLoad.callerId("BackgroundAudioService");
        lightenImageRequestBuilderLoad.transform(new ITransform() { // from class: X.0L73
            @Override // com.bytedance.lighten.core.listener.ITransform
            public final String getKey() {
                return "center_crop_transform";
            }

            @Override // com.bytedance.lighten.core.listener.ITransform
            public final BitmapSupplier transform(Bitmap srcBitmap, IBitmapFactory factory) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                Intrinsics.checkNotNullParameter(srcBitmap, "srcBitmap");
                Intrinsics.checkNotNullParameter(factory, "factory");
                int width = srcBitmap.getWidth();
                int height = srcBitmap.getHeight();
                if (width >= height) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(srcBitmap, (width / 2) - (height / 2), 0, height, height);
                } else {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(srcBitmap, 0, (height / 2) - (width / 2), width, width);
                }
                Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                BitmapSupplier bitmapSupplierCreateBitmap = factory.createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                Intrinsics.checkNotNullExpressionValue(bitmapSupplierCreateBitmap, "createBitmap(...)");
                return bitmapSupplierCreateBitmap;
            }
        });
        lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f0842c2;
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.13vx
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("封面加载失败 aid=");
                sb.append(aweme.getAid());
                ALog.e("BackgroundAudioService", StringBuilderCache.release(sb), th);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                Object objCreateFailure;
                if (bitmap != null) {
                    ListenAwemeAudioService listenAwemeAudioService = this.a;
                    C2201471Az8 c2201471Az8 = listenAwemeAudioService.d;
                    if (c2201471Az8 != null && !bitmap.isRecycled()) {
                        c2201471Az8.LJI.LIZIZ = bitmap;
                        c2201471Az8.LIZIZ();
                    }
                    MediaSessionController mediaSessionController = listenAwemeAudioService.c;
                    MediaSessionCompat mediaSessionCompat = null;
                    if (mediaSessionController != null) {
                        if (!bitmap.isRecycled()) {
                            try {
                                ((MediaMetadataCompat.Builder) mediaSessionController.LIZLLL.getValue()).putBitmap("android.media.metadata.ART", bitmap);
                                MediaSessionCompat mediaSessionCompat2 = mediaSessionController.LIZJ;
                                if (mediaSessionCompat2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mediaSession");
                                } else {
                                    mediaSessionCompat = mediaSessionCompat2;
                                }
                                mediaSessionCompat.setMetadata(((MediaMetadataCompat.Builder) mediaSessionController.LIZLLL.getValue()).build());
                                objCreateFailure = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.se.med38", "ucovim", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                CrashlyticsWrapper.log("releaseRunCatching", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl));
                            }
                            Result.m1873isSuccessimpl(objCreateFailure);
                        }
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                }
                onFailed(new RuntimeException("Lighten returned a null bitmap"));
            }
        });
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i2, int i3) {
        ServiceLifecycleHook.onStartCommand(this, intent, i2, i3);
        this.g.post(new Runnable() { // from class: X.13vA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Intent intent2;
                ListenAwemeFragmentVM listenAwemeFragmentVM;
                ListenAwemeFragmentVM listenAwemeFragmentVM2;
                ListenAwemeNewPlayer listenAwemeNewPlayer;
                ListenAwemeNewPlayer listenAwemeNewPlayer2;
                C2201471Az8 c2201471Az8 = this.a.d;
                if (c2201471Az8 != null && (intent2 = intent) != null) {
                    int intExtra = intent2.getIntExtra("EXTRA_KEY_COMMAND_FROM_NOTIFICATION", -1);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dispatchCommand, cmd(");
                    sb.append(intExtra);
                    sb.append(')');
                    ALog.v("NotificationController2", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("NotificationController2: dispatchCommand, cmd(");
                    sb2.append(intExtra);
                    sb2.append(')');
                    C20210613vp.LIZ(null, StringBuilderCache.release(sb2));
                    if (intExtra != 1) {
                        if (intExtra != 3) {
                            if (intExtra != 4) {
                                if (intExtra != 5) {
                                    if (intExtra == 6 && (listenAwemeNewPlayer = c2201471Az8.LIZJ) != null && listenAwemeNewPlayer.LJ() && (listenAwemeNewPlayer2 = c2201471Az8.LIZJ) != null) {
                                        listenAwemeNewPlayer2.LJJ(PlayMethod.NOTIFICATION_PREVIOUS);
                                        return;
                                    }
                                    return;
                                }
                                ListenAwemeNewPlayer listenAwemeNewPlayer3 = c2201471Az8.LIZJ;
                                if (listenAwemeNewPlayer3 == null) {
                                    return;
                                }
                                listenAwemeNewPlayer3.LJIJJLI(PlayMethod.NOTIFICATION_NEXT);
                                return;
                            }
                            ListenAwemeNewPlayer listenAwemeNewPlayer4 = c2201471Az8.LIZJ;
                            if (listenAwemeNewPlayer4 != null && listenAwemeNewPlayer4.LJII()) {
                                ListenAwemeNewPlayer listenAwemeNewPlayer5 = c2201471Az8.LIZJ;
                                if (listenAwemeNewPlayer5 != null) {
                                    listenAwemeNewPlayer5.LJIIIZ("NotificationController.togglePlayingStatus");
                                }
                                c2201471Az8.LJI.LJI = false;
                                ListenAwemeNewPlayer listenAwemeNewPlayer6 = c2201471Az8.LIZJ;
                                if (listenAwemeNewPlayer6 != null && (listenAwemeFragmentVM2 = listenAwemeNewPlayer6.LJII) != null) {
                                    C20139813kP.LJFF(listenAwemeFragmentVM2);
                                }
                            } else {
                                ListenAwemeNewPlayer listenAwemeNewPlayer7 = c2201471Az8.LIZJ;
                                if (listenAwemeNewPlayer7 != null) {
                                    listenAwemeNewPlayer7.LJIIJJI();
                                }
                                c2201471Az8.LJI.LJI = true;
                                ListenAwemeNewPlayer listenAwemeNewPlayer8 = c2201471Az8.LIZJ;
                                if (listenAwemeNewPlayer8 != null && (listenAwemeFragmentVM = listenAwemeNewPlayer8.LJII) != null) {
                                    C20139813kP.LJI(listenAwemeFragmentVM);
                                }
                            }
                            c2201471Az8.LIZIZ();
                            return;
                        }
                        boolean zIsAppBackground = AppMonitor.INSTANCE.isAppBackground();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("pullAppToForeground: isAppBackground(");
                        sb3.append(zIsAppBackground);
                        sb3.append(')');
                        StringBuilderCache.release(sb3);
                        if (!zIsAppBackground) {
                            return;
                        }
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        Object systemService = applicationContext.getSystemService("activity");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                        ActivityManager activityManager = (ActivityManager) systemService;
                        Activity topActivity = ActivityStack.getTopActivity();
                        if (topActivity != null) {
                            activityManager.moveTaskToFront(topActivity.getTaskId(), 0);
                            return;
                        }
                        Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(applicationContext.getPackageManager(), applicationContext.getPackageName());
                        if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage == null) {
                            return;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(applicationContext, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
                        return;
                    }
                    ListenAwemeNewPlayer listenAwemeNewPlayer9 = c2201471Az8.LIZJ;
                    if (listenAwemeNewPlayer9 != null) {
                        listenAwemeNewPlayer9.LJIIIZ("NotificationController");
                    }
                    ListenAwemeAudioService listenAwemeAudioService = c2201471Az8.LIZ;
                    listenAwemeAudioService.getClass();
                    C20210613vp.LIZ(null, "BackgroundAudioService finish");
                    listenAwemeAudioService.LIZIZ();
                    InterfaceC20206813vD interfaceC20206813vD = listenAwemeAudioService.h;
                    if (interfaceC20206813vD == null) {
                        return;
                    }
                    interfaceC20206813vD.LIZ();
                }
            }
        });
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(ListenAwemeAudioService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ListenAwemeAudioService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(ListenAwemeAudioService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}
