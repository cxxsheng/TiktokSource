package com.ss.videoarch.strategy.strategy.smartStrategy;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.dataCenter.config.model.StrategyConfigInfo;
import com.ss.videoarch.strategy.dataCenter.strategyData.StrategySQLMonitorLog;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class NetConnectionTypeStrategy extends BaseSmartStrategy {
    public static volatile NetConnectionTypeStrategy sInstance;
    public StrategySQLMonitorLog mNetConnectionTypeMonitor;
    public JSONObject mNetEffectiveConnectionTypeStrategy;

    public NetConnectionTypeStrategy() {
        this.mStrategyName = "live_stream_strategy_net_connect_type";
        this.mProjectKey = "2";
        StrategyConfigInfo strategyConfigInfo = this.mStrategyConfigInfo;
        if (strategyConfigInfo != null) {
            strategyConfigInfo.mStrategyName = "live_stream_strategy_net_connect_type";
            strategyConfigInfo.mDefaultInputFeatureList = new JSONArray().put("NETWORK-NetworkLevel");
        }
    }

    public static NetConnectionTypeStrategy inst() {
        if (sInstance == null) {
            synchronized (NetConnectionTypeStrategy.class) {
                if (sInstance == null) {
                    sInstance = new NetConnectionTypeStrategy();
                }
            }
        }
        return sInstance;
    }

    @Override // com.ss.videoarch.strategy.strategy.smartStrategy.BaseSmartStrategy
    public JSONObject runLocalStrategy(JSONObject jSONObject) {
        JSONObject jSONObject2 = null;
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject3 = this.mStrategyConfigInfo.mInputSettingsParam;
        if (jSONObject3 != null) {
            this.mNetEffectiveConnectionTypeStrategy = jSONObject3.optJSONObject("netEffectiveConnectionTypeStrategy");
        }
        int iOptInt = jSONObject.optInt("NETWORK-NetworkLevel");
        if (iOptInt == 1) {
            iOptInt = 7;
        }
        JSONObject jSONObject4 = this.mNetEffectiveConnectionTypeStrategy;
        if (jSONObject4 != null && jSONObject4.has(String.valueOf(iOptInt))) {
            try {
                jSONObject2 = JSONObjectProtectorUtils.getJSONObject(this.mNetEffectiveConnectionTypeStrategy, String.valueOf(iOptInt));
                return jSONObject2;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.NetConnectionTypeStrategy", "runLocalStrategy", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject2;
    }
}
