package com.bytedance.lynx.hybrid.hybrid_canvas;

import X.C595820NIj;
import X.InterfaceC595830NIk;
import android.content.Context;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.settings.HybridSettings;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.canvas.KryptonVideoPlayer;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.utils.Error;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class LynxCanvasTTPlayer implements KryptonVideoPlayer, VideoEngineListener, SeekCompletionListener {
    public static final Companion Companion = new Companion(null);
    public KryptonVideoPlayer.Listener playerListener;
    public TTVideoEngine videoEngine;

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public int getRotation() {
        return 0;
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onPrepare(TTVideoEngine tTVideoEngine) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onRefreshSurface(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
        return VideoEngineListener.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onVideoStatusException(int i) {
    }

    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void prepare() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.prepare();
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void release() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.release();
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public int getDuration() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getDuration();
        }
        return 0;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public boolean getLooping() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            return tTVideoEngine.isLooping();
        }
        return false;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public int getVideoHeight() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getVideoHeight();
        }
        return 0;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public int getVideoWidth() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getVideoWidth();
        }
        return 0;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public double getCurrentTime() {
        int currentPlaybackTime;
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            currentPlaybackTime = tTVideoEngine.getCurrentPlaybackTime();
        } else {
            currentPlaybackTime = 0;
        }
        return currentPlaybackTime * 0.001d;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public boolean isPlaying() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine == null) {
            return false;
        }
        if (tTVideoEngine.isShouldPlay()) {
            return true;
        }
        if (!tTVideoEngine.isStarted() || tTVideoEngine.getPlaybackState() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void pause() {
        KryptonVideoPlayer.Listener listener;
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.pause();
        }
        if (this.videoEngine != null && (listener = this.playerListener) != null) {
            listener.onPaused(this);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void play() {
        KryptonVideoPlayer.Listener listener;
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.play();
        }
        if (this.videoEngine != null && (listener = this.playerListener) != null) {
            listener.onStartPlay(this);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onCompletion(TTVideoEngine tTVideoEngine) {
        KryptonVideoPlayer.Listener listener = this.playerListener;
        if (listener != null) {
            listener.onCompletion(this);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onError(Error error) {
        KryptonVideoPlayer.Listener listener = this.playerListener;
        if (listener != null) {
            listener.onError(this, error);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onPrepared(TTVideoEngine tTVideoEngine) {
        KryptonVideoPlayer.Listener listener = this.playerListener;
        if (listener != null) {
            listener.onPrepared(this);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onRenderStart(TTVideoEngine tTVideoEngine) {
        KryptonVideoPlayer.Listener listener = this.playerListener;
        if (listener != null) {
            listener.onRenderStart(this);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void setDataSource(String str) {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.setDirectURL(str);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void setLooping(boolean z) {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.setLooping(z);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void setSurface(Surface surface) {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.setSurface(surface);
        }
    }

    @Override // com.ss.ttvideoengine.SeekCompletionListener
    public void onCompletion(boolean z) {
        KryptonVideoPlayer.Listener listener = this.playerListener;
        if (listener != null) {
            listener.onSeekComplete(this);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void setCurrentTime(double d) {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.seekTo((int) (d * 1000), this);
        }
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void setListener(KryptonVideoPlayer.Listener listener) {
        this.playerListener = listener;
        if (listener == null) {
            TTVideoEngine tTVideoEngine = this.videoEngine;
            if (tTVideoEngine != null) {
                tTVideoEngine.setListener(null);
                return;
            }
            return;
        }
        TTVideoEngine tTVideoEngine2 = this.videoEngine;
        if (tTVideoEngine2 == null) {
            return;
        }
        tTVideoEngine2.setListener(this);
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer
    public void setVolume(double d) {
        float maxVolume;
        TTVideoEngine tTVideoEngine = this.videoEngine;
        float f = 0.0f;
        if (tTVideoEngine != null) {
            maxVolume = tTVideoEngine.getMaxVolume();
        } else {
            maxVolume = 0.0f;
        }
        if (d > 1) {
            f = 1.0f;
        } else if (d >= 0) {
            f = (float) d;
        }
        TTVideoEngine tTVideoEngine2 = this.videoEngine;
        if (tTVideoEngine2 != null) {
            float f2 = f * maxVolume;
            tTVideoEngine2.setVolume(f2, f2);
        }
    }

    private final boolean checkEnableHardwareDecode(Map<String, String> map) {
        boolean z;
        String str;
        if (map != null && (str = (String) MapsKt__MapsKt.getValue(map, "disable_tt_engine_hardware_decode")) != null) {
            z = Boolean.parseBoolean(str);
        } else {
            z = false;
        }
        if (z) {
            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
            C595820NIj.LIZ(LogLevel.I, "Lynx options disable hardware decode", "LynxCanvasTTPlayer");
            return false;
        }
        try {
            JSONObject config = HybridSettings.INSTANCE.getConfig("HybridCanvas");
            if (config != null) {
                if (JSONObjectProtectorUtils.getBoolean(config, "DISABLE_TT_ENGINE_HARDWARE_DECODE")) {
                    InterfaceC595830NIk interfaceC595830NIk2 = C595820NIj.LIZ;
                    C595820NIj.LIZ(LogLevel.I, "settings DISABLE_TT_ENGINE_HARDWARE_DECODE = true, disable hardware decode for tt-engine", "LynxCanvasTTPlayer");
                    return false;
                }
                InterfaceC595830NIk interfaceC595830NIk3 = C595820NIj.LIZ;
                C595820NIj.LIZ(LogLevel.I, "settings DISABLE_TT_ENGINE_HARDWARE_DECODE = false, allow hardware decode for tt-engine", "LynxCanvasTTPlayer");
            } else {
                InterfaceC595830NIk interfaceC595830NIk4 = C595820NIj.LIZ;
                C595820NIj.LIZ(LogLevel.I, "setting without key", "LynxCanvasTTPlayer");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.hy.hybrid_canvas.LynxCanvasTTPlayer", "checkEnableHardwareDecode", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC595830NIk interfaceC595830NIk5 = C595820NIj.LIZ;
            C595820NIj.LIZ(LogLevel.I, "setting exception " + e, "LynxCanvasTTPlayer");
        }
        InterfaceC595830NIk interfaceC595830NIk6 = C595820NIj.LIZ;
        C595820NIj.LIZ(LogLevel.I, "default allow hardware decode for tt-engine", "LynxCanvasTTPlayer");
        return true;
    }

    public LynxCanvasTTPlayer(Context context, Map<String, String> map) {
        this.videoEngine = initVideoEngine(context, map);
    }

    private final TTVideoEngine initVideoEngine(Context context, Map<String, String> map) {
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        C595820NIj.LIZ(LogLevel.I, "init lynx video player with tt-engine impl", "LynxCanvasTTPlayer");
        TTVideoEngine tTVideoEngine = new TTVideoEngine(context, 0);
        tTVideoEngine.setIntOption(110, 1);
        tTVideoEngine.setTag("lynx_krypton");
        tTVideoEngine.setSubTag("lynx_krypton_for_tiktok");
        tTVideoEngine.setIntOption(415, 1);
        if (checkEnableHardwareDecode(map)) {
            tTVideoEngine.setIntOption(7, 1);
        }
        return tTVideoEngine;
    }
}
