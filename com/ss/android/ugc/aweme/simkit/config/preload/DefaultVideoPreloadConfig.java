package com.ss.android.ugc.aweme.simkit.config.preload;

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
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig;
import com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class DefaultVideoPreloadConfig implements IVideoPreloadConfig {
    public final IPreloaderExperiment LIZ;

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final boolean canPreload() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final /* synthetic */ InterfaceC20047513Pi createVideoUrlProcessor() {
        return IVideoPreloadConfig.CC.$default$createVideoUrlProcessor(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final /* synthetic */ boolean enableLoadMorePreload() {
        return IVideoPreloadConfig.CC.$default$enableLoadMorePreload(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final /* synthetic */ boolean enableSurfaceView(String str) {
        return IVideoPreloadConfig.CC.$default$enableSurfaceView(this, str);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final /* synthetic */ boolean forbidBypassCookie() {
        return IVideoPreloadConfig.CC.$default$forbidBypassCookie(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final InterfaceC20052013Rb getAppLog() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final int getBitrateQuality() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final INetClient getNetClient() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final /* synthetic */ int getNetworkRttMs() {
        return IVideoPreloadConfig.CC.$default$getNetworkRttMs(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final /* synthetic */ int getNetworkType() {
        return IVideoPreloadConfig.CC.$default$getNetworkType(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final /* synthetic */ IPortraitService getPortraitService() {
        return IVideoPreloadConfig.CC.$default$getPortraitService(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final C13OG getProperBitrateForDash(SimVideoUrlModel simVideoUrlModel, C13OM c13om, boolean z, int i) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final /* synthetic */ InterfaceC454720Hlb getQOSSpeedUpService() {
        return IVideoPreloadConfig.CC.$default$getQOSSpeedUpService(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final /* synthetic */ Map getRequestHeader(String str) {
        return IVideoPreloadConfig.CC.$default$getRequestHeader(this, str);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final ISensitiveSceneTransmitter getSensitiveSceneTransmitter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final InterfaceC20052513Rg getVideoCachePlugin() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final boolean isDashABREnabled() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final boolean isPlayerPreferchCaption() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final boolean isPlayerPreferchTtsAudio() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final boolean isPreloadV3Enabled() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final boolean isUseLastNetworkSpeed() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final float playerPreferchCaptionSize() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final float playerPreferchTtsAudioSize() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final /* synthetic */ String preloadConfigJsonInScene() {
        return IVideoPreloadConfig.CC.$default$preloadConfigJsonInScene(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final /* synthetic */ boolean strategyCenterEnabled() {
        return IVideoPreloadConfig.CC.$default$strategyCenterEnabled(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final /* synthetic */ boolean useSyncPreloadStyle() {
        return IVideoPreloadConfig.CC.$default$useSyncPreloadStyle(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final IPreloaderExperiment getExperiment() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final InterfaceC20062213Uz getCacheHelper() {
        return new InterfaceC20062213Uz() { // from class: X.13WJ
            @Override // X.InterfaceC20062213Uz
            public final boolean LIZ(String str) {
                return false;
            }

            @Override // X.InterfaceC20062213Uz
            public final String LIZIZ(String str) {
                return null;
            }

            @Override // X.InterfaceC20062213Uz
            public final boolean isEnabled() {
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final C13UY getMLServiceSpeedModel() {
        return new C13UY() { // from class: X.13WE
            @Override // X.C13UY
            public final Integer getRefreshInterval() {
                return Integer.valueOf(LivePhotoEditExperiments.DEFAULT);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final C13V6 getMusicService() {
        return new C13V6() { // from class: X.13WK
            @Override // X.C13V6
            public final int LJI() {
                return 0;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final InterfaceC20060113Ue getPlayerCommonParamManager() {
        return new InterfaceC20060113Ue() { // from class: X.13WG
            @Override // X.InterfaceC20060113Ue
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC20060113Ue
            public final JSONObject LIZIZ(JSONObject jSONObject) {
                return jSONObject;
            }

            @Override // X.InterfaceC20060113Ue
            public final boolean LIZJ() {
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final InterfaceC20054113Rw getPlayerEventReportService() {
        return new InterfaceC20054113Rw() { // from class: X.13WF
            @Override // X.InterfaceC20054113Rw
            public final void LIZ(String str, String str2) {
            }

            @Override // X.InterfaceC20054113Rw
            public final void LIZIZ(String str, VideoInfo videoInfo) {
            }

            @Override // X.InterfaceC20054113Rw
            public final void LIZJ(String str, C20117813gr c20117813gr) {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final InterfaceC702602hx getPreloadStrategy() {
        return new InterfaceC702602hx() { // from class: X.02hv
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

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final C13RT getSpeedManager() {
        return new C13RT() { // from class: X.13Ca
            @Override // X.C13RT
            public final void LIZIZ() {
            }

            @Override // X.C13RT
            public final void LIZ() {
                C01VX.LIZ().getSpeedCalculator().LIZ();
            }

            @Override // X.C13RT
            public final int LIZJ() {
                return C01VX.LIZ().getSpeedCalculator().LJ();
            }

            @Override // X.C13RT
            public final void calculateSpeed() {
                C01VX.LIZ().getSpeedCalculator().getSpeedInBitPerSec();
            }

            @Override // X.C13RT
            public final int getAverageSpeedInKBps() {
                return C01VX.LIZ().getSpeedCalculator().getSpeedInKBps();
            }

            @Override // X.C13RT
            public final void LIZLLL(int i) {
                C01VX.LIZ().getSpeedCalculator().LIZIZ(i);
            }

            @Override // X.C13RT
            public final void setSpeedQueueSize(int i) {
                C01VX.LIZ().getSpeedCalculator().setSpeedQueueSize(i);
            }

            @Override // X.C13RT
            public final void monitorVideoSpeed(double d, double d2, long j) {
                C01VX.LIZ().getSpeedCalculator().LJFF(new C13CL(d2 * 8.0d, j));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final C13V7 getStorageManager() {
        return new C13V7() { // from class: X.13WI
            @Override // X.C13V7
            public final void LIZ() {
            }
        };
    }

    public DefaultVideoPreloadConfig(IPreloaderExperiment iPreloaderExperiment) {
        this.LIZ = iPreloaderExperiment;
    }
}
