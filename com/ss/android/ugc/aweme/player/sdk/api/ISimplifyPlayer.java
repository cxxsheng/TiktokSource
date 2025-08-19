package com.ss.android.ugc.aweme.player.sdk.api;

import X.C20110613fh;
import X.InterfaceC20065613Wh;
import X.InterfaceC20094713d8;
import X.InterfaceC20097713dc;
import X.InterfaceC20099213dr;
import android.os.Bundle;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.api.IEventListener;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PrepareData;

/* loaded from: classes36.dex */
public interface ISimplifyPlayer {
    IResolution[] LIZ();

    void LIZIZ(int i);

    boolean LIZJ();

    boolean LIZLLL();

    int LJ(String str);

    IPlayer.VideoMediaMeta LJFF();

    ManualResolution LJI();

    ManualResolution[] LJII();

    IPlayer.VideoInfo LJIIIIZZ(String str);

    float LJIIIZ(int i, String str);

    void LJIIJ(Surface surface);

    void LJIIJJI(IPrePrepareEventTimeListener iPrePrepareEventTimeListener);

    int[] LJIIL();

    boolean LJIILIIL(String str);

    int LJIILJJIL();

    void LJIILL(EffectInfo effectInfo);

    boolean LJIILLIIL();

    PrepareData LJIIZILJ();

    void LJIJ(INorPrepareEventTimeListener iNorPrepareEventTimeListener);

    void LJIJI();

    void LJIJJ(IEventListener iEventListener);

    void LJIJJLI(int i);

    boolean LJIL(OnUIPlayListener onUIPlayListener);

    void LJJ();

    float LJJI(int i);

    void LJJIFFI(int i, int i2);

    PrepareData LJJII();

    String LJJIII();

    boolean LJJIIJ(String str, String str2);

    void LJJIIZ(int i, String str);

    void LJJIIZI(boolean z);

    void LJJIJ(String str);

    void LJJIJIIJI();

    void LJJIJIIJIL(PrepareData prepareData);

    float LJJIJIL(float f);

    void LJJIJL();

    void LJJIJLIJ(Surface surface);

    void LJJIL(PrepareData prepareData);

    void LJJIZ(ILogObtainListener iLogObtainListener);

    boolean LJJJI(float f);

    void LJJJIL(IPlayInfoCallback iPlayInfoCallback);

    boolean LJJJJ();

    void LJJJJI();

    void LJJJJIZL(C20110613fh c20110613fh);

    void LJJJJJ(InterfaceC20099213dr interfaceC20099213dr);

    String LJJJJJL(String str);

    void clearMidRollAd();

    void configCropParams(boolean z, Bundle bundle);

    void configGaussianParams(Bundle bundle);

    void configLayoutParams(int i, Bundle bundle);

    void configManualResolution(ManualResolution manualResolution);

    void configResolution(IResolution iResolution);

    <T> T execCommand(PlayerCommand<T> playerCommand);

    <T> T execCommand(String str, PlayerCommand<T> playerCommand);

    long getCurrentPosition();

    long getCurrentPosition(String str);

    IResolution getCurrentResolution();

    long getDuration();

    long getDuration(String str);

    OnUIPlayListener getOnUIPlayListener();

    int getOption();

    PlayerConfig.Type getPlayerType();

    float getPlayerVolume();

    int getState();

    String getVersion();

    IPlayer.VideoInfo getVideoInfo();

    float getVolume();

    int getWatchedDuration();

    void init();

    boolean isLoading();

    boolean isMute();

    boolean isPaused();

    boolean isPlaying();

    void pause();

    void playAdWithInitialStart(int i);

    void prepare(PrepareData prepareData);

    void release();

    void releaseCurrentPlayerManually();

    void resetAcceleratePlaySession();

    void resume();

    void resume(String str);

    void seekTo(float f);

    void setAdOnUIPlayListener(OnUIPlayListener onUIPlayListener);

    void setAudioProcessorListener(InterfaceC20065613Wh interfaceC20065613Wh);

    void setExternalLog(String str);

    void setLoop(boolean z);

    void setMidRollSurface(Surface surface);

    void setOnSurfaceSwitchListener(InterfaceC20097713dc interfaceC20097713dc);

    void setOnUIPlayListener(OnUIPlayListener onUIPlayListener);

    void setPlaySpeed(float f);

    void setRadioModeEnable(boolean z);

    void setSurface(Surface surface);

    void setVolume(float f, float f2);

    void sleep();

    void start();

    void startSamplePlayProgress();

    void stop();

    void stopSamplePlayProgress();

