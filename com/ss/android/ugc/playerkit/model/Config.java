package com.ss.android.ugc.playerkit.model;

import X.InterfaceC20089313cG;
import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.config.DefaultGlobalConfig;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PlayerGlobalConfig;

/* loaded from: classes36.dex */
public class Config implements PlayerGlobalConfig {
    public static Config instance = new Config();
    public PlayerGlobalConfig config;
    public PlayerGlobalConfig mDefaultConfig = new DefaultGlobalConfig();

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final /* synthetic */ boolean isDebug() {
        return PlayerGlobalConfig.CC.$default$isDebug(this);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final /* synthetic */ boolean isPrepareAhead() {
        return PlayerGlobalConfig.CC.$default$isPrepareAhead(this);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final /* synthetic */ void setForceHttps(boolean z) {
        PlayerGlobalConfig.CC.$default$setForceHttps(this, z);
    }

    public static Config getInstance() {
        return instance;
    }

    private void tryInitInjectConfig() {
        if (this.config == null) {
            this.config = (PlayerGlobalConfig) InjectedConfigManager.getConfig(PlayerGlobalConfig.class);
        }
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public Context context() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.context();
        }
        return this.mDefaultConfig.context();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean forceHttps() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.forceHttps();
        }
        return this.mDefaultConfig.forceHttps();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean getAutoAudioFocus() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.getAutoAudioFocus();
        }
        return this.mDefaultConfig.getAutoAudioFocus();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public double getBitrateModelThreshold() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.getBitrateModelThreshold();
        }
        return this.mDefaultConfig.getBitrateModelThreshold();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public int getBitrateSelectMode() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.getBitrateSelectMode();
        }
        return this.mDefaultConfig.getBitrateSelectMode();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public int getPlayerBackgroundSleepStrategy() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.getPlayerBackgroundSleepStrategy();
        }
        return this.mDefaultConfig.getPlayerBackgroundSleepStrategy();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public int getPlayerFramesWait() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.getPlayerFramesWait();
        }
        return this.mDefaultConfig.getPlayerFramesWait();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public PlayerConfig.Type getPlayerType() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.getPlayerType();
        }
        return this.mDefaultConfig.getPlayerType();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public String getPredictLabelResult() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.getPredictLabelResult();
        }
        return this.mDefaultConfig.getPredictLabelResult();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public int getPreloadType() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.getPreloadType();
        }
        return this.mDefaultConfig.getPreloadType();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public int getRenderType() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.getRenderType();
        }
        return this.mDefaultConfig.getRenderType();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isAsyncInit() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.isAsyncInit();
        }
        return this.mDefaultConfig.isAsyncInit();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isCallbackCompletionFix() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.isCallbackCompletionFix();
        }
        return this.mDefaultConfig.isCallbackCompletionFix();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isDynamicBitrateEnable() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.isDynamicBitrateEnable();
        }
        return this.mDefaultConfig.isDynamicBitrateEnable();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isEnableBytevc1() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.isEnableBytevc1();
        }
        return this.mDefaultConfig.isEnableBytevc1();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isEnableBytevc1BlackList() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.isEnableBytevc1BlackList();
        }
        return this.mDefaultConfig.isEnableBytevc1BlackList();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isEnablePlayerLogV2() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.isEnablePlayerLogV2();
        }
        return this.mDefaultConfig.isEnablePlayerLogV2();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isEnableSurfaceLifeCycleNotification() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.isEnableSurfaceLifeCycleNotification();
        }
        return this.mDefaultConfig.isEnableSurfaceLifeCycleNotification();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isMultiPlayer() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.isMultiPlayer();
        }
        return this.mDefaultConfig.isMultiPlayer();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isPowerModeHandlerEnable() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.isPowerModeHandlerEnable();
        }
        return this.mDefaultConfig.isPowerModeHandlerEnable();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isPrerenderSurfaceSlowSetFix() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.isPrerenderSurfaceSlowSetFix();
        }
        return this.mDefaultConfig.isPrerenderSurfaceSlowSetFix();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isUseSurfaceControl() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            if (playerGlobalConfig.isUseSurfaceControl() && Build.VERSION.SDK_INT >= 29) {
                return true;
            }
            return false;
        }
        return this.mDefaultConfig.isUseSurfaceControl();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isUseSurfaceView() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.isUseSurfaceView();
        }
        return this.mDefaultConfig.isUseSurfaceView();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isUseVideoTextureRenderer() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.isUseVideoTextureRenderer();
        }
        return this.mDefaultConfig.isUseVideoTextureRenderer();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public InterfaceC20089313cG prepareConfig() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.prepareConfig();
        }
        return this.mDefaultConfig.prepareConfig();
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean shouldForceToKeepSurfaceBelowKITKAT() {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.shouldForceToKeepSurfaceBelowKITKAT();
        }
        return this.mDefaultConfig.shouldForceToKeepSurfaceBelowKITKAT();
    }

    public void setConfig(PlayerGlobalConfig playerGlobalConfig) {
        this.config = playerGlobalConfig;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public void setAutoAudioFocus(boolean z) {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            playerGlobalConfig.setAutoAudioFocus(z);
        }
        this.mDefaultConfig.setAutoAudioFocus(z);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public boolean isLongVideo(String str) {
        tryInitInjectConfig();
        PlayerGlobalConfig playerGlobalConfig = this.config;
        if (playerGlobalConfig != null) {
            return playerGlobalConfig.isLongVideo(str);
        }
        return this.mDefaultConfig.isLongVideo(str);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public EffectInfo getVideoEffectInfo(String str) {
        tryInitInjectConfig();
        try {
            PlayerGlobalConfig playerGlobalConfig = this.config;
            if (playerGlobalConfig != null) {
                return playerGlobalConfig.getVideoEffectInfo(str);
            }
            return this.mDefaultConfig.getVideoEffectInfo(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.mo.Config", "getVideoEffectInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
