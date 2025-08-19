package com.ss.videoarch.strategy.dataCenter.config;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.videoarch.strategy.IAppInfoBundle;
import com.ss.videoarch.strategy.LiveStrategyManager;
import com.ss.videoarch.strategy.dataCenter.config.model.CommonConfigInfo;
import com.ss.videoarch.strategy.dataCenter.config.model.PersistenceConfigInfo;
import com.ss.videoarch.strategy.dataCenter.strategyData.ConfigTableOperate;
import com.ss.videoarch.strategy.dataCenter.strategyData.model.ConfigCacheInfo;
import com.ss.videoarch.strategy.featureCenter.featureType.TypeDeviceFeaturesCollector;
import com.ss.videoarch.strategy.featureCenter.featureType.TypeNetworkFeaturesCollector;
import com.ss.videoarch.strategy.featureCenter.featureType.TypePlayFeaturesCollector;
import com.ss.videoarch.strategy.featureCenter.featureType.TypePushFeaturesCollector;
import com.ss.videoarch.strategy.featureCenter.featureType.TypeUserProfileCollector;
import com.ss.videoarch.strategy.log.VeLSCommonMonitorLogger;
import com.ss.videoarch.strategy.strategy.networkStrategy.NetworkProber;
import com.ss.videoarch.strategy.strategy.networkStrategy.SettingsManager;
import com.ss.videoarch.strategy.strategy.smartStrategy.ABRSwitchStrategy;
import com.ss.videoarch.strategy.strategy.smartStrategy.CharacterFetchStrategy;
import com.ss.videoarch.strategy.strategy.smartStrategy.GetRetryBufferStrategy;
import com.ss.videoarch.strategy.strategy.smartStrategy.NetConnectionTypeStrategy;
import com.ss.videoarch.strategy.strategy.smartStrategy.PredictFirstPlayTime;
import com.ss.videoarch.strategy.strategy.smartStrategy.PredictShortTimeLeave;
import com.ss.videoarch.strategy.strategy.smartStrategy.ProbeStartupBitrate;
import com.ss.videoarch.strategy.strategy.smartStrategy.SmoothSwitchStrategy;
import com.ss.videoarch.strategy.strategy.smartStrategy.SocketBufferStrategy;
import com.ss.videoarch.strategy.strategy.smartStrategy.StartPlayBufferStrategy;
import com.ss.videoarch.strategy.strategy.smartStrategy.SuperResolutionStrategy;
import com.ss.videoarch.strategy.strategy.smartStrategy.TopNHostStrategy;
import com.ss.videoarch.strategy.strategy.smartStrategy.TransportParamRecommend;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class LSSettings {
    public static volatile LSSettings sInstance;
    public final long DEFAULT_START_UP_DELAY;
    public JSONObject mClientInfos;
    public JSONArray mDomianInfos;
    public JSONObject mNodeInfos;
    public JSONObject mProjectSettings;
    public String mRequestId;
    public JSONObject mResult;
    public JSONObject mSettings;
    public String mSymbol;
    public final int DEFAULT_TIME_OUT = 5000;
    public Map<String, Integer> mDomainParseType = new HashMap();
    public Map<String, Object> mUserParams = new HashMap();
    public Map<String, Object> mAnchorParams = new HashMap();
    public JSONObject mStrategyConfigJSON = null;
    public JSONObject mFeatureConfigJSON = null;
    public JSONObject mCommonConfigJSON = null;
    public JSONObject mUidFeatureJSON = null;
    public CommonConfigInfo mCommonConfigInfo = new CommonConfigInfo();
    public PersistenceConfigInfo mPersistenceConfigInfo = new PersistenceConfigInfo();
    public int mUpdateCountGlobal = 0;
    public boolean mEnableSelectNode = false;
    public int mEnablePerformanceOptimization = -1;
    public int mEnableOpenPreconnect = -1;
    public int mEnableLiveIO = -1;
    public int mEnableLiveIOEngine = -1;
    public boolean mStartLiveIOPreconnect = false;
    public int mEnableThreadTimeOut = -1;
    public int mEnableLSHotDomainPrecon = -1;
    public int mEnableSR = -1;
    public int mEnableGetHttpDnsIpFirstResponse = -1;
    public int mEnableGetIpv6HttpDnsIpFirstResponse = -1;
    public int mBasePostRequestInterval = 300;
    public long mStartUpDelay = 0;
    public long mDelayTime = 0;
    public int mCount = 0;
    public int mEnableLSRoomPrecon = -1;
    public int mEnableLSH2QPrecon = -1;
    public int mSocketIdleTimeout = -1;
    public int mEnablePreconnUDPProbe = -1;
    public int mGetIpFromPreconTimeOut = -1;
    public int mEnableLSGetPreconIp = -1;
    public int mEnableLSPrecreate = -1;
    public int mEnableSettingsMgrChar = -1;
    public int mEnableMgrTopN = -1;
    public int mEnableDataWarehouse = -1;
    public int mMaxRetryTimes = 5;
    public int mAutoRetrySyncInterval = 10000;
    public int mEnableJniQueue = -1;
    public int mEnableNativeDns = -1;
    public int mGetHotDomains = -1;
    public int mEnableSetConfigToLiveIO = -1;
    public int mEnableSetNetworkStatus = -1;
    public int mEnableReduceReport = -1;
    public List<String> mSupportHotUpdateFunctionNameList = new ArrayList();
    public Map<String, List<String>> mSessionRequestHotUpdateParamsMap = new ConcurrentHashMap();
    public IAppInfoBundle mAppInfoBundle = null;
    public Handler mHandler = null;

    public Map<String, Integer> getmDomainParseType() {
        return this.mDomainParseType;
    }

    public static LSSettings inst() {
        if (sInstance == null) {
            synchronized (LSSettings.class) {
                if (sInstance == null) {
                    sInstance = new LSSettings();
                }
            }
        }
        return sInstance;
    }

    public Set<String> getNodeInfosDomain() {
        HashSet hashSet = new HashSet();
        JSONObject jSONObject = this.mNodeInfos;
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                hashSet.add(itKeys.next());
            }
        }
        return hashSet;
    }

    public String getStrategyABInfo() {
        JSONObject jSONObject = this.mSettings;
        String strOptString = "";
        if (jSONObject == null) {
            return "";
        }
        try {
            if (jSONObject.has("ABVersionTrace")) {
                strOptString = this.mSettings.optString("ABVersionTrace", "");
                return strOptString;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.con1.LSSettings", "getStrategyABInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return strOptString;
    }

    public String getStrategyCommonInfo() {
        JSONObject jSONObject = this.mSettings;
        String strOptString = "";
        if (jSONObject == null) {
            return "";
        }
        try {
            if (jSONObject.has("CommonTrace")) {
                strOptString = this.mSettings.optString("CommonTrace", "");
                return strOptString;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.con1.LSSettings", "getStrategyCommonInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return strOptString;
    }

    public Set<String> getDomainInfos() {
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = this.mDomianInfos;
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < this.mDomianInfos.length(); i++) {
                JSONObject jSONObjectOptJSONObject = this.mDomianInfos.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("DomainName")) {
                    String strOptString = jSONObjectOptJSONObject.optString("DomainName");
                    hashSet.add(strOptString);
                    this.mDomainParseType.put(strOptString, Integer.valueOf(jSONObjectOptJSONObject.optInt("DomainParseType")));
                }
            }
        }
        return hashSet;
    }

    public void checkAndNotifyHotUpdateParams() throws JSONException {
        List<String> list;
        HashMap map = new HashMap();
        if (this.mCommonConfigJSON != null && (list = this.mSupportHotUpdateFunctionNameList) != null) {
            for (String str : list) {
                JSONObject jSONObjectOptJSONObject = this.mCommonConfigJSON.optJSONObject(str);
                JSONObject configResultFromSettingsValue = ConfigTableOperate.getConfigResultFromSettingsValue(ConfigTableOperate.COMMON_CONFIG, str);
                if (jSONObjectOptJSONObject != null && configResultFromSettingsValue != null && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject).equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(configResultFromSettingsValue))) {
                    map.put(str, jSONObjectOptJSONObject);
                }
            }
        }
        Map<String, List<String>> map2 = this.mSessionRequestHotUpdateParamsMap;
        if (map2 != null && map2.size() > 0) {
            for (String str2 : this.mSessionRequestHotUpdateParamsMap.keySet()) {
                JSONObject jSONObject = new JSONObject();
                List<String> list2 = this.mSessionRequestHotUpdateParamsMap.get(str2);
                if (list2 != null && list2.size() > 0) {
                    for (String str3 : list2) {
                        if (map.containsKey(str3)) {
                            try {
                                jSONObject.put(str3, map.get(str3));
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.con1.LSSettings", "checkAndNotifyHotUpdateParams", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                    LiveStrategyManager.inst().mListenerMap.get(str2).getAppInfoForKey("hot_update", jSONObject);
                }
            }
        }
    }

    public void updateConfigToDB() {
        if (inst().mPersistenceConfigInfo.mConfigTableEnable == 1) {
            if (inst().mUpdateCountGlobal % inst().mPersistenceConfigInfo.mConfigTableUpdateLimit == 0 || inst().mUpdateCountGlobal == 1) {
                final ArrayList arrayList = new ArrayList();
                if (this.mStrategyConfigJSON != null) {
                    ConfigCacheInfo configCacheInfo = new ConfigCacheInfo();
                    configCacheInfo.mSettingsName = ConfigTableOperate.STRATEGY_CONFIG;
                    configCacheInfo.mSettingsValue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.mStrategyConfigJSON);
                    arrayList.add(configCacheInfo);
                    ConfigTableOperate.mConfigTableCacheInfoMap.put(ConfigTableOperate.STRATEGY_CONFIG, configCacheInfo);
                }
                if (this.mFeatureConfigJSON != null) {
                    ConfigCacheInfo configCacheInfo2 = new ConfigCacheInfo();
                    configCacheInfo2.mSettingsName = ConfigTableOperate.FEATURE_CONFIG;
                    configCacheInfo2.mSettingsValue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.mFeatureConfigJSON);
                    arrayList.add(configCacheInfo2);
                    ConfigTableOperate.mConfigTableCacheInfoMap.put(ConfigTableOperate.FEATURE_CONFIG, configCacheInfo2);
                }
                if (this.mCommonConfigJSON != null) {
                    ConfigCacheInfo configCacheInfo3 = new ConfigCacheInfo();
                    configCacheInfo3.mSettingsName = ConfigTableOperate.COMMON_CONFIG;
                    configCacheInfo3.mSettingsValue = this.mCommonConfigInfo.toString();
                    arrayList.add(configCacheInfo3);
                    ConfigTableOperate.mConfigTableCacheInfoMap.put(ConfigTableOperate.COMMON_CONFIG, configCacheInfo3);
                }
                Handler handler = this.mHandler;
                if (handler != null) {
                    handler.postDelayed(new Runnable() { // from class: com.ss.videoarch.strategy.dataCenter.config.LSSettings.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            ConfigTableOperate.addSettingsConfigToDB(arrayList);
                        }
                    }, this.mPersistenceConfigInfo.mConfigTableDelayTime);
                }
            }
        }
    }

    public void updateStrategyAndFeatureConfig() {
        TypeDeviceFeaturesCollector.inst().initFeatureConfig();
        TypeDeviceFeaturesCollector.inst().initGraphicsMonitor();
        TypeNetworkFeaturesCollector.inst().initFeatureConfig();
        TypePlayFeaturesCollector.inst().initFeatureConfig();
        TypePushFeaturesCollector.inst().initFeatureConfig();
        TypeUserProfileCollector.inst().updateOfflineFeatures();
        TransportParamRecommend.inst().initStrategyConfig();
        ProbeStartupBitrate.inst().initStrategyConfig();
        ABRSwitchStrategy.inst().initStrategyConfig();
        SmoothSwitchStrategy.inst().initStrategyConfig();
        SuperResolutionStrategy.inst().initStrategyConfig();
        SuperResolutionStrategy.inst().updateSettings();
        PredictFirstPlayTime.inst().initStrategyConfig();
        PredictShortTimeLeave.inst().initStrategyConfig();
        TopNHostStrategy.inst().initStrategyConfig();
        NetConnectionTypeStrategy.inst().initStrategyConfig();
        StartPlayBufferStrategy.inst().initStrategyConfig();
        NetworkProber.inst().initUdpProbe();
        SocketBufferStrategy.inst().initStrategyConfig();
        CharacterFetchStrategy.inst().initStrategyConfig();
        GetRetryBufferStrategy.inst().initStrategyConfig();
        JSONObject jSONObject = this.mUidFeatureJSON;
        if (jSONObject != null) {
            if (jSONObject.has("PlayerFeatureParam")) {
                JSONObject jSONObjectOptJSONObject = this.mUidFeatureJSON.optJSONObject("PlayerFeatureParam");
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.mUserParams.put(next.replaceAll("_", ""), jSONObjectOptJSONObject.opt(next));
                }
            }
            if (this.mUidFeatureJSON.has("AnchorFeatureParam")) {
                JSONObject jSONObjectOptJSONObject2 = this.mUidFeatureJSON.optJSONObject("AnchorFeatureParam");
                Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    this.mAnchorParams.put(next2.replaceAll("_", ""), jSONObjectOptJSONObject2.opt(next2));
                }
            }
            TypeUserProfileCollector.inst().updateUserProfile(this.mUidFeatureJSON);
        }
    }

    public void setHandler(Handler handler) {
        this.mHandler = handler;
    }

    public JSONObject getCommonConfigByKey(String str) {
        JSONObject jSONObject = this.mCommonConfigJSON;
        if (jSONObject == null) {
            if (this.mUpdateCountGlobal == 0) {
                return ConfigTableOperate.getConfigResultFromSettingsValue(ConfigTableOperate.COMMON_CONFIG, str);
            }
            return null;
        }
        if (jSONObject.has(str)) {
            return this.mCommonConfigJSON.optJSONObject(str);
        }
        return null;
    }

    public JSONArray getNodeInfosByIP(String str) {
        JSONObject jSONObject = this.mNodeInfos;
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str)) {
                    return JSONObjectProtectorUtils.getJSONArray(this.mNodeInfos, str);
                }
                return null;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.con1.LSSettings", "getNodeInfosByIP", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public boolean init(SettingsManager.ResponseData responseData) throws JSONException {
        if (responseData == null) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(responseData.responseJsonStr);
            this.mUpdateCountGlobal++;
            SettingsManager.getInstance().initLSSettings(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), this);
            this.mCommonConfigInfo.initSettingsConfig();
            updateStrategyAndFeatureConfig();
            checkAndNotifyHotUpdateParams();
            updateConfigToDB();
            VeLSCommonMonitorLogger.onSettingsUpdate(this.mUpdateCountGlobal, responseData.statusCode, responseData.responseCost, responseData.responseJsonStr, this.mRequestId);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.con1.LSSettings", "in", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public void initWithAppInfoBundle(IAppInfoBundle iAppInfoBundle) {
        if (iAppInfoBundle == null) {
            return;
        }
        this.mAppInfoBundle = iAppInfoBundle;
        this.mEnableOpenPreconnect = ((Integer) iAppInfoBundle.getAppInfoForKey("live_stream_strategy_enable_open_preconnect", 0)).intValue();
        this.mEnablePerformanceOptimization = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_stream_strategy_enable_performance_optimization", 0)).intValue();
        this.mStartUpDelay = ((Long) this.mAppInfoBundle.getAppInfoForKey("live_stream_strategy_start_up_delay", 0L)).longValue();
        this.mEnableLiveIO = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_sdk_enable_liveio", 0)).intValue();
        this.mEnableLiveIOEngine = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_sdk_enable_liveio_engine", 0)).intValue();
        this.mEnableThreadTimeOut = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_stream_strategy_enable_thread_timeout", 1)).intValue();
        this.mEnableLSHotDomainPrecon = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_stream_strategy_enable_hot_domain_precnn", 0)).intValue();
        this.mEnableLSRoomPrecon = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_stream_strategy_enable_room_info_precnn", 0)).intValue();
        this.mEnableLSH2QPrecon = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_stream_strategy_enable_H2Q_precnn", 0)).intValue();
        this.mSocketIdleTimeout = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_stream_strategy_socket_idle_timeout", 0)).intValue();
        this.mEnablePreconnUDPProbe = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_stream_strategy_enable_precnn_probe", 0)).intValue();
        this.mGetIpFromPreconTimeOut = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_get_precnn_ip_timeout", 0)).intValue();
        this.mEnableLSGetPreconIp = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_stream_strategy_enable_get_precnn_ip", 0)).intValue();
        this.mEnableLSPrecreate = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_enable_pre_created_player", 0)).intValue();
        this.mEnableSR = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_sdk_super_resolution_enable", 0)).intValue();
        this.mPersistenceConfigInfo.initSettingsConfig((String) this.mAppInfoBundle.getAppInfoForKey("live_stream_strategy_enable_persistence", ""));
        this.mEnableGetHttpDnsIpFirstResponse = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_stream_strategy_enable_get_httpdns_ip_first", 0)).intValue();
        this.mEnableSettingsMgrChar = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_sdk_enable_settingmgr_char", 0)).intValue();
        this.mEnableMgrTopN = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_sdk_enable_settingmgr_topn", 0)).intValue();
        this.mEnableDataWarehouse = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_sdk_enable_data_warehouse", 0)).intValue();
        this.mEnableGetIpv6HttpDnsIpFirstResponse = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_sdk_enable_get_ipv6_httpdns_ip_first", 0)).intValue();
        this.mMaxRetryTimes = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_sdk_request_max_retry_times", 5)).intValue();
        this.mAutoRetrySyncInterval = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_sdk_request_retry_sync_interval", 10000)).intValue();
        this.mEnableJniQueue = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_sdk_enable_new_thread", 0)).intValue();
        this.mEnableNativeDns = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_sdk_enable_neptune_player", 0)).intValue();
        this.mGetHotDomains = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_sdk_get_hot_domains_first_request", 0)).intValue();
        this.mEnableSetConfigToLiveIO = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_sdk_set_config_to_liveio", 0)).intValue();
        this.mEnableSetNetworkStatus = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_sdk_set_network_status", 0)).intValue();
        this.mEnableReduceReport = ((Integer) this.mAppInfoBundle.getAppInfoForKey("live_sdk_enable_reduce_report", 0)).intValue();
    }

    public <T> T getAppInfoForKey(String str, T t2) {
        IAppInfoBundle iAppInfoBundle = this.mAppInfoBundle;
        if (iAppInfoBundle != null) {
            return (T) iAppInfoBundle.getAppInfoForKey(str, t2);
        }
        return t2;
    }

    public String getUidFeatureByKey(String str, String str2) {
        JSONObject jSONObject = this.mUidFeatureJSON;
        if (jSONObject == null) {
            return null;
        }
        try {
            if (jSONObject.has(str2)) {
                JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(this.mUidFeatureJSON, str2);
                if (jSONObject2.has(str)) {
                    return jSONObject2.optString(str);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.con1.LSSettings", "getUidFeatureByKey", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return null;
    }

    public JSONObject getGlobalStaticSettingsBundleByProjectKey(String str, int i) {
        JSONObject jSONObject = this.mSettings;
        if (jSONObject == null) {
            return null;
        }
        try {
            if (jSONObject.has("BatchSettingsParams")) {
                String strOptString = JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(this.mSettings, "BatchSettingsParams"), "live_stream_strategy_engine").optString(str);
                if (strOptString != null && strOptString.startsWith("\ufeff")) {
                    strOptString = strOptString.substring(1);
                }
                JSONObject jSONObject2 = new JSONObject(strOptString);
                if (i != 0) {
                    if (i != 3) {
                        return jSONObject2;
                    }
                    return this.mCommonConfigInfo.mRTMPlayerSettingsJSON;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("LivePlayerSettings", this.mCommonConfigInfo.mLivePlayerSettingsJSON);
                jSONObject3.put("LSStrategySDKSettings", this.mCommonConfigInfo.mLSStrategySDKSettingsJSON);
                jSONObject3.put("StrategyConfig", this.mStrategyConfigJSON);
                return jSONObject3;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.con1.LSSettings", "getGlobalStaticSettingsBundleByProjectKey", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return null;
    }

    public Object getGlobalStaticSettingsByKey(String str, String str2) {
        JSONObject jSONObject = this.mResult;
        if (jSONObject == null) {
            return null;
        }
        try {
            if (jSONObject.has("Settings")) {
                JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(this.mResult, "Settings");
                if (jSONObject2.has("BatchSettingsParams")) {
                    String strOptString = JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(jSONObject2, "BatchSettingsParams"), "live_stream_strategy_engine").optString(str);
                    if (strOptString != null && strOptString.startsWith("\ufeff")) {
                        strOptString = strOptString.substring(1);
                    }
                    JSONObject jSONObject3 = new JSONObject(strOptString);
                    if (jSONObject3.has(str2)) {
                        return jSONObject3.get(str2);
                    }
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.con1.LSSettings", "getGlobalStaticSettingsByKey", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return null;
    }
}
