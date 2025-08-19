package com.ss.videoarch.strategy.strategy.smartStrategy;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.dataCenter.config.model.StrategyConfigInfo;
import com.ss.videoarch.strategy.dataCenter.strategyData.ConfigTableOperate;
import com.ss.videoarch.strategy.dataCenter.strategyData.StrategySQLMonitorLog;
import com.ss.videoarch.strategy.dataCenter.strategyData.model.ConfigCacheInfo;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PredictFirstPlayTime extends BaseSmartStrategy {
    public static volatile PredictFirstPlayTime sInstance;
    public boolean mIsFirst = true;
    public StrategySQLMonitorLog mPredictStartMonitor;

    public static PredictFirstPlayTime inst() {
        if (sInstance == null) {
            synchronized (PredictFirstPlayTime.class) {
                if (sInstance == null) {
                    sInstance = new PredictFirstPlayTime();
                }
            }
        }
        return sInstance;
    }

    public PredictFirstPlayTime() {
        this.mStrategyName = "live_stream_strategy_first_play_time_predict";
        this.mProjectKey = "2";
        StrategyConfigInfo strategyConfigInfo = this.mStrategyConfigInfo;
        if (strategyConfigInfo != null) {
            strategyConfigInfo.mStrategyName = "live_stream_strategy_first_play_time_predict";
            strategyConfigInfo.mDefaultInputFeatureList = new JSONArray().put("PLAY-FirstStartTime").put("PLAY-FirstStartTimeStamp").put("USER-FeaturesBundle").put("NETWORK-NetworkLevel").put("DEVICE-Battery");
        }
    }

    @Override // com.ss.videoarch.strategy.strategy.smartStrategy.BaseSmartStrategy
    public JSONObject runLocalStrategy(JSONObject jSONObject) {
        JSONObject jSONObject2 = this.mStrategyResult;
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        JSONObject jSONObject3 = new JSONObject();
        new StringBuilder();
        ConfigCacheInfo settingsConfigFromDB = ConfigTableOperate.getSettingsConfigFromDB(O.C(inst().mStrategyName, "_data"));
        if (settingsConfigFromDB != null) {
            try {
                return new JSONObject(settingsConfigFromDB.mExpandValue);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.PredictFirstPlayTime", "runLocalStrategy", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return jSONObject3;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void saveDataToDB(long r14) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.videoarch.strategy.strategy.smartStrategy.PredictFirstPlayTime.saveDataToDB(long):void");
    }
}
