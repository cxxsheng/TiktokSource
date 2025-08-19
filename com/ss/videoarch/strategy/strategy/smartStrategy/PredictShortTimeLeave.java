package com.ss.videoarch.strategy.strategy.smartStrategy;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.dataCenter.config.model.StrategyConfigInfo;
import com.ss.videoarch.strategy.dataCenter.strategyData.StrategySQLMonitorLog;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PredictShortTimeLeave extends BaseSmartStrategy {
    public static volatile PredictShortTimeLeave sInstance;
    public StrategySQLMonitorLog mPredictLeaveMonitor;

    @Override // com.ss.videoarch.strategy.strategy.smartStrategy.BaseSmartStrategy
    public JSONObject runLocalStrategy(JSONObject jSONObject) {
        return null;
    }

    public static PredictShortTimeLeave inst() {
        if (sInstance == null) {
            synchronized (PredictShortTimeLeave.class) {
                if (sInstance == null) {
                    sInstance = new PredictShortTimeLeave();
                }
            }
        }
        return sInstance;
    }

    public PredictShortTimeLeave() {
        this.mStrategyName = "live_stream_strategy_short_time_leave_predict";
        this.mProjectKey = "2";
        StrategyConfigInfo strategyConfigInfo = this.mStrategyConfigInfo;
        if (strategyConfigInfo != null) {
            strategyConfigInfo.mStrategyName = "live_stream_strategy_short_time_leave_predict";
            strategyConfigInfo.mDefaultInputFeatureList = new JSONArray().put("USER-FeaturesBundle").put("PLAY-HistoryDuration");
        }
    }

    public void saveData(long j) {
        JSONObject jSONObjectPut;
        if (getEnableStrategy(this.mStrategyName, 0) == 1 && j != -1) {
            try {
                jSONObjectPut = new JSONObject().put("result", j);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.PredictShortTimeLeave", "sad", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                jSONObjectPut = null;
            }
            uploadGroundTruth(jSONObjectPut);
        }
    }
}
