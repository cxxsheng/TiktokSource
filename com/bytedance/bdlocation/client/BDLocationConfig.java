package com.bytedance.bdlocation.client;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.callback.BDRestrictedMode;
import com.bytedance.bdlocation.callback.IDYHostInfoProvider;
import com.bytedance.bdlocation.callback.ILocationInfoExtra;
import com.bytedance.bdlocation.callback.IPermissionChecker;
import com.bytedance.bdlocation.callback.LocationNotification;
import com.bytedance.bdlocation.callback.LocationSubmitNotification;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.entity.LogIdCacheEntity;
import com.bytedance.bdlocation.entity.bpea.BPEACertCheckResult;
import com.bytedance.bdlocation.event.IEventManager;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.network.ICustomNetworkApi;
import com.bytedance.bdlocation.permission.PermissionManager;
import com.bytedance.bdlocation.scan.bluetooth.BLECacheEntity;
import com.bytedance.bdlocation.service.BDLocationExtrasService;
import com.bytedance.bdlocation.settings.LocationSettingUtil;
import com.bytedance.bdlocation.store.LocationCache;
import com.bytedance.bdlocation.utils.BDLocationReflectUtils;
import com.bytedance.bdlocation.utils.background.BackgroundProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class BDLocationConfig {
    public static boolean isDebug = false;
    public static BLECacheEntity mBleCacheEntity = null;
    public static boolean mEnableTraceroute = false;
    public static LogIdCacheEntity mLogIdCacheEntity = null;
    public static JSONObject mShakeConfig = null;
    public static boolean sAllowFetchConfigAtStart = false;
    public static boolean sAllowLocateFallback = true;
    public static long sAppBootTime = 0;
    public static int sBaseStationInfoType = 0;
    public static JSONObject sBeaconConfig = null;
    public static long sBootLegitimateTime = 3000;
    public static Map<String, Object> sBpeaCerts = null;
    public static int sBssNum = 10;
    public static Map<String, String> sCommonParams = null;
    public static volatile Context sContext = null;
    public static IDYHostInfoProvider sDYHostInfoProvider = null;
    public static List<String> sDisableUuidList = null;
    public static boolean sEnableCheckConnectWifi = false;
    public static boolean sEnableCheckRefreshWifiTime = false;
    public static boolean sEnableDestroyAMapContinuousClient = false;
    public static boolean sEnableDestroyAMapSingleClient = false;
    public static boolean sEnableLightLocation = false;
    public static boolean sEnableLightLocationNewPolicy = false;
    public static String sEnableLocationOptBpeaList = "";
    public static boolean sEnableLocationOptEncrypt = false;
    public static Pair<String, String> sEnv = null;
    public static IEventManager sEventManager = null;
    public static long sInitStartTime = 0;
    public static boolean sIsAMapGPSCollectAlwaysUseNewAMapClient = true;
    public static boolean sIsIndepentThreadGetScanResults = false;
    public static boolean sIsPollingUpload = false;
    public static boolean sIsUpload = true;
    public static boolean sIsUploadBaseSite = true;
    public static boolean sIsUploadGPS = true;
    public static boolean sIsUploadLocation = true;
    public static boolean sIsUploadWIFI = true;
    public static ILocationInfoExtra sLocationInfoExtra = null;
    public static long sMaxLocationTimeMs = 300000;
    public static String sMockWifiName = null;
    public static boolean sNeedDownGradeLocationInOverseas = false;
    public static ICustomNetworkApi sNetworkApi = null;
    public static long sNetworkStatusChangeUploadInterval = 60000;
    public static boolean sOpenWifiListMonitor = false;
    public static IPermissionChecker sPermissionChecker = null;
    public static BackgroundProvider sProvider = null;
    public static boolean sReportAtStart = true;
    public static boolean sReportLocationAtStart = false;
    public static BDRestrictedMode sRestrictedMode = null;
    public static String sSessionId = null;
    public static boolean sShouldRequestLocation = false;
    public static boolean sUploadBleImmediately = false;
    public static long sUploadInterval = 300000;
    public static boolean sUploadMccAndSystemRegionInfo = true;
    public static boolean sUseGpsCheckRegion = false;
    public static int sWifiNum = 30;
    public static long sWifiScanInterval;
    public static String sWorldView;
    public static Locale sLocale = Locale.getDefault();
    public static boolean sIsChineseChannel = true;
    public static int sLocateType = 3;
    public static String RESTRICTED_LOCK = "RESTRICTED_LOCK";
    public static boolean sIsStrictRestrictedMode = false;
    public static String sBaseUrl = "";
    public static SparseArray<List<LocationNotification>> sNotifications = new SparseArray<>();
    public static boolean isPrivacyConfirmed = false;
    public static boolean sOnline = true;
    public static boolean sIsMockEnable = false;
    public static boolean sIsMockUpload = true;
    public static volatile boolean isInit = false;
    public static String sSlardarAid = "306184";
    public static String sDeviceId = "";
    public static String sAppId = "";
    public static String sSdkVersion = "2.17.6-rc.46.1-bugfix";
    public static String sChannel = "";
    public static String sAppVersion = "";
    public static String sUpdateVersionCode = "";
    public static String sPackageName = "";
    public static boolean sEnableHARCollect = false;
    public static int sHARStatusRange = 64;
    public static boolean sEnableBpea = true;
    public static int sUploadBleNum = 30;
    public static long sScanBleInterval = 1000;
    public static boolean sScanBle = false;
    public static boolean sCheckLocationBpea = false;
    public static int sLocationMode = 2;
    public static List<LocationSubmitNotification> sSubmitNotifications = null;
    public static boolean sFirstRequestLocation = true;
    public static long sOverseasGetLocationFailedUseCacheValidity = 28800000;
    public static boolean sRegionInChineseChannel = true;
    public static String sRedGeoNameIds = "1814991,1819730,1821275";
    public static boolean sIsFirstLocation = true;
    public static boolean sUseNewCacheStrategy = false;
    public static boolean sCollectLightInfo = false;
    public static int sLightInfoInterval = 3;
    public static int sMaxLightCount = 30;
    public static long sMaxLightDuration = 5000;
    public static long sGpsScanInterval = 0;
    public static boolean sEnableGpsScan = false;
    public static boolean sAsyncScanWifi = true;
    public static int sConnectWifiRssi = -60;
    public static long sCheckRefreshWifiTimeInterval = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    public static boolean sEnableScanWifi = true;
    public static boolean sUseNewReverseGeoLocationApi = false;
    public static boolean sIsNoLocReqCgiEnable = false;
    public static boolean sIsSysNetworkLocEnable = true;
    public static boolean sEnableMonitor = false;
    public static int sMonitorStrategy = 0;
    public static long sMonitorStrategyInterval = PageSessionHandleDelay.DEFAULT;
    public static List<String> sMonitorStrategyClassMemberList = new ArrayList();
    public static List<String> sMonitorBusinessStartLocationClassMemberList = new ArrayList();
    public static List<String> sMonitorBusinessStopLocationClassMemberList = new ArrayList();
    public static boolean sEnableBackgroundLocation = false;
    public static long sInfoRequestKeyParamsMaxCacheTime = 86400000;
    public static boolean sEnableInfoRequestOpt = false;
    public static long sMaxWaitGpsTimeMillis = 0;
    public static boolean sEnablePreLocationCallback = false;
    public static boolean sEnableSelfStartService = true;
    public static String sByteLocationLibraParam = "";
    public static long sSearchLocationCacheTime = -1;
    public static String sByteLocationWhiteList = "";
    public static int sCollectGpsType = 0;
    public static boolean sEnableRescanWifi = false;
    public static int sRescanWifiCount = 60;
    public static boolean sUseCacheCondition = false;
    public static String sDisableCollectAMapLocationSource = "unknown_source";
    public static String sHotBootLocToken = "";
    public static int sHotBootCacheTime = -1;
    public static int sColdBootCollectGpsStrategy = 0;
    public static boolean sColdBootCollectGps = false;
    public static boolean sEnableCollectGPSLocationInBatterySavingMode = false;
    public static boolean sEnableCollectNetworkLocationInBatterySavingMode = false;
    public static boolean sEnableCollectAMapLocationInBatterySavingMode = false;
    public static boolean sEnableCollectBleInBatterySavingMode = false;
    public static boolean sEnableUploadLastLogId = true;
    public static String sNetworkSignatureMode = "";
    public static long sDefaultGpsScanInterval = 0;
    public static long sLocalDefaultGpsScanInterval = 15000;
    public static boolean sEnableCheckUploadCompliance = true;
    public static boolean sEenableBackgroundUploadLocation = false;
    public static boolean sEnableCheckLastLogId = true;
    public static boolean sEnableUseCoarseLocation = false;
    public static boolean sEnableDimLocationCheck = false;
    public static boolean sEnableTailLocateOptimize = false;
    public static float sTailAccuracyThreshold = 100.0f;
    public static long sTailWifiTimeThreshold = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    public static String sDisableTailLocateOptimizeSource = "unknown_source";
    public static boolean sIsUploadFreshBaseStation = false;
    public static long sFreshBaseStationTimeout = 0;
    public static boolean sEnableUploadLastLocationInfo = false;
    public static boolean sEnableCollectContinuousGPSLocation = false;
    public static long sCollectContinuousGPSInterval = 1000;
    public static long sCollectContinuousGPSDuration = 5000;
    public static String sCollectContinuousGPSTokenBlacklist = "";
    public static boolean sCollectContinuousGpsDisableGnssUpload = false;
    public static boolean sCollectContinuousGpsOnlyLast = true;
    public static boolean sColdBootABTest = false;

    public static int checkConnectWifiRssi() {
        return sConnectWifiRssi;
    }

    public static long checkRefreshWifiTimeInterval() {
        return sCheckRefreshWifiTimeInterval;
    }

    public static boolean enableBackgroundLocation() {
        return sEnableBackgroundLocation;
    }

    public static boolean enableBackgroundUploadLocation() {
        return sEenableBackgroundUploadLocation;
    }

    public static boolean enableBpea() {
        return sEnableBpea;
    }

    public static boolean enableCheckConnectWifi() {
        return sEnableCheckConnectWifi;
    }

    public static boolean enableCheckLastLogId() {
        return sEnableCheckLastLogId;
    }

    public static boolean enableCheckRefreshWifiTime() {
        return sEnableCheckRefreshWifiTime;
    }

    public static boolean enableCheckUploadCompliance() {
        return sEnableCheckUploadCompliance;
    }

    public static boolean enableCollectAMapLocationInBatterySavingMode() {
        return sEnableCollectAMapLocationInBatterySavingMode;
    }

    public static boolean enableCollectBleInBatterySavingMode() {
        return sEnableCollectBleInBatterySavingMode;
    }

    public static boolean enableCollectContinuousGPSLocation() {
        return sEnableCollectContinuousGPSLocation;
    }

    public static boolean enableCollectGPSLocationInBatterySavingMode() {
        return sEnableCollectGPSLocationInBatterySavingMode;
    }

    public static boolean enableCollectNetworkLocationInBatterySavingMode() {
        return sEnableCollectNetworkLocationInBatterySavingMode;
    }

    public static boolean enableDestroyAMapContinuousClient() {
        return sEnableDestroyAMapContinuousClient;
    }

    public static boolean enableDestroyAMapSingleClient() {
        return sEnableDestroyAMapSingleClient;
    }

    public static boolean enableDimLocationCheck() {
        return sEnableDimLocationCheck;
    }

    public static boolean enableInfoRequestOpt() {
        return sEnableInfoRequestOpt;
    }

    public static boolean enableLightLocation() {
        return sEnableLightLocation;
    }

    public static boolean enableLightLocationNewPolicy() {
        return sEnableLightLocationNewPolicy;
    }

    public static boolean enableMonitor() {
        return sEnableMonitor;
    }

    public static boolean enablePreLocationCallback() {
        return sEnablePreLocationCallback;
    }

    public static boolean enableRescanWifi() {
        return sEnableRescanWifi;
    }

    public static boolean enableScanBle() {
        return sScanBle;
    }

    public static boolean enableScanWifi() {
        return sEnableScanWifi;
    }

    public static boolean enableSelfStartService() {
        return sEnableSelfStartService;
    }

    public static boolean enableTailLocateOptimize() {
        return sEnableTailLocateOptimize;
    }

    public static boolean enableTraceroute() {
        return mEnableTraceroute;
    }

    public static boolean enableUploadLastLocationInfo() {
        return sEnableUploadLastLocationInfo;
    }

    public static boolean enableUploadLastLogId() {
        return sEnableUploadLastLogId;
    }

    public static boolean enableUseCoarseLocation() {
        return sEnableUseCoarseLocation;
    }

    public static boolean firstRequestLocation() {
        return sFirstRequestLocation;
    }

    public static BackgroundProvider getAppBackgroundProvider() {
        return sProvider;
    }

    public static long getAppBootTime() {
        return sAppBootTime;
    }

    public static String getAppId() {
        return sAppId;
    }

    public static String getAppVersion() {
        return sAppVersion;
    }

    public static int getBaseStationInfoType() {
        return sBaseStationInfoType;
    }

    public static String getBaseUrl() {
        return sBaseUrl;
    }

    public static JSONObject getBeaconConfig() {
        return sBeaconConfig;
    }

    public static BLECacheEntity getBleCacheEntity() {
        return mBleCacheEntity;
    }

    public static long getBootLegitimateTime() {
        return sBootLegitimateTime;
    }

    public static int getBssNum() {
        return sBssNum;
    }

    public static String getByteLocationLibraParam() {
        return sByteLocationLibraParam;
    }

    public static String getByteLocationWhiteList() {
        return sByteLocationWhiteList;
    }

    public static String getChannel() {
        return sChannel;
    }

    public static boolean getColdBootCollectGps() {
        return sColdBootCollectGps;
    }

    public static int getColdBootCollectGpsStrategy() {
        return sColdBootCollectGpsStrategy;
    }

    public static long getCollectContinuousGPSDuration() {
        return sCollectContinuousGPSDuration;
    }

    public static long getCollectContinuousGPSInterval() {
        return sCollectContinuousGPSInterval;
    }

    public static String getCollectContinuousTokenBlacklist() {
        return sCollectContinuousGPSTokenBlacklist;
    }

    public static int getCollectGpsType() {
        return sCollectGpsType;
    }

    public static Map<String, String> getCommonParams() {
        return sCommonParams;
    }

    public static Context getContext() {
        return sContext;
    }

    public static IDYHostInfoProvider getDYHostInfoProvider() {
        return sDYHostInfoProvider;
    }

    public static String getDeviceId() {
        return sDeviceId;
    }

    public static String getDisableCollectAMapLocationSource() {
        return sDisableCollectAMapLocationSource;
    }

    public static String getDisableTailLocateOptimizeSource() {
        return sDisableTailLocateOptimizeSource;
    }

    public static List<String> getDisableUuidList() {
        return sDisableUuidList;
    }

    public static String getEnableLocationOptBpeaList() {
        return sEnableLocationOptBpeaList;
    }

    public static Pair getEnv() {
        return sEnv;
    }

    public static IEventManager getEventManager() {
        return sEventManager;
    }

    public static long getFreshBaseStationTimeout() {
        return sFreshBaseStationTimeout;
    }

    public static long getGpsScanInterval() {
        return sGpsScanInterval;
    }

    public static int getHARStatusRange() {
        return sHARStatusRange;
    }

    public static int getHotBootCacheTime() {
        return sHotBootCacheTime;
    }

    public static String getHotBootLocToken() {
        return sHotBootLocToken;
    }

    public static long getInfoRequestKeyParamsMaxCacheTime() {
        return sInfoRequestKeyParamsMaxCacheTime;
    }

    public static long getInitStartTime() {
        return sInitStartTime;
    }

    public static int getLightInfoInterval() {
        return sLightInfoInterval;
    }

    public static Locale getLocale() {
        return sLocale;
    }

    public static int getLocateType() {
        return sLocateType;
    }

    public static int getLocationMode() {
        return sLocationMode;
    }

    public static LogIdCacheEntity getLogIdCacheEntity() {
        return mLogIdCacheEntity;
    }

    public static int getMaxLightCount() {
        return sMaxLightCount;
    }

    public static long getMaxLightDuration() {
        return sMaxLightDuration;
    }

    public static long getMaxLocationTimeMs() {
        return sMaxLocationTimeMs;
    }

    public static ICustomNetworkApi getNetworkApi() {
        return sNetworkApi;
    }

    public static String getNetworkSignatureMode() {
        return sNetworkSignatureMode;
    }

    public static long getNetworkStatusChangeUploadInterval() {
        return sNetworkStatusChangeUploadInterval;
    }

    public static long getOverseasGetLocationFailedUseCacheValidity() {
        return sOverseasGetLocationFailedUseCacheValidity;
    }

    public static String getPackageName() {
        return sPackageName;
    }

    public static IPermissionChecker getPermissionChecker() {
        return sPermissionChecker;
    }

    public static String getRedGeoNameIds() {
        return sRedGeoNameIds;
    }

    public static long getScanBleInterval() {
        return sScanBleInterval;
    }

    public static String getSdkVersion() {
        return sSdkVersion;
    }

    public static long getSearchLocationCacheTime() {
        return sSearchLocationCacheTime;
    }

    public static String getSessionId() {
        return sSessionId;
    }

    public static JSONObject getShakeConfig() {
        return mShakeConfig;
    }

    public static String getSlardarAid() {
        return sSlardarAid;
    }

    public static List<LocationSubmitNotification> getSubmitNotification() {
        return sSubmitNotifications;
    }

    public static float getTailAccuracyThreshold() {
        return sTailAccuracyThreshold;
    }

    public static long getTailWifiTimeThreshold() {
        return sTailWifiTimeThreshold;
    }

    public static String getUpdateVersionCode() {
        return sUpdateVersionCode;
    }

    public static int getUploadBleNum() {
        return sUploadBleNum;
    }

    public static long getUploadInterval() {
        return sUploadInterval;
    }

    public static int getWifiNum() {
        return sWifiNum;
    }

    public static long getWifiScanInterval() {
        return sWifiScanInterval;
    }

    public static String getWorldView() {
        return sWorldView;
    }

    public static boolean isAMapGPSCollectAlwaysUseNewAMapClient() {
        return sIsAMapGPSCollectAlwaysUseNewAMapClient;
    }

    public static boolean isAllowFetchConfigAtStart() {
        return sAllowFetchConfigAtStart;
    }

    public static boolean isAllowLocateFallback() {
        return sAllowLocateFallback;
    }

    public static boolean isAsyncScanWifi() {
        return sAsyncScanWifi;
    }

    public static boolean isCheckLocationBpea() {
        return sCheckLocationBpea;
    }

    public static boolean isChineseChannel() {
        return sIsChineseChannel;
    }

    public static boolean isColdBootABTest() {
        return sColdBootABTest;
    }

    public static boolean isCollectContinuousGpsDisableGnssUpload() {
        return sCollectContinuousGpsDisableGnssUpload;
    }

    public static boolean isCollectContinuousGpsOnlyLast() {
        return sCollectContinuousGpsOnlyLast;
    }

    public static boolean isCollectLightInfo() {
        return sCollectLightInfo;
    }

    public static boolean isDebug() {
        return isDebug;
    }

    public static boolean isEnableGpsScan() {
        return sEnableGpsScan;
    }

    public static boolean isEnableHARCollect() {
        return sEnableHARCollect;
    }

    public static boolean isEnableLocationOptEncrypt() {
        return sEnableLocationOptEncrypt;
    }

    public static boolean isFirstLocation() {
        return sIsFirstLocation;
    }

    public static boolean isIndependentThreadGetScanResults() {
        return sIsIndepentThreadGetScanResults;
    }

    public static boolean isMockEnable() {
        return sIsMockEnable;
    }

    public static boolean isMockUpload() {
        return sIsMockUpload;
    }

    public static boolean isNoLocReqCgiEnable() {
        return sIsNoLocReqCgiEnable;
    }

    public static boolean isOnline() {
        return sOnline;
    }

    public static boolean isOpenWifiListMonitor() {
        return sOpenWifiListMonitor;
    }

    public static boolean isPollingUpload() {
        return sIsPollingUpload;
    }

    public static boolean isPrivacyConfirmed() {
        return isPrivacyConfirmed;
    }

    public static boolean isRegionInChineseChannel() {
        return sRegionInChineseChannel;
    }

    public static boolean isReportAtStart() {
        return sReportAtStart;
    }

    public static boolean isReportLocationAtStart() {
        return sReportLocationAtStart;
    }

    public static boolean isStrictRestrictedMode() {
        return sIsStrictRestrictedMode;
    }

    public static boolean isSysNetworkLocEnable() {
        return sIsSysNetworkLocEnable;
    }

    public static boolean isUpload() {
        return sIsUpload;
    }

    public static boolean isUploadBaseSite() {
        return sIsUploadBaseSite;
    }

    public static boolean isUploadBleImmediately() {
        return sUploadBleImmediately;
    }

    public static boolean isUploadFreshBaseStation() {
        return sIsUploadFreshBaseStation;
    }

    public static boolean isUploadGPS() {
        return sIsUploadGPS;
    }

    public static boolean isUploadLocation() {
        return sIsUploadLocation;
    }

    public static boolean isUploadMccAndSystemRegionInfo() {
        return sUploadMccAndSystemRegionInfo;
    }

    public static boolean isUploadWIFI() {
        return sIsUploadWIFI;
    }

    public static boolean isUseCacheCondition() {
        return sUseCacheCondition;
    }

    public static boolean isUseNewCacheStrategy() {
        return sUseNewCacheStrategy;
    }

    public static long maxWaitGPSTimeMillis() {
        return sMaxWaitGpsTimeMillis;
    }

    public static List<String> monitorBusinessStartLocationClassMemberList() {
        return sMonitorBusinessStartLocationClassMemberList;
    }

    public static List<String> monitorBusinessStopLocationClassMemberList() {
        return sMonitorBusinessStopLocationClassMemberList;
    }

    public static int monitorStrategy() {
        return sMonitorStrategy;
    }

    public static List<String> monitorStrategyClassMemberList() {
        return sMonitorStrategyClassMemberList;
    }

    public static long monitorStrategyInterval() {
        return sMonitorStrategyInterval;
    }

    public static boolean needDownGradeLocationInOverseas() {
        return sNeedDownGradeLocationInOverseas;
    }

    public static int rescanWifiCount() {
        return sRescanWifiCount;
    }

    public static boolean shouldRequestLocation() {
        return sShouldRequestLocation;
    }

    public static boolean useGpsCheckRegion() {
        return sUseGpsCheckRegion;
    }

    public static boolean useNewReverseGeoLocationApi() {
        return sUseNewReverseGeoLocationApi;
    }

    public static BDRestrictedMode getRestricted() {
        BDRestrictedMode bDRestrictedMode = sRestrictedMode;
        if (bDRestrictedMode == null) {
            return null;
        }
        return bDRestrictedMode;
    }

    public static int getRestrictedMode() {
        BDRestrictedMode bDRestrictedMode = sRestrictedMode;
        if (bDRestrictedMode == null) {
            return 0;
        }
        return bDRestrictedMode.getRestrictedMode();
    }

    public static JSONObject getSubmitExtra() {
        ILocationInfoExtra iLocationInfoExtra = sLocationInfoExtra;
        if (iLocationInfoExtra == null) {
            return null;
        }
        return iLocationInfoExtra.getSubmitExtra();
    }

    public static String getDeviceInfoExtra() {
        JSONObject deviceInfoExtra;
        ILocationInfoExtra iLocationInfoExtra = sLocationInfoExtra;
        if (iLocationInfoExtra == null || (deviceInfoExtra = iLocationInfoExtra.getDeviceInfoExtra()) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(deviceInfoExtra);
    }

    public static String getMockWifiName() {
        if (sMockWifiName == null) {
            sMockWifiName = LocationCache.getInstance().getMockWifiName();
        }
        return sMockWifiName;
    }

    public static boolean legacyCheckInit() {
        if (sContext != null && isInit) {
            Logger.i("passive-init", "legacyCheckInit: invoked, already inited: true.");
            return true;
        }
        Logger.i("passive-init", "legacyCheckInit: invoked, already inited: false.");
        return false;
    }

    public static long getDefaultGpsScanInterval() {
        if (sDefaultGpsScanInterval == 0 && isInit && enableUseCoarseLocation() && sContext != null && PermissionManager.isApproximateLocation(sContext, false)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BDLocationConfig getDefaultGpsScanInterval sLocalDefaultGpsScanInterval:");
            sb.append(sLocalDefaultGpsScanInterval);
            Logger.i(StringBuilderCache.release(sb));
            return sLocalDefaultGpsScanInterval;
        }
        return sDefaultGpsScanInterval;
    }

    public static boolean initIfNeed() {
        if (sContext != null && isInit) {
            Logger.i("passive-init", "initIfNeed: invoked, already inited, return true.");
            return true;
        }
        Logger.i("passive-init", "initIfNeed: invoked, not initialized yet, start weakEnsureAwemeLocationInit.");
        BDLocationReflectUtils.weakEnsureAwemeLocationInit();
        if (sContext != null && isInit) {
            Logger.i("passive-init", "initIfNeed: invoked, after weakEnsureAwemeLocationInit, already inited, return true.");
            return true;
        }
        Logger.i("passive-init", "initIfNeed: invoked, after weakEnsureAwemeLocationInit, not inited, return false.");
        return false;
    }

    public static boolean isRestrictedModeOn() {
        BDRestrictedMode bDRestrictedMode = sRestrictedMode;
        if (bDRestrictedMode == null) {
            return false;
        }
        int restrictedMode = bDRestrictedMode.getRestrictedMode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDLocationConfig restrictedMode:");
        sb.append(restrictedMode);
        Logger.i(StringBuilderCache.release(sb));
        if (restrictedMode != 1) {
            return false;
        }
        return true;
    }

    public static void setAMapGPSCollectAlwaysUseNewAMapClient(boolean z) {
        sIsAMapGPSCollectAlwaysUseNewAMapClient = z;
    }

    public static void setAllowFetchConfigAtStart(boolean z) {
        sAllowFetchConfigAtStart = z;
    }

    public static void setAllowLocateFallback(boolean z) {
        sAllowLocateFallback = z;
    }

    public static void setAppBootTime(long j) {
        sAppBootTime = j;
    }

    public static void setAppId(String str) {
        sAppId = str;
    }

    public static void setAppVersion(String str) {
        sAppVersion = str;
    }

    public static void setAsyncScanWifi(boolean z) {
        sAsyncScanWifi = z;
    }

    public static void setBaseStationInfoType(int i) {
        sBaseStationInfoType = i;
    }

    public static void setBeaconConfig(JSONObject jSONObject) {
        sBeaconConfig = jSONObject;
    }

    public static void setBleCacheEntity(BLECacheEntity bLECacheEntity) {
        mBleCacheEntity = bLECacheEntity;
    }

    public static void setBootLegitimateTime(long j) {
        sBootLegitimateTime = j;
    }

    public static void setBpeaCerts(Map<String, Object> map) {
        sBpeaCerts = map;
    }

    public static void setBssNum(int i) {
        sBssNum = i;
    }

    public static void setByteLocationLibraParam(String str) {
        sByteLocationLibraParam = str;
    }

    public static void setByteLocationWhiteList(String str) {
        sByteLocationWhiteList = str;
    }

    public static void setChannel(String str) {
        sChannel = str;
    }

    public static void setCheckConnectWifiRssi(int i) {
        sConnectWifiRssi = i;
    }

    public static void setCheckLocationBpea(boolean z) {
        sCheckLocationBpea = z;
    }

    public static void setCheckRefreshWifiTimeInterval(long j) {
        sCheckRefreshWifiTimeInterval = j;
    }

    public static void setChineseChannel(boolean z) {
        sIsChineseChannel = z;
    }

    public static void setColdBootABTest(boolean z) {
        sColdBootABTest = z;
    }

    public static void setColdBootCollectGps(boolean z) {
        sColdBootCollectGps = z;
    }

    public static void setColdBootCollectGpsStrategy(int i) {
        sColdBootCollectGpsStrategy = i;
    }

    public static void setCollectContinuousGPSDuration(long j) {
        sCollectContinuousGPSDuration = j;
    }

    public static void setCollectContinuousGPSInterval(long j) {
        sCollectContinuousGPSInterval = j;
    }

    public static void setCollectContinuousGpsDisableGnssUpload(boolean z) {
        sCollectContinuousGpsDisableGnssUpload = z;
    }

    public static void setCollectContinuousGpsOnlyLast(boolean z) {
        sCollectContinuousGpsOnlyLast = z;
    }

    public static void setCollectContinuousTokenBlacklist(String str) {
        sCollectContinuousGPSTokenBlacklist = str;
    }

    public static void setCollectGpsType(int i) {
        sCollectGpsType = i;
    }

    public static void setCollectLightInfo(boolean z) {
        sCollectLightInfo = z;
    }

    public static void setCommonParams(Map<String, String> map) {
        sCommonParams = map;
    }

    public static void setContext(Context context) {
        sContext = context;
    }

    public static void setDYHostInfoProvider(IDYHostInfoProvider iDYHostInfoProvider) {
        sDYHostInfoProvider = iDYHostInfoProvider;
    }

    public static void setDebug(boolean z) {
        isDebug = z;
    }

    public static void setDefaultGpsScanInterval(long j) {
        sDefaultGpsScanInterval = j;
    }

    public static void setDeviceId(String str) {
        sDeviceId = str;
    }

    public static void setDisableCollectAMapLocationSource(String str) {
        sDisableCollectAMapLocationSource = str;
    }

    public static void setDisableTailLocateOptimizeSource(String str) {
        sDisableTailLocateOptimizeSource = str;
    }

    public static void setDisableUuidList(List<String> list) {
        sDisableUuidList = list;
    }

    public static void setEnableBackgroundLocation(boolean z) {
        sEnableBackgroundLocation = z;
    }

    public static void setEnableBackgroundUploadLocationn(boolean z) {
        sEenableBackgroundUploadLocation = z;
    }

    public static void setEnableCheckConnectWifi(boolean z) {
        sEnableCheckConnectWifi = z;
    }

    public static void setEnableCheckLastLogId(boolean z) {
        sEnableCheckLastLogId = z;
    }

    public static void setEnableCheckRefreshWifiTime(boolean z) {
        sEnableCheckRefreshWifiTime = z;
    }

    public static void setEnableCheckUploadCompliance(boolean z) {
        sEnableCheckUploadCompliance = z;
    }

    public static void setEnableCollectAMapLocationInBatterySavingMode(boolean z) {
        sEnableCollectAMapLocationInBatterySavingMode = z;
    }

    public static void setEnableCollectBleInBatterySavingMode(boolean z) {
        sEnableCollectBleInBatterySavingMode = z;
    }

    public static void setEnableCollectContinuousGPSLocation(boolean z) {
        sEnableCollectContinuousGPSLocation = z;
    }

    public static void setEnableCollectGPSLocationInBatterySavingMode(boolean z) {
        sEnableCollectGPSLocationInBatterySavingMode = z;
    }

    public static void setEnableCollectNetworkLocationInBatterySavingMode(boolean z) {
        sEnableCollectNetworkLocationInBatterySavingMode = z;
    }

    public static void setEnableDestroyAMapContinuousClient(boolean z) {
        sEnableDestroyAMapContinuousClient = z;
    }

    public static void setEnableDestroyAMapSingleClient(boolean z) {
        sEnableDestroyAMapSingleClient = z;
    }

    public static void setEnableDimLocationCheck(boolean z) {
        sEnableDimLocationCheck = z;
    }

    public static void setEnableGpsScan(boolean z) {
        sEnableGpsScan = z;
    }

    public static void setEnableHARCollect(boolean z) {
        sEnableHARCollect = z;
    }

    public static void setEnableInfoRequestOpt(boolean z) {
        sEnableInfoRequestOpt = z;
    }

    public static void setEnableLightLocation(boolean z) {
        sEnableLightLocation = z;
    }

    public static void setEnableLightLocationNewPolicy(boolean z) {
        sEnableLightLocationNewPolicy = z;
    }

    public static void setEnableMonitor(boolean z) {
        sEnableMonitor = z;
    }

    public static void setEnableRescanWifi(boolean z) {
        sEnableRescanWifi = z;
    }

    public static void setEnableScanBle(boolean z) {
        sScanBle = z;
    }

    public static void setEnableScanWifi(boolean z) {
        sEnableScanWifi = z;
    }

    public static void setEnableSelfStartService(boolean z) {
        sEnableSelfStartService = z;
    }

    public static void setEnableTailLocateOptimize(boolean z) {
        sEnableTailLocateOptimize = z;
    }

    public static void setEnableTraceroute(boolean z) {
        mEnableTraceroute = z;
    }

    public static void setEnableUploadLastLocationInfo(boolean z) {
        sEnableUploadLastLocationInfo = z;
    }

    public static void setEnableUploadLastLogId(boolean z) {
        sEnableUploadLastLogId = z;
    }

    public static void setEnableUseCoarseLocation(boolean z) {
        sEnableUseCoarseLocation = z;
    }

    public static void setEnv(Pair<String, String> pair) {
        sEnv = pair;
    }

    public static void setEventManager(IEventManager iEventManager) {
        sEventManager = iEventManager;
    }

    public static void setFirstLocation(boolean z) {
        sIsFirstLocation = z;
    }

    public static void setFirstRequestLocation(boolean z) {
        sFirstRequestLocation = z;
    }

    public static void setFreshBaseStationTimeout(long j) {
        sFreshBaseStationTimeout = j;
    }

    public static void setGpsScanInterval(long j) {
        sGpsScanInterval = j;
    }

    public static void setHARStatusRange(int i) {
        sHARStatusRange = i;
    }

    public static void setHotBootCacheTime(int i) {
        sHotBootCacheTime = i;
    }

    public static void setHotBootLocToken(String str) {
        sHotBootLocToken = str;
    }

    public static void setILocationInfoExtra(ILocationInfoExtra iLocationInfoExtra) {
        sLocationInfoExtra = iLocationInfoExtra;
    }

    public static void setInfoRequestKeyParamsMaxCacheTime(long j) {
        sInfoRequestKeyParamsMaxCacheTime = j;
    }

    public static void setIsUploadGPS(boolean z) {
        sIsUploadGPS = z;
    }

    public static void setLightInfoInterval(int i) {
        sLightInfoInterval = i;
    }

    public static void setLocale(Locale locale) {
        sLocale = locale;
    }

    public static void setLocateType(int i) {
        sLocateType = i;
    }

    public static void setLocationMode(int i) {
        sLocationMode = i;
    }

    public static void setLogIdCacheEntity(LogIdCacheEntity logIdCacheEntity) {
        mLogIdCacheEntity = logIdCacheEntity;
    }

    public static void setMaxLightCount(int i) {
        sMaxLightCount = i;
    }

    public static void setMaxLightDuration(long j) {
        sMaxLightDuration = j;
    }

    public static void setMaxLocationTimeMs(long j) {
        sMaxLocationTimeMs = j;
    }

    public static void setMaxWaitGpsTimeMillis(long j) {
        sMaxWaitGpsTimeMillis = j;
    }

    public static void setMockEnable(boolean z) {
        sIsMockEnable = z;
    }

    public static void setMockUpload(boolean z) {
        sIsMockUpload = z;
    }

    public static void setMonitorBusinessStartLocationClassMemberList(List<String> list) {
        sMonitorBusinessStartLocationClassMemberList = list;
    }

    public static void setMonitorBusinessStopLocationClassMemberList(List<String> list) {
        sMonitorBusinessStopLocationClassMemberList = list;
    }

    public static void setMonitorStrategy(int i) {
        sMonitorStrategy = i;
    }

    public static void setMonitorStrategyClassMemberList(List<String> list) {
        sMonitorStrategyClassMemberList = list;
    }

    public static void setMonitorStrategyInterval(long j) {
        sMonitorStrategyInterval = j;
    }

    public static void setNeedDownGradeLocationInOverseas(boolean z) {
        sNeedDownGradeLocationInOverseas = z;
    }

    public static void setNetworkApi(ICustomNetworkApi iCustomNetworkApi) {
        sNetworkApi = iCustomNetworkApi;
    }

    public static void setNetworkSignatureMode(String str) {
        sNetworkSignatureMode = str;
    }

    public static void setNoLocReqCgiEnable(boolean z) {
        sIsNoLocReqCgiEnable = z;
    }

    public static void setOnline(boolean z) {
        sOnline = z;
    }

    public static void setOpenWifiListMonitor(boolean z) {
        sOpenWifiListMonitor = z;
    }

    public static void setOverseasGetLocationFailedUseCacheValidity(long j) {
        sOverseasGetLocationFailedUseCacheValidity = j;
    }

    public static void setPackageName(String str) {
        sPackageName = str;
    }

    public static void setPermissionChecker(IPermissionChecker iPermissionChecker) {
        sPermissionChecker = iPermissionChecker;
    }

    public static void setPreLocationCallback(boolean z) {
        sEnablePreLocationCallback = z;
    }

    public static void setPrivacyConfirmed(boolean z) {
        isPrivacyConfirmed = z;
    }

    public static void setRegionInChineseChannel(boolean z) {
        sRegionInChineseChannel = z;
    }

    public static void setReportAtStart(boolean z) {
        sReportAtStart = z;
    }

    public static void setReportLocationAtStart(boolean z) {
        sReportLocationAtStart = z;
    }

    public static void setRequestLocation(boolean z) {
        sShouldRequestLocation = z;
    }

    public static void setRescanWifiCount(int i) {
        sRescanWifiCount = i;
    }

    public static void setRestrictedMode(BDRestrictedMode bDRestrictedMode) {
        sRestrictedMode = bDRestrictedMode;
    }

    public static void setSdkVersion(String str) {
        sSdkVersion = str;
    }

    public static void setSearchLocationCacheTime(long j) {
        sSearchLocationCacheTime = j;
    }

    public static void setSessionId(String str) {
        sSessionId = str;
    }

    public static void setShakeConfig(JSONObject jSONObject) {
        mShakeConfig = jSONObject;
    }

    public static void setSlardarAid(String str) {
        sSlardarAid = str;
    }

    public static void setStrictRestrictedMode(boolean z) {
        sIsStrictRestrictedMode = z;
    }

    public static void setSysNetworkLocEnable(boolean z) {
        sIsSysNetworkLocEnable = z;
    }

    public static void setTailAccuracyThreshold(float f) {
        sTailAccuracyThreshold = f;
    }

    public static void setTailWifiTimeThreshold(long j) {
        sTailWifiTimeThreshold = j;
    }

    public static void setUpdateVersionCode(String str) {
        sUpdateVersionCode = str;
    }

    public static void setUpload(boolean z) {
        sIsUpload = z;
    }

    public static void setUploadBaseSite(boolean z) {
        sIsUploadBaseSite = z;
    }

    public static void setUploadBleImmediately(boolean z) {
        sUploadBleImmediately = z;
    }

    public static void setUploadBleNum(int i) {
        sUploadBleNum = i;
    }

    public static void setUploadFreshBaseStation(boolean z) {
        sIsUploadFreshBaseStation = z;
    }

    public static void setUploadInterval(long j) {
        sUploadInterval = j;
    }

    public static void setUploadLocation(boolean z) {
        sIsUploadLocation = z;
    }

    public static void setUploadMccAndSystemRegionInfo(boolean z) {
        sUploadMccAndSystemRegionInfo = z;
    }

    public static void setUseCacheCondition(boolean z) {
        sUseCacheCondition = z;
    }

    public static void setUseGpsCheckRegion(boolean z) {
        sUseGpsCheckRegion = z;
    }

    public static void setUseNewCacheStrategy(boolean z) {
        sUseNewCacheStrategy = z;
    }

    public static void setUseNewReverseGeoLocationApi(boolean z) {
        sUseNewReverseGeoLocationApi = z;
    }

    public static void setWifiNum(int i) {
        sWifiNum = i;
    }

    public static void setWifiScanInterval(long j) {
        sWifiScanInterval = j;
    }

    public static void setWorldView(String str) {
        sWorldView = str;
    }

    public static void setNetworkStatusChangeUploadInterval(long j) {
        sNetworkStatusChangeUploadInterval = sNetworkStatusChangeUploadInterval;
    }

    public static void setMockWifiName(String str) {
        sMockWifiName = str;
        LocationCache.getInstance().setMockWifiName(str);
    }

    public static void setRedGeoNameIds(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        sRedGeoNameIds = str;
    }

    public static void setScanBleInterval(long j) {
        if (j > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            j = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        sScanBleInterval = j;
    }

    public static void setUploadWIFI(boolean z) {
        if (isDebug()) {
            sIsUploadWIFI = z;
        }
    }

    public static Object getBpeaCert(String str) {
        if (sBpeaCerts != null && !TextUtils.isEmpty(str)) {
            return sBpeaCerts.get(str);
        }
        return null;
    }

    public static boolean isEnableLocationOpt(String str) {
        String str2 = sEnableLocationOptBpeaList;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && str2.contains(str)) {
            return true;
        }
        return false;
    }

    public static void removeSubmitNotification(LocationSubmitNotification locationSubmitNotification) {
        List<LocationSubmitNotification> list = sSubmitNotifications;
        if (list != null && list.size() >= 1 && locationSubmitNotification != null) {
            sSubmitNotifications.remove(locationSubmitNotification);
        }
    }

    public static void setEnableBpea(boolean z) {
        sEnableBpea = z;
        if (getContext() != null) {
            LocationCache.getInstance().setBooleanValue("enable_bpea_cache", z);
        }
    }

    public static void setEnableLocationOptBpeaList(String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableLocationOptBpeaList: \"");
        sb.append(str);
        sb.append('\"');
        Logger.i(StringBuilderCache.release(sb));
        sEnableLocationOptBpeaList = str;
    }

    public static void setEnableLocationOptEncrypt(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableLocationOptEncrypt: ");
        sb.append(z);
        Logger.i(StringBuilderCache.release(sb));
        sEnableLocationOptEncrypt = z;
    }

    public static void setIndependentThreadGetScanResults(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setIndependentThreadGetScanResults: ");
        sb.append(z);
        Logger.i(StringBuilderCache.release(sb));
        sIsIndepentThreadGetScanResults = z;
    }

    public static void setPollingUpload(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(z);
        Logger.i("setPollingUpload", StringBuilderCache.release(sb));
        sIsPollingUpload = z;
    }

    public static List<LocationNotification> switchNotification(int i) {
        List<LocationNotification> list = sNotifications.get(i);
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            sNotifications.put(i, arrayList);
            return arrayList;
        }
        return list;
    }

    public static void setAppBackgroundProvider(BackgroundProvider backgroundProvider) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAppBackgroundProvider provider:");
        if (backgroundProvider == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        Logger.i(StringBuilderCache.release(sb));
        BackgroundProvider backgroundProvider2 = sProvider;
        List<BackgroundProvider.Callback> list = null;
        if (backgroundProvider2 != null) {
            List<BackgroundProvider.Callback> callback = backgroundProvider2.getCallback();
            sProvider.setCallback(null);
            list = callback;
        }
        sProvider = backgroundProvider;
        if (list != null && backgroundProvider != null) {
            backgroundProvider.setCallback(list);
        }
    }

    public static void setBaseUrl(String str) {
        if (!TextUtils.isEmpty(str) && !str.contains("https")) {
            if (!isDebug() && isOnline()) {
                throw new IllegalArgumentException("当前定位接口非https加密，使用明文信息违反合规要求，请修改为https");
            }
            Logger.e("当前定位接口非https加密，使用明文信息违反合规要求，请修改为https");
        }
        sBaseUrl = str;
    }

    public static boolean init(Context context) throws BDLocationException {
        if (legacyCheckInit()) {
            return true;
        }
        sInitStartTime = SystemClock.elapsedRealtime();
        sContext = context;
        LocationSettingUtil.setLocationConfig();
        Object bpeaCert = getBpeaCert("init_cert");
        LocationUtil.checkBpeaCertNull("locationInit", bpeaCert);
        if (bpeaCert != null) {
            try {
                BPEACertCheckResult bPEACertCheckResultCheckAndTranslateCert = BDLocationExtrasService.getBPEAManager().checkAndTranslateCert(bpeaCert, "init");
                if (bPEACertCheckResultCheckAndTranslateCert != null && bPEACertCheckResultCheckAndTranslateCert.getParams() != null) {
                    setConfigParam(bPEACertCheckResultCheckAndTranslateCert.getParams());
                }
            } catch (BDLocationException e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.cli.bdl5", "in", "com/bytedance/bdlocation/exception/BDLocationException", ProfileManager.VERSION);
                Logger.i("location init bpea check error");
                throw e;
            }
        }
        long defaultGpsScanInterval = getDefaultGpsScanInterval();
        setGpsScanInterval(defaultGpsScanInterval);
        Logger.i("init defaultGpsScanInterval:" + defaultGpsScanInterval);
        isInit = true;
        Logger.i("config init finish");
        return true;
    }

    public static void setConfigParam(JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init config params are ");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        Logger.d("BDLocation", StringBuilderCache.release(sb));
        setIsUploadGPS(jSONObject.optBoolean("report_gps", true));
        int iOptInt = jSONObject.optInt("report_bss_max", 10);
        if (iOptInt > 0) {
            setUploadBaseSite(true);
            setBssNum(iOptInt);
        } else {
            setUploadBaseSite(false);
        }
        setReportAtStart(jSONObject.optBoolean("report_at_start", false));
        setReportLocationAtStart(jSONObject.optBoolean("report_location_at_start", false));
        setUpload(jSONObject.optBoolean("is_upload", true));
        setUploadLocation(jSONObject.optBoolean("is_upload_location", true));
        setChineseChannel(jSONObject.optBoolean("chinese_channel", true));
        int iOptInt2 = jSONObject.optInt("location_update_interval", 300);
        if (jSONObject.optInt("report_interval_seconds", 300) > 0) {
            setUploadInterval(r0 * 1000);
        } else {
            setUploadInterval(iOptInt2 * 1000);
        }
        setDebug(jSONObject.optBoolean("debug_able", false));
        setAllowLocateFallback(jSONObject.optBoolean("allow_locate_fallback", true));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("error_code_list_for_fallback");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i, 0)));
            }
        }
        setAllowFetchConfigAtStart(jSONObject.optBoolean("allow_fetch_config_at_start", true));
        setPollingUpload(jSONObject.optBoolean("polling_upload", isPollingUpload()));
        setMaxLocationTimeMs(jSONObject.optLong("max_location_time_ms", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL));
        setLocateType(jSONObject.optInt("locate_type", 3));
    }

    public static void removeNotification(LocationNotification locationNotification, int i) {
        synchronized (RESTRICTED_LOCK) {
            switchNotification(i).remove(locationNotification);
        }
    }

    public static void addSubmitNotification(Object obj, LocationSubmitNotification locationSubmitNotification) {
        if (locationSubmitNotification == null) {
            return;
        }
        if (obj != null) {
            try {
                BDLocationExtrasService.getBPEAManager().checkAndTranslateCert(obj, "addSubmitNotification");
                if (sSubmitNotifications == null) {
                    sSubmitNotifications = new CopyOnWriteArrayList();
                }
                sSubmitNotifications.add(locationSubmitNotification);
                return;
            } catch (BDLocationException e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.cli.bdl5", "asub3not2", "com/bytedance/bdlocation/exception/BDLocationException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        if (sSubmitNotifications == null) {
            sSubmitNotifications = new CopyOnWriteArrayList();
        }
        sSubmitNotifications.add(locationSubmitNotification);
    }

    public static /* synthetic */ void lambda$notificationLocationChange$0(int i, BDLocation bDLocation) {
        synchronized (RESTRICTED_LOCK) {
            while (i < 5) {
                List<LocationNotification> list = sNotifications.get(i);
                if (list != null) {
                    Iterator<LocationNotification> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().onLocationChanged(bDLocation);
                    }
                }
                i++;
            }
        }
    }

    public static void notificationLocationChange(final int i, BDLocation bDLocation) {
        final BDLocation bDLocation2 = new BDLocation(bDLocation);
        bDLocation2.setLongitude(0.0d);
        bDLocation2.setLatitude(0.0d);
        bDLocation2.setAltitude(0.0d);
        if (bDLocation2.getLocationResult() != null) {
            bDLocation2.getLocationResult().gps = null;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BDLocationConfig_notificationLocationChange");
        transmitHandler.post(new Runnable() { // from class: X.19zw
            @Override // java.lang.Runnable
            public final void run() {
                BDLocationConfig.lambda$notificationLocationChange$0(i, bDLocation2);
            }
        });
    }

    public static void addNotification(LocationNotification locationNotification, Object obj) {
        BPEACertCheckResult bPEACertCheckResultCheckAndTranslateCert;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            synchronized (RESTRICTED_LOCK) {
                LocationUtil.checkBpeaCertNull("addNotification", obj);
                int iOptInt = 0;
                if (obj != null && (bPEACertCheckResultCheckAndTranslateCert = BDLocationExtrasService.getBPEAManager().checkAndTranslateCert(obj, "addNotification")) != null && bPEACertCheckResultCheckAndTranslateCert.getParams() != null) {
                    iOptInt = bPEACertCheckResultCheckAndTranslateCert.getParams().optInt("range", 0);
                }
                switchNotification(iOptInt).add(locationNotification);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addNotification interval:");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            Logger.i(StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.cli.bdl5", "anot2", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("addNotification change error:");
            sb2.append(e.getMessage());
            Logger.d(StringBuilderCache.release(sb2));
        }
    }

    public static void addNotification(LocationNotification locationNotification, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (RESTRICTED_LOCK) {
            try {
                LocationUtil.withoutBpeaCertCheck("addNotification");
                switchNotification(i).add(locationNotification);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addNotification interval:");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                Logger.i(StringBuilderCache.release(sb));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.cli.bdl5", "anot2", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("addNotification change withoutBpeaCertCheck error:");
                sb2.append(e.getMessage());
                Logger.d(StringBuilderCache.release(sb2));
            }
        }
    }
}
