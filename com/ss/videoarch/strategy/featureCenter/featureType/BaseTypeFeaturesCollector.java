package com.ss.videoarch.strategy.featureCenter.featureType;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.dataCenter.config.model.FeatureConfigInfo;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class BaseTypeFeaturesCollector {
    public String mTypeKey = "BaseType";
    public FeatureConfigInfo mFeatureConfigInfo = new FeatureConfigInfo();

    public JSONObject fillInputFeature(JSONObject jSONObject, String str, String str2, String str3, JSONObject jSONObject2) {
        return null;
    }

    public JSONObject fillInputFeatures(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, JSONObject jSONObject2) {
        return null;
    }

    public JSONObject fillInputRTFeatures(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, JSONObject jSONObject2) {
        return null;
    }

    public void initFeatureConfig() {
        FeatureConfigInfo featureConfigInfo = this.mFeatureConfigInfo;
        if (featureConfigInfo != null) {
            featureConfigInfo.initSettingsConfig();
        }
    }

    public boolean isValid(String str) {
        JSONArray jSONArray;
        FeatureConfigInfo featureConfigInfo = this.mFeatureConfigInfo;
        if (featureConfigInfo != null && (jSONArray = featureConfigInfo.mFeaturesList) != null && jSONArray.toString().contains(str)) {
            return true;
        }
        return false;
    }

    public int getNetWorkType(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        try {
            return new JSONObject(str).optInt("net_effective_connection_type");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.featureCenter.featureType.BaseTypeFeaturesCollector", "gnet1worty", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }
}
