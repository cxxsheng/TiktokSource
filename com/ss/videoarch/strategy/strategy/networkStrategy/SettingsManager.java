package com.ss.videoarch.strategy.strategy.networkStrategy;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.dataCenter.config.model.FeatureConfigInfo;
import com.ss.videoarch.strategy.dataCenter.config.model.settingsmodel.CharacterConfig;
import com.ss.videoarch.strategy.dataCenter.config.model.settingsmodel.LSStrategySDKSettings;
import com.ss.videoarch.strategy.utils.VeLSUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class SettingsManager {
    public Map<String, List<StrategyConfigUpdateCallBack>> mCallBackMap;

    public static class LSToggles {
        public boolean mEnableSelectNode;
        public String mNodeInfos;
        public int mBasePostRequestInterval = 300;
        public String mDomainInfos = "";
        public String mRequestId = "";
        public String mSettings = "";
        public String mClientInfos = "";
        public String mProjectSettings = "";
        public String mStrategyConfigJSON = "";
        public String mFeatureConfigJSON = "";
        public String mCommonConfigJSON = "";
        public String mUidFeatureJSON = "";
    }

    public static class SettingsManagerInstance {
        public static final SettingsManager mInstance = new SettingsManager();
    }

    public interface StrategyConfigUpdateCallBack {
        void onConfigUpdated(String str);
    }

    private native boolean nativeGetCharacterConfig(String str, String str2, CharacterConfig characterConfig);

    private native boolean nativeGetLSSettings(String str, LSToggles lSToggles);

    private native String nativeGetStrategyConfigByName(String str, String str2);

    private native LSStrategySDKSettings nativeGetStrategySDKSettings(String str, LSStrategySDKSettings lSStrategySDKSettings);

    private native void nativeLoadDB();

    private native void nativeRegisterStrategyConfigUpdate(String str);

    private native void nativeSendRequest(String str, ResponseData responseData);

    private native void nativeSetSDKParams(String str);

    public static SettingsManager getInstance() {
        return SettingsManagerInstance.mInstance;
    }

    public SettingsManager() {
        this.mCallBackMap = new HashMap();
    }

    public void loadDB() {
        if (LSSettings.inst().mEnableDataWarehouse == 1 && VeLSUtils.isLoadSoSuccess()) {
            nativeLoadDB();
        }
    }

    public class ResponseData {
        public int responseCost;
        public String responseJsonStr = "";
        public int statusCode;

        public ResponseData() {
        }
    }

    public ResponseData sendRequest(String str) {
        ResponseData responseData = new ResponseData();
        if (!VeLSUtils.isLoadSoSuccess()) {
            return responseData;
        }
        nativeSendRequest(str, responseData);
        return responseData;
    }

    public void SetSDKParams(String str) {
        if (!VeLSUtils.isLoadSoSuccess() || LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableSetSDKParams != 1) {
            return;
        }
        nativeSetSDKParams(str);
    }

    public String getStrategyConfigByName(String str, String str2) {
        if (!VeLSUtils.isLoadSoSuccess()) {
            return "";
        }
        return nativeGetStrategyConfigByName(str, str2);
    }

    public LSStrategySDKSettings getStrategySDKSettings(String str, LSStrategySDKSettings lSStrategySDKSettings) {
        if (!TextUtils.isEmpty(str) && VeLSUtils.isLoadSoSuccess()) {
            return nativeGetStrategySDKSettings(str, lSStrategySDKSettings);
        }
        return lSStrategySDKSettings;
    }

    public void onConfigUpdate(String str, String str2) {
        List<StrategyConfigUpdateCallBack> list;
        if (!this.mCallBackMap.containsKey(str) || (list = this.mCallBackMap.get(str)) == null) {
            return;
        }
        for (StrategyConfigUpdateCallBack strategyConfigUpdateCallBack : list) {
            if (strategyConfigUpdateCallBack != null) {
                strategyConfigUpdateCallBack.onConfigUpdated(str2);
            }
        }
    }

    public void registerStrategyConfigUpdate(String str, StrategyConfigUpdateCallBack strategyConfigUpdateCallBack) {
        if (this.mCallBackMap.containsKey(str)) {
            List<StrategyConfigUpdateCallBack> list = this.mCallBackMap.get(str);
            Objects.requireNonNull(list);
            list.add(strategyConfigUpdateCallBack);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(strategyConfigUpdateCallBack);
            this.mCallBackMap.put(str, arrayList);
        }
        if (!VeLSUtils.isLoadSoSuccess()) {
            return;
        }
        nativeRegisterStrategyConfigUpdate(str);
    }

    public boolean getFeatureConfig(String str, FeatureConfigInfo featureConfigInfo) {
        JSONArray jSONArray;
        JSONObject jSONObject;
        if (!VeLSUtils.isLoadSoSuccess()) {
            return false;
        }
        CharacterConfig characterConfig = new CharacterConfig();
        if (nativeGetCharacterConfig(str, featureConfigInfo.mFeatureTypeName, characterConfig)) {
            try {
                if (characterConfig.mFeaturesList.isEmpty()) {
                    jSONArray = featureConfigInfo.mFeaturesList;
                } else {
                    jSONArray = new JSONArray((Collection) characterConfig.mFeaturesList);
                }
                featureConfigInfo.mFeaturesList = jSONArray;
                if (!characterConfig.mRTFeaturesList.isEmpty()) {
                    JSONArray jSONArray2 = new JSONArray((Collection) characterConfig.mRTFeaturesList);
                    featureConfigInfo.mRTFeaturesList = jSONArray2;
                    featureConfigInfo.mRTFeaturesStr = jSONArray2.toString();
                }
                if (TextUtils.isEmpty(characterConfig.mFeaturesCollectRules)) {
                    jSONObject = featureConfigInfo.mFeaturesCollectRules;
                } else {
                    jSONObject = new JSONObject(characterConfig.mFeaturesCollectRules);
                }
                featureConfigInfo.mFeaturesCollectRules = jSONObject;
                return true;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.networkStrategy.SettingsManager", "getFeatureConfig", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public boolean initLSSettings(String str, LSSettings lSSettings) {
        JSONArray jSONArray;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        JSONObject jSONObject8;
        if (!TextUtils.isEmpty(str) && VeLSUtils.isLoadSoSuccess()) {
            LSToggles lSToggles = new LSToggles();
            if (nativeGetLSSettings(str, lSToggles)) {
                lSSettings.mBasePostRequestInterval = lSToggles.mBasePostRequestInterval;
                lSSettings.mEnableSelectNode = lSToggles.mEnableSelectNode;
                lSSettings.mRequestId = lSToggles.mRequestId;
                try {
                    if (TextUtils.isEmpty(lSToggles.mDomainInfos)) {
                        jSONArray = lSSettings.mDomianInfos;
                    } else {
                        jSONArray = new JSONArray(lSToggles.mDomainInfos);
                    }
                    lSSettings.mDomianInfos = jSONArray;
                    if (TextUtils.isEmpty(lSToggles.mNodeInfos)) {
                        jSONObject = lSSettings.mNodeInfos;
                    } else {
                        jSONObject = new JSONObject(lSToggles.mNodeInfos);
                    }
                    lSSettings.mNodeInfos = jSONObject;
                    if (TextUtils.isEmpty(lSToggles.mSettings)) {
                        jSONObject2 = lSSettings.mSettings;
                    } else {
                        jSONObject2 = new JSONObject(lSToggles.mSettings);
                    }
                    lSSettings.mSettings = jSONObject2;
                    if (TextUtils.isEmpty(lSToggles.mClientInfos)) {
                        jSONObject3 = lSSettings.mClientInfos;
                    } else {
                        jSONObject3 = new JSONObject(lSToggles.mClientInfos);
                    }
                    lSSettings.mClientInfos = jSONObject3;
                    if (TextUtils.isEmpty(lSToggles.mProjectSettings)) {
                        jSONObject4 = lSSettings.mProjectSettings;
                    } else {
                        jSONObject4 = new JSONObject(lSToggles.mProjectSettings);
                    }
                    lSSettings.mProjectSettings = jSONObject4;
                    if (TextUtils.isEmpty(lSToggles.mStrategyConfigJSON)) {
                        jSONObject5 = lSSettings.mStrategyConfigJSON;
                    } else {
                        jSONObject5 = new JSONObject(lSToggles.mStrategyConfigJSON);
                    }
                    lSSettings.mStrategyConfigJSON = jSONObject5;
                    if (TextUtils.isEmpty(lSToggles.mFeatureConfigJSON)) {
                        jSONObject6 = lSSettings.mFeatureConfigJSON;
                    } else {
                        jSONObject6 = new JSONObject(lSToggles.mFeatureConfigJSON);
                    }
                    lSSettings.mFeatureConfigJSON = jSONObject6;
                    if (TextUtils.isEmpty(lSToggles.mCommonConfigJSON)) {
                        jSONObject7 = lSSettings.mCommonConfigJSON;
                    } else {
                        jSONObject7 = new JSONObject(lSToggles.mCommonConfigJSON);
                    }
                    lSSettings.mCommonConfigJSON = jSONObject7;
                    if (TextUtils.isEmpty(lSToggles.mUidFeatureJSON)) {
                        jSONObject8 = lSSettings.mUidFeatureJSON;
                    } else {
                        jSONObject8 = new JSONObject(lSToggles.mUidFeatureJSON);
                    }
                    lSSettings.mUidFeatureJSON = jSONObject8;
                    return true;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.networkStrategy.SettingsManager", "initLSSettings", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        }
        return false;
    }
}
