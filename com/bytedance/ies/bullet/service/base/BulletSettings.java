package com.bytedance.ies.bullet.service.base;

import X.C1520830pZO;
import X.InterfaceC1534880pw3;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletSettings {
    public boolean annieFixWebUpload;
    public boolean annieXWorker;
    public String anniexVids;
    public Set<String> blockBid;
    public Set<String> blockEntranceForm;
    public List<String> blockSchema;
    public List<String> bulletFlowPageBlackList;
    public List<String> bulletFlowPageWhiteList;
    public List<String> bulletLitePageBlackList;
    public List<String> bulletLitePageWhiteList;
    public InterfaceC1534880pw3 bulletSettingRunner;
    public int cdnCacheMaxAge;
    public boolean codeCachePreloadByScore;
    public List<Float> codeCachePreloadScoreModel;
    public boolean enableAnnieConvertJsonOpt;
    public boolean enableAnnieXPadGPContainerMigration;
    public boolean enableArgusCsrfProtect;
    public boolean enableArgusFetchCdnConfigInternal;
    public boolean enableAutoPlayBGMParam;
    public boolean enableBulletContextLeakFix;
    public boolean enableBulletPreRenderGovern;
    public boolean enableBulletSettingDelay;
    public boolean enableCardInit;
    public boolean enableDefaultInit;
    public boolean enableForestTemplateProvider;
    public boolean enableGeckoLoaderSecure;
    public boolean enableGlobalPropsCacheOptimize;
    public boolean enableGlobalTemplateProvider;
    public boolean enableJSBReleaseCache;
    public boolean enableJsonOpt;
    public boolean enableMemLeakExperiment;
    public boolean enableNaEventReport;
    public boolean enableNaStackStore;
    public boolean enableNextPredict;
    public boolean enablePadAdapterMigrationToUniformStyle;
    public boolean enablePadCoreSceneSplitScreenFix;
    public boolean enablePadPopupMigrationToUniformStyle;
    public boolean enablePageInit;
    public boolean enablePreload;
    public boolean enableRLOptimise;
    public boolean enableRedirectDefaultCache;
    public boolean enableReloadContextMerge;
    public boolean enableRemoveDouyinScreenInfoParams;
    public boolean enableSceneBcmChainInfo;
    public boolean enableSceneRecognize;
    public boolean enableSecLinkReportEntry;
    public boolean enableThresholdStrategy;
    public boolean enableTopUsageUrlCodeCache;
    public List<String> enableTopUsageUrlCodeCacheBlacklist;
    public boolean enableTopUsageUrlCodeCacheTask;
    public boolean enableUploadFileTypeLimit;
    public boolean enableUploadImageTypeLimit;
    public boolean enableUrlUsageTracker;
    public boolean enableViewAttachWithoutSessionId;
    public boolean enableWebStandard;
    public boolean enableWebTokenAuthLogic;
    public boolean enableXBridgeContextLeakFix;
    public boolean isCheckEnable;
    public boolean isDomainStandard;
    public Boolean isH5CoverGlobalProps;
    public boolean isJSBThreadOptEnable;
    public boolean isOnlyLocal;
    public boolean isPartialBlankCheckEnable;
    public boolean isPureBlankCheckEnable;
    public boolean isWebUseAndroid;
    public List<String> padAdapterMigrationToUniformStyleWhiteList;
    public List<String> padPopupMigrationToUniformStyleWhiteList;
    public List<String> pageInitWorkerList;
    public Set<String> pageStackBlackList;
    public Set<String> pageStackWhiteList;
    public boolean pineappleDisableOptimize;
    public boolean reloadWithReset;
    public boolean removeRequestReadPermission;
    public String resUrl;
    public boolean separateVMSdkLoad;
    public boolean shouldResetPageStartUrlWhenReceivedError;
    public boolean useBDXbridge;
    public Boolean useNewContainer;
    public boolean useXBridge3;
    public int maxMemCache = 2097152;
    public List<String> deleteWhen100ErrorList = new ArrayList();
    public List<String> keepWebViewEvent = new ArrayList();
    public boolean enableLynxFontCache = true;
    public boolean enableFinishOnce = true;
    public List<String> webViewAdBlockList = CollectionsKt__CollectionsKt.emptyList();
    public Number cpuMemRecordFrequency = 0;
    public List<String> routerAllowList = CollectionsKt__CollectionsKt.emptyList();
    public List<String> routerBlockList = CollectionsKt__CollectionsKt.emptyList();
    public boolean enableMixLogic = true;
    public int enableGlobalLayoutMemLeak = 1;
    public boolean enableBridgeLeakFix = true;
    public List<C1520830pZO> jsbThreadOptConfig = new ArrayList();
    public boolean showTitle = true;
    public Map<String, ? extends List<String>> forestFmpResourceList = new LinkedHashMap();
    public Boolean enableFmpResourcePreload = Boolean.FALSE;
    public int delaySeconds = 10;
    public int pageInitDelaySeconds = 10;
    public int cardInitDelaySeconds = 10;
    public boolean enablePageEventReport = true;
    public long preRenderMinFreeMemory = 200;
    public long preRenderMaxCacheTime = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    public long checkTimeoutMs = 1500;
    public long snapShotTimeoutMs = 500;
    public float snapShotMaxQuality = 360.0f;
    public float pureColorCheckThreshold = 0.9f;
    public long pureColorCheckTimeoutMs = 500;
    public long partialBlankCheckTimeoutMs = 500;
    public long detectFrequencyInternal = 60000;
    public long pageStackSubscribeDelay = 60000;
    public int urlUsageFlushThreshold = 10;
    public long urlUsageFlushDelay = 2000;
    public int urlUsageQueryThreshold = 10;
    public int urlUsageClearThreshold = 10;
    public double urlUsageDecayFactor = 0.2d;
    public long urlRecordTableSize = 500;
    public long topUsageCodeCacheMaxSize = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    public long codeCachePreloadInterval = 240;
    public long codeCachePreloadTaskInterval = 1000;
    public long urlUsageQueryInterval = 30000;
    public boolean codeCachePreloadByPv = true;
    public long predictMinSceneAvgDuration = 1000;
    public long predictMinIntervalMs = 1000;
    public int predictStatsReportInterval = 10;
    public float commonStrategyThreshold = 0.2f;
    public int topNStrategyN = 2;
    public int bcmChainLength = 3;
    public long hybridViewWindowDurationMs = PageSessionHandleDelay.DEFAULT;
    public long pageStackWindowDurationMs = 2000;
    public int hotUrlCacheMaxSize = 100;
    public int sceneCountMapMaxSize = 50;
    public double sceneRecognizeJaccardThreshold = 0.7d;
    public double sceneRecognizeCosineThreshold = 0.7d;
    public int recentSceneLruCacheMaxSize = 5;
    public int sceneTableMaxCount = 1000;
    public int transitionTableMaxCount = 1000;
    public long sqliteDataExpireMs = 2592000000L;
    public int sqliteCleanThreshold = 5;
    public int sqliteTransFlushThreshold = 5;
    public int forestNormalPoolSize = 5;
    public int forestPreloadPoolSize = 5;
    public boolean enableAnnieXBridgeThreadOpt = true;
    public boolean enableALogMemoryLeakFix = true;

    @Deprecated(message = "待删除")
    public static /* synthetic */ void getEnableRLOptimise$annotations() {
    }

    @Deprecated(message = "待删除")
    public static /* synthetic */ void getPineappleDisableOptimize$annotations() {
    }

    @Deprecated(message = "已迁移至BridgeService")
    public static /* synthetic */ void getUseXBridge3$annotations() {
    }

    public final boolean getAnnieFixWebUpload() {
        return this.annieFixWebUpload;
    }

    public final boolean getAnnieXWorker() {
        return this.annieXWorker;
    }

    public final String getAnniexVids() {
        return this.anniexVids;
    }

    public final int getBcmChainLength() {
        return this.bcmChainLength;
    }

    public final Set<String> getBlockBid() {
        return this.blockBid;
    }

    public final Set<String> getBlockEntranceForm() {
        return this.blockEntranceForm;
    }

    public final List<String> getBlockSchema() {
        return this.blockSchema;
    }

    public final List<String> getBulletFlowPageBlackList() {
        return this.bulletFlowPageBlackList;
    }

    public final List<String> getBulletFlowPageWhiteList() {
        return this.bulletFlowPageWhiteList;
    }

    public final List<String> getBulletLitePageBlackList() {
        return this.bulletLitePageBlackList;
    }

    public final List<String> getBulletLitePageWhiteList() {
        return this.bulletLitePageWhiteList;
    }

    public final InterfaceC1534880pw3 getBulletSettingRunner() {
        return this.bulletSettingRunner;
    }

    public final int getCardInitDelaySeconds() {
        return this.cardInitDelaySeconds;
    }

    public final int getCdnCacheMaxAge() {
        return this.cdnCacheMaxAge;
    }

    public final long getCheckTimeoutMs() {
        return this.checkTimeoutMs;
    }

    public final boolean getCodeCachePreloadByPv() {
        return this.codeCachePreloadByPv;
    }

    public final boolean getCodeCachePreloadByScore() {
        return this.codeCachePreloadByScore;
    }

    public final long getCodeCachePreloadInterval() {
        return this.codeCachePreloadInterval;
    }

    public final List<Float> getCodeCachePreloadScoreModel() {
        return this.codeCachePreloadScoreModel;
    }

    public final long getCodeCachePreloadTaskInterval() {
        return this.codeCachePreloadTaskInterval;
    }

    public final float getCommonStrategyThreshold() {
        return this.commonStrategyThreshold;
    }

    public final Number getCpuMemRecordFrequency() {
        return this.cpuMemRecordFrequency;
    }

    public final int getDelaySeconds() {
        return this.delaySeconds;
    }

    public final List<String> getDeleteWhen100ErrorList() {
        return this.deleteWhen100ErrorList;
    }

    public final long getDetectFrequencyInternal() {
        return this.detectFrequencyInternal;
    }

    public final boolean getEnableALogMemoryLeakFix() {
        return this.enableALogMemoryLeakFix;
    }

    public final boolean getEnableAnnieConvertJsonOpt() {
        return this.enableAnnieConvertJsonOpt;
    }

    public final boolean getEnableAnnieXBridgeThreadOpt() {
        return this.enableAnnieXBridgeThreadOpt;
    }

    public final boolean getEnableAnnieXPadGPContainerMigration() {
        return this.enableAnnieXPadGPContainerMigration;
    }

    public final boolean getEnableArgusCsrfProtect() {
        return this.enableArgusCsrfProtect;
    }

    public final boolean getEnableArgusFetchCdnConfigInternal() {
        return this.enableArgusFetchCdnConfigInternal;
    }

    public final boolean getEnableAutoPlayBGMParam() {
        return this.enableAutoPlayBGMParam;
    }

    public final boolean getEnableBridgeLeakFix() {
        return this.enableBridgeLeakFix;
    }

    public final boolean getEnableBulletContextLeakFix() {
        return this.enableBulletContextLeakFix;
    }

    public final boolean getEnableBulletPreRenderGovern() {
        return this.enableBulletPreRenderGovern;
    }

    public final boolean getEnableBulletSettingDelay() {
        return this.enableBulletSettingDelay;
    }

    public final boolean getEnableCardInit() {
        return this.enableCardInit;
    }

    public final boolean getEnableDefaultInit() {
        return this.enableDefaultInit;
    }

    public final boolean getEnableFinishOnce() {
        return this.enableFinishOnce;
    }

    public final Boolean getEnableFmpResourcePreload() {
        return this.enableFmpResourcePreload;
    }

    public final boolean getEnableForestTemplateProvider() {
        return this.enableForestTemplateProvider;
    }

    public final boolean getEnableGeckoLoaderSecure() {
        return this.enableGeckoLoaderSecure;
    }

    public final int getEnableGlobalLayoutMemLeak() {
        return this.enableGlobalLayoutMemLeak;
    }

    public final boolean getEnableGlobalPropsCacheOptimize() {
        return this.enableGlobalPropsCacheOptimize;
    }

    public final boolean getEnableGlobalTemplateProvider() {
        return this.enableGlobalTemplateProvider;
    }

    public final boolean getEnableJSBReleaseCache() {
        return this.enableJSBReleaseCache;
    }

    public final boolean getEnableJsonOpt() {
        return this.enableJsonOpt;
    }

    public final boolean getEnableLynxFontCache() {
        return this.enableLynxFontCache;
    }

    public final boolean getEnableMemLeakExperiment() {
        return this.enableMemLeakExperiment;
    }

    public final boolean getEnableMixLogic() {
        return this.enableMixLogic;
    }

    public final boolean getEnableNaEventReport() {
        return this.enableNaEventReport;
    }

    public final boolean getEnableNaStackStore() {
        return this.enableNaStackStore;
    }

    public final boolean getEnableNextPredict() {
        return this.enableNextPredict;
    }

    public final boolean getEnablePadAdapterMigrationToUniformStyle() {
        return this.enablePadAdapterMigrationToUniformStyle;
    }

    public final boolean getEnablePadCoreSceneSplitScreenFix() {
        return this.enablePadCoreSceneSplitScreenFix;
    }

    public final boolean getEnablePadPopupMigrationToUniformStyle() {
        return this.enablePadPopupMigrationToUniformStyle;
    }

    public final boolean getEnablePageEventReport() {
        return this.enablePageEventReport;
    }

    public final boolean getEnablePageInit() {
        return this.enablePageInit;
    }

    public final boolean getEnablePreload() {
        return this.enablePreload;
    }

    public final boolean getEnableRLOptimise() {
        return this.enableRLOptimise;
    }

    public final boolean getEnableRedirectDefaultCache() {
        return this.enableRedirectDefaultCache;
    }

    public final boolean getEnableReloadContextMerge() {
        return this.enableReloadContextMerge;
    }

    public final boolean getEnableRemoveDouyinScreenInfoParams() {
        return this.enableRemoveDouyinScreenInfoParams;
    }

    public final boolean getEnableSceneBcmChainInfo() {
        return this.enableSceneBcmChainInfo;
    }

    public final boolean getEnableSceneRecognize() {
        return this.enableSceneRecognize;
    }

    public final boolean getEnableSecLinkReportEntry() {
        return this.enableSecLinkReportEntry;
    }

    public final boolean getEnableThresholdStrategy() {
        return this.enableThresholdStrategy;
    }

    public final boolean getEnableTopUsageUrlCodeCache() {
        return this.enableTopUsageUrlCodeCache;
    }

    public final List<String> getEnableTopUsageUrlCodeCacheBlacklist() {
        return this.enableTopUsageUrlCodeCacheBlacklist;
    }

    public final boolean getEnableTopUsageUrlCodeCacheTask() {
        return this.enableTopUsageUrlCodeCacheTask;
    }

    public final boolean getEnableUploadFileTypeLimit() {
        return this.enableUploadFileTypeLimit;
    }

    public final boolean getEnableUploadImageTypeLimit() {
        return this.enableUploadImageTypeLimit;
    }

    public final boolean getEnableUrlUsageTracker() {
        return this.enableUrlUsageTracker;
    }

    public final boolean getEnableViewAttachWithoutSessionId() {
        return this.enableViewAttachWithoutSessionId;
    }

    public final boolean getEnableWebStandard() {
        return this.enableWebStandard;
    }

    public final boolean getEnableWebTokenAuthLogic() {
        return this.enableWebTokenAuthLogic;
    }

    public final boolean getEnableXBridgeContextLeakFix() {
        return this.enableXBridgeContextLeakFix;
    }

    public final Map<String, List<String>> getForestFmpResourceList() {
        return this.forestFmpResourceList;
    }

    public final int getForestNormalPoolSize() {
        return this.forestNormalPoolSize;
    }

    public final int getForestPreloadPoolSize() {
        return this.forestPreloadPoolSize;
    }

    public final int getHotUrlCacheMaxSize() {
        return this.hotUrlCacheMaxSize;
    }

    public final long getHybridViewWindowDurationMs() {
        return this.hybridViewWindowDurationMs;
    }

    public final List<C1520830pZO> getJsbThreadOptConfig() {
        return this.jsbThreadOptConfig;
    }

    public final List<String> getKeepWebViewEvent() {
        return this.keepWebViewEvent;
    }

    public final int getMaxMemCache() {
        return this.maxMemCache;
    }

    public final List<String> getPadAdapterMigrationToUniformStyleWhiteList() {
        return this.padAdapterMigrationToUniformStyleWhiteList;
    }

    public final List<String> getPadPopupMigrationToUniformStyleWhiteList() {
        return this.padPopupMigrationToUniformStyleWhiteList;
    }

    public final int getPageInitDelaySeconds() {
        return this.pageInitDelaySeconds;
    }

    public final List<String> getPageInitWorkerList() {
        return this.pageInitWorkerList;
    }

    public final Set<String> getPageStackBlackList() {
        return this.pageStackBlackList;
    }

    public final long getPageStackSubscribeDelay() {
        return this.pageStackSubscribeDelay;
    }

    public final Set<String> getPageStackWhiteList() {
        return this.pageStackWhiteList;
    }

    public final long getPageStackWindowDurationMs() {
        return this.pageStackWindowDurationMs;
    }

    public final long getPartialBlankCheckTimeoutMs() {
        return this.partialBlankCheckTimeoutMs;
    }

    public final boolean getPineappleDisableOptimize() {
        return this.pineappleDisableOptimize;
    }

    public final long getPreRenderMaxCacheTime() {
        return this.preRenderMaxCacheTime;
    }

    public final long getPreRenderMinFreeMemory() {
        return this.preRenderMinFreeMemory;
    }

    public final long getPredictMinIntervalMs() {
        return this.predictMinIntervalMs;
    }

    public final long getPredictMinSceneAvgDuration() {
        return this.predictMinSceneAvgDuration;
    }

    public final int getPredictStatsReportInterval() {
        return this.predictStatsReportInterval;
    }

    public final float getPureColorCheckThreshold() {
        return this.pureColorCheckThreshold;
    }

    public final long getPureColorCheckTimeoutMs() {
        return this.pureColorCheckTimeoutMs;
    }

    public final int getRecentSceneLruCacheMaxSize() {
        return this.recentSceneLruCacheMaxSize;
    }

    public final boolean getReloadWithReset() {
        return this.reloadWithReset;
    }

    public final boolean getRemoveRequestReadPermission() {
        return this.removeRequestReadPermission;
    }

    public final String getResUrl() {
        return this.resUrl;
    }

    public final List<String> getRouterAllowList() {
        return this.routerAllowList;
    }

    public final List<String> getRouterBlockList() {
        return this.routerBlockList;
    }

    public final int getSceneCountMapMaxSize() {
        return this.sceneCountMapMaxSize;
    }

    public final double getSceneRecognizeCosineThreshold() {
        return this.sceneRecognizeCosineThreshold;
    }

    public final double getSceneRecognizeJaccardThreshold() {
        return this.sceneRecognizeJaccardThreshold;
    }

    public final int getSceneTableMaxCount() {
        return this.sceneTableMaxCount;
    }

    public final boolean getSeparateVMSdkLoad() {
        return this.separateVMSdkLoad;
    }

    public final boolean getShouldResetPageStartUrlWhenReceivedError() {
        return this.shouldResetPageStartUrlWhenReceivedError;
    }

    public final boolean getShowTitle() {
        return this.showTitle;
    }

    public final float getSnapShotMaxQuality() {
        return this.snapShotMaxQuality;
    }

    public final long getSnapShotTimeoutMs() {
        return this.snapShotTimeoutMs;
    }

    public final int getSqliteCleanThreshold() {
        return this.sqliteCleanThreshold;
    }

    public final long getSqliteDataExpireMs() {
        return this.sqliteDataExpireMs;
    }

    public final int getSqliteTransFlushThreshold() {
        return this.sqliteTransFlushThreshold;
    }

    public final int getTopNStrategyN() {
        return this.topNStrategyN;
    }

    public final long getTopUsageCodeCacheMaxSize() {
        return this.topUsageCodeCacheMaxSize;
    }

    public final int getTransitionTableMaxCount() {
        return this.transitionTableMaxCount;
    }

    public final long getUrlRecordTableSize() {
        return this.urlRecordTableSize;
    }

    public final int getUrlUsageClearThreshold() {
        return this.urlUsageClearThreshold;
    }

    public final double getUrlUsageDecayFactor() {
        return this.urlUsageDecayFactor;
    }

    public final long getUrlUsageFlushDelay() {
        return this.urlUsageFlushDelay;
    }

    public final int getUrlUsageFlushThreshold() {
        return this.urlUsageFlushThreshold;
    }

    public final long getUrlUsageQueryInterval() {
        return this.urlUsageQueryInterval;
    }

    public final int getUrlUsageQueryThreshold() {
        return this.urlUsageQueryThreshold;
    }

    public final boolean getUseBDXbridge() {
        return this.useBDXbridge;
    }

    public final Boolean getUseNewContainer() {
        return this.useNewContainer;
    }

    public final boolean getUseXBridge3() {
        return this.useXBridge3;
    }

    public final List<String> getWebViewAdBlockList() {
        return this.webViewAdBlockList;
    }

    public final boolean isCheckEnable() {
        return this.isCheckEnable;
    }

    public final boolean isDomainStandard() {
        return this.isDomainStandard;
    }

    public final Boolean isH5CoverGlobalProps() {
        return this.isH5CoverGlobalProps;
    }

    public final boolean isJSBThreadOptEnable() {
        return this.isJSBThreadOptEnable;
    }

    public final boolean isOnlyLocal() {
        return this.isOnlyLocal;
    }

    public final boolean isPartialBlankCheckEnable() {
        return this.isPartialBlankCheckEnable;
    }

    public final boolean isPureBlankCheckEnable() {
        return this.isPureBlankCheckEnable;
    }

    public final boolean isWebUseAndroid() {
        return this.isWebUseAndroid;
    }

    public final void setAnnieFixWebUpload(boolean z) {
        this.annieFixWebUpload = z;
    }

    public final void setAnnieXWorker(boolean z) {
        this.annieXWorker = z;
    }

    public final void setAnniexVids(String str) {
        this.anniexVids = str;
    }

    public final void setBcmChainLength(int i) {
        this.bcmChainLength = i;
    }

    public final void setBlockBid(Set<String> set) {
        this.blockBid = set;
    }

    public final void setBlockEntranceForm(Set<String> set) {
        this.blockEntranceForm = set;
    }

    public final void setBlockSchema(List<String> list) {
        this.blockSchema = list;
    }

    public final void setBulletFlowPageBlackList(List<String> list) {
        this.bulletFlowPageBlackList = list;
    }

    public final void setBulletFlowPageWhiteList(List<String> list) {
        this.bulletFlowPageWhiteList = list;
    }

    public final void setBulletLitePageBlackList(List<String> list) {
        this.bulletLitePageBlackList = list;
    }

    public final void setBulletLitePageWhiteList(List<String> list) {
        this.bulletLitePageWhiteList = list;
    }

    public final void setBulletSettingRunner(InterfaceC1534880pw3 interfaceC1534880pw3) {
        this.bulletSettingRunner = interfaceC1534880pw3;
    }

    public final void setCardInitDelaySeconds(int i) {
        this.cardInitDelaySeconds = i;
    }

    public final void setCdnCacheMaxAge(int i) {
        this.cdnCacheMaxAge = i;
    }

    public final void setCheckEnable(boolean z) {
        this.isCheckEnable = z;
    }

    public final void setCheckTimeoutMs(long j) {
        this.checkTimeoutMs = j;
    }

    public final void setCodeCachePreloadByPv(boolean z) {
        this.codeCachePreloadByPv = z;
    }

    public final void setCodeCachePreloadByScore(boolean z) {
        this.codeCachePreloadByScore = z;
    }

    public final void setCodeCachePreloadInterval(long j) {
        this.codeCachePreloadInterval = j;
    }

    public final void setCodeCachePreloadScoreModel(List<Float> list) {
        this.codeCachePreloadScoreModel = list;
    }

    public final void setCodeCachePreloadTaskInterval(long j) {
        this.codeCachePreloadTaskInterval = j;
    }

    public final void setCommonStrategyThreshold(float f) {
        this.commonStrategyThreshold = f;
    }

    public final void setDelaySeconds(int i) {
        this.delaySeconds = i;
    }

    public final void setDetectFrequencyInternal(long j) {
        this.detectFrequencyInternal = j;
    }

    public final void setDomainStandard(boolean z) {
        this.isDomainStandard = z;
    }

    public final void setEnableALogMemoryLeakFix(boolean z) {
        this.enableALogMemoryLeakFix = z;
    }

    public final void setEnableAnnieConvertJsonOpt(boolean z) {
        this.enableAnnieConvertJsonOpt = z;
    }

    public final void setEnableAnnieXBridgeThreadOpt(boolean z) {
        this.enableAnnieXBridgeThreadOpt = z;
    }

    public final void setEnableAnnieXPadGPContainerMigration(boolean z) {
        this.enableAnnieXPadGPContainerMigration = z;
    }

    public final void setEnableArgusCsrfProtect(boolean z) {
        this.enableArgusCsrfProtect = z;
    }

    public final void setEnableArgusFetchCdnConfigInternal(boolean z) {
        this.enableArgusFetchCdnConfigInternal = z;
    }

    public final void setEnableAutoPlayBGMParam(boolean z) {
        this.enableAutoPlayBGMParam = z;
    }

    public final void setEnableBridgeLeakFix(boolean z) {
        this.enableBridgeLeakFix = z;
    }

    public final void setEnableBulletContextLeakFix(boolean z) {
        this.enableBulletContextLeakFix = z;
    }

    public final void setEnableBulletPreRenderGovern(boolean z) {
        this.enableBulletPreRenderGovern = z;
    }

    public final void setEnableBulletSettingDelay(boolean z) {
        this.enableBulletSettingDelay = z;
    }

    public final void setEnableCardInit(boolean z) {
        this.enableCardInit = z;
    }

    public final void setEnableDefaultInit(boolean z) {
        this.enableDefaultInit = z;
    }

    public final void setEnableFinishOnce(boolean z) {
        this.enableFinishOnce = z;
    }

    public final void setEnableFmpResourcePreload(Boolean bool) {
        this.enableFmpResourcePreload = bool;
    }

    public final void setEnableForestTemplateProvider(boolean z) {
        this.enableForestTemplateProvider = z;
    }

    public final void setEnableGeckoLoaderSecure(boolean z) {
        this.enableGeckoLoaderSecure = z;
    }

    public final void setEnableGlobalLayoutMemLeak(int i) {
        this.enableGlobalLayoutMemLeak = i;
    }

    public final void setEnableGlobalPropsCacheOptimize(boolean z) {
        this.enableGlobalPropsCacheOptimize = z;
    }

    public final void setEnableGlobalTemplateProvider(boolean z) {
        this.enableGlobalTemplateProvider = z;
    }

    public final void setEnableJSBReleaseCache(boolean z) {
        this.enableJSBReleaseCache = z;
    }

    public final void setEnableJsonOpt(boolean z) {
        this.enableJsonOpt = z;
    }

    public final void setEnableLynxFontCache(boolean z) {
        this.enableLynxFontCache = z;
    }

    public final void setEnableMemLeakExperiment(boolean z) {
        this.enableMemLeakExperiment = z;
    }

    public final void setEnableMixLogic(boolean z) {
        this.enableMixLogic = z;
    }

    public final void setEnableNaEventReport(boolean z) {
        this.enableNaEventReport = z;
    }

    public final void setEnableNaStackStore(boolean z) {
        this.enableNaStackStore = z;
    }

    public final void setEnableNextPredict(boolean z) {
        this.enableNextPredict = z;
    }

    public final void setEnablePadAdapterMigrationToUniformStyle(boolean z) {
        this.enablePadAdapterMigrationToUniformStyle = z;
    }

    public final void setEnablePadCoreSceneSplitScreenFix(boolean z) {
        this.enablePadCoreSceneSplitScreenFix = z;
    }

    public final void setEnablePadPopupMigrationToUniformStyle(boolean z) {
        this.enablePadPopupMigrationToUniformStyle = z;
    }

    public final void setEnablePageEventReport(boolean z) {
        this.enablePageEventReport = z;
    }

    public final void setEnablePageInit(boolean z) {
        this.enablePageInit = z;
    }

    public final void setEnablePreload(boolean z) {
        this.enablePreload = z;
    }

    public final void setEnableRLOptimise(boolean z) {
        this.enableRLOptimise = z;
    }

    public final void setEnableRedirectDefaultCache(boolean z) {
        this.enableRedirectDefaultCache = z;
    }

    public final void setEnableReloadContextMerge(boolean z) {
        this.enableReloadContextMerge = z;
    }

    public final void setEnableRemoveDouyinScreenInfoParams(boolean z) {
        this.enableRemoveDouyinScreenInfoParams = z;
    }

    public final void setEnableSceneBcmChainInfo(boolean z) {
        this.enableSceneBcmChainInfo = z;
    }

    public final void setEnableSceneRecognize(boolean z) {
        this.enableSceneRecognize = z;
    }

    public final void setEnableSecLinkReportEntry(boolean z) {
        this.enableSecLinkReportEntry = z;
    }

    public final void setEnableThresholdStrategy(boolean z) {
        this.enableThresholdStrategy = z;
    }

    public final void setEnableTopUsageUrlCodeCache(boolean z) {
        this.enableTopUsageUrlCodeCache = z;
    }

    public final void setEnableTopUsageUrlCodeCacheBlacklist(List<String> list) {
        this.enableTopUsageUrlCodeCacheBlacklist = list;
    }

    public final void setEnableTopUsageUrlCodeCacheTask(boolean z) {
        this.enableTopUsageUrlCodeCacheTask = z;
    }

    public final void setEnableUploadFileTypeLimit(boolean z) {
        this.enableUploadFileTypeLimit = z;
    }

    public final void setEnableUploadImageTypeLimit(boolean z) {
        this.enableUploadImageTypeLimit = z;
    }

    public final void setEnableUrlUsageTracker(boolean z) {
        this.enableUrlUsageTracker = z;
    }

    public final void setEnableViewAttachWithoutSessionId(boolean z) {
        this.enableViewAttachWithoutSessionId = z;
    }

    public final void setEnableWebStandard(boolean z) {
        this.enableWebStandard = z;
    }

    public final void setEnableWebTokenAuthLogic(boolean z) {
        this.enableWebTokenAuthLogic = z;
    }

    public final void setEnableXBridgeContextLeakFix(boolean z) {
        this.enableXBridgeContextLeakFix = z;
    }

    public final void setForestFmpResourceList(Map<String, ? extends List<String>> map) {
        this.forestFmpResourceList = map;
    }

    public final void setForestNormalPoolSize(int i) {
        this.forestNormalPoolSize = i;
    }

    public final void setForestPreloadPoolSize(int i) {
        this.forestPreloadPoolSize = i;
    }

    public final void setH5CoverGlobalProps(Boolean bool) {
        this.isH5CoverGlobalProps = bool;
    }

    public final void setHotUrlCacheMaxSize(int i) {
        this.hotUrlCacheMaxSize = i;
    }

    public final void setHybridViewWindowDurationMs(long j) {
        this.hybridViewWindowDurationMs = j;
    }

    public final void setJSBThreadOptEnable(boolean z) {
        this.isJSBThreadOptEnable = z;
    }

    public final void setMaxMemCache(int i) {
        this.maxMemCache = i;
    }

    public final void setOnlyLocal(boolean z) {
        this.isOnlyLocal = z;
    }

    public final void setPadAdapterMigrationToUniformStyleWhiteList(List<String> list) {
        this.padAdapterMigrationToUniformStyleWhiteList = list;
    }

    public final void setPadPopupMigrationToUniformStyleWhiteList(List<String> list) {
        this.padPopupMigrationToUniformStyleWhiteList = list;
    }

    public final void setPageInitDelaySeconds(int i) {
        this.pageInitDelaySeconds = i;
    }

    public final void setPageInitWorkerList(List<String> list) {
        this.pageInitWorkerList = list;
    }

    public final void setPageStackBlackList(Set<String> set) {
        this.pageStackBlackList = set;
    }

    public final void setPageStackSubscribeDelay(long j) {
        this.pageStackSubscribeDelay = j;
    }

    public final void setPageStackWhiteList(Set<String> set) {
        this.pageStackWhiteList = set;
    }

    public final void setPageStackWindowDurationMs(long j) {
        this.pageStackWindowDurationMs = j;
    }

    public final void setPartialBlankCheckEnable(boolean z) {
        this.isPartialBlankCheckEnable = z;
    }

    public final void setPartialBlankCheckTimeoutMs(long j) {
        this.partialBlankCheckTimeoutMs = j;
    }

    public final void setPineappleDisableOptimize(boolean z) {
        this.pineappleDisableOptimize = z;
    }

    public final void setPreRenderMaxCacheTime(long j) {
        this.preRenderMaxCacheTime = j;
    }

    public final void setPreRenderMinFreeMemory(long j) {
        this.preRenderMinFreeMemory = j;
    }

    public final void setPredictMinIntervalMs(long j) {
        this.predictMinIntervalMs = j;
    }

    public final void setPredictMinSceneAvgDuration(long j) {
        this.predictMinSceneAvgDuration = j;
    }

    public final void setPredictStatsReportInterval(int i) {
        this.predictStatsReportInterval = i;
    }

    public final void setPureBlankCheckEnable(boolean z) {
        this.isPureBlankCheckEnable = z;
    }

    public final void setPureColorCheckThreshold(float f) {
        this.pureColorCheckThreshold = f;
    }

    public final void setPureColorCheckTimeoutMs(long j) {
        this.pureColorCheckTimeoutMs = j;
    }

    public final void setRecentSceneLruCacheMaxSize(int i) {
        this.recentSceneLruCacheMaxSize = i;
    }

    public final void setReloadWithReset(boolean z) {
        this.reloadWithReset = z;
    }

    public final void setRemoveRequestReadPermission(boolean z) {
        this.removeRequestReadPermission = z;
    }

    public final void setResUrl(String str) {
        this.resUrl = str;
    }

    public final void setSceneCountMapMaxSize(int i) {
        this.sceneCountMapMaxSize = i;
    }

    public final void setSceneRecognizeCosineThreshold(double d) {
        this.sceneRecognizeCosineThreshold = d;
    }

    public final void setSceneRecognizeJaccardThreshold(double d) {
        this.sceneRecognizeJaccardThreshold = d;
    }

    public final void setSceneTableMaxCount(int i) {
        this.sceneTableMaxCount = i;
    }

    public final void setSeparateVMSdkLoad(boolean z) {
        this.separateVMSdkLoad = z;
    }

    public final void setShouldResetPageStartUrlWhenReceivedError(boolean z) {
        this.shouldResetPageStartUrlWhenReceivedError = z;
    }

    public final void setShowTitle(boolean z) {
        this.showTitle = z;
    }

    public final void setSnapShotMaxQuality(float f) {
        this.snapShotMaxQuality = f;
    }

    public final void setSnapShotTimeoutMs(long j) {
        this.snapShotTimeoutMs = j;
    }

    public final void setSqliteCleanThreshold(int i) {
        this.sqliteCleanThreshold = i;
    }

    public final void setSqliteDataExpireMs(long j) {
        this.sqliteDataExpireMs = j;
    }

    public final void setSqliteTransFlushThreshold(int i) {
        this.sqliteTransFlushThreshold = i;
    }

    public final void setTopNStrategyN(int i) {
        this.topNStrategyN = i;
    }

    public final void setTopUsageCodeCacheMaxSize(long j) {
        this.topUsageCodeCacheMaxSize = j;
    }

    public final void setTransitionTableMaxCount(int i) {
        this.transitionTableMaxCount = i;
    }

    public final void setUrlRecordTableSize(long j) {
        this.urlRecordTableSize = j;
    }

    public final void setUrlUsageClearThreshold(int i) {
        this.urlUsageClearThreshold = i;
    }

    public final void setUrlUsageDecayFactor(double d) {
        this.urlUsageDecayFactor = d;
    }

    public final void setUrlUsageFlushDelay(long j) {
        this.urlUsageFlushDelay = j;
    }

    public final void setUrlUsageFlushThreshold(int i) {
        this.urlUsageFlushThreshold = i;
    }

    public final void setUrlUsageQueryInterval(long j) {
        this.urlUsageQueryInterval = j;
    }

    public final void setUrlUsageQueryThreshold(int i) {
        this.urlUsageQueryThreshold = i;
    }

    public final void setUseBDXbridge(boolean z) {
        this.useBDXbridge = z;
    }

    public final void setUseNewContainer(Boolean bool) {
        this.useNewContainer = bool;
    }

    public final void setUseXBridge3(boolean z) {
        this.useXBridge3 = z;
    }

    public final void setWebUseAndroid(boolean z) {
        this.isWebUseAndroid = z;
    }

    public final void setCpuMemRecordFrequency(Number number) {
        Intrinsics.checkNotNullParameter(number, "<set-?>");
        this.cpuMemRecordFrequency = number;
    }

    public final void setDeleteWhen100ErrorList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.deleteWhen100ErrorList = list;
    }

    public final void setJsbThreadOptConfig(List<C1520830pZO> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.jsbThreadOptConfig = list;
    }

    public final void setKeepWebViewEvent(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.keepWebViewEvent = list;
    }

    public final void setRouterAllowList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.routerAllowList = list;
    }

    public final void setRouterBlockList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.routerBlockList = list;
    }

    public final void setWebViewAdBlockList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.webViewAdBlockList = list;
    }
}
