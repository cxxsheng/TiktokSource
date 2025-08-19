package com.ss.videoarch.strategy.strategy.smartStrategy;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.dataCenter.config.model.StrategyConfigInfo;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class GetRetryBufferStrategy extends BaseSmartStrategy {
    public static volatile GetRetryBufferStrategy sInstance;
    public int mAdaptiveBufferingEndThresholdStrategy = -1;

    public static GetRetryBufferStrategy inst() {
        if (sInstance == null) {
            synchronized (GetRetryBufferStrategy.class) {
                if (sInstance == null) {
                    sInstance = new GetRetryBufferStrategy();
                }
            }
        }
        return sInstance;
    }

    public GetRetryBufferStrategy() {
        this.mStrategyName = "live_stream_strategy_retry_buffer";
        StrategyConfigInfo strategyConfigInfo = this.mStrategyConfigInfo;
        if (strategyConfigInfo != null) {
            strategyConfigInfo.mStrategyName = "live_stream_strategy_retry_buffer";
            strategyConfigInfo.mDefaultInputFeatureList = new JSONArray().put("PLAY-DownloadSpeed").put("USER-OverallScore").put("NETWORK-NetworkLevel").put("PLAY-StallTime").put("PLAY-BufferDataSeconds").put("PLAY-DoubleBufferDataSeconds");
        }
        this.mProjectKey = "2";
    }

    @Override // com.ss.videoarch.strategy.strategy.smartStrategy.BaseSmartStrategy
    public JSONObject runLocalStrategy(JSONObject jSONObject) throws JSONException {
        StrategyConfigInfo strategyConfigInfo;
        double dLog;
        int iOptInt;
        int iOptInt2;
        double dOptDouble;
        if (jSONObject != null && (strategyConfigInfo = this.mStrategyConfigInfo) != null) {
            this.mAdaptiveBufferingEndThresholdStrategy = 1;
            JSONObject jSONObject2 = strategyConfigInfo.mInputSettingsParam;
            if (jSONObject2 != null) {
                this.mAdaptiveBufferingEndThresholdStrategy = jSONObject2.optInt("AdaptiveBufferingEndThresholdStrategy", 1);
            }
            if (jSONObject.has("PLAY-BufferDataSeconds")) {
                dLog = jSONObject.optInt("PLAY-BufferDataSeconds");
            } else {
                dLog = 200.0d;
            }
            int i = this.mAdaptiveBufferingEndThresholdStrategy;
            long jOptInt = -1;
            if (i == 1) {
                if (jSONObject.has("NETWORK-NetworkLevel")) {
                    iOptInt2 = jSONObject.optInt("NETWORK-NetworkLevel");
                } else {
                    iOptInt2 = -1;
                }
                if (jSONObject.has("USER-OverallScore")) {
                    dOptDouble = jSONObject.optDouble("USER-OverallScore");
                } else {
                    dOptDouble = -1.0d;
                }
                if (jSONObject.has("PLAY-DownloadSpeed")) {
                    jOptInt = jSONObject.optInt("PLAY-DownloadSpeed");
                }
                if (iOptInt2 > 0 && jOptInt > 0 && dOptDouble > 0.0d) {
                    double d = iOptInt2;
                    double d2 = jOptInt;
                    dLog = ((((((Math.log(d) * 18.06d) + 1148.3d) + (Math.log(0.001d * d2) * 81.67d)) - (Math.log(dOptDouble) * 234.83d)) + ((27.7d * d) / d2)) + ((193.1d * dOptDouble) / d2)) - ((d * 117.43d) / dOptDouble);
                }
            } else if (i == 2) {
                if (jSONObject.has("PLAY-DoubleBufferDataSeconds")) {
                    iOptInt = jSONObject.optInt("PLAY-DoubleBufferDataSeconds");
                    dLog = iOptInt;
                }
            } else if (i == 3) {
                if (jSONObject.has("PLAY-StallTime")) {
                    jOptInt = jSONObject.optInt("PLAY-StallTime");
                }
                if (jOptInt > 0) {
                    iOptInt = (int) jOptInt;
                    dLog = iOptInt;
                }
            }
            double dMin = Math.min(Math.max(dLog, 100.0d), 1500.0d);
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("RetryBufferSize", dMin);
                return jSONObject3;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.sma11.GetRetryBufferStrategy", "runLocalStrategy", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return jSONObject3;
            }
        }
        return null;
    }
}
