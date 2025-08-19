package com.ss.videoarch.strategy.strategy.smartStrategy;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.LiveStrategyManager;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.dataCenter.config.model.StrategyConfigInfo;
import com.ss.videoarch.strategy.dataCenter.strategyData.ConfigTableOperate;
import com.ss.videoarch.strategy.featureCenter.FeatureFactory;
import com.ss.videoarch.strategy.featureCenter.featureType.TypePlayFeaturesCollector;
import com.ss.videoarch.strategy.featureCenter.featureType.TypePushFeaturesCollector;
import com.ss.videoarch.strategy.log.StrategyCenterLogger;
import com.ss.videoarch.strategy.log.strategyMonitor.BaseStrategyMonitor;
import com.ss.videoarch.strategy.utils.smartStrategy.PitayaWrapper;
import java.util.Iterator;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class BaseSmartStrategy extends BaseStrategyMonitor {
    public static String TAG = "BaseSmartStrategy";
    public String mStrategyName = "lsstrategy_base_strategy_model";
    public StrategyConfigInfo mStrategyConfigInfo = new StrategyConfigInfo();
    public JSONObject mStrategyResult = null;
    public JSONObject mInputFeatures = null;
    public int mIndex = 0;
    public float mRandomFloat = new Random().nextFloat();
    public String mProjectKey = "none";
    public String mResult = "none";
    public String mExtraLog = "none";
    public int mCode = -1;
    public int mRunIndex = 0;
    public int mEnableCloudPackage = -1;
    public boolean mFallbackLocal = false;
    public long mTotalCost = -1;
    public long mLoadPackageCost = -1;
    public long mRunCost = -1;
    public double mCpuInc = 0.0d;
    public double mMemoryInc = 0.0d;

    private native String nativeRunCloudStrategy(String str, String str2);

    private native void nativeSetObject();

    public JSONObject runLocalStrategy(JSONObject jSONObject) {
        return null;
    }

    public void initStrategyConfig() {
        StrategyConfigInfo strategyConfigInfo = this.mStrategyConfigInfo;
        if (strategyConfigInfo != null) {
            strategyConfigInfo.initSettingsConfig();
        }
    }

    public JSONObject runStrategy() {
        return runStrategy(null);
    }

    public String getInputFeatures() {
        JSONObject jSONObjectFetchData = fetchData();
        if (jSONObjectFetchData != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectFetchData);
        }
        return "";
    }

    public JSONObject fetchData() {
        if (this.mStrategyConfigInfo != null) {
            return FeatureFactory.inst().featureFetch(this.mStrategyConfigInfo.mFeaturesBundle, this.mProjectKey, this.mStrategyName);
        }
        return null;
    }

    @Override // com.ss.videoarch.strategy.log.strategyMonitor.BaseStrategyMonitor
    public int strategyCode() {
        if (!LiveStrategyManager.inst().mIsRunning) {
            this.mCode = 1;
        } else if (this.mStrategyConfigInfo == null) {
            this.mCode = 2;
        } else {
            String str = this.mResult;
            if (str != null && !TextUtils.isEmpty(str) && !this.mResult.equals("none")) {
                this.mCode = 0;
            }
        }
        return this.mCode;
    }

    public BaseSmartStrategy() {
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableNativeStrategyCenter == 1) {
            nativeSetObject();
        }
    }

    @Override // com.ss.videoarch.strategy.log.strategyMonitor.BaseStrategyMonitor
    public JSONObject createCategory() throws JSONException {
        Object callerInfo;
        int i;
        JSONObject jSONObjectCreateCommonLog = createCommonLog();
        try {
            JSONObject jSONObjectPut = jSONObjectCreateCommonLog.put("caller", this.mProjectKey);
            if (this.mProjectKey == "2") {
                callerInfo = TypePlayFeaturesCollector.inst().getCallerInfo("stream_session_vv_id", "none");
            } else {
                callerInfo = TypePushFeaturesCollector.inst().getCallerInfo("stream_session_vv_id", "none");
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("caller_session_id", callerInfo).put("result", this.mResult);
            if (this.mFallbackLocal) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObjectPut2.put("fallback_local", i).put("enable_cloud_package", this.mEnableCloudPackage).put("code", strategyCode()).put("extra_info", this.mExtraLog);
            return jSONObjectCreateCommonLog;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.BaseSmartStrategy", "createCategory", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.videoarch.strategy.log.strategyMonitor.BaseStrategyMonitor
    public JSONObject createMetric() {
        try {
            return new JSONObject().put("load_cost", this.mLoadPackageCost).put("run_cost", this.mRunCost).put("duration", this.mTotalCost).put("cpu_inc", this.mCpuInc).put("memory_inc", this.mMemoryInc);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.BaseSmartStrategy", "createMetric", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    private JSONObject createCommonLog() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("stream_type", TypePlayFeaturesCollector.inst().getCallerInfo("neptuneName", "none")).put("enter_from", TypePlayFeaturesCollector.inst().getCallerInfo("enter_from", "none")).put("run_index", this.mRunIndex).put("is_preview", TypePlayFeaturesCollector.inst().getCallerInfo("is_preview", -1)).put("strategy_name", this.mStrategyName).put("strategy_id", this.mStrategyConfigInfo.mStrategyID).put("strategy_ABInfo", LSSettings.inst().getStrategyABInfo()).put("strategy_common_trace", LSSettings.inst().getStrategyCommonInfo()).put("pitaya_ab_package_name", this.mStrategyConfigInfo.mPitayaABPackageName);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.BaseSmartStrategy", "ccoml", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public JSONObject runCloudStrategy(JSONObject jSONObject) {
        String strNativeRunCloudStrategy;
        JSONObject jSONObjectOptJSONObject = this.mStrategyConfigInfo.mInputSettingsParam.optJSONObject("cloudStrategyParam");
        JSONObject jSONObject2 = null;
        if (jSONObjectOptJSONObject != null) {
            strNativeRunCloudStrategy = nativeRunCloudStrategy(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } else {
            strNativeRunCloudStrategy = null;
        }
        if (!TextUtils.isEmpty(strNativeRunCloudStrategy)) {
            try {
                jSONObject2 = new JSONObject(strNativeRunCloudStrategy);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.BaseSmartStrategy", "runCloudStrategy", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        return runLocalStrategy(jSONObject);
    }

    public JSONObject runSmartStrategy(JSONObject jSONObject) {
        JSONObject jSONObject2;
        final JSONObject[] jSONObjectArr = {null};
        if (PitayaWrapper.inst().runPtyPacket(this.mStrategyName, jSONObject, new PTYTaskResultCallback() { // from class: com.ss.videoarch.strategy.strategy.smartStrategy.BaseSmartStrategy.1
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                if (pTYTaskData != null) {
                    jSONObjectArr[0] = pTYTaskData.getParams();
                }
            }
        }) && (jSONObject2 = jSONObjectArr[0]) != null) {
            this.mFallbackLocal = false;
            return jSONObject2;
        }
        this.mFallbackLocal = true;
        return runLocalStrategy(jSONObject);
    }

    public JSONObject runStrategy(JSONObject jSONObject) throws JSONException {
        int i;
        JSONObject jSONObject2;
        if (this.mServiceName == null) {
            this.mServiceName = "live_stream_strategy_common_monitor";
        }
        JSONObject jSONObjectRunLocalStrategy = null;
        if (getEnableStrategy(this.mStrategyName, 0) != 1) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObjectFetchData = fetchData();
        this.mInputFeatures = jSONObjectFetchData;
        if (jSONObject != null && jSONObjectFetchData != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObjectFetchData.put(next, jSONObject.get(next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.BaseSmartStrategy", "runStrategy", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (jSONObjectFetchData != null && (jSONObject2 = this.mStrategyConfigInfo.mInputSettingsParam) != null) {
            try {
                jSONObjectFetchData.put("InputSettingsParams", jSONObject2);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.vid8.str.str.sma11.BaseSmartStrategy", "runStrategy", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        StrategyConfigInfo strategyConfigInfo = this.mStrategyConfigInfo;
        if (strategyConfigInfo == null || ((i = strategyConfigInfo.mEnableSmartStrategy) != 1 && strategyConfigInfo.mEnableCloudStrategy != 1)) {
            this.mEnableCloudPackage = 0;
            jSONObjectRunLocalStrategy = runLocalStrategy(jSONObjectFetchData);
        } else {
            this.mEnableCloudPackage = 1;
            if (i == 1) {
                jSONObjectRunLocalStrategy = runSmartStrategy(jSONObjectFetchData);
            } else if (strategyConfigInfo.mEnableCloudStrategy == 1) {
                jSONObjectRunLocalStrategy = runCloudStrategy(jSONObjectFetchData);
            }
        }
        this.mRunIndex++;
        if (jSONObjectRunLocalStrategy != null) {
            this.mResult = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectRunLocalStrategy);
        } else {
            this.mResult = "none";
        }
        this.mTotalCost = System.currentTimeMillis() - jCurrentTimeMillis;
        uploadMonitorLog();
        this.mStrategyResult = jSONObjectRunLocalStrategy;
        return jSONObjectRunLocalStrategy;
    }

    public void uploadGroundTruth(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        float fOptDouble;
        StrategyConfigInfo strategyConfigInfo = this.mStrategyConfigInfo;
        if (strategyConfigInfo != null && (jSONObject2 = strategyConfigInfo.mFeatureSampleConfig) != null && jSONObject2.has("GroundTruthSample")) {
            JSONObject jSONObjectOptJSONObject = this.mStrategyConfigInfo.mFeatureSampleConfig.optJSONObject("GroundTruthSample");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("Enable") && jSONObjectOptJSONObject.optInt("Enable") != -1) {
                if (jSONObjectOptJSONObject.has("ReportRate")) {
                    fOptDouble = (float) jSONObjectOptJSONObject.optDouble("ReportRate");
                } else {
                    fOptDouble = 0.1f;
                }
                if (this.mRandomFloat < fOptDouble) {
                    JSONObject jSONObjectCreateCommonLog = createCommonLog();
                    try {
                        JSONObject jSONObjectPut = jSONObjectCreateCommonLog.put("input_features", this.mInputFeatures).put("ground_truth", jSONObject);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(LiveStrategyManager.mLoadLibraryTime);
                        sb.append(".");
                        sb.append(LiveStrategyManager.inst().mDeviceId);
                        sb.append(".");
                        sb.append(this.mIndex);
                        jSONObjectPut.put("unique_symbol", StringBuilderCache.release(sb));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.BaseSmartStrategy", "uploadGroundTruth", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    StrategyCenterLogger.reportFeatureData(jSONObjectCreateCommonLog);
                }
            } else {
                return;
            }
        }
        this.mIndex++;
        this.mRandomFloat = new Random().nextFloat();
    }

    public void uploadPredictValue(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        JSONObject jSONObjectOptJSONObject;
        float fOptDouble;
        StrategyConfigInfo strategyConfigInfo = this.mStrategyConfigInfo;
        if (strategyConfigInfo != null && (jSONObject2 = strategyConfigInfo.mFeatureSampleConfig) != null && jSONObject2.has("PredictResultSample") && (jSONObjectOptJSONObject = this.mStrategyConfigInfo.mFeatureSampleConfig.optJSONObject("PredictResultSample")) != null && jSONObjectOptJSONObject.has("Enable") && jSONObjectOptJSONObject.optInt("Enable") != -1) {
            if (jSONObjectOptJSONObject.has("ReportRate")) {
                fOptDouble = (float) jSONObjectOptJSONObject.optDouble("ReportRate");
            } else {
                fOptDouble = 0.1f;
            }
            if (this.mRandomFloat < fOptDouble) {
                JSONObject jSONObjectCreateCommonLog = createCommonLog();
                try {
                    JSONObject jSONObjectPut = jSONObjectCreateCommonLog.put("input_features", this.mInputFeatures).put("predict", jSONObject);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(LiveStrategyManager.mLoadLibraryTime);
                    sb.append(".");
                    sb.append(LiveStrategyManager.inst().mDeviceId);
                    sb.append(".");
                    sb.append(this.mIndex);
                    jSONObjectPut.put("unique_symbol", StringBuilderCache.release(sb));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.BaseSmartStrategy", "uploadPredictValue", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                StrategyCenterLogger.reportFeatureData(jSONObjectCreateCommonLog);
            }
        }
    }

    public int getEnableStrategy(String str, int i) {
        if (LiveStrategyManager.inst().mIsRunning) {
            StrategyConfigInfo strategyConfigInfo = this.mStrategyConfigInfo;
            if (strategyConfigInfo != null) {
                return strategyConfigInfo.mEnable;
            }
            return i;
        }
        JSONObject configResultFromSettingsValue = ConfigTableOperate.getConfigResultFromSettingsValue(ConfigTableOperate.STRATEGY_CONFIG, str);
        if (configResultFromSettingsValue == null) {
            return i;
        }
        int iOptInt = configResultFromSettingsValue.optInt("Enable");
        StrategyConfigInfo strategyConfigInfo2 = this.mStrategyConfigInfo;
        if (strategyConfigInfo2 == null) {
            return iOptInt;
        }
        strategyConfigInfo2.mInputSettingsParam = configResultFromSettingsValue.optJSONObject("InputSettingsParam");
        return iOptInt;
    }
}
