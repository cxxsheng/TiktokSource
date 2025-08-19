package com.ss.videoarch.strategy.strategy.smartStrategy;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.dataCenter.config.model.StrategyConfigInfo;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class SmoothSwitchStrategy extends BaseSmartStrategy {
    public static volatile SmoothSwitchStrategy sInstance;

    public static SmoothSwitchStrategy inst() {
        if (sInstance == null) {
            synchronized (SmoothSwitchStrategy.class) {
                if (sInstance == null) {
                    sInstance = new SmoothSwitchStrategy();
                }
            }
        }
        return sInstance;
    }

    public SmoothSwitchStrategy() {
        this.mStrategyName = "live_stream_strategy_smooth_switch_probe_bitrate";
        this.mProjectKey = "2";
        StrategyConfigInfo strategyConfigInfo = this.mStrategyConfigInfo;
        if (strategyConfigInfo != null) {
            strategyConfigInfo.mStrategyName = "live_stream_strategy_smooth_switch_probe_bitrate";
            strategyConfigInfo.mDefaultInputFeatureList = new JSONArray().put("NETWORK-NetworkLevel").put("PLAY-BitrateList");
        }
    }

    @Override // com.ss.videoarch.strategy.strategy.smartStrategy.BaseSmartStrategy
    public JSONObject runSmartStrategy(JSONObject jSONObject) {
        return super.runSmartStrategy(jSONObject);
    }

    @Override // com.ss.videoarch.strategy.strategy.smartStrategy.BaseSmartStrategy
    public JSONObject runLocalStrategy(JSONObject jSONObject) throws JSONException {
        StrategyConfigInfo strategyConfigInfo;
        boolean z;
        if (jSONObject != null && (strategyConfigInfo = this.mStrategyConfigInfo) != null && strategyConfigInfo.mInputSettingsParam != null) {
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("PLAY-BitrateList");
            JSONObject jSONObjectOptJSONObject2 = this.mStrategyConfigInfo.mInputSettingsParam.optJSONObject("NetLevel-Map");
            int iOptInt = jSONObject.optInt("NETWORK-NetworkLevel", 0);
            boolean z2 = true;
            if (jSONObjectOptJSONObject == null) {
                z = true;
            } else {
                z = false;
            }
            if (jSONObjectOptJSONObject2 != null) {
                z2 = false;
            }
            if (z2 | z) {
                return jSONObject2;
            }
            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
            int iOptInt2 = -1;
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null) {
                        int i = 0;
                        while (true) {
                            if (i < jSONArrayOptJSONArray.length()) {
                                if (jSONArrayOptJSONArray.get(i).equals(Integer.valueOf(iOptInt)) && jSONObjectOptJSONObject.has(next)) {
                                    iOptInt2 = jSONObjectOptJSONObject.optInt(next);
                                    break;
                                }
                                i++;
                            } else {
                                break;
                            }
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.SmoothSwitchStrategy", "runLocalStrategy", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return jSONObject2;
                }
            }
            jSONObject2.put("smooth_switch_probe_bitrate", iOptInt2);
            return jSONObject2;
        }
        return null;
    }
}
