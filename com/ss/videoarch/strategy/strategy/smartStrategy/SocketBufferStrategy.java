package com.ss.videoarch.strategy.strategy.smartStrategy;

import com.ss.videoarch.strategy.dataCenter.config.model.StrategyConfigInfo;
import com.ss.videoarch.strategy.dataCenter.strategyData.StrategySQLMonitorLog;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class SocketBufferStrategy extends BaseSmartStrategy {
    public static volatile SocketBufferStrategy sInstance;
    public StrategySQLMonitorLog mSocketBufferStrategyMonitor;

    public SocketBufferStrategy() {
        this.mStrategyName = "live_stream_strategy_socket_buffer";
        StrategyConfigInfo strategyConfigInfo = this.mStrategyConfigInfo;
        if (strategyConfigInfo != null) {
            strategyConfigInfo.mStrategyName = "live_stream_strategy_socket_buffer";
        }
        this.mProjectKey = "2";
        this.mSocketBufferStrategyMonitor = new StrategySQLMonitorLog();
    }

    public static SocketBufferStrategy inst() {
        if (sInstance == null) {
            synchronized (SocketBufferStrategy.class) {
                if (sInstance == null) {
                    sInstance = new SocketBufferStrategy();
                }
            }
        }
        return sInstance;
    }

    @Override // com.ss.videoarch.strategy.strategy.smartStrategy.BaseSmartStrategy
    public JSONObject runLocalStrategy(JSONObject jSONObject) {
        StrategyConfigInfo strategyConfigInfo;
        if (jSONObject != null && (strategyConfigInfo = this.mStrategyConfigInfo) != null && strategyConfigInfo.mInputSettingsParam != null) {
            JSONObject jSONObject2 = new JSONObject();
            int iOptInt = jSONObject.optInt("NETWORK-NetworkLevel", 0);
            if (this.mStrategyConfigInfo.mInputSettingsParam.has(String.valueOf(iOptInt))) {
                return this.mStrategyConfigInfo.mInputSettingsParam.optJSONObject(String.valueOf(iOptInt));
            }
            return jSONObject2;
        }
        return null;
    }
}
