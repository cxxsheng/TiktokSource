package com.ss.android.ugc.aweme.simkit.config;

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
import android.content.Context;
import com.ss.android.ugc.aweme.player.sdk.api.INetClient;
import com.ss.android.ugc.aweme.player.sdk.api.IPortraitService;
import com.ss.android.ugc.aweme.player.sdk.api.ISensitiveSceneTransmitter;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig;
import com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SimPreloaderConfigWrapper extends SimPreloaderConfig {
    public static final /* synthetic */ int LIZIZ = 0;
    public final IVideoPreloadConfig LIZ;

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final boolean canPreload() {
        return this.LIZ.canPreload();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final InterfaceC20062213Uz getCacheHelper() {
        return this.LIZ.getCacheHelper();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final IPreloaderExperiment getExperiment() {
        return this.LIZ.getExperiment();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final C13UY getMLServiceSpeedModel() {
        return this.LIZ.getMLServiceSpeedModel();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final C13V6 getMusicService() {
        return this.LIZ.getMusicService();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final InterfaceC20060113Ue getPlayerCommonParamManager() {
        return this.LIZ.getPlayerCommonParamManager();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final InterfaceC20054113Rw getPlayerEventReportService() {
        return this.LIZ.getPlayerEventReportService();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final C13OG getProperBitrateForDash(SimVideoUrlModel simVideoUrlModel, C13OM c13om, boolean z, int i) {
        return this.LIZ.getProperBitrateForDash(simVideoUrlModel, c13om, z, i);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final C13RT getSpeedManager() {
        return this.LIZ.getSpeedManager();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final C13V7 getStorageManager() {
        return this.LIZ.getStorageManager();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final boolean isDashABREnabled() {
        return this.LIZ.isDashABREnabled();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final boolean isPreloadV3Enabled() {
        return this.LIZ.isPreloadV3Enabled();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig
    public final InterfaceC20047513Pi doCreateVideoUrlProcessor() {
        return this.LIZ.createVideoUrlProcessor();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final boolean enableLoadMorePreload() {
        return this.LIZ.enableLoadMorePreload();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final boolean forbidBypassCookie() {
        return this.LIZ.forbidBypassCookie();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final int getBitrateQuality() {
        return this.LIZ.getBitrateQuality();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final int getNetworkRttMs() {
        return this.LIZ.getNetworkRttMs();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final int getNetworkType() {
        return this.LIZ.getNetworkType();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final IPortraitService getPortraitService() {
        return this.LIZ.getPortraitService();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final ISensitiveSceneTransmitter getSensitiveSceneTransmitter() {
        return this.LIZ.getSensitiveSceneTransmitter();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final boolean isPlayerPreferchCaption() {
        return this.LIZ.isPlayerPreferchCaption();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final boolean isPlayerPreferchTtsAudio() {
        return this.LIZ.isPlayerPreferchTtsAudio();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final boolean isUseLastNetworkSpeed() {
        return this.LIZ.isUseLastNetworkSpeed();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final float playerPreferchCaptionSize() {
        return this.LIZ.playerPreferchCaptionSize();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final float playerPreferchTtsAudioSize() {
        return this.LIZ.playerPreferchTtsAudioSize();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final String preloadConfigJsonInScene() {
        return this.LIZ.preloadConfigJsonInScene();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final boolean strategyCenterEnabled() {
        return this.LIZ.strategyCenterEnabled();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final boolean useSyncPreloadStyle() {
        return this.LIZ.useSyncPreloadStyle();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final InterfaceC20052013Rb getAppLog() {
        InterfaceC20052013Rb appLog = this.LIZ.getAppLog();
        if (appLog == null) {
            return new InterfaceC20052013Rb() { // from class: X.13UM
                @Override // X.InterfaceC20052013Rb
                public final String getCurrentSessionId() {
                    return "";
                }

                @Override // X.InterfaceC20052013Rb
                public final String getServerDeviceId() {
                    return "";
                }

                @Override // X.InterfaceC20052013Rb
                public final void recordMiscLog(Context context, String str, JSONObject jSONObject) {
                }
            };
        }
        return appLog;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final INetClient getNetClient() {
        INetClient netClient = this.LIZ.getNetClient();
        if (netClient == null) {
            return new INetClient() { // from class: X.13UL
                @Override // com.ss.android.ugc.aweme.player.sdk.api.INetClient
                public final void LIZ(String str, Map<String, String> map, C13US c13us) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.INetClient
                public final void LIZIZ(String str, C13US c13us) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.INetClient
                public final /* synthetic */ void LIZJ() {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.INetClient
                public final void LIZLLL(String str, Map<String, String> map, JSONObject jSONObject, int i, C13US c13us) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.INetClient
                public final void cancel() {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.INetClient
                public final /* synthetic */ String getBackupDomain(String str) {
                    return "";
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.INetClient
                public final Map<String, String> getRequestHeader(String str) {
                    return new LinkedHashMap();
                }
            };
        }
        return netClient;
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final InterfaceC702602hx getPreloadStrategy() {
        InterfaceC702602hx preloadStrategy = this.LIZ.getPreloadStrategy();
        Intrinsics.checkNotNullExpressionValue(preloadStrategy, "getPreloadStrategy(...)");
        return preloadStrategy;
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final InterfaceC454720Hlb getQOSSpeedUpService() {
        InterfaceC454720Hlb qOSSpeedUpService = this.LIZ.getQOSSpeedUpService();
        Intrinsics.checkNotNullExpressionValue(qOSSpeedUpService, "getQOSSpeedUpService(...)");
        return qOSSpeedUpService;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final InterfaceC20052513Rg getVideoCachePlugin() {
        InterfaceC20052513Rg videoCachePlugin = this.LIZ.getVideoCachePlugin();
        if (videoCachePlugin == null) {
            return new InterfaceC20052513Rg() { // from class: X.13UN
                @Override // X.InterfaceC20052513Rg
                public final boolean LIZ(String str) {
                    return false;
                }

                @Override // X.InterfaceC20052513Rg
                public final boolean LIZIZ() {
                    return false;
                }
            };
        }
        return videoCachePlugin;
    }

    public SimPreloaderConfigWrapper(IVideoPreloadConfig iVideoPreloadConfig) {
        this.LIZ = iVideoPreloadConfig;
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final boolean enableSurfaceView(String str) {
        return this.LIZ.enableSurfaceView(str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final Map<String, String> getRequestHeader(String str) {
        return this.LIZ.getRequestHeader(str);
    }
}
