package com.ss.android.ugc.aweme.video.simplayer;

import X.C1399070mP0;
import X.C13Z9;
import X.C13ZS;
import X.C20084113bQ;
import X.C20091113cY;
import X.C20097913de;
import X.InterfaceC1310080k5T;
import X.InterfaceC1689710txm;
import X.InterfaceC20065613Wh;
import X.InterfaceC20097713dc;
import X.InterfaceC20106313f0;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor;
import java.util.concurrent.Callable;

/* loaded from: classes36.dex */
public interface ISimPlayer {

    /* loaded from: classes28.dex */
    public interface IConfigSetter {

        /* renamed from: com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IConfigSetter$-CC, reason: invalid class name */
        /* loaded from: classes22.dex */
        public final /* synthetic */ class CC {
            public static void $default$clearSdkReporterListener(IConfigSetter iConfigSetter, InterfaceC1689710txm interfaceC1689710txm) {
            }
        }

        void clearSdkReporterListener(InterfaceC1689710txm interfaceC1689710txm);

        void configManualResolution(ManualResolution manualResolution);

        void configResolution(IResolution iResolution);

        void mute();

        void setExternalLog(String str);

        void setSdkReporterInfoFetcher(C13Z9 c13z9);

        void setSdkReporterListener(InterfaceC1689710txm interfaceC1689710txm);

        void setVolume(float f, float f2);

        void unmute();
    }

    /* loaded from: classes22.dex */
    public interface IPlayState {

        /* renamed from: com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IPlayState$-CC, reason: invalid class name */
        /* loaded from: classes45.dex */
        public final /* synthetic */ class CC {
            public static int $default$getPreRenderState(IPlayState iPlayState, String str) {
                return 100;
            }
        }

        boolean LIZJ();

        int LJ(String str);

        int getState();

        boolean isLoading();

        boolean isPaused();

        boolean isPlaying();
    }

    void clearMidRollAd();

    void configCropParams(boolean z, Bundle bundle);

    void configGaussianParams(Bundle bundle);

    void configLayoutParams(int i, Bundle bundle);

    <T> T execCommand(PlayerCommand<T> playerCommand);

    <T> T execCommand(String str, PlayerCommand<T> playerCommand);

    IConfigSetter getConfigSetter();

    C20084113bQ getFirstFrameTimePeriod(String str);

    InterfaceC1310080k5T getLegacy();

    OnUIPlayListener getOnUIPlayListener();

    C20097913de getOutSyncInfo(String str);

    IPlayState getPlayState();

    C20091113cY getPrepareTimeInfo(String str);

    IVideoInfoProvider getVideoInfoProvider();

    int getWaterLevelOfStartPlaying(PlayerConfig.Type type, boolean z, boolean z2, boolean z3);

    boolean hasReleased();

    boolean isEnableTextureRender();

    void pause();

    void pause(boolean z);

    void playAdWithInitialStart(int i);

    void prepare(C13ZS c13zs);

    void prepare(InterfaceC20106313f0 interfaceC20106313f0);

    void prepare(PlayRequest playRequest);

    void prepare(PrepareData prepareData);

    void prepareMidRoll(PlayRequest playRequest);

    void prepareNext(C13ZS c13zs);

    void prepareNext(InterfaceC20106313f0 interfaceC20106313f0);

    void prepareNext(PlayRequest playRequest);

    void prepareNext(PrepareData prepareData);

    void release();

    void releaseCurrentPlayerManually();

    void reset();

    void resetAcceleratePlaySession();

    void resume();

    void seek(float f);

    void setAdOnUIPlayListener(OnUIPlayListener onUIPlayListener);

    void setAudioProcessorListener(InterfaceC20065613Wh interfaceC20065613Wh);

    void setEffectInfo(EffectInfo effectInfo);

    void setEnableTextureRender(boolean z);

    void setLoop(boolean z);

    void setMidRollSurface(Surface surface);

