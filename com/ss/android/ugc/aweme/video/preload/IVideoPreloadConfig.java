package com.ss.android.ugc.aweme.video.preload;

import X.C13OG;
import X.C13OM;
import X.C13RT;
import X.C13UY;
import X.C13V6;
import X.C13V7;
import X.InterfaceC20047513Pi;
import X.InterfaceC20052013Rb;
import X.InterfaceC20052513Rg;
import X.InterfaceC20054113Rw;
import X.InterfaceC20060113Ue;
import X.InterfaceC20062213Uz;
import X.InterfaceC454720Hlb;
import X.InterfaceC702602hx;
import com.ss.android.ugc.aweme.player.sdk.api.INetClient;
import com.ss.android.ugc.aweme.player.sdk.api.IPortraitService;
import com.ss.android.ugc.aweme.player.sdk.api.ISensitiveSceneTransmitter;
import com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes36.dex */
public interface IVideoPreloadConfig {
    boolean canPreload();

    InterfaceC20047513Pi createVideoUrlProcessor();

    boolean enableLoadMorePreload();

    boolean enableSurfaceView(String str);

    boolean forbidBypassCookie();

    InterfaceC20052013Rb getAppLog();

    int getBitrateQuality();

    InterfaceC20062213Uz getCacheHelper();

    IPreloaderExperiment getExperiment();

    C13UY getMLServiceSpeedModel();

    C13V6 getMusicService();

    INetClient getNetClient();

    int getNetworkRttMs();

    int getNetworkType();

    InterfaceC20060113Ue getPlayerCommonParamManager();

    InterfaceC20054113Rw getPlayerEventReportService();

    IPortraitService getPortraitService();

    InterfaceC702602hx getPreloadStrategy();

    C13OG getProperBitrateForDash(SimVideoUrlModel simVideoUrlModel, C13OM c13om, boolean z, int i);

    InterfaceC454720Hlb getQOSSpeedUpService();

    Map<String, String> getRequestHeader(String str);

    ISensitiveSceneTransmitter getSensitiveSceneTransmitter();

    C13RT getSpeedManager();

    C13V7 getStorageManager();

    InterfaceC20052513Rg getVideoCachePlugin();

    boolean isDashABREnabled();

    boolean isPlayerPreferchCaption();

    boolean isPlayerPreferchTtsAudio();

    boolean isPreloadV3Enabled();

    boolean isUseLastNetworkSpeed();

    float playerPreferchCaptionSize();

    float playerPreferchTtsAudioSize();

    String preloadConfigJsonInScene();

    boolean strategyCenterEnabled();

    boolean useSyncPreloadStyle();

    /* renamed from: com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static InterfaceC20047513Pi $default$createVideoUrlProcessor(IVideoPreloadConfig iVideoPreloadConfig) {
            return null;
        }

        public static boolean $default$enableLoadMorePreload(IVideoPreloadConfig iVideoPreloadConfig) {
            return false;
        }

        public static boolean $default$enableSurfaceView(IVideoPreloadConfig iVideoPreloadConfig, String str) {
            return false;
        }

        public static boolean $default$forbidBypassCookie(IVideoPreloadConfig iVideoPreloadConfig) {
            return true;
        }

        public static int $default$getBitrateQuality(IVideoPreloadConfig iVideoPreloadConfig) {
            return 1;
        }

        public static int $default$getNetworkRttMs(IVideoPreloadConfig iVideoPreloadConfig) {
            return -1;
        }

        public static int $default$getNetworkType(IVideoPreloadConfig iVideoPreloadConfig) {
            return -1;
        }

        public static IPortraitService $default$getPortraitService(IVideoPreloadConfig iVideoPreloadConfig) {
            return null;
        }

        public static ISensitiveSceneTransmitter $default$getSensitiveSceneTransmitter(IVideoPreloadConfig iVideoPreloadConfig) {
            return null;
        }

        public static boolean $default$isPlayerPreferchCaption(IVideoPreloadConfig iVideoPreloadConfig) {
            return false;
        }

        public static boolean $default$isPlayerPreferchTtsAudio(IVideoPreloadConfig iVideoPreloadConfig) {
            return false;
        }

        public static boolean $default$isUseLastNetworkSpeed(IVideoPreloadConfig iVideoPreloadConfig) {
            return true;
        }

        public static float $default$playerPreferchCaptionSize(IVideoPreloadConfig iVideoPreloadConfig) {
            return 0.0f;
        }

        public static float $default$playerPreferchTtsAudioSize(IVideoPreloadConfig iVideoPreloadConfig) {
            return 0.0f;
        }

        public static String $default$preloadConfigJsonInScene(IVideoPreloadConfig iVideoPreloadConfig) {
            return null;
        }

        public static boolean $default$strategyCenterEnabled(IVideoPreloadConfig iVideoPreloadConfig) {
            return false;
        }

        public static boolean $default$useSyncPreloadStyle(IVideoPreloadConfig iVideoPreloadConfig) {
            return false;
        }

        public static InterfaceC702602hx $default$getPreloadStrategy(final IVideoPreloadConfig iVideoPreloadConfig) {
            return new InterfaceC702602hx() { // from class: X.02hw
                @Override // X.InterfaceC702602hx
                public final /* synthetic */ int LIZ(int i, long j, long j2) {
                    return C702302hu.LIZ(j, j2, i);
                }

                @Override // X.InterfaceC702602hx
                public final List LIZIZ() {
                    return C702302hu.LIZIZ();
                }
            };
        }

        public static InterfaceC454720Hlb $default$getQOSSpeedUpService(final IVideoPreloadConfig iVideoPreloadConfig) {
            return new InterfaceC454720Hlb() { // from class: X.13WH
            };
        }

        public static Map $default$getRequestHeader(IVideoPreloadConfig iVideoPreloadConfig, String str) {
            return new HashMap();
        }
    }
}
