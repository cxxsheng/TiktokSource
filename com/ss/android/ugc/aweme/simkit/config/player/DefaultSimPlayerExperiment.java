package com.ss.android.ugc.aweme.simkit.config.player;

import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.video.config.IPlayerExperiment;
import com.ss.android.ugc.playerkit.model.PlayerPowerThermalConfig;

/* loaded from: classes36.dex */
public class DefaultSimPlayerExperiment implements IPlayerExperiment {
    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final int ABR4GMaxResolutionIndex() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final int ABRFixedLevel() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final boolean Bytevc1PlayAddrPolicyUnifyExperiment() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final int PlayeAbDashHijackRetryEnableExp() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final int PlayeAbEnableCustomizeThreadPoolExp() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final int PlayeAbFixPrepareSeqTmpEnableExp() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final int PlayeAbVIDDashHijackRetryEnableExp() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final float PlayerAbABRBandwidthParamExp() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final float PlayerAbABRStallPenaltyParamExp() {
        return 9.0f;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final int PlayerAbABRStartUpModelExp() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final int PlayerAbABRSwitchCsModelExp() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final float PlayerAbABRSwitchPenaltyParamExp() {
        return 2.0f;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final int PlayerAbABRSwitchSensitivityExp() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final int PlayerAbABRTimerIntervalMillExp() {
        return LivePhotoEditExperiments.DEFAULT;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final int PlayerAbSuperResolutionVideoDurationExp() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final boolean PreloadProcessDataExperiment() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final /* synthetic */ int cacheDuration(int i) {
        return IPlayerExperiment.CC.$default$cacheDuration(this, i);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final long cdnUrlExpiredOffset() {
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final /* synthetic */ boolean enableBufferTimeControl() {
        return IPlayerExperiment.CC.$default$enableBufferTimeControl(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final boolean enableCdnUrlExpiredExperiment() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final int enableIntertrust() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final int enableIntertrustDemotion() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final /* synthetic */ boolean enableLazyInitMdl() {
        return IPlayerExperiment.CC.$default$enableLazyInitMdl(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final int frameWait() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final int get265DecodeType() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final /* synthetic */ PlayerPowerThermalConfig getPlayerPowerThermalConfig() {
        return IPlayerExperiment.CC.$default$getPlayerPowerThermalConfig(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final int getSuperResolutionStrategyConstDash() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final float getVolLoudUnity() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final boolean isAsyncInit() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final boolean isDashABREnabled() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final boolean isDirectUrlCheckInfoEnable() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final boolean isPlayerPreferchCaption() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final boolean isPlayerPreferchTtsAudio() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final /* synthetic */ int memCacheVideoDurationThreshold() {
        return IPlayerExperiment.CC.$default$memCacheVideoDurationThreshold(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final boolean playEventLogEnabled() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final float playerPreferchCaptionSize() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final float playerPreferchTtsAudioSize() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final /* synthetic */ int resumeFileIoBlockDurationThreshold() {
        return IPlayerExperiment.CC.$default$resumeFileIoBlockDurationThreshold(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final boolean videoBitRateEnabled() {
        return false;
    }
}
