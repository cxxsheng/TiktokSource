package com.ss.android.ugc.aweme.video.simpreloader;

import X.C010Z;
import X.C01BP;
import X.C01BV;
import X.C01BX;
import X.C01F1;
import X.C01HC;
import X.C01VX;
import X.C1757460vj3;
import X.C20041013Mv;
import X.C2319031FjG;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bytedance.ies.abmock.ABManager;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.player.ab.abs.BufferPreloadStrategyConfigExp;
import com.ss.android.ugc.aweme.player.ab.abs.DataLoaderMdlExtensionOptsExp;
import com.ss.android.ugc.aweme.player.ab.abs.ExCacheSizeConfigExp;
import com.ss.android.ugc.aweme.player.ab.abs.PlayerAbDynamicOptionKeysExp;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.simkit.api.ICommonConfig;
import com.ss.android.ugc.aweme.simkit.model.bitrateselect.RateSettingsResponse;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.VideoBitRateABManager;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment;
import com.ss.android.ugc.aweme.video.preload.experiment.MDLUA1Exp;
import com.ss.android.ugc.aweme.video.preload.experiment.PreloaderExpCollectionsKt;
import com.ss.android.ugc.aweme.video.preload.experiment.TTVideoEngineBandWidthConfig;
import com.ss.android.ugc.aweme.video.preload.experiment.TTVideoEngineModuleConfig;
import com.ss.android.ugc.aweme.video.preload.model.EnginePreloaderConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PreloaderExperiment implements IPreloaderExperiment {
    public static final C01BX Companion = new Object() { // from class: X.01BX
    };
    public static int videoNetworkSpeedAlgorithmExperimentValue = -1;
    public final Lazy mPreloadExpModel$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<C010Z>() { // from class: com.ss.android.ugc.aweme.video.simpreloader.PreloaderExperiment$mPreloadExpModel$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C010Z invoke() {
            boolean z;
            String str;
            C010Z c010z = new C010Z();
            c010z.LIZ = ((Number) PreloaderExpCollectionsKt.LJ.getValue()).intValue();
            c010z.LJFF = ((Number) PreloaderExpCollectionsKt.LJIIJJI.getValue()).intValue();
            c010z.LIZLLL = ((Number) PreloaderExpCollectionsKt.LJIIIZ.getValue()).intValue();
            c010z.LJ = ((Number) PreloaderExpCollectionsKt.LJIIJ.getValue()).intValue();
            c010z.LIZIZ = ((Number) PreloaderExpCollectionsKt.LJII.getValue()).intValue();
            c010z.LIZJ = ((Number) PreloaderExpCollectionsKt.LJIIIIZZ.getValue()).intValue();
            c010z.LJI = ((Number) PreloaderExpCollectionsKt.LJIIL.getValue()).intValue();
            c010z.LJII = ((Number) PreloaderExpCollectionsKt.LJIILIIL.getValue()).intValue();
            c010z.LJIIIIZZ = ((Number) PreloaderExpCollectionsKt.LJIILJJIL.getValue()).intValue();
            if (((Number) PreloaderExpCollectionsKt.LJIILL.getValue()).intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            c010z.LJIIIZ = z;
            c010z.LJIIJ = ((Number) PreloaderExpCollectionsKt.LJIILLIIL.getValue()).intValue();
            c010z.LJIIJJI = ((Number) PreloaderExpCollectionsKt.LJIIZILJ.getValue()).intValue();
            c010z.LJIIL = ((Number) PreloaderExpCollectionsKt.LJIJ.getValue()).intValue();
            c010z.LJIILIIL = (HashMap) PreloaderExpCollectionsKt.LJJ.getValue();
            c010z.LJIILJJIL = ((Number) PreloaderExpCollectionsKt.LJIJJLI.getValue()).longValue();
            c010z.LJIILL = ((Number) PreloaderExpCollectionsKt.LJIL.getValue()).longValue();
            if (((Number) PreloaderExpCollectionsKt.LIZIZ.getValue()).intValue() == 1) {
                str = (String) PreloaderExpCollectionsKt.LIZJ.getValue();
            } else {
                str = (String) PreloaderExpCollectionsKt.LIZ.getValue();
            }
            c010z.LJIILLIIL = str;
            c010z.LJIIZILJ = ((Number) PreloaderExpCollectionsKt.LJJI.getValue()).intValue();
            c010z.LJIJ = ((Number) PreloaderExpCollectionsKt.LJJIFFI.getValue()).intValue();
            c010z.LJIJI = ((Number) PreloaderExpCollectionsKt.LJJII.getValue()).intValue();
            return c010z;
        }
    });

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public final /* synthetic */ Boolean EnablePreloaderPreConnect() {
        return Boolean.FALSE;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public final /* synthetic */ Boolean VideoCacheMonitorNetStatus() {
        return Boolean.TRUE;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public final /* synthetic */ boolean enableRealTimeSpeedMonitor() {
        return IPreloaderExperiment.CC.$default$enableRealTimeSpeedMonitor(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public final /* synthetic */ boolean enableUseNewGetCacheMethod() {
        return IPreloaderExperiment.CC.$default$enableUseNewGetCacheMethod(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public final /* synthetic */ C01F1 getPreloadPromptConfig() {
        return IPreloaderExperiment.CC.$default$getPreloadPromptConfig(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public final /* synthetic */ boolean getUSE_CALLBACK_CACHE_SIZE() {
        return IPreloaderExperiment.CC.$default$getUSE_CALLBACK_CACHE_SIZE(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public final /* synthetic */ int isEnginePreloaderForceUseOKHttp() {
        return IPreloaderExperiment.CC.$default$isEnginePreloaderForceUseOKHttp(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public final /* synthetic */ boolean isPreloadStrategyUseSameThread() {
        return IPreloaderExperiment.CC.$default$isPreloadStrategyUseSameThread(this);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public C010Z getPreloaderExpModel() {
        return getMPreloadExpModel();
    }

    private final C010Z getMPreloadExpModel() {
        return (C010Z) this.mPreloadExpModel$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int DisableVideocacheLocalServerExperiment() {
        return ABManager.getInstance().getIntValue(true, "disable_videocache_local_server", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int EnableDownloaderLogExpErrorExperiment() {
        return ABManager.getInstance().getIntValue(true, "enable_engine_downloader_log_exp", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public boolean EnableGetCDNLogExperiment() {
        return ABManager.getInstance().getBooleanValue(true, "enable_get_cdn_log", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int EnableP2pStragetyControlExperiment() {
        return ABManager.getInstance().getIntValue(true, "enable_p2p_stragety_control", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public long EngineDataloaderDownloadMonitorMinLoadSizeExperiment() {
        return ABManager.getInstance().getLongValue(true, "dataloader_download_monitor_min_loadsize", 31744, 0L);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public long EngineDataloaderDownloadMonitorTimeInternalExperiment() {
        return ABManager.getInstance().getLongValue(true, "dataloader_download_monitor_time_internal", 31744, 0L);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int EngineEnableMaxFileMemCacheNumExp() {
        return ((Number) PreloaderExpCollectionsKt.LJIJJ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int EngineEnableMaxFileMemCacheSizeExp() {
        return ((Number) PreloaderExpCollectionsKt.LJIJI.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int EnginePreloaderBlockHostErrIPCountExperiment() {
        return ABManager.getInstance().getIntValue(true, "block_host_err_ip_count", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int EnginePreloaderConcurrentNumExperiment() {
        return ABManager.getInstance().getIntValue(true, "engine_preloader_concurrent_num", 31744, 1);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int EnginePreloaderEnableNetworkChangedListenExperiment() {
        return ABManager.getInstance().getIntValue(true, "engine_preloader_enable_network_changed_listen", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int EnginePreloaderNetSchedulerBlockAllNetErrorExperiment() {
        return ABManager.getInstance().getIntValue(true, "enable_net_scheduler_block_all_net_error", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int EnginePreloaderNetSchedulerBlockDurationExperiment() {
        return ABManager.getInstance().getIntValue(true, "net_scheduler_block_duration", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int EnginePreloaderNetSchedulerBlockErrorCountExperiment() {
        return ABManager.getInstance().getIntValue(true, "net_scheduler_block_error_count", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int EnginePreloaderNetSchedulerEnableExperiment() {
        return ABManager.getInstance().getIntValue(true, "enable_net_scheduler", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int EnginePreloaderOpenTimeoutExperiment() {
        return ABManager.getInstance().getIntValue(true, "engine_preloader_open_timeout", 31744, 10);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int EnginePreloaderPreloadStrategyExperiment() {
        return ABManager.getInstance().getIntValue(true, "engine_preloader_preload_strategy", 31744, 2);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int EnginePreloaderRWTimeoutExperiment() {
        return ABManager.getInstance().getIntValue(true, "engine_preloader_rw_timeout", 31744, 10);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int EnginePreloaderStackOrQueueExperiment() {
        return ABManager.getInstance().getIntValue(true, "engine_preloader_queue_or_stack", 31744, 1);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int EnginePreloaderTlsSessionTimeoutExperiment() {
        return ABManager.getInstance().getIntValue(true, "engine_preloader_tls_session_timeout", 31744, 3600);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int P2pStragetyEnableSyndnsExperiment() {
        return ABManager.getInstance().getIntValue(true, "enable_p2p_stragety_enable_syndns", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int P2pStragetyMinNetSpeedExperiment() {
        return ABManager.getInstance().getIntValue(true, "p2p_stragety_min_net_speed", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int P2pStragetyMinPlayNumberExperiment() {
        return ABManager.getInstance().getIntValue(true, "p2p_stragety_min_play_num", 31744, 5);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int P2pStragetyXyLibValueExperiment() {
        return ABManager.getInstance().getIntValue(true, "enable_p2p_stragety_xy_lib_value", 31744, 1);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayUse2UrlExperiment() {
        return ABManager.getInstance().getIntValue(true, "player_play_use_2_cdn_url", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayeAbUserHttp2Exp() {
        return ABManager.getInstance().getIntValue(true, "player_use_http2", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbABRAlgoExp() {
        return ABManager.getInstance().getIntValue(true, "player_abr_algo", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbABRSpeedPredictAlgoExp() {
        return ABManager.getInstance().getIntValue(true, "player_abr_speed_predict_algo", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbBackupDnsTypeExp() {
        return ABManager.getInstance().getIntValue(true, "player_ab_backup_dns_type", 31744, 2);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbChecksumLevelExp() {
        return ABManager.getInstance().getIntValue(true, "checksum_level", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbDashPreloadAudioFirstExp() {
        return ABManager.getInstance().getIntValue(true, "player_dash_preload_audio_first", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbEnableDebugLogExp() {
        return ABManager.getInstance().getIntValue(true, "player_enable_debug_log", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMainDnsDelayTimeExp() {
        return ABManager.getInstance().getIntValue(true, "player_ab_main_dns_timeout", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMainDnsTypeExp() {
        return ABManager.getInstance().getIntValue(true, "player_ab_main_dns_type", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMediaLoaderCheckPreloadLevelExp() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_check_preload_level", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderAccessCheckLevelExp() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_access_check_level", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderEnableBackupDnsIPExp() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_enable_dns_backup_ip", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderEnableBenchmarkExp() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_enable_benchmark_io", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderEnableDnsLogExp() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_enable_dns_log", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderEnableDnsParallelExp() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_enable_dns_parallel", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderEnableDnsRefreshExp() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_enable_dns_refresh", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderEnableFileExtendBuffer() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_enable_file_extend_buffer", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderEnableFileRingBuffer() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_enable_file_ring_buffer", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderEnablePreconneExp() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_enable_preconnect", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderEnableSpeedCoefficientExp() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_enable_speed_coefficient", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderEnableTLSSessionReuseExp() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_enable_tls_session_reuse", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderEnableTaskReuseExp() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_enable_task_reuse", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderHeaderDataMemCache() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_header_data_mem_cache", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderLazyBufferPoolEnableExp() {
        return ABManager.getInstance().getIntValue(true, "player_mdl_enable_lazy_buffer_pool", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderPreconnectNumExp() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_preconnect_num", 31744, 3);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderTLSVersionExp() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_tls_version", 31744, 2);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderTaskReuseParallelNextThresholdExp() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_task_reuse_parallel_next_threshold", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbPreloadSizeOffsetThresholdExp() {
        return ABManager.getInstance().getIntValue(true, "player_preload_size_offset_threshold", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbSpeedSinkExp() {
        return ABManager.getInstance().getIntValue(true, "speed_monitor_sink", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbTestSpeedVersionExp() {
        return ABManager.getInstance().getIntValue(true, "player_test_speed_version", 31744, 2);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerDataEncryptExperiment() {
        return ABManager.getInstance().getIntValue(true, "player_data_encrpt", 31744, 1);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerMdlLogEnableExperiment() {
        return ABManager.getInstance().getIntValue(true, "enable_player_mdl_log", 31744, 1);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int UseTTNetExperiment() {
        return ABManager.getInstance().getIntValue(true, "use_ttnet", 31744, 1);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int VideoCacheLoaderTypeExperiment() {
        return ABManager.getInstance().getIntValue(true, "videocache_loader_type", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int VideoCacheP2pLevelExperiment() {
        return ABManager.getInstance().getIntValue(true, "videocache_p2p_level", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int VideoDownloadSpeedCostTimeExperiment() {
        return ABManager.getInstance().getIntValue(true, "video_download_speed_cost_time", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int enginePreloaderEnableTTnetLoader() {
        return ABManager.getInstance().getIntValue(true, "enable_ttnet_loader", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public List<C1757460vj3> engineStaticOptionList() {
        PlayerAbDynamicOptionKeysExp.LIZ.getClass();
        return (List) PlayerAbDynamicOptionKeysExp.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public String getBandWidthJsonString() {
        Lazy lazy = TTVideoEngineBandWidthConfig.LIZ;
        return (String) TTVideoEngineBandWidthConfig.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public double getBitrateSwitchThreshold() {
        return ABManager.getInstance().getDoubleValue(true, "bitrate_switch_threshold", 31744, 0.75d);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public C01HC getBufferPreloadStrategyConfig() {
        return (C01HC) BufferPreloadStrategyConfigExp.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public Map<String, Long> getExCacheDirSizeConfig() {
        Lazy lazy = ExCacheSizeConfigExp.LIZ;
        return (HashMap) ExCacheSizeConfigExp.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public String getMDLUA1() {
        Lazy lazy = MDLUA1Exp.LIZ;
        return (String) MDLUA1Exp.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public String getModuleConfigJsonString() {
        Lazy lazy = TTVideoEngineModuleConfig.LIZ;
        return (String) TTVideoEngineModuleConfig.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public Boolean ultraLowAvailStorage() {
        return Boolean.valueOf(FileCacheManagerServiceImpl.LJIIJ().ultraLowAvailStorage());
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public Boolean CheckVideoCacheRequestHeaderExperiment() {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "check_video_cache_request_header", 31744, true));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public boolean EnableTTnetClientInject() {
        if (ABManager.getInstance().getIntValue(false, "player_enable_ttnet_inject", 31744, 1) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public EnginePreloaderConfig EnginePreloaderConfigExperiment() {
        Object valueSafely = ABManager.getInstance().getValueSafely(true, "engine_preload_config", 31744, EnginePreloaderConfig.class, null);
        Intrinsics.checkNotNull(valueSafely);
        return (EnginePreloaderConfig) valueSafely;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int P2pStragetyExpiredTimeExperiment() {
        return ABManager.getInstance().getIntValue(true, "p2p_stragety_expired_time", 31744, 120);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int P2pStragetyMaxBufferingTimeExperiment() {
        return ABManager.getInstance().getIntValue(true, "p2p_stragety_max_buffering_time", 31744, 300);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int P2pStragetyMaxLeaveWaitTimeExperiment() {
        return ABManager.getInstance().getIntValue(true, "p2p_stragety_max_leave_wait_time", 31744, 600);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbABRSpeedPredictTimeIntervalExp() {
        return ABManager.getInstance().getIntValue(true, "player_abr_speed_predict_time_interval", 31744, LivePhotoEditExperiments.DEFAULT);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public String PlayerAbMedialoaderGoogleDnsHostExp() {
        String stringValue = ABManager.getInstance().getStringValue(true, "player_medialoader_google_dns_host", 31744, "dns.google.com");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderIpv4Num() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_ipv4_num", 31744, UserPublishActiveness.INVALID_VALUE);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int PlayerAbMedialoaderIpv6Num() {
        return ABManager.getInstance().getIntValue(true, "player_medialoader_ipv6_num", 31744, UserPublishActiveness.INVALID_VALUE);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public String PlayerAbMedialoaderOwnDnsHostExp() {
        String stringValue = ABManager.getInstance().getStringValue(true, "player_medialoader_own_dns_host", 31744, "dig.bdurl.net");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public Boolean PlayerAbUseLastIf403Exp() {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "player_use_last_url_if_403", 31744, true));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public Boolean PlayerPreloadLazyGetUrlsExperiment() {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "player_preload_lazy_get_urls", 31744, true));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public Boolean PreloadLocalCachePathVideoPlayExperiment() {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "is_preload_local_cache_path_video_play_enable", 31744, false));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public IVideoPreloadManager.Type PreloadTypeExperiment() {
        if (ABManager.getInstance().getIntValue(true, "preloader_type", 31744, 2) == C01BV.LIZ) {
            return IVideoPreloadManager.Type.MediaLoader;
        }
        return IVideoPreloadManager.Type.VideoCache;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int RingBufferSizeMdlExperiment() {
        if (C2319031FjG.LJ()) {
            return 3072;
        }
        return ABManager.getInstance().getIntValue(true, "ring_buffer_size", 31744, -1);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public Boolean UseVideoCacheHttpDnsExperiment() {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "use_video_cache_http_dns", 31744, false));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public Boolean VideoCacheAutoAdjustPreloadMaxExperiment() {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "is_video_cache_auto_adust_preload_max", 31744, true));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int VideoCacheReadBuffersizeExperiment() {
        return ABManager.getInstance().getIntValue(true, "video_cache_read_buffersize", 31744, 8192);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int VideoCacheTTnetPreloadTimeoutExperiment() {
        return ABManager.getInstance().getIntValue(true, "videocache_ttnet_preload_timeout", 31744, 30000);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int VideoCacheTTnetProxyTimeoutExperiment() {
        return ABManager.getInstance().getIntValue(true, "videocache_ttnet_proxy_timeout", 31744, 10000);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public Boolean VideoCacheWriteAsynchronousExperiment() {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "video_cache_write_asynchronous", 31744, false));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int VideoNetworkSpeedAlgorithmExperiment() {
        if (videoNetworkSpeedAlgorithmExperimentValue == -1) {
            videoNetworkSpeedAlgorithmExperimentValue = ABManager.getInstance().getIntValue(true, "video_network_speed_algorithm", 31744, 0);
        }
        return videoNetworkSpeedAlgorithmExperimentValue;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public int VideoSpeedQueueSizeExperiment() {
        return ABManager.getInstance().getIntValue(true, "video_speed_queue_size", 31744, 25);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public boolean enableMDLInitAsync() {
        if (C01BP.LIZ.getValue().intValue() == C01BP.LIZIZ) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public boolean enableSuperResolution() {
        C20041013Mv superResolutionStrategyConfigV2;
        ICommonConfig commonConfig = C01VX.LIZ().getConfig().getCommonConfig();
        if (commonConfig != null && (superResolutionStrategyConfigV2 = commonConfig.getSuperResolutionStrategyConfigV2()) != null && superResolutionStrategyConfigV2.LJIILJJIL) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public String getDataLoaderMdlExtensionOpts() {
        String string;
        Lazy lazy = DataLoaderMdlExtensionOptsExp.LIZ;
        JsonElement jsonElement = (JsonElement) DataLoaderMdlExtensionOptsExp.LIZ.getValue();
        if (jsonElement == null || (string = jsonElement.toString()) == null) {
            return "";
        }
        return string;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public String getGearStrategyJsonString() {
        VideoBitRateABManager videoBitRateABManager = VideoBitRateABManager.f;
        RateSettingsResponse rateSettingsResponse = videoBitRateABManager.a;
        if (rateSettingsResponse == null) {
            if (videoBitRateABManager.b == null) {
                videoBitRateABManager.LIZJ();
            }
            rateSettingsResponse = videoBitRateABManager.b;
            if (rateSettingsResponse == null) {
                return "";
            }
        }
        String json = GsonUtil.toJson(rateSettingsResponse);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public String getPlayerTraceHost() {
        String stringValue = ABManager.getInstance().getStringValue(true, "player_medialoader_trace_host", 31744, "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment
    public boolean EnableDetailNotification() {
        if (SharePrefCache.inst().getShowPlayerInfoUI().getCache().booleanValue() || 1 == ABManager.getInstance().getIntValue(false, "player_enable_detail_notification", 31744, 0)) {
            return true;
        }
        return false;
    }
}
