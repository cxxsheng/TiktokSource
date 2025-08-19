package com.ss.videoarch.strategy.dataCenter.strategyData;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.log.strategyMonitor.BaseStrategyMonitor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class StrategySQLMonitorLog extends BaseStrategyMonitor {
    public static volatile StrategySQLMonitorLog sInstance;
    public int mIndex;
    public int mIsCache;
    public String mTableName = "none";
    public String mOperateName = "none";
    public String mOperateInfo = "none";
    public String mExtraInfo = "none";
    public long mOperateCost = -1;
    public long mIsSuccess = -1;

    public StrategySQLMonitorLog() {
        this.mServiceName = "live_stream_strategy_sqlite_data_monitor";
    }

    @Override // com.ss.videoarch.strategy.log.strategyMonitor.BaseStrategyMonitor
    public JSONObject createMetric() {
        try {
            return new JSONObject().put("operate_cost", this.mOperateCost);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.strategyData.StrategySQLMonitorLog", "createMetric", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.videoarch.strategy.log.strategyMonitor.BaseStrategyMonitor
    public JSONObject createCategory() {
        try {
            return new JSONObject().put("table_name", this.mTableName).put("operate", this.mOperateName).put("operate_info", this.mOperateInfo).put("index", this.mIndex).put("is_success", this.mIsSuccess).put("extra_info", this.mExtraInfo);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.strategyData.StrategySQLMonitorLog", "createCategory", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public void updateMonitorLogInfo(String str, String str2, String str3, long j, long j2, String str4) {
        this.mTableName = str;
        this.mOperateName = str2;
        this.mOperateInfo = str3;
        this.mIndex++;
        this.mIsSuccess = j;
        this.mOperateCost = System.currentTimeMillis() - j2;
        this.mExtraInfo = str4;
    }
}
