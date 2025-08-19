package com.ss.videoarch.strategy.strategy.nodeOptimizer;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.log.strategyMonitor.BaseStrategyMonitor;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class NodeOptimizePreDnsMonitorLog extends BaseStrategyMonitor {
    public long mPreDnsCost;
    public int mEnableTopN = -1;
    public Set<String> mPreDnsHostSet = new HashSet();

    public NodeOptimizePreDnsMonitorLog() {
        this.mServiceName = "live_stream_strategy_node_optimize";
    }

    @Override // com.ss.videoarch.strategy.log.strategyMonitor.BaseStrategyMonitor
    public JSONObject createCategory() {
        try {
            return new JSONObject().put("enable_topn", this.mEnableTopN).put("pre_dns_host", this.mPreDnsHostSet);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.nodeOptimizer.NodeOptimizePreDnsMonitorLog", "createCategory", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.ss.videoarch.strategy.log.strategyMonitor.BaseStrategyMonitor
    public JSONObject createMetric() {
        try {
            return new JSONObject().put("pre_dns_cost", this.mPreDnsCost);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.nodeOptimizer.NodeOptimizePreDnsMonitorLog", "createMetric", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
