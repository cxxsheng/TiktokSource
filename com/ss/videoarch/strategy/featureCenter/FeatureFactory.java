package com.ss.videoarch.strategy.featureCenter;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.dataCenter.config.model.FeatureConfigInfo;
import com.ss.videoarch.strategy.featureCenter.featureType.TypeDeviceFeaturesCollector;
import com.ss.videoarch.strategy.featureCenter.featureType.TypeNetworkFeaturesCollector;
import com.ss.videoarch.strategy.featureCenter.featureType.TypePlayFeaturesCollector;
import com.ss.videoarch.strategy.featureCenter.featureType.TypePushFeaturesCollector;
import com.ss.videoarch.strategy.featureCenter.featureType.TypeUserProfileCollector;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class FeatureFactory {
    public static volatile FeatureFactory sInstance;

    public static FeatureFactory inst() {
        if (sInstance == null) {
            synchronized (FeatureFactory.class) {
                if (sInstance == null) {
                    sInstance = new FeatureFactory();
                }
            }
        }
        return sInstance;
    }

    private JSONObject getIntExtraInfo(String str) throws JSONException {
        int iIntValue = ((Integer) LSSettings.inst().getAppInfoForKey(str, -1)).intValue();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, iIntValue);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.featureCenter.FeatureFactory", "getIntExtraInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    private JSONObject getStringExtraInfo(String str) {
        String str2 = (String) LSSettings.inst().getAppInfoForKey(str, "");
        if (str2.length() != 0) {
            try {
                return new JSONObject(str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.featureCenter.FeatureFactory", "getStringExtraInfo", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static JSONObject FeatureList2FeatureBundle(JSONArray jSONArray) throws JSONException {
        String string;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        JSONArray jSONArray4 = new JSONArray();
        JSONArray jSONArray5 = new JSONArray();
        JSONArray jSONArray6 = new JSONArray();
        JSONArray jSONArray7 = new JSONArray();
        JSONArray jSONArray8 = new JSONArray();
        JSONArray jSONArray9 = new JSONArray();
        JSONArray jSONArray10 = new JSONArray();
        JSONArray jSONArray11 = new JSONArray();
        int i = 0;
        while (true) {
            jSONArray = jSONArray;
            if (i < jSONArray.length()) {
                try {
                    string = JSONArrayProtectorUtils.getString(jSONArray, i);
                    String featureType = FeatureConfigInfo.getFeatureType(string);
                    featureType.getClass();
                    switch (featureType) {
                        case "NETWORK":
                            if (TypeNetworkFeaturesCollector.inst().mFeatureConfigInfo != null && TypeNetworkFeaturesCollector.inst().mFeatureConfigInfo.mRTFeaturesStr != null && TypeNetworkFeaturesCollector.inst().mFeatureConfigInfo.mRTFeaturesStr.contains(string)) {
                                jSONArray5.put(string);
                                break;
                            } else {
                                jSONArray4.put(string);
                                break;
                            }
                            break;
                        case "PLAY":
                            if (TypePlayFeaturesCollector.inst().mFeatureConfigInfo != null && TypePlayFeaturesCollector.inst().mFeatureConfigInfo.mRTFeaturesStr != null && TypePlayFeaturesCollector.inst().mFeatureConfigInfo.mRTFeaturesStr.contains(string)) {
                                jSONArray3.put(string);
                                break;
                            } else {
                                jSONArray2.put(string);
                                break;
                            }
                            break;
                        case "PUSH":
                            if (TypePushFeaturesCollector.inst().mFeatureConfigInfo != null && TypePushFeaturesCollector.inst().mFeatureConfigInfo.mRTFeaturesStr != null && TypePushFeaturesCollector.inst().mFeatureConfigInfo.mRTFeaturesStr.contains(string)) {
                                jSONArray11.put(string);
                                break;
                            } else {
                                jSONArray10.put(string);
                                break;
                            }
                        case "USER":
                        case "ANCHOR":
                            if (TypeUserProfileCollector.inst().mFeatureConfigInfo != null && TypeUserProfileCollector.inst().mFeatureConfigInfo.mRTFeaturesStr != null && TypeUserProfileCollector.inst().mFeatureConfigInfo.mRTFeaturesStr.contains(string)) {
                                jSONArray9.put(string);
                                break;
                            } else {
                                jSONArray8.put(string);
                                break;
                            }
                            break;
                        case "DEVICE":
                            if (TypeDeviceFeaturesCollector.inst().mFeatureConfigInfo != null && TypeDeviceFeaturesCollector.inst().mFeatureConfigInfo.mRTFeaturesStr != null && TypeDeviceFeaturesCollector.inst().mFeatureConfigInfo.mRTFeaturesStr.contains(string)) {
                                jSONArray7.put(string);
                                break;
                            } else {
                                jSONArray6.put(string);
                                break;
                            }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.str.featureCenter.FeatureFactory", "FeatureList2FeatureBundle", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                i++;
            } else {
                try {
                    jSONObject.put("PlayFeaturesBundle", jSONArray2).put("RTPlayFeaturesBundle", jSONArray3).put("NetworkFeaturesBundle", jSONArray4).put("RTNetworkFeaturesBundle", jSONArray5).put("DeviceFeaturesBundle", jSONArray6).put("RTDeviceFeaturesBundle", jSONArray7).put("UserFeaturesBundle", jSONArray8).put("RTUserFeaturesBundle", jSONArray9).put("PushFeaturesBundle", jSONArray10).put("RTPushFeaturesBundle", jSONArray11);
                    return jSONObject;
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.vid8.str.featureCenter.FeatureFactory", "FeatureList2FeatureBundle", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return jSONObject;
                }
            }
        }
    }

    public void setFeature(int i, JSONObject jSONObject) throws JSONException {
        switch (i) {
            case 60:
                if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableDeviceFeatureData == 1) {
                    TypeDeviceFeaturesCollector.inst().startFpsCollect(jSONObject);
                }
                TypePlayFeaturesCollector.inst().setEventCallBackInfo(i, jSONObject);
                break;
            case 61:
            case BaseNotice.CREATOR /* 62 */:
                TypePlayFeaturesCollector.inst().setEventCallBackInfo(i, jSONObject);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                TypePlayFeaturesCollector.inst().setEventCallBackInfo(i, jSONObject);
                if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableDeviceFeatureData == 1) {
                    TypeDeviceFeaturesCollector.inst().stopFpsCollect(jSONObject);
                    break;
                }
                break;
        }
    }

    public JSONObject featureFetch(JSONArray jSONArray, String str, String str2) {
        if (jSONArray != null && jSONArray.length() != 0) {
            return featureFetch(FeatureList2FeatureBundle(jSONArray), str, str2);
        }
        return null;
    }

    public static String getFeatures(String str, String str2, String str3) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        try {
            JSONObject jSONObjectFeatureFetch = inst().featureFetch(new JSONArray(str), str2, str3);
            if (jSONObjectFeatureFetch != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectFeatureFetch);
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.featureCenter.FeatureFactory", "getFeatures", "java/lang/Exception", ProfileManager.VERSION);
        }
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public JSONObject featureFetch(JSONObject jSONObject, String str, String str2) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONArray jSONArrayOptJSONArray3;
        JSONArray jSONArrayOptJSONArray4;
        JSONArray jSONArrayOptJSONArray5;
        JSONArray jSONArrayOptJSONArray6;
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject stringExtraInfo = getStringExtraInfo("TTNet_NQE_INFO");
        JSONObject intExtraInfo = getIntExtraInfo("USER-HumanActivityRecognition");
        if (jSONObject.has("PlayFeaturesBundle") && (jSONArrayOptJSONArray6 = jSONObject.optJSONArray("PlayFeaturesBundle")) != null && jSONArrayOptJSONArray6.length() != 0) {
            TypePlayFeaturesCollector.inst().fillInputFeatures(jSONObject2, jSONArrayOptJSONArray6, str, str2, stringExtraInfo);
        }
        if (jSONObject.has("RTPlayFeaturesBundle") && (jSONArrayOptJSONArray5 = jSONObject.optJSONArray("RTPlayFeaturesBundle")) != null && jSONArrayOptJSONArray5.length() != 0) {
            TypePlayFeaturesCollector.inst().fillInputRTFeatures(jSONObject2, jSONArrayOptJSONArray5, str, str2, stringExtraInfo);
        }
        if (jSONObject.has("NetworkFeaturesBundle") && (jSONArrayOptJSONArray4 = jSONObject.optJSONArray("NetworkFeaturesBundle")) != null && jSONArrayOptJSONArray4.length() != 0) {
            TypeNetworkFeaturesCollector.inst().fillInputFeatures(jSONObject2, jSONArrayOptJSONArray4, str, str2, stringExtraInfo);
        }
        if (jSONObject.has("DeviceFeaturesBundle") && (jSONArrayOptJSONArray3 = jSONObject.optJSONArray("DeviceFeaturesBundle")) != null && jSONArrayOptJSONArray3.length() != 0) {
            TypeDeviceFeaturesCollector.inst().fillInputFeatures(jSONObject2, jSONArrayOptJSONArray3, str, str2, stringExtraInfo);
        }
        if (jSONObject.has("UserFeaturesBundle") && (jSONArrayOptJSONArray2 = jSONObject.optJSONArray("UserFeaturesBundle")) != null && jSONArrayOptJSONArray2.length() != 0) {
            TypeUserProfileCollector.inst().fillInputFeatures(jSONObject2, jSONArrayOptJSONArray2, str, str2, intExtraInfo);
        }
        if (jSONObject.has("PushFeaturesBundle") && (jSONArrayOptJSONArray = jSONObject.optJSONArray("PushFeaturesBundle")) != null && jSONArrayOptJSONArray.length() != 0) {
            TypePushFeaturesCollector.inst().fillInputFeatures(jSONObject2, jSONArrayOptJSONArray, str, str2, stringExtraInfo);
        }
        return jSONObject2;
    }
}
