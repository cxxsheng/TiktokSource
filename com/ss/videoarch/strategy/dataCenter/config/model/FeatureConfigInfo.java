package com.ss.videoarch.strategy.dataCenter.config.model;

import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.strategy.networkStrategy.SettingsManager;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class FeatureConfigInfo {
    public JSONObject mDefaultFeaturesCollectRules;
    public JSONArray mDefaultFeaturesList;
    public JSONArray mDefaultRTFeaturesList;
    public JSONObject mFeaturesCollectRules;
    public JSONArray mFeaturesList;
    public JSONArray mRTFeaturesList;
    public String mFeatureTypeName = "";
    public String mRTFeaturesStr = "";

    public void initSettingsConfig() {
        if (LSSettings.inst().mEnableSettingsMgrChar == 1) {
            if (LSSettings.inst().mFeatureConfigJSON == null) {
                return;
            }
            SettingsManager.getInstance().getFeatureConfig(String.valueOf(LSSettings.inst().mFeatureConfigJSON), this);
            return;
        }
        _initSettingsConfig();
    }

    public void _initSettingsConfig() {
        if (LSSettings.inst().mFeatureConfigJSON != null) {
            if (LSSettings.inst().mFeatureConfigJSON.has(this.mFeatureTypeName)) {
                JSONObject jSONObjectOptJSONObject = LSSettings.inst().mFeatureConfigJSON.optJSONObject(this.mFeatureTypeName);
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("FeatureList")) {
                        this.mFeaturesList = jSONObjectOptJSONObject.optJSONArray("FeatureList");
                    } else {
                        this.mFeaturesList = this.mDefaultFeaturesList;
                    }
                    if (jSONObjectOptJSONObject.has("RTFeatureList")) {
                        this.mRTFeaturesList = jSONObjectOptJSONObject.optJSONArray("RTFeatureList");
                    } else {
                        this.mRTFeaturesList = this.mDefaultRTFeaturesList;
                    }
                    JSONArray jSONArray = this.mRTFeaturesList;
                    if (jSONArray != null) {
                        this.mRTFeaturesStr = jSONArray.toString();
                    }
                    if (jSONObjectOptJSONObject.has("FeaturesCollectRules")) {
                        this.mFeaturesCollectRules = jSONObjectOptJSONObject.optJSONObject("FeaturesCollectRules");
                        return;
                    } else {
                        this.mFeaturesCollectRules = this.mDefaultFeaturesCollectRules;
                        return;
                    }
                }
                this.mFeaturesList = this.mDefaultFeaturesList;
                this.mFeaturesCollectRules = this.mDefaultFeaturesCollectRules;
                return;
            }
            this.mFeaturesList = this.mDefaultFeaturesList;
            this.mFeaturesCollectRules = this.mDefaultFeaturesCollectRules;
        }
    }

    public static String getFeatureType(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) <= 0) {
            return "UNKNOWN";
        }
        return str.substring(0, iIndexOf);
    }
}
