package com.ss.android.ugc.aweme.video.simplayer;

import X.C01HB;
import X.C01HC;
import X.C200900jE;
import X.C687002fR;
import X.InterfaceC200800jD;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.ab.abs.BufferPreloadStrategyConfigExp;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.video.VideoBitRateABManager;
import com.ss.android.ugc.aweme.video.config.IPlayerExperiment;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PlayerPowerThermalConfig;

/* loaded from: classes.dex */
public class PlayerExperimentImpl implements IPlayerExperiment {
    public static Boolean sDashABREnabled;
    public static Boolean sPlayerPreferchCaption;
    public static Boolean sPlayerPreferchTtsAudio;

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public final /* synthetic */ boolean enableLazyInitMdl() {
        return IPlayerExperiment.CC.$default$enableLazyInitMdl(this);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int getSuperResolutionStrategyConstDash() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public float getVolLoudUnity() {
        int i = C200900jE.LIZ;
        return InterfaceC200800jD.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int ABR4GMaxResolutionIndex() {
        return ABManager.getInstance().getIntValue(true, "player_abr_4g_max_res_index", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int ABRFixedLevel() {
        return ABManager.getInstance().getIntValue(true, "player_abr_fixed_level", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public boolean Bytevc1PlayAddrPolicyUnifyExperiment() {
        return ABManager.getInstance().getBooleanValue(true, "h265_play_addr_policy_unify", 31744, true);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int PlayeAbDashHijackRetryEnableExp() {
        return ABManager.getInstance().getIntValue(true, "player_dash_enable_hijack_retry", 31744, 1);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int PlayeAbEnableCustomizeThreadPoolExp() {
        return ABManager.getInstance().getIntValue(true, "player_enable_customize_thread_pool", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int PlayeAbFixPrepareSeqTmpEnableExp() {
        return ABManager.getInstance().getIntValue(true, "player_fix_prepare_seq_tmp_enable", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int PlayeAbVIDDashHijackRetryEnableExp() {
        return ABManager.getInstance().getIntValue(true, "player_vid_dash_enable_hijack_retry", 31744, 1);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int PlayerAbABRStartUpModelExp() {
        return ABManager.getInstance().getIntValue(true, "player_abr_startup_model", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int PlayerAbABRSwitchCsModelExp() {
        return ABManager.getInstance().getIntValue(true, "player_abr_cs_model", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int PlayerAbABRSwitchSensitivityExp() {
        return ABManager.getInstance().getIntValue(true, "player_abr_switch_sensitivity", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int PlayerAbSuperResolutionVideoDurationExp() {
        return ABManager.getInstance().getIntValue(true, "player_sr_video_duration_threshold", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public boolean PreloadProcessDataExperiment() {
        return ABManager.getInstance().getBooleanValue(true, "is_preload_process_data", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public long cdnUrlExpiredOffset() {
        return ABManager.getInstance().getLongValue(true, "cdn_url_expired_offset", 31744, -600L);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public boolean enableBufferTimeControl() {
        if (BufferPreloadStrategyConfigExp.LIZ.getValue() != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int frameWait() {
        return ABManager.getInstance().getIntValue(true, "player_framews_wait", 31744, 1);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int get265DecodeType() {
        return ABManager.getInstance().getIntValue(true, "decoder_type", 31744, 1);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public boolean isAsyncInit() {
        return ABManager.getInstance().getBooleanValue(true, "is_ttplayer_async_init", 31744, true);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int memCacheVideoDurationThreshold() {
        return ABManager.getInstance().getIntValue(true, "player_mem_cache_video_duration_threshold", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public boolean playEventLogEnabled() {
        return ABManager.getInstance().getBooleanValue(true, "player_event_log_open", 31744, true);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public float playerPreferchCaptionSize() {
        return ABManager.getInstance().getFloatValue(true, "player_prefetch_cla_caption_size", 31744, 0.0f);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public float playerPreferchTtsAudioSize() {
        return ABManager.getInstance().getFloatValue(true, "player_preferch_tts_audio_size", 31744, 0.0f);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int resumeFileIoBlockDurationThreshold() {
        return ABManager.getInstance().getIntValue(true, "player_resume_file_io_block_duration_threshold", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public float PlayerAbABRBandwidthParamExp() {
        return ABManager.getInstance().getFloatValue(true, "player_abr_bandwidth_param", 31744, 1.0f);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public float PlayerAbABRStallPenaltyParamExp() {
        return ABManager.getInstance().getFloatValue(true, "player_abr_stall_penalty_param", 31744, 9.0f);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public float PlayerAbABRSwitchPenaltyParamExp() {
        return ABManager.getInstance().getFloatValue(true, "player_abr_switch_penalty_param", 31744, 2.0f);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int PlayerAbABRTimerIntervalMillExp() {
        return ABManager.getInstance().getIntValue(true, "player_abr_time_interval_mill", 31744, LivePhotoEditExperiments.DEFAULT);
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public boolean enableCdnUrlExpiredExperiment() {
        if (ABManager.getInstance().getIntValue(true, "enable_video_cdn_url_expired", 31744, 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int enableIntertrust() {
        if (ABManager.getInstance().getIntValue(true, "enable_intertrust", 31744, 0) == 1) {
            return 1;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int enableIntertrustDemotion() {
        if (ABManager.getInstance().getIntValue(true, "enable_intertrust_demotion", 31744, 1) == 1) {
            return 1;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public PlayerPowerThermalConfig getPlayerPowerThermalConfig() {
        if (ABManager.getInstance().getIntValue(true, "player_power_thermal_client_exp", ClientExpManager.player_power_thermal_client_exp()) == 1) {
            return PlayerSettingCenter.INSTANCE.getPlayerPowerThermalConfig();
        }
        return new PlayerPowerThermalConfig();
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public boolean isDirectUrlCheckInfoEnable() {
        try {
            if (ABManager.getInstance().getIntValue(true, "player_direct_url_enable_check_info", 31744, 0) != 1) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.ab.abs5.ena7", "ena", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public boolean videoBitRateEnabled() {
        VideoBitRateABManager videoBitRateABManager = VideoBitRateABManager.f;
        videoBitRateABManager.getClass();
        if (C687002fR.LIZJ() && videoBitRateABManager.c) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public boolean isDashABREnabled() {
        if (sDashABREnabled == null) {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "player_abr_enable", 31744, 0) != 1) {
                z = false;
            }
            sDashABREnabled = Boolean.valueOf(z);
        }
        return sDashABREnabled.booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public boolean isPlayerPreferchCaption() {
        if (sPlayerPreferchCaption == null) {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "player_prefetch_cla_caption", 31744, 0) != 1) {
                z = false;
            }
            sPlayerPreferchCaption = Boolean.valueOf(z);
        }
        return sPlayerPreferchCaption.booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public boolean isPlayerPreferchTtsAudio() {
        if (sPlayerPreferchTtsAudio == null) {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "player_preferch_tts_audio", 31744, 0) != 1) {
                z = false;
            }
            sPlayerPreferchTtsAudio = Boolean.valueOf(z);
        }
        return sPlayerPreferchTtsAudio.booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.video.config.IPlayerExperiment
    public int cacheDuration(int i) {
        C01HB c01hbLIZ;
        C01HC c01hc = (C01HC) BufferPreloadStrategyConfigExp.LIZ.getValue();
        if (c01hc != null && (c01hbLIZ = c01hc.LIZ(i)) != null) {
            return c01hbLIZ.LIZ();
        }
        return -1;
    }
}
