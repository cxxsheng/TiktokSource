package com.ss.videoarch.strategy.dataCenter.config.model;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.featureCenter.featureType.TypeDeviceFeaturesCollector;
import com.ss.videoarch.strategy.featureCenter.featureType.TypeNetworkFeaturesCollector;
import com.ss.videoarch.strategy.featureCenter.featureType.TypePlayFeaturesCollector;
import com.ss.videoarch.strategy.featureCenter.featureType.TypePushFeaturesCollector;
import com.ss.videoarch.strategy.featureCenter.featureType.TypeUserProfileCollector;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class StrategyConfigInfo {
    public JSONObject mDefaultFeatureSampleConfig;
    public JSONObject mDefaultGroundTruthRule;
    public JSONArray mDefaultInputFeatureList;
    public JSONArray mDefaultInputFeatures;
    public JSONObject mDefaultPredictRule;
    public JSONArray mDeviceFeaturesBundle;
    public JSONObject mFeatureSampleConfig;
    public JSONObject mGroundTruthRule;
    public JSONArray mInputFeatureList;
    public JSONObject mInputSettingsParam;
    public JSONArray mLastInputFeatureList;
    public JSONArray mNetworkFeaturesBundle;
    public JSONArray mPlayFeaturesBundle;
    public JSONArray mPushFeaturesBundle;
    public JSONArray mRTDeviceFeaturesBundle;
    public JSONArray mRTNetworkFeaturesBundle;
    public JSONArray mRTPlayFeaturesBundle;
    public JSONArray mRTPushFeaturesBundle;
    public JSONArray mRTUserFeaturesBundle;
    public long mStrategyID;
    public JSONArray mUserFeaturesBundle;
    public String TAG = "StrategyConfigInfo";
    public String mStrategyName = "";
    public String mPitayaABPackageName = "none";
    public int mEnable = -1;
    public int mEnableSmartStrategy = -1;
    public int mEnableCloudStrategy = -1;
    public int mEnableByDolphin = -1;
    public JSONObject mFeaturesBundle = new JSONObject();

    public void initSettingsConfig() throws JSONException {
        String string;
        String featureType;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (LSSettings.inst().mStrategyConfigJSON != null) {
            if (LSSettings.inst().mStrategyConfigJSON.has(this.mStrategyName) && (jSONObjectOptJSONObject2 = LSSettings.inst().mStrategyConfigJSON.optJSONObject(this.mStrategyName)) != null) {
                if (jSONObjectOptJSONObject2.has("StrategyID")) {
                    this.mStrategyID = jSONObjectOptJSONObject2.optLong("StrategyID");
                }
                this.mEnable = jSONObjectOptJSONObject2.optInt("Enable");
                this.mEnableSmartStrategy = jSONObjectOptJSONObject2.optInt("EnableSmartStrategyConfig");
                this.mEnableCloudStrategy = jSONObjectOptJSONObject2.optInt("EnableCloudStrategyModel");
                this.mInputSettingsParam = jSONObjectOptJSONObject2.optJSONObject("InputSettingsParam");
                if (jSONObjectOptJSONObject2.has("FeatureSampleConfig")) {
                    this.mFeatureSampleConfig = jSONObjectOptJSONObject2.optJSONObject("FeatureSampleConfig");
                } else {
                    this.mFeatureSampleConfig = this.mDefaultFeatureSampleConfig;
                }
                this.mGroundTruthRule = jSONObjectOptJSONObject2.optJSONObject("GroundTruthRule");
                if (jSONObjectOptJSONObject2.has("InputFeatureList")) {
                    this.mInputFeatureList = jSONObjectOptJSONObject2.optJSONArray("InputFeatureList");
                } else {
                    this.mInputFeatureList = this.mDefaultInputFeatureList;
                }
            } else {
                this.mInputFeatureList = this.mDefaultInputFeatureList;
                this.mFeatureSampleConfig = this.mDefaultFeatureSampleConfig;
            }
        }
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mPitayaABSettingsJSON != null && LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mPitayaABSettingsJSON.has(this.mStrategyName) && (jSONObjectOptJSONObject = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mPitayaABSettingsJSON.optJSONObject(this.mStrategyName)) != null && jSONObjectOptJSONObject.has(Constants.PACKAGE_NAME)) {
            this.mPitayaABPackageName = jSONObjectOptJSONObject.optString(Constants.PACKAGE_NAME);
        }
        JSONArray jSONArray = this.mInputFeatureList;
        if (jSONArray == null) {
            return;
        }
        if (this.mLastInputFeatureList != null && jSONArray.toString().equals(this.mLastInputFeatureList.toString())) {
            return;
        }
        this.mLastInputFeatureList = this.mInputFeatureList;
        this.mPlayFeaturesBundle = new JSONArray();
        this.mRTPlayFeaturesBundle = new JSONArray();
        this.mNetworkFeaturesBundle = new JSONArray();
        this.mRTNetworkFeaturesBundle = new JSONArray();
        this.mDeviceFeaturesBundle = new JSONArray();
        this.mRTDeviceFeaturesBundle = new JSONArray();
        this.mUserFeaturesBundle = new JSONArray();
        this.mRTUserFeaturesBundle = new JSONArray();
        this.mPushFeaturesBundle = new JSONArray();
        this.mRTPushFeaturesBundle = new JSONArray();
        for (int i = 0; i < this.mInputFeatureList.length(); i++) {
            try {
                string = JSONArrayProtectorUtils.getString(this.mInputFeatureList, i);
                featureType = FeatureConfigInfo.getFeatureType(string);
                featureType.getClass();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.con1.mo.StrategyConfigInfo", "initSettingsConfig", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            switch (featureType.hashCode()) {
                case -1733499378:
                    if (!featureType.equals("NETWORK")) {
                        continue;
                    } else if (TypeNetworkFeaturesCollector.inst().mFeatureConfigInfo != null && TypeNetworkFeaturesCollector.inst().mFeatureConfigInfo.mRTFeaturesStr != null && TypeNetworkFeaturesCollector.inst().mFeatureConfigInfo.mRTFeaturesStr.contains(string)) {
                        this.mRTNetworkFeaturesBundle.put(string);
                    } else {
                        this.mNetworkFeaturesBundle.put(string);
                    }
                    break;
                case 2458420:
                    if (!featureType.equals("PLAY")) {
                        continue;
                    } else if (TypePlayFeaturesCollector.inst().mFeatureConfigInfo != null && TypePlayFeaturesCollector.inst().mFeatureConfigInfo.mRTFeaturesStr != null && TypePlayFeaturesCollector.inst().mFeatureConfigInfo.mRTFeaturesStr.contains(string)) {
                        this.mRTPlayFeaturesBundle.put(string);
                    } else {
                        this.mPlayFeaturesBundle.put(string);
                    }
                    break;
                case 2467610:
                    if (!featureType.equals("PUSH")) {
                        continue;
                    } else if (TypePushFeaturesCollector.inst().mFeatureConfigInfo != null && TypePushFeaturesCollector.inst().mFeatureConfigInfo.mRTFeaturesStr != null && TypePushFeaturesCollector.inst().mFeatureConfigInfo.mRTFeaturesStr.contains(string)) {
                        this.mRTPushFeaturesBundle.put(string);
                    } else {
                        this.mPushFeaturesBundle.put(string);
                    }
                    break;
                case 2614219:
                    if (!featureType.equals("USER")) {
                    }
                    break;
                case 1934997173:
                    if (!featureType.equals("ANCHOR")) {
                    }
                    break;
                case 2013139542:
                    if (!featureType.equals("DEVICE")) {
                        continue;
                    } else if (TypeDeviceFeaturesCollector.inst().mFeatureConfigInfo != null && TypeDeviceFeaturesCollector.inst().mFeatureConfigInfo.mRTFeaturesStr != null && TypeDeviceFeaturesCollector.inst().mFeatureConfigInfo.mRTFeaturesStr.contains(string)) {
                        this.mRTDeviceFeaturesBundle.put(string);
                    } else {
                        this.mDeviceFeaturesBundle.put(string);
                    }
                    break;
                default:
            }
            if (TypeUserProfileCollector.inst().mFeatureConfigInfo != null && TypeUserProfileCollector.inst().mFeatureConfigInfo.mRTFeaturesStr != null && TypeUserProfileCollector.inst().mFeatureConfigInfo.mRTFeaturesStr.contains(string)) {
                this.mRTUserFeaturesBundle.put(string);
            } else {
                this.mUserFeaturesBundle.put(string);
            }
        }
        try {
            this.mFeaturesBundle.put("PlayFeaturesBundle", this.mPlayFeaturesBundle).put("RTPlayFeaturesBundle", this.mRTPlayFeaturesBundle).put("NetworkFeaturesBundle", this.mNetworkFeaturesBundle).put("RTNetworkFeaturesBundle", this.mRTNetworkFeaturesBundle).put("DeviceFeaturesBundle", this.mDeviceFeaturesBundle).put("RTDeviceFeaturesBundle", this.mRTDeviceFeaturesBundle).put("UserFeaturesBundle", this.mUserFeaturesBundle).put("RTUserFeaturesBundle", this.mRTUserFeaturesBundle).put("PushFeaturesBundle", this.mPushFeaturesBundle).put("RTPushFeaturesBundle", this.mRTPushFeaturesBundle);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.vid8.str.dataCenter.con1.mo.StrategyConfigInfo", "initSettingsConfig", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }
}
