package com.ss.android.ugc.aweme.video.preload.api;

import X.C010Z;
import X.C01F1;
import X.C01HC;
import X.C1757460vj3;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.model.EnginePreloaderConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes36.dex */
public interface IPreloaderExperiment {
    Boolean CheckVideoCacheRequestHeaderExperiment();

    int DisableVideocacheLocalServerExperiment();

    boolean EnableDetailNotification();

    int EnableDownloaderLogExpErrorExperiment();

    boolean EnableGetCDNLogExperiment();

    int EnableP2pStragetyControlExperiment();

    Boolean EnablePreloaderPreConnect();

    boolean EnableTTnetClientInject();

    long EngineDataloaderDownloadMonitorMinLoadSizeExperiment();

    long EngineDataloaderDownloadMonitorTimeInternalExperiment();

    int EngineEnableMaxFileMemCacheNumExp();

    int EngineEnableMaxFileMemCacheSizeExp();

    int EnginePreloaderBlockHostErrIPCountExperiment();

    int EnginePreloaderConcurrentNumExperiment();

    EnginePreloaderConfig EnginePreloaderConfigExperiment();

    int EnginePreloaderEnableNetworkChangedListenExperiment();

    int EnginePreloaderNetSchedulerBlockAllNetErrorExperiment();

    int EnginePreloaderNetSchedulerBlockDurationExperiment();

    int EnginePreloaderNetSchedulerBlockErrorCountExperiment();

    int EnginePreloaderNetSchedulerEnableExperiment();

    int EnginePreloaderOpenTimeoutExperiment();

    int EnginePreloaderPreloadStrategyExperiment();

    int EnginePreloaderRWTimeoutExperiment();

    int EnginePreloaderStackOrQueueExperiment();

    int EnginePreloaderTlsSessionTimeoutExperiment();

    int P2pStragetyEnableSyndnsExperiment();

    int P2pStragetyExpiredTimeExperiment();

    int P2pStragetyMaxBufferingTimeExperiment();

    int P2pStragetyMaxLeaveWaitTimeExperiment();

    int P2pStragetyMinNetSpeedExperiment();

    int P2pStragetyMinPlayNumberExperiment();

    int P2pStragetyXyLibValueExperiment();

    int PlayUse2UrlExperiment();

    int PlayeAbUserHttp2Exp();

    int PlayerAbABRAlgoExp();

    int PlayerAbABRSpeedPredictAlgoExp();

    int PlayerAbABRSpeedPredictTimeIntervalExp();

    int PlayerAbBackupDnsTypeExp();

    int PlayerAbChecksumLevelExp();

    int PlayerAbDashPreloadAudioFirstExp();

    int PlayerAbEnableDebugLogExp();

    int PlayerAbMainDnsDelayTimeExp();

    int PlayerAbMainDnsTypeExp();

    int PlayerAbMediaLoaderCheckPreloadLevelExp();

    int PlayerAbMedialoaderAccessCheckLevelExp();

    int PlayerAbMedialoaderEnableBackupDnsIPExp();

    int PlayerAbMedialoaderEnableBenchmarkExp();

    int PlayerAbMedialoaderEnableDnsLogExp();

    int PlayerAbMedialoaderEnableDnsParallelExp();

    int PlayerAbMedialoaderEnableDnsRefreshExp();

    int PlayerAbMedialoaderEnableFileExtendBuffer();

    int PlayerAbMedialoaderEnableFileRingBuffer();

    int PlayerAbMedialoaderEnablePreconneExp();

    int PlayerAbMedialoaderEnableSpeedCoefficientExp();

    int PlayerAbMedialoaderEnableTLSSessionReuseExp();

    int PlayerAbMedialoaderEnableTaskReuseExp();

    String PlayerAbMedialoaderGoogleDnsHostExp();

    int PlayerAbMedialoaderHeaderDataMemCache();

    int PlayerAbMedialoaderIpv4Num();

    int PlayerAbMedialoaderIpv6Num();

    int PlayerAbMedialoaderLazyBufferPoolEnableExp();

    String PlayerAbMedialoaderOwnDnsHostExp();

    int PlayerAbMedialoaderPreconnectNumExp();

    int PlayerAbMedialoaderTLSVersionExp();

    int PlayerAbMedialoaderTaskReuseParallelNextThresholdExp();

    int PlayerAbPreloadSizeOffsetThresholdExp();

    int PlayerAbSpeedSinkExp();

    int PlayerAbTestSpeedVersionExp();

    Boolean PlayerAbUseLastIf403Exp();

    int PlayerDataEncryptExperiment();

    int PlayerMdlLogEnableExperiment();

    Boolean PlayerPreloadLazyGetUrlsExperiment();

    Boolean PreloadLocalCachePathVideoPlayExperiment();

    IVideoPreloadManager.Type PreloadTypeExperiment();

    int RingBufferSizeMdlExperiment();

    int UseTTNetExperiment();

    Boolean UseVideoCacheHttpDnsExperiment();

    Boolean VideoCacheAutoAdjustPreloadMaxExperiment();

    int VideoCacheLoaderTypeExperiment();

