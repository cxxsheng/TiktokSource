package com.ss.android.ugc.aweme.video.config;

import com.ss.android.ugc.playerkit.model.PlayerPowerThermalConfig;

/* loaded from: classes36.dex */
public interface IPlayerExperiment {
    int ABR4GMaxResolutionIndex();

    int ABRFixedLevel();

    boolean Bytevc1PlayAddrPolicyUnifyExperiment();

    int PlayeAbDashHijackRetryEnableExp();

    int PlayeAbEnableCustomizeThreadPoolExp();

    int PlayeAbFixPrepareSeqTmpEnableExp();

    int PlayeAbVIDDashHijackRetryEnableExp();

    float PlayerAbABRBandwidthParamExp();

    float PlayerAbABRStallPenaltyParamExp();

    int PlayerAbABRStartUpModelExp();

    int PlayerAbABRSwitchCsModelExp();

    float PlayerAbABRSwitchPenaltyParamExp();

    int PlayerAbABRSwitchSensitivityExp();

    int PlayerAbABRTimerIntervalMillExp();

    int PlayerAbSuperResolutionVideoDurationExp();

    boolean PreloadProcessDataExperiment();

    int cacheDuration(int i);

    long cdnUrlExpiredOffset();

    boolean enableBufferTimeControl();

    boolean enableCdnUrlExpiredExperiment();

    int enableIntertrust();

    int enableIntertrustDemotion();

    boolean enableLazyInitMdl();

    int frameWait();

    int get265DecodeType();

    PlayerPowerThermalConfig getPlayerPowerThermalConfig();

    int getSuperResolutionStrategyConstDash();

    float getVolLoudUnity();

    boolean isAsyncInit();

    boolean isDashABREnabled();

    boolean isDirectUrlCheckInfoEnable();

    boolean isPlayerPreferchCaption();

    boolean isPlayerPreferchTtsAudio();

    int memCacheVideoDurationThreshold();

    boolean playEventLogEnabled();

    float playerPreferchCaptionSize();

    float playerPreferchTtsAudioSize();

    int resumeFileIoBlockDurationThreshold();

    boolean videoBitRateEnabled();

    /* renamed from: com.ss.android.ugc.aweme.video.config.IPlayerExperiment$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static int $default$cacheDuration(IPlayerExperiment iPlayerExperiment, int i) {
            return -1;
        }

        public static boolean $default$enableBufferTimeControl(IPlayerExperiment iPlayerExperiment) {
            return false;
        }

        public static boolean $default$enableLazyInitMdl(IPlayerExperiment iPlayerExperiment) {
            return false;
        }

        public static boolean $default$isPlayerPreferchCaption(IPlayerExperiment iPlayerExperiment) {
            return false;
        }

        public static boolean $default$isPlayerPreferchTtsAudio(IPlayerExperiment iPlayerExperiment) {
            return false;
        }

        public static int $default$memCacheVideoDurationThreshold(IPlayerExperiment iPlayerExperiment) {
            return 0;
        }

        public static float $default$playerPreferchCaptionSize(IPlayerExperiment iPlayerExperiment) {
            return 0.0f;
        }

        public static float $default$playerPreferchTtsAudioSize(IPlayerExperiment iPlayerExperiment) {
            return 0.0f;
        }

        public static int $default$resumeFileIoBlockDurationThreshold(IPlayerExperiment iPlayerExperiment) {
            return 0;
        }

        public static PlayerPowerThermalConfig $default$getPlayerPowerThermalConfig(IPlayerExperiment iPlayerExperiment) {
            return new PlayerPowerThermalConfig();
        }
    }
}