    /* renamed from: com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$adjustPlayerKernelThreadPriority(ISimplifyPlayer iSimplifyPlayer, int i) {
        }

        public static void $default$clearMidRollAd(ISimplifyPlayer iSimplifyPlayer) {
        }

        public static void $default$configCropParams(ISimplifyPlayer iSimplifyPlayer, boolean z, Bundle bundle) {
        }

        public static void $default$configGaussianParams(ISimplifyPlayer iSimplifyPlayer, Bundle bundle) {
        }

        public static void $default$configLayoutParams(ISimplifyPlayer iSimplifyPlayer, int i, Bundle bundle) {
        }

        public static PrepareData $default$getInnerCurrentPrepareData(ISimplifyPlayer iSimplifyPlayer) {
            return null;
        }

        public static PrepareData $default$getInnerMidrollPrepareData(ISimplifyPlayer iSimplifyPlayer) {
            return null;
        }

        public static int $default$getPreRenderState(ISimplifyPlayer iSimplifyPlayer, String str) {
            return 100;
        }

        public static float $default$getSinglePlayerProgress(ISimplifyPlayer iSimplifyPlayer, float f) {
            return f;
        }

        public static int[] $default$getSurfaceWH(ISimplifyPlayer iSimplifyPlayer) {
            return new int[2];
        }

        public static int $default$getWatchedDuration(ISimplifyPlayer iSimplifyPlayer) {
            return -1;
        }

        public static void $default$initDecoder(ISimplifyPlayer iSimplifyPlayer) {
        }

        public static boolean $default$isLoading(ISimplifyPlayer iSimplifyPlayer) {
            return false;
        }

        public static boolean $default$isMidRollPlayerMode(ISimplifyPlayer iSimplifyPlayer) {
            return false;
        }

        public static boolean $default$isMidrollAdPlayerHit(ISimplifyPlayer iSimplifyPlayer, float f) {
            return false;
        }

        public static boolean $default$isPaused(ISimplifyPlayer iSimplifyPlayer) {
            return false;
        }

        public static boolean $default$isStopped(ISimplifyPlayer iSimplifyPlayer) {
            return false;
        }

        public static void $default$nextPrepare(ISimplifyPlayer iSimplifyPlayer, PrepareData prepareData) {
        }

        public static void $default$playAdWithInitialStart(ISimplifyPlayer iSimplifyPlayer, int i) {
        }

        public static void $default$postResumeMessage(ISimplifyPlayer iSimplifyPlayer, String str) {
        }

        public static void $default$preCreateAheadSession(ISimplifyPlayer iSimplifyPlayer, IPrePrepareEventTimeListener iPrePrepareEventTimeListener) {
        }

        public static void $default$prepareMidRollAd(ISimplifyPlayer iSimplifyPlayer, PrepareData prepareData) {
        }

        public static void $default$resetAcceleratePlaySession(ISimplifyPlayer iSimplifyPlayer) {
        }

        public static void $default$setAdOnUIPlayListener(ISimplifyPlayer iSimplifyPlayer, OnUIPlayListener onUIPlayListener) {
        }

        public static void $default$setAudioProcessorListener(ISimplifyPlayer iSimplifyPlayer, InterfaceC20065613Wh interfaceC20065613Wh) {
        }

        public static void $default$setEffect(ISimplifyPlayer iSimplifyPlayer, EffectInfo effectInfo) {
        }

        public static void $default$setIsReleasing(ISimplifyPlayer iSimplifyPlayer, boolean z) {
        }

        public static void $default$setMidRollSurface(ISimplifyPlayer iSimplifyPlayer, Surface surface) {
        }

        public static void $default$setMidRollSurfaceDirectly(ISimplifyPlayer iSimplifyPlayer, Surface surface) {
        }

        public static void $default$setOnCodecChangeCallback(ISimplifyPlayer iSimplifyPlayer, InterfaceC20094713d8 interfaceC20094713d8) {
        }

        public static void $default$setOnSurfaceSwitchListener(ISimplifyPlayer iSimplifyPlayer, InterfaceC20097713dc interfaceC20097713dc) {
        }

        public static void $default$setPrepareTimeInfoCallback(ISimplifyPlayer iSimplifyPlayer, InterfaceC20099213dr interfaceC20099213dr) {
        }

        public static void $default$startSamplePlayProgress(ISimplifyPlayer iSimplifyPlayer, int i) {
        }

        public static void $default$stopSamplePlayProgress(ISimplifyPlayer iSimplifyPlayer) {
        }

        public static void $default$updatePlayProgress(ISimplifyPlayer iSimplifyPlayer) {
        }

        public static String stateToString(int i) {
            switch (i) {
                case 0:
                    return "Reset";
                case 1:
                    return "Prepare";
                case 2:
                    return "Prepared";
                case 3:
                    return "Start";
                case 4:
                    return "Resume";
                case 5:
                    return "Pause";
                case 6:
                    return "Stop";
                case 7:
                    return "Release";
                default:
                    return "Unknown";
            }
        }

        public static Object $default$execCommand(ISimplifyPlayer iSimplifyPlayer, String str, PlayerCommand playerCommand) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iSimplifyPlayer);
            sb.append(" has not override execCommand");
            StringBuilderCache.release(sb);
            return playerCommand.LIZ();
        }
    }
}
