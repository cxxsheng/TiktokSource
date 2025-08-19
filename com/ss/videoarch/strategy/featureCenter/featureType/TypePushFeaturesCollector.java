package com.ss.videoarch.strategy.featureCenter.featureType;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.dataCenter.config.model.FeatureConfigInfo;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TypePushFeaturesCollector extends BaseTypeFeaturesCollector {
    public static volatile TypePushFeaturesCollector sInstance;
    public JSONObject mCurCallerInfo;

    public TypePushFeaturesCollector() {
        this.mTypeKey = "TypePushFeature";
        FeatureConfigInfo featureConfigInfo = this.mFeatureConfigInfo;
        if (featureConfigInfo != null) {
            featureConfigInfo.mFeatureTypeName = "TypePushFeature";
        }
    }

    public static TypePushFeaturesCollector inst() {
        if (sInstance == null) {
            synchronized (TypePushFeaturesCollector.class) {
                if (sInstance == null) {
                    sInstance = new TypePushFeaturesCollector();
                }
            }
        }
        return sInstance;
    }

    public void setCurCallerInfo(JSONObject jSONObject) {
        this.mCurCallerInfo = jSONObject;
    }

    public <T> T getCallerInfo(String str, T t2) {
        if (this.mCurCallerInfo != null) {
            str.getClass();
            if (!str.equals("stream_session_vv_id")) {
                if (str.equals("neptuneName")) {
                    if (t2.getClass() == String.class && this.mCurCallerInfo.has("neptuneName")) {
                        return (T) this.mCurCallerInfo.optString("neptuneName");
                    }
                    if (t2.getClass() == String.class) {
                        return (T) this.mCurCallerInfo.optString("stream_session_vv_id");
                    }
                }
            } else if (t2.getClass() == String.class && this.mCurCallerInfo.has("stream_session_vv_id")) {
                return (T) this.mCurCallerInfo.optString("stream_session_vv_id");
            }
        }
        return t2;
    }

    @Override // com.ss.videoarch.strategy.featureCenter.featureType.BaseTypeFeaturesCollector
    public JSONObject fillInputFeatures(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, JSONObject jSONObject2) throws JSONException {
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            try {
                if (strOptString.hashCode() == 927307017 && strOptString.equals("PUSH-neptuneName")) {
                    JSONObject jSONObject3 = this.mCurCallerInfo;
                    if (jSONObject3 != null && jSONObject3.has("neptuneName")) {
                        jSONObject.put(strOptString, this.mCurCallerInfo.optJSONObject("neptuneName"));
                    } else {
                        jSONObject.put(strOptString, (Object) null);
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.featureCenter.featureType.TypePushFeaturesCollector", "fillInputFeatures", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }
}