    void setMidRollSurface(Surface surface, boolean z);

    void setMonitor(IMonitor iMonitor);

    void setOnSurfaceSwitchListener(InterfaceC20097713dc interfaceC20097713dc);

    void setOnUIPlayListener(OnUIPlayListener onUIPlayListener);

    void setRadioModeEnable(boolean z);

    void setSpeed(float f);

    void setSurface(Surface surface);

    void setSurface(Surface surface, boolean z);

    void simSeek(float f);

    void sleep();

    void stop();

    public interface IVideoInfoProvider {
        IResolution[] LIZ();

        void LIZIZ(int i);

        float LIZJ();

        boolean LIZLLL();

        Callable<C1399070mP0> LJ(float f);

        void LJFF();

        ManualResolution LJI();

        ManualResolution[] LJII();

        IPlayer.VideoInfo LJIIIIZZ(String str);

        float LJIIIZ(int i, String str);

        Bitmap LJIIJ(float f);

        int LJIIJJI(String str);

        int LJIIL();

        boolean LJIILIIL(String str);

        float LJIILJJIL();

        int LJIILL();

        int LJIILLIIL();

        PrepareData LJIIZILJ();

        IVideoThumbInfo LJIJ();

        float LJIJI();

        String LJIJJ(String str);

        String LJIJJLI(String str);

        int LJIL();

        int LJJ(String str);

        String LJJI(String str);

        SimVideoUrlModel LJJIFFI(String str);

        PrepareData LJJII();

        SimVideoUrlModel LJJIII();

        int LJJIIJ(String str);

        int LJJIIJZLJL(PlayerConfig.Type type, boolean z, boolean z2);

        String LJJIIZ();

        int LJJIIZI();

        int LJJIJ(String str);

        PrepareData LJJIJIIJI();

        Object LJJIJIIJIL(String str, PlayerCommand.Getter getter);

        float LJJIJIL(String str);

        int LJJIJL(String str);

        float LJJIJLIJ(String str);

        C20084113bQ LJJIL(String str);

        int LJJIZ(String str);

        <T> T execCommand(PlayerCommand<T> playerCommand);

        float getBitrate();

        long getCurrentPosition();

        long getCurrentPosition(String str);

        IResolution getCurrentResolution();

        long getDuration();

        long getDuration(String str);

        String getFileFormat();

        int getHeight();

        OnUIPlayListener getOnUIPlayListener();

        PlayerConfig.Type getPlayerType();

        String getPlayerVersion();

        C20091113cY getPrepareTimeInfo(String str);

        float getSpeed();

        IPlayer.VideoInfo getVideoInfo();

        int getWatchedDuration();

        int getWidth();

        boolean isMute();

        void startSamplePlayProgress();

        void stopSamplePlayProgress();

        /* renamed from: com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static float $default$getInfo(IVideoInfoProvider iVideoInfoProvider, String str, int i) {
                return -1.0f;
            }

            public static Bitmap $default$getProgressThumb(IVideoInfoProvider iVideoInfoProvider, float f) {
                return null;
            }
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$clearMidRollAd(ISimPlayer iSimPlayer) {
        }

        public static void $default$configCropParams(ISimPlayer iSimPlayer, boolean z, Bundle bundle) {
        }

        public static void $default$configGaussianParams(ISimPlayer iSimPlayer, Bundle bundle) {
        }

        public static void $default$configLayoutParams(ISimPlayer iSimPlayer, int i, Bundle bundle) {
        }

        public static void $default$resetAcceleratePlaySession(ISimPlayer iSimPlayer) {
        }

        public static void $default$setAudioProcessorListener(ISimPlayer iSimPlayer, InterfaceC20065613Wh interfaceC20065613Wh) {
        }

        public static void $default$setOnSurfaceSwitchListener(ISimPlayer iSimPlayer, InterfaceC20097713dc interfaceC20097713dc) {
        }
    }
}
