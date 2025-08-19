package com.ss.videoarch.strategy.log.strategyMonitor;

import com.ss.videoarch.strategy.NativeObject;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.log.StrategyCenterLogger;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class BaseStrategyMonitor extends NativeObject {
    public static String MONITOR_QUERY_OPERATE = "Query";
    public static String MONITOR_UPDATE_OPERATE = "Update";
    public JSONObject mCategoryLog;
    public JSONObject mLogExtrLog;
    public JSONObject mMetricLog;
    public String mServiceName;

    public JSONObject createCategory() {
        return null;
    }

    public JSONObject createLogExtrLog() {
        return null;
    }

    public JSONObject createMetric() {
        return null;
    }

    public int strategyCode() {
        return -1;
    }

    public void uploadMonitorLog() {
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUploadStrategyMonitorLog != 1) {
            return;
        }
        this.mCategoryLog = createCategory();
        this.mMetricLog = createMetric();
        if (this.mServiceName != null && LSSettings.inst().mEnableReduceReport != 1) {
            StrategyCenterLogger.reportMonitorLog(this.mServiceName, this.mCategoryLog, this.mMetricLog, this.mLogExtrLog);
        }
    }
}
