package com.bytedance.ies.ugc.classroom_host_impl.video;

import X.C01VX;
import X.C0ODB;
import X.C13ZK;
import X.C13ZU;
import X.C20121613hT;
import X.C20181413r7;
import X.C283600AxH;
import X.InterfaceC1662260tFV;
import X.InterfaceC1664220tIf;
import X.InterfaceC1664750tJW;
import X.InterfaceC20076613aD;
import X.InterfaceC20105613et;
import X.InterfaceC20180213qv;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.dependency.video.EPPlayRequest;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener;
import com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class EPSimVideoPlayer implements IVideoPlayer, IPlayListener {
    public String a;
    public IHostVideoPlayerListener b;
    public C20181413r7 d;
    public IResolution f;
    public InterfaceC20076613aD g;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(28));
    public final Lazy e = LazyKt__LazyJVMKt.lazy((EPSimVideoPlayer$weekHandler$2) new Function0<Handler>() { // from class: com.bytedance.ies.ugc.classroom_host_impl.video.EPSimVideoPlayer$weekHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "EPSimVideoPlayer$weekHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final FirstFrameEvent h = new FirstFrameEvent(null, 0, -1);

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
        IPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onBuffering(boolean z) {
        IPlayListener.CC.$default$onBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
        IPlayListener.CC.$default$onCompleteLoaded(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
        IPlayListener.CC.$default$onDecoderBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onDecoderBuffering(boolean z) {
        IPlayListener.CC.$default$onDecoderBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        IPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
        IPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
        IPlayListener.CC.$default$onPlayFailed(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayPause(String str) {
        IPlayListener.CC.$default$onPlayPause(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayProgressChange(float f) {
        IPlayListener.CC.$default$onPlayProgressChange(this, f);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
        IPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
    public final /* synthetic */ void onPreRenderReady(String str) {
        OnPreRenderListener.CC.$default$onPreRenderReady(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPreparePlay(String str) {
        IPlayListener.CC.$default$onPreparePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        IPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
        IPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
        IPlayListener.CC.$default$onRenderReady(this, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
        IPlayListener.CC.$default$onRetryOnError(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
        IPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void resume() {
        LJIILJJIL().resume();
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void LJFF() {
        InterfaceC20180213qv videoInfoProvider;
        InterfaceC1662260tFV interfaceC1662260tFVLJIILJJIL = LJIILJJIL();
        if (interfaceC1662260tFVLJIILJJIL != null && (videoInfoProvider = interfaceC1662260tFVLJIILJJIL.getVideoInfoProvider()) != null) {
            videoInfoProvider.LJFF();
        }
    }

    public final InterfaceC1662260tFV LJIILJJIL() {
        return (InterfaceC1662260tFV) this.c.getValue();
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void release() {
        onPlayRelease(this.a);
        InterfaceC1662260tFV interfaceC1662260tFVLJIILJJIL = LJIILJJIL();
        if (interfaceC1662260tFVLJIILJJIL != null) {
            interfaceC1662260tFVLJIILJJIL.release();
        }
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void stop() {
        onPlayStop(this.a);
        LJIILJJIL().stop();
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final long getCurrentPlayPosition() {
        InterfaceC20180213qv videoInfoProvider;
        InterfaceC1662260tFV interfaceC1662260tFVLJIILJJIL = LJIILJJIL();
        if (interfaceC1662260tFVLJIILJJIL != null && (videoInfoProvider = interfaceC1662260tFVLJIILJJIL.getVideoInfoProvider()) != null) {
            return videoInfoProvider.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final IEPVideoResolution getCurrentResolution() {
        InterfaceC20180213qv videoInfoProvider;
        IResolution currentResolution;
        IEPVideoResolution iEPVideoResolutionFromStr;
        InterfaceC1662260tFV interfaceC1662260tFVLJIILJJIL = LJIILJJIL();
        if (interfaceC1662260tFVLJIILJJIL == null || (videoInfoProvider = interfaceC1662260tFVLJIILJJIL.getVideoInfoProvider()) == null || (currentResolution = videoInfoProvider.getCurrentResolution()) == null || (iEPVideoResolutionFromStr = IEPVideoResolution.fromStr(currentResolution.toString())) == null) {
            return IEPVideoResolution.Auto;
        }
        return iEPVideoResolutionFromStr;
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final boolean isUseSurfaceView() {
        C01VX.LIZ().getConfig().getPlayerGlobalConfig().isUseSurfaceView();
        return false;
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final Surface getSurface() {
        KeyEvent.Callback childAt;
        C0ODB c0odb;
        InterfaceC20105613et relatedSurfaceHolder;
        FrameLayout playViewContainer;
        C20181413r7 c20181413r7 = this.d;
        if (c20181413r7 != null && (playViewContainer = c20181413r7.getPlayViewContainer()) != null) {
            childAt = playViewContainer.getChildAt(0);
        } else {
            childAt = null;
        }
        if (!(childAt instanceof C0ODB) || (c0odb = (C0ODB) childAt) == null || (relatedSurfaceHolder = c0odb.getRelatedSurfaceHolder()) == null) {
            return null;
        }
        return relatedSurfaceHolder.getSurface();
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final Callable<C283600AxH> LJ(final float f) {
        return new Callable() { // from class: X.13r5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Bitmap bitmapLJIIJ;
                InterfaceC20180213qv videoInfoProvider;
                InterfaceC1662260tFV interfaceC1662260tFVLJIILJJIL = this.a.LJIILJJIL();
                if (interfaceC1662260tFVLJIILJJIL != null && (videoInfoProvider = interfaceC1662260tFVLJIILJJIL.getVideoInfoProvider()) != null) {
                    bitmapLJIIJ = videoInfoProvider.LJIIJ(f);
                } else {
                    bitmapLJIIJ = null;
                }
                return new C283600AxH(bitmapLJIIJ);
            }
        };
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void LJIIIZ(boolean z) {
        C01VX.LIZ().setAutoAudioFocus(z);
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void pause(boolean z) {
        LJIILJJIL().pause();
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void setHostPlayerListener(IHostVideoPlayerListener hostPlayerListener) {
        Intrinsics.checkNotNullParameter(hostPlayerListener, "hostPlayerListener");
        this.b = hostPlayerListener;
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void setLoop(boolean z) {
        LJIILJJIL().setLoop(z);
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void LJIIJJI(FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        isUseSurfaceView();
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPausePlay(String str) {
        IPlayListener.CC.$default$onPausePlay(this, str);
        IHostVideoPlayerListener iHostVideoPlayerListener = this.b;
        if (iHostVideoPlayerListener != null) {
            iHostVideoPlayerListener.P1(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayCompleted(String str) {
        IPlayListener.CC.$default$onPlayCompleted(this, str);
        IHostVideoPlayerListener iHostVideoPlayerListener = this.b;
        if (iHostVideoPlayerListener != null) {
            iHostVideoPlayerListener.O1(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayPrepare(String str) {
        IPlayListener.CC.$default$onPlayPrepare(this, str);
        IHostVideoPlayerListener iHostVideoPlayerListener = this.b;
        if (iHostVideoPlayerListener != null) {
            iHostVideoPlayerListener.R1(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayRelease(String str) {
        IPlayListener.CC.$default$onPlayRelease(this, str);
        IHostVideoPlayerListener iHostVideoPlayerListener = this.b;
        if (iHostVideoPlayerListener != null) {
            iHostVideoPlayerListener.M1(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayStop(String str) {
        IPlayListener.CC.$default$onPlayStop(this, str);
        IHostVideoPlayerListener iHostVideoPlayerListener = this.b;
        if (iHostVideoPlayerListener != null) {
            iHostVideoPlayerListener.L1(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlaying(String str) {
        IPlayListener.CC.$default$onPlaying(this, str);
        IHostVideoPlayerListener iHostVideoPlayerListener = this.b;
        if (iHostVideoPlayerListener != null) {
            iHostVideoPlayerListener.K1(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onResumePlay(String str) {
        IPlayListener.CC.$default$onResumePlay(this, str);
        IHostVideoPlayerListener iHostVideoPlayerListener = this.b;
        if (iHostVideoPlayerListener != null) {
            iHostVideoPlayerListener.N1(str);
        }
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void seek(float f) {
        InterfaceC1662260tFV interfaceC1662260tFVLJIILJJIL = LJIILJJIL();
        if (interfaceC1662260tFVLJIILJJIL != null) {
            interfaceC1662260tFVLJIILJJIL.seek(f);
        }
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void setRadioPlayMode(boolean z) {
        InterfaceC1662260tFV interfaceC1662260tFVLJIILJJIL = LJIILJJIL();
        if (interfaceC1662260tFVLJIILJJIL != null) {
            interfaceC1662260tFVLJIILJJIL.setRadioModeEnable(z);
        }
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void setSpeed(float f) {
        InterfaceC1662260tFV interfaceC1662260tFVLJIILJJIL = LJIILJJIL();
        if (interfaceC1662260tFVLJIILJJIL != null) {
            interfaceC1662260tFVLJIILJJIL.setSpeed(f);
        }
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void LJIIIIZZ(IEPVideoResolution resolution) {
        InterfaceC1664750tJW configSetter;
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        InterfaceC1662260tFV interfaceC1662260tFVLJIILJJIL = LJIILJJIL();
        if (interfaceC1662260tFVLJIILJJIL != null && (configSetter = interfaceC1662260tFVLJIILJJIL.getConfigSetter()) != null) {
            configSetter.configResolution(IResolution.fromStr(resolution.toString()));
        }
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void LJIIL(ViewGroup view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C20181413r7 c20181413r7 = new C20181413r7(view, this);
        this.d = c20181413r7;
        LJIILJJIL().LJ(c20181413r7);
        LJIILJJIL().LJIIIZ(this);
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final long getPreCacheSize(EPPlayRequest ePPlayRequest) {
        if (ePPlayRequest == null) {
            return -1L;
        }
        return C01VX.LIZ().getPreLoader().LJJLIIIJJI(C20121613hT.LIZ(ePPlayRequest)) / 1024;
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void LJIIJ(EPPlayRequest playRequest) {
        IResolution iResolutionFromStr;
        Intrinsics.checkNotNullParameter(playRequest, "playRequest");
        InterfaceC20076613aD interfaceC20076613aDLIZ = C20121613hT.LIZ(playRequest);
        this.h.setPreloadSize(C01VX.LIZ().getPreLoader().LJJLIIIJJI(interfaceC20076613aDLIZ) / 1024);
        LJIILJJIL().LIZ(interfaceC20076613aDLIZ);
        IEPVideoResolution iEPVideoResolution = playRequest.LJI;
        if (iEPVideoResolution != null) {
            iResolutionFromStr = IResolution.fromStr(iEPVideoResolution.toString());
        } else {
            iResolutionFromStr = null;
        }
        this.f = iResolutionFromStr;
        this.a = playRequest.LIZ;
        this.g = interfaceC20076613aDLIZ;
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void clearPreload(List<EPPlayRequest> playRequestList) {
        Intrinsics.checkNotNullParameter(playRequestList, "playRequestList");
        for (EPPlayRequest ePPlayRequest : playRequestList) {
            Intrinsics.checkNotNullParameter(ePPlayRequest, "<this>");
            SimVideoUrlModel simVideoUrlModelLJIIIZ = C13ZK.LJIIIZ(C13ZU.LIZJ(C20121613hT.LIZ(ePPlayRequest)));
            InterfaceC1664220tIf preLoader = C01VX.LIZ().getPreLoader();
            if (preLoader != null) {
                preLoader.LJIJJ(simVideoUrlModelLJIIIZ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.classroom_host_impl.video.EPSimVideoPlayer.LIZLLL(kotlin.jvm.functions.Function1):void");
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onBuffering(String str, boolean z) {
        IPlayListener.CC.$default$onBuffering(this, str, z);
        IHostVideoPlayerListener iHostVideoPlayerListener = this.b;
        if (iHostVideoPlayerListener != null) {
            iHostVideoPlayerListener.onBuffering(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onSeekEnd(String str, boolean z) {
        IPlayListener.CC.$default$onSeekEnd(this, str, z);
        IHostVideoPlayerListener iHostVideoPlayerListener = this.b;
        if (iHostVideoPlayerListener != null) {
            iHostVideoPlayerListener.onSeekEnd(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
        Integer numValueOf;
        IPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
        IHostVideoPlayerListener iHostVideoPlayerListener = this.b;
        if (iHostVideoPlayerListener != null) {
            String string = null;
            if (mediaError != null) {
                numValueOf = Integer.valueOf(mediaError.errorCode);
                string = mediaError.toString();
            } else {
                numValueOf = null;
            }
            iHostVideoPlayerListener.T1(numValueOf, str, string);
        }
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void preload(List<EPPlayRequest> playRequestList, int i) {
        Intrinsics.checkNotNullParameter(playRequestList, "playRequestList");
        InterfaceC1664220tIf preLoader = C01VX.LIZ().getPreLoader();
        if (preLoader != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = playRequestList.iterator();
            while (it.hasNext()) {
                arrayList.add(C20121613hT.LIZ((EPPlayRequest) it.next()));
            }
            preLoader.preload(arrayList, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        IResolution currentResolution;
        IResolution currentResolution2;
        String string;
        IResolution iResolution;
        InterfaceC20180213qv videoInfoProvider;
        IEPVideoResolution iEPVideoResolutionFromStr;
        int codecType;
        InterfaceC20180213qv videoInfoProvider2;
        IPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
        InterfaceC1662260tFV interfaceC1662260tFVLJIILJJIL = LJIILJJIL();
        String string2 = null;
        if (interfaceC1662260tFVLJIILJJIL != null && (videoInfoProvider2 = interfaceC1662260tFVLJIILJJIL.getVideoInfoProvider()) != null) {
            currentResolution = videoInfoProvider2.getCurrentResolution();
        } else {
            currentResolution = null;
        }
        IHostVideoPlayerListener iHostVideoPlayerListener = this.b;
        if (iHostVideoPlayerListener != null) {
            FirstFrameEvent firstFrameEvent = this.h;
            if (currentResolution == null) {
                iEPVideoResolutionFromStr = null;
            } else {
                iEPVideoResolutionFromStr = IEPVideoResolution.fromStr(currentResolution.toString());
            }
            firstFrameEvent.setInitResolution(iEPVideoResolutionFromStr);
            if (playerFirstFrameEvent != null) {
                codecType = playerFirstFrameEvent.getCodecType();
            } else {
                codecType = 0;
            }
            firstFrameEvent.setCodeType(codecType);
            iHostVideoPlayerListener.onVideoRenderStart(str, firstFrameEvent);
        }
        InterfaceC1662260tFV interfaceC1662260tFVLJIILJJIL2 = LJIILJJIL();
        if (interfaceC1662260tFVLJIILJJIL2 != null && (videoInfoProvider = interfaceC1662260tFVLJIILJJIL2.getVideoInfoProvider()) != null) {
            currentResolution2 = videoInfoProvider.getCurrentResolution();
        } else {
            currentResolution2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("首帧动态选档分辨率 ");
        if (currentResolution2 != null) {
            string = currentResolution2.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(" request 分辨率 ");
        IResolution iResolution2 = this.f;
        if (iResolution2 != null) {
            string2 = iResolution2.toString();
        }
        sb.append(string2);
        Logger.d("EPVideoPlayer_Host", StringBuilderCache.release(sb));
        if (currentResolution2 != null && (iResolution = this.f) != null && currentResolution2 != iResolution) {
            ((Handler) this.e.getValue()).postDelayed(new Runnable() { // from class: X.13r6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1664750tJW configSetter;
                    InterfaceC1662260tFV interfaceC1662260tFVLJIILJJIL3 = this.a.LJIILJJIL();
                    if (interfaceC1662260tFVLJIILJJIL3 != null && (configSetter = interfaceC1662260tFVLJIILJJIL3.getConfigSetter()) != null) {
                        configSetter.configResolution(this.a.f);
                    }
                    this.a.f = null;
                }
            }, 300L);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onBufferedPercent(String str, long j, int i) {
        IPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
        IHostVideoPlayerListener iHostVideoPlayerListener = this.b;
        if (iHostVideoPlayerListener != null) {
            iHostVideoPlayerListener.onBufferedPercent(str, j, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onSeekStart(String str, int i, float f) {
        IPlayListener.CC.$default$onSeekStart(this, str, i, f);
        IHostVideoPlayerListener iHostVideoPlayerListener = this.b;
        if (iHostVideoPlayerListener != null) {
            iHostVideoPlayerListener.onSeekStart(str, i, f);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onVideoSizeChanged(String str, int i, int i2) {
        IPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
        IHostVideoPlayerListener iHostVideoPlayerListener = this.b;
        if (iHostVideoPlayerListener != null) {
            iHostVideoPlayerListener.S1(i, i2);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        IPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
        IHostVideoPlayerListener iHostVideoPlayerListener = this.b;
        if (iHostVideoPlayerListener != null) {
            iHostVideoPlayerListener.LIZ(j, j2, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        IEPVideoResolution iEPVideoResolutionFromStr;
        IPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
        IHostVideoPlayerListener iHostVideoPlayerListener = this.b;
        if (iHostVideoPlayerListener != null) {
            if (iResolution == null) {
                iEPVideoResolutionFromStr = null;
            } else {
                iEPVideoResolutionFromStr = IEPVideoResolution.fromStr(iResolution.toString());
            }
            iHostVideoPlayerListener.Q1(str, iEPVideoResolutionFromStr, i);
        }
    }
}
