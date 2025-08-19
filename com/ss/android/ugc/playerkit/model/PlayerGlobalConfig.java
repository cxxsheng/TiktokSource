package com.ss.android.ugc.playerkit.model;

import X.InterfaceC20089313cG;
import android.content.Context;
import com.ss.android.ugc.playerkit.model.PlayerConfig;

/* loaded from: classes36.dex */
public interface PlayerGlobalConfig {

    /* renamed from: com.ss.android.ugc.playerkit.model.PlayerGlobalConfig$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$getAutoAudioFocus(PlayerGlobalConfig playerGlobalConfig) {
            return true;
        }

        public static int $default$getBitrateSelectMode(PlayerGlobalConfig playerGlobalConfig) {
            return 0;
        }

        public static int $default$getPlayerBackgroundSleepStrategy(PlayerGlobalConfig playerGlobalConfig) {
            return 0;
        }

        public static String $default$getPredictLabelResult(PlayerGlobalConfig playerGlobalConfig) {
            return null;
        }

        public static EffectInfo $default$getVideoEffectInfo(PlayerGlobalConfig playerGlobalConfig, String str) {
            return null;
        }

        public static boolean $default$isCallbackCompletionFix(PlayerGlobalConfig playerGlobalConfig) {
            return false;
        }

        public static boolean $default$isDebug(PlayerGlobalConfig playerGlobalConfig) {
            return false;
        }

        public static boolean $default$isEnableSurfaceLifeCycleNotification(PlayerGlobalConfig playerGlobalConfig) {
            return false;
        }

        public static boolean $default$isLongVideo(PlayerGlobalConfig playerGlobalConfig, String str) {
            return false;
        }

        public static boolean $default$isPowerModeHandlerEnable(PlayerGlobalConfig playerGlobalConfig) {
            return false;
        }

        public static boolean $default$isPrepareAhead(PlayerGlobalConfig playerGlobalConfig) {
            return false;
        }

        public static boolean $default$isPrerenderSurfaceSlowSetFix(PlayerGlobalConfig playerGlobalConfig) {
            return false;
        }

        public static void $default$setAutoAudioFocus(PlayerGlobalConfig playerGlobalConfig, boolean z) {
        }

        public static void $default$setForceHttps(PlayerGlobalConfig playerGlobalConfig, boolean z) {
        }
    }

    Context context();

    boolean forceHttps();

    boolean getAutoAudioFocus();

    double getBitrateModelThreshold();

    int getBitrateSelectMode();

    int getPlayerBackgroundSleepStrategy();

    int getPlayerFramesWait();

    PlayerConfig.Type getPlayerType();

    String getPredictLabelResult();

    int getPreloadType();

    int getRenderType();

    EffectInfo getVideoEffectInfo(String str);

    boolean isAsyncInit();

    boolean isCallbackCompletionFix();

    boolean isDebug();

    boolean isDynamicBitrateEnable();

    boolean isEnableBytevc1();

    boolean isEnableBytevc1BlackList();

    boolean isEnablePlayerLogV2();

    boolean isEnableSurfaceLifeCycleNotification();

    boolean isLongVideo(String str);

    boolean isMultiPlayer();

    boolean isPowerModeHandlerEnable();

    boolean isPrepareAhead();

    boolean isPrerenderSurfaceSlowSetFix();

    boolean isUseSurfaceControl();

    boolean isUseSurfaceView();

    boolean isUseVideoTextureRenderer();

    InterfaceC20089313cG prepareConfig();

    void setAutoAudioFocus(boolean z);

    void setForceHttps(boolean z);

    boolean shouldForceToKeepSurfaceBelowKITKAT();
}
