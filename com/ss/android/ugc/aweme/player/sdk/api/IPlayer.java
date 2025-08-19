package com.ss.android.ugc.aweme.player.sdk.api;

import X.C13R3;
import X.C13XC;
import X.C13ZI;
import X.C20069613Xv;
import X.InterfaceC20065613Wh;
import android.os.Bundle;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.api.IEventListener;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public interface IPlayer {

    public interface IPlayerActionHook {
    }

    public interface IPlayerListener {

        /* renamed from: com.ss.android.ugc.aweme.player.sdk.api.IPlayer$IPlayerListener$-CC, reason: invalid class name */
        /* loaded from: classes50.dex */
        public final /* synthetic */ class CC {
            public static void $default$doPredemux(IPlayerListener iPlayerListener) {
            }

            public static void $default$onBuffered(IPlayerListener iPlayerListener, long j) {
            }

            public static void $default$onBuffered(IPlayerListener iPlayerListener, long j, int i) {
            }

            public static void $default$onCompleteLoaded(IPlayerListener iPlayerListener) {
            }

            public static void $default$onCurrentPlaybackTimeUpdate(IPlayerListener iPlayerListener, int i, int i2) {
            }

            public static void $default$onFrameAboutToBeRendered(IPlayerListener iPlayerListener, int i, long j, long j2, Map map) {
            }

            public static void $default$onMaskInfoCallback(IPlayerListener iPlayerListener, int i, int i2, String str) {
            }

            public static void $default$onPlayPause(IPlayerListener iPlayerListener) {
            }

            public static void $default$onPlayStop(IPlayerListener iPlayerListener) {
            }

            public static void $default$onPlayerInternalEvent(IPlayerListener iPlayerListener, int i, JSONObject jSONObject) {
            }

            public static void $default$onPlaying(IPlayerListener iPlayerListener) {
            }

            public static void $default$onPrepare(IPlayerListener iPlayerListener) {
            }

            public static void $default$onReadyForDisplay(IPlayerListener iPlayerListener) {
            }

            public static void $default$onRenderFromResume(IPlayerListener iPlayerListener) {
            }

            public static void $default$onSeekEnd(IPlayerListener iPlayerListener, boolean z) {
            }

            public static void $default$onSeekStart(IPlayerListener iPlayerListener, int i, float f) {
            }

            public static void $default$onSpeedChanged(IPlayerListener iPlayerListener, float f) {
            }

            public static void $default$onVideoEngineAutoReleased(IPlayerListener iPlayerListener, int i) {
            }

            public static void $default$onVideoSecondFrame(IPlayerListener iPlayerListener) {
            }
        }

        void LIZ();

        void LIZIZ(int i, int i2, String str);

        void LIZJ();

        void LIZLLL(int i, int i2);

        void LJ(IResolution iResolution, int i);

        void LJFF(C20069613Xv c20069613Xv);

        void LJI(int i, long j);

        void LJII();

        void LJIIIIZZ(int i, int i2, Object obj, Map map);

        void LJIIIZ();

        void LJIIJ(int i);

        void LJIIJJI();

        void LJIIL(long j);

        void LJJZZIII(boolean z);

        void LJLLJ(float f);

        void LJLLLLLL(float f, int i);

        void onBuffering(boolean z);

        void onCompletion();

        void onFrameAboutToBeRendered(int i, long j, long j2, Map<Integer, String> map);

        void onPlayPause();

        void onPlayStop();

        void onPlayerInternalEvent(int i, JSONObject jSONObject);

        void onPlaying();

        void onPrepare();

        void onPrepared();

        void onVideoSizeChanged(int i, int i2);
    }

    public static class VideoInfo {
        public volatile int LIZ;
        public volatile int LIZIZ;
        public volatile long LIZJ;
        public volatile C13XC LIZLLL;
        public volatile C13R3 LJ;
        public volatile int LJFF;
        public volatile int LJI;
        public volatile int LJII;
        public volatile boolean LJIIIIZZ;
        public volatile String LJIIIZ;
        public long LJIIJ;
        public volatile int codecName;
        public volatile int engineState;
        public volatile int height;
        public volatile String hwCodecName = "";
        public volatile int width;
    }

    public static class VideoMediaMeta {
        public String LIZ;
    }

    IResolution[] LIZ();

    void LIZIZ(boolean z);

    boolean LIZJ();

    boolean LIZLLL();

    VideoMediaMeta LJFF();

    ManualResolution LJI();

    ManualResolution[] LJII();

    void LJIIJJI(IPrePrepareEventTimeListener iPrePrepareEventTimeListener);

    int[] LJIIL();

    void LJIILL(EffectInfo effectInfo);

    boolean LJIILLIIL();

    void LJIJ(INorPrepareEventTimeListener iNorPrepareEventTimeListener);

    void LJIJJ(IEventListener iEventListener);

    void LJIJJLI(int i);

    float LJJI(int i);

    void LJJIFFI(int i, int i2);

    String LJJIII();

    void LJJIIJ(String str, ILogObtainListener iLogObtainListener);

    void LJJIIZ();

    void LJJIIZI(List<Surface> list);

    void LJJIJ(String str, Map<String, Object> map);

    void LJJIJIIJI(boolean z);

    boolean LJJIJIIJIL();

    boolean LJJIJIL();

    void LJJIJL(IVideoDecoderBufferListener iVideoDecoderBufferListener);

    void LJJIJLIJ(DashPlayInfo dashPlayInfo, Map<String, Object> map);

    boolean LJJJI();

    void LJJJJ();

    boolean LJJJJJL();

    void LJJJLIIL(int i, int i2);

    void LJJJLL();

    void LJJJZ(C13ZI c13zi);

    void LJJLI();

    boolean LJJLIIIJ();

    boolean LJJLIIIJJI();

    void LJJLIIIJL(int i);

    void configCropParams(boolean z, Bundle bundle);

    void configGaussianParams(Bundle bundle);

    void configLayoutParams(int i, Bundle bundle);

    void configManualResolution(ManualResolution manualResolution);

    void configResolution(IResolution iResolution);

    <T> T execCommand(PlayerCommand<T> playerCommand);

    long getCurrentPosition();

    int getCurrentQualityType();

    IResolution getCurrentResolution();

    String getCurrentResolutionCodecType();

    long getDuration();

    int getOption();

    float getPlayerVolume();

    Surface getSurface();

    String getVersion();

    VideoInfo getVideoInfo();

    float getVolume();

    int getWatchedDuration();

    void init();

    boolean isLoading();

    boolean isMute();

    boolean isPaused();

    boolean isPlaying();

    void pause();

    void release();

    void seekTo(float f);

    void setAudioProcessorListener(InterfaceC20065613Wh interfaceC20065613Wh);

    void setEncodedKey(String str);

    void setExternalLog(String str);

    void setLooping(boolean z);

    void setPlaySpeed(float f);

    void setRadioModeEnable(boolean z);

    void setSurface(Surface surface);

    void setVolume(float f, float f2);

    void sleep();

    void start();

    void stop();

    /* renamed from: com.ss.android.ugc.aweme.player.sdk.api.IPlayer$-CC, reason: invalid class name */
    /* loaded from: classes50.dex */
    public final /* synthetic */ class CC {
        public static void $default$adjustPlayerKernelThreadPriority(IPlayer iPlayer, int i) {
        }

        public static void $default$asyncInitDecoder(IPlayer iPlayer, boolean z) {
        }

        public static boolean $default$checkHasRegisteredMdl(IPlayer iPlayer) {
            return true;
        }

        public static void $default$configCropParams(IPlayer iPlayer, boolean z, Bundle bundle) {
        }

        public static void $default$configGaussianParams(IPlayer iPlayer, Bundle bundle) {
        }

        public static void $default$configLayoutParams(IPlayer iPlayer, int i, Bundle bundle) {
        }

        public static void $default$configSkipStopWhenReleasing(IPlayer iPlayer, boolean z) {
        }

        public static float $default$getPlayerVolume(IPlayer iPlayer) {
            return -1.0f;
        }

        public static Surface $default$getSurface(IPlayer iPlayer) {
            return null;
        }

        public static float $default$getVolume(IPlayer iPlayer) {
            return -1.0f;
        }

        public static int $default$getWatchedDuration(IPlayer iPlayer) {
            return -1;
        }

        public static boolean $default$isLoading(IPlayer iPlayer) {
            return false;
        }

        public static boolean $default$isNeedResetOnError(IPlayer iPlayer) {
            return true;
        }

        public static boolean $default$isPaused(IPlayer iPlayer) {
            return false;
        }

        public static boolean $default$isRenderPrepareEnabled(IPlayer iPlayer) {
            return false;
        }

        public static boolean $default$isStopped(IPlayer iPlayer) {
            return false;
        }

        public static void $default$mayOpenOrCloseTextureRenderByVideoQuality(IPlayer iPlayer, int i) {
        }

        public static void $default$resetPrepareOnly(IPlayer iPlayer) {
        }

        public static void $default$setAudioProcessorListener(IPlayer iPlayer, InterfaceC20065613Wh interfaceC20065613Wh) {
        }

        public static void $default$setEffect(IPlayer iPlayer, EffectInfo effectInfo) {
        }

        public static void $default$setEncodedKey(IPlayer iPlayer, String str) {
        }

        public static void $default$setLoopingStartEndTimeInMs(IPlayer iPlayer, int i, int i2) {
        }

        public static void $default$setRadioModeEnable(IPlayer iPlayer, boolean z) {
        }

        public static void $default$tryToRegisterMdl(IPlayer iPlayer) {
        }

        public static Object $default$execCommand(IPlayer iPlayer, PlayerCommand playerCommand) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iPlayer);
            sb.append(" has not override execCommand");
            StringBuilderCache.release(sb);
            return playerCommand.LIZ();
        }
    }
}
