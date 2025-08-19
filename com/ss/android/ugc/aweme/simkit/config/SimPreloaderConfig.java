package com.ss.android.ugc.aweme.simkit.config;

import X.C13O2;
import X.InterfaceC20047513Pi;
import X.InterfaceC454720Hlb;
import X.InterfaceC702602hx;
import com.ss.android.ugc.aweme.player.sdk.api.IPortraitService;
import com.ss.android.ugc.aweme.player.sdk.api.ISensitiveSceneTransmitter;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig;
import java.util.Map;

/* loaded from: classes36.dex */
public abstract class SimPreloaderConfig implements IVideoPreloadConfig {
    public InterfaceC20047513Pi doCreateVideoUrlProcessor() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ boolean enableLoadMorePreload() {
        return IVideoPreloadConfig.CC.$default$enableLoadMorePreload(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ boolean enableSurfaceView(String str) {
        return IVideoPreloadConfig.CC.$default$enableSurfaceView(this, str);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ boolean forbidBypassCookie() {
        return IVideoPreloadConfig.CC.$default$forbidBypassCookie(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ int getBitrateQuality() {
        return IVideoPreloadConfig.CC.$default$getBitrateQuality(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ int getNetworkRttMs() {
        return IVideoPreloadConfig.CC.$default$getNetworkRttMs(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ int getNetworkType() {
        return IVideoPreloadConfig.CC.$default$getNetworkType(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ IPortraitService getPortraitService() {
        return IVideoPreloadConfig.CC.$default$getPortraitService(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ InterfaceC702602hx getPreloadStrategy() {
        return IVideoPreloadConfig.CC.$default$getPreloadStrategy(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ InterfaceC454720Hlb getQOSSpeedUpService() {
        return IVideoPreloadConfig.CC.$default$getQOSSpeedUpService(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ Map getRequestHeader(String str) {
        return IVideoPreloadConfig.CC.$default$getRequestHeader(this, str);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ ISensitiveSceneTransmitter getSensitiveSceneTransmitter() {
        return IVideoPreloadConfig.CC.$default$getSensitiveSceneTransmitter(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ boolean isPlayerPreferchCaption() {
        return IVideoPreloadConfig.CC.$default$isPlayerPreferchCaption(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ boolean isPlayerPreferchTtsAudio() {
        return IVideoPreloadConfig.CC.$default$isPlayerPreferchTtsAudio(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ boolean isUseLastNetworkSpeed() {
        return IVideoPreloadConfig.CC.$default$isUseLastNetworkSpeed(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ float playerPreferchCaptionSize() {
        return IVideoPreloadConfig.CC.$default$playerPreferchCaptionSize(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ float playerPreferchTtsAudioSize() {
        return IVideoPreloadConfig.CC.$default$playerPreferchTtsAudioSize(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ String preloadConfigJsonInScene() {
        return IVideoPreloadConfig.CC.$default$preloadConfigJsonInScene(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ boolean strategyCenterEnabled() {
        return IVideoPreloadConfig.CC.$default$strategyCenterEnabled(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public /* synthetic */ boolean useSyncPreloadStyle() {
        return IVideoPreloadConfig.CC.$default$useSyncPreloadStyle(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public final InterfaceC20047513Pi createVideoUrlProcessor() {
        InterfaceC20047513Pi interfaceC20047513PiDoCreateVideoUrlProcessor = doCreateVideoUrlProcessor();
        if (interfaceC20047513PiDoCreateVideoUrlProcessor == null) {
            return new C13O2();
        }
        return interfaceC20047513PiDoCreateVideoUrlProcessor;
    }
}