    Boolean VideoCacheMonitorNetStatus();

    int VideoCacheP2pLevelExperiment();

    int VideoCacheReadBuffersizeExperiment();

    int VideoCacheTTnetPreloadTimeoutExperiment();

    int VideoCacheTTnetProxyTimeoutExperiment();

    Boolean VideoCacheWriteAsynchronousExperiment();

    int VideoDownloadSpeedCostTimeExperiment();

    int VideoNetworkSpeedAlgorithmExperiment();

    int VideoSpeedQueueSizeExperiment();

    boolean enableMDLInitAsync();

    boolean enableRealTimeSpeedMonitor();

    boolean enableSuperResolution();

    boolean enableUseNewGetCacheMethod();

    int enginePreloaderEnableTTnetLoader();

    List<C1757460vj3> engineStaticOptionList();

    String getBandWidthJsonString();

    double getBitrateSwitchThreshold();

    C01HC getBufferPreloadStrategyConfig();

    String getDataLoaderMdlExtensionOpts();

    Map<String, Long> getExCacheDirSizeConfig();

    String getGearStrategyJsonString();

    String getMDLUA1();

    String getModuleConfigJsonString();

    String getPlayerTraceHost();

    C01F1 getPreloadPromptConfig();

    C010Z getPreloaderExpModel();

    boolean getUSE_CALLBACK_CACHE_SIZE();

    int isEnginePreloaderForceUseOKHttp();

    boolean isPreloadStrategyUseSameThread();

    Boolean ultraLowAvailStorage();

    /* renamed from: com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment$-CC, reason: invalid class name */
    /* loaded from: classes.dex */
    public final /* synthetic */ class CC {
        public static boolean $default$EnableDetailNotification(IPreloaderExperiment iPreloaderExperiment) {
            return false;
        }

        public static boolean $default$EnableTTnetClientInject(IPreloaderExperiment iPreloaderExperiment) {
            return true;
        }

        public static long $default$EngineDataloaderDownloadMonitorMinLoadSizeExperiment(IPreloaderExperiment iPreloaderExperiment) {
            return 0L;
        }

        public static long $default$EngineDataloaderDownloadMonitorTimeInternalExperiment(IPreloaderExperiment iPreloaderExperiment) {
            return 0L;
        }

        public static int $default$EngineEnableMaxFileMemCacheNumExp(IPreloaderExperiment iPreloaderExperiment) {
            return 0;
        }

        public static int $default$EngineEnableMaxFileMemCacheSizeExp(IPreloaderExperiment iPreloaderExperiment) {
            return 0;
        }

        public static boolean $default$enableMDLInitAsync(IPreloaderExperiment iPreloaderExperiment) {
            return false;
        }

        public static boolean $default$enableRealTimeSpeedMonitor(IPreloaderExperiment iPreloaderExperiment) {
            return false;
        }

        public static boolean $default$enableSuperResolution(IPreloaderExperiment iPreloaderExperiment) {
            return false;
        }

        public static boolean $default$enableUseNewGetCacheMethod(IPreloaderExperiment iPreloaderExperiment) {
            return false;
        }

        public static List $default$engineStaticOptionList(IPreloaderExperiment iPreloaderExperiment) {
            return null;
        }

        public static String $default$getBandWidthJsonString(IPreloaderExperiment iPreloaderExperiment) {
            return "";
        }

        public static double $default$getBitrateSwitchThreshold(IPreloaderExperiment iPreloaderExperiment) {
            return 0.75d;
        }

        public static C01HC $default$getBufferPreloadStrategyConfig(IPreloaderExperiment iPreloaderExperiment) {
            return null;
        }

        public static String $default$getDataLoaderMdlExtensionOpts(IPreloaderExperiment iPreloaderExperiment) {
            return null;
        }

        public static String $default$getGearStrategyJsonString(IPreloaderExperiment iPreloaderExperiment) {
            return "";
        }

        public static String $default$getMDLUA1(IPreloaderExperiment iPreloaderExperiment) {
            return "";
        }

        public static String $default$getModuleConfigJsonString(IPreloaderExperiment iPreloaderExperiment) {
            return "";
        }

        public static String $default$getPlayerTraceHost(IPreloaderExperiment iPreloaderExperiment) {
            return "";
        }

        public static boolean $default$getUSE_CALLBACK_CACHE_SIZE(IPreloaderExperiment iPreloaderExperiment) {
            return false;
        }

        public static int $default$isEnginePreloaderForceUseOKHttp(IPreloaderExperiment iPreloaderExperiment) {
            return 0;
        }

        public static boolean $default$isPreloadStrategyUseSameThread(IPreloaderExperiment iPreloaderExperiment) {
            return false;
        }

        public static Map $default$getExCacheDirSizeConfig(IPreloaderExperiment iPreloaderExperiment) {
            return new HashMap();
        }

        public static C01F1 $default$getPreloadPromptConfig(IPreloaderExperiment iPreloaderExperiment) {
            return new C01F1();
        }

        public static C010Z $default$getPreloaderExpModel(IPreloaderExperiment iPreloaderExperiment) {
            return new C010Z();
        }
    }
}
