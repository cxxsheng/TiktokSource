package com.ss.android.ugc.playerkit.config;

import X.InterfaceC20089313cG;
import android.content.Context;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PlayerGlobalConfig;

/* loaded from: classes36.dex */
public class DefaultGlobalConfig implements PlayerGlobalConfig {
    public static Context LIZ;

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final boolean forceHttps() {
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final /* synthetic */ boolean getAutoAudioFocus() {
        return PlayerGlobalConfig.CC.$default$getAutoAudioFocus(this);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final double getBitrateModelThreshold() {
        return -1.0d;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final int getBitrateSelectMode() {
        return 0;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final int getPlayerBackgroundSleepStrategy() {
        return 0;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final int getPlayerFramesWait() {
        return 1;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final /* synthetic */ String getPredictLabelResult() {
        return PlayerGlobalConfig.CC.$default$getPredictLabelResult(this);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public int getPreloadType() {
        return 2;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final int getRenderType() {
        return 0;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final /* synthetic */ EffectInfo getVideoEffectInfo(String str) {
        return PlayerGlobalConfig.CC.$default$getVideoEffectInfo(this, str);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final boolean isAsyncInit() {
        return true;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final /* synthetic */ boolean isCallbackCompletionFix() {
        return PlayerGlobalConfig.CC.$default$isCallbackCompletionFix(this);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final /* synthetic */ boolean isDebug() {
        return PlayerGlobalConfig.CC.$default$isDebug(this);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final boolean isDynamicBitrateEnable() {
        return true;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final boolean isEnableBytevc1() {
        return true;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final boolean isEnableBytevc1BlackList() {
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final boolean isEnablePlayerLogV2() {
        return true;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final /* synthetic */ boolean isEnableSurfaceLifeCycleNotification() {
        return PlayerGlobalConfig.CC.$default$isEnableSurfaceLifeCycleNotification(this);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final /* synthetic */ boolean isLongVideo(String str) {
        return PlayerGlobalConfig.CC.$default$isLongVideo(this, str);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final boolean isMultiPlayer() {
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final /* synthetic */ boolean isPowerModeHandlerEnable() {
        return PlayerGlobalConfig.CC.$default$isPowerModeHandlerEnable(this);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final /* synthetic */ boolean isPrepareAhead() {
        return PlayerGlobalConfig.CC.$default$isPrepareAhead(this);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final boolean isPrerenderSurfaceSlowSetFix() {
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final boolean isUseSurfaceControl() {
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final boolean isUseSurfaceView() {
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final boolean isUseVideoTextureRenderer() {
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final /* synthetic */ void setAutoAudioFocus(boolean z) {
        PlayerGlobalConfig.CC.$default$setAutoAudioFocus(this, z);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final /* synthetic */ void setForceHttps(boolean z) {
        PlayerGlobalConfig.CC.$default$setForceHttps(this, z);
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final boolean shouldForceToKeepSurfaceBelowKITKAT() {
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final Context context() {
        return LIZ;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final PlayerConfig.Type getPlayerType() {
        return PlayerConfig.Type.TT;
    }

    @Override // com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
    public final InterfaceC20089313cG prepareConfig() {
        return new InterfaceC20089313cG() { // from class: X.13bx
            @Override // X.InterfaceC20089313cG
            public final String getFirstFrameKey() {
                return "first_frame_time";
            }

            @Override // X.InterfaceC20089313cG
            public final String getPrepareKey() {
                return "prepare_time";
            }

            @Override // X.InterfaceC20089313cG
            public final /* synthetic */ boolean isConfigEquals(InterfaceC20089313cG interfaceC20089313cG) {
                return C20084313bS.LIZ(this, interfaceC20089313cG);
            }

            @Override // X.InterfaceC20089313cG
            public final boolean isLoop() {
                return true;
            }

            @Override // X.InterfaceC20089313cG
            public final boolean isPlayLoop() {
                return true;
            }
        };
    }
}
