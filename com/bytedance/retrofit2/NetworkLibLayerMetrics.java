package com.bytedance.retrofit2;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class NetworkLibLayerMetrics {
    public EventTimestamp eventTs = new EventTimestamp();
    public BizSpan bizSpan = new BizSpan();
    public ImportantInnerSpan innerSpan = new ImportantInnerSpan();
    public ImportantKernelSpan kernelSpan = new ImportantKernelSpan();
    public Misc misc = new Misc();
    public String networkKernelRawRequestLog = "";

    public static class BizSpan {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public long bizCallbackStart = -1;
        public long bodyEncrypt = -1;
        public long onTryInit = -1;
        public long tryInitCookieManager = -1;
        public long bdTuringDuration = -1;
        public long accountRetryDuration = -1;
        public long rotationRetryAccumulatedDuration = -1;
        public long waitReadResponseBody = -1;
        public long readResponseBodyInterval = -1;
        public long inputStreamProcessDuration = -1;

        public void recordCallbackStart() {
            this.bizCallbackStart = System.nanoTime();
        }

        public long computeDurationNs() {
            long jNanoTime = System.nanoTime() - this.bizCallbackStart;
            this.bizCallbackStart = -1L;
            return jNanoTime;
        }

        public BizSpan deepCopy() {
            BizSpan bizSpan = new BizSpan();
            bizSpan.bizCallbackStart = this.bizCallbackStart;
            bizSpan.bodyEncrypt = this.bodyEncrypt;
            bizSpan.onTryInit = this.onTryInit;
            bizSpan.tryInitCookieManager = this.tryInitCookieManager;
            bizSpan.bdTuringDuration = this.bdTuringDuration;
            bizSpan.accountRetryDuration = this.accountRetryDuration;
            bizSpan.rotationRetryAccumulatedDuration = this.rotationRetryAccumulatedDuration;
            bizSpan.waitReadResponseBody = this.waitReadResponseBody;
            bizSpan.readResponseBodyInterval = this.readResponseBodyInterval;
            bizSpan.inputStreamProcessDuration = this.inputStreamProcessDuration;
            return bizSpan;
        }

        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bdy_encrypt", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.bodyEncrypt)));
            jSONObject.put("on_try_init", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.onTryInit)));
            jSONObject.put("init_cookie", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.tryInitCookieManager)));
            jSONObject.put("bd_turing", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.bdTuringDuration)));
            jSONObject.put("acnt_rty", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.accountRetryDuration)));
            jSONObject.put("rot_rty", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.rotationRetryAccumulatedDuration)));
            jSONObject.put("wait_rd_rsp_bdy", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.waitReadResponseBody)));
            jSONObject.put("rd_rsp_bdy_intvl", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.readResponseBodyInterval)));
            jSONObject.put("input_stream_prc", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.inputStreamProcessDuration)));
            return jSONObject;
        }
    }

    public static class Misc {
        public boolean isConcurrentRequest;
        public Object requestExtraInfo;
        public JSONObject rotationHostRetryInfo;
        public int requestCookieSourceType = -1;
        public long responseBodyReadTimes = -1;

        public JSONObject toJson() {
            return new JSONObject();
        }

        public Misc deepCopy() {
            Misc misc = new Misc();
            misc.isConcurrentRequest = this.isConcurrentRequest;
            misc.requestCookieSourceType = this.requestCookieSourceType;
            misc.responseBodyReadTimes = this.responseBodyReadTimes;
            misc.requestExtraInfo = this.requestExtraInfo;
            try {
                if (this.rotationHostRetryInfo != null) {
                    misc.rotationHostRetryInfo = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.rotationHostRetryInfo));
                    return misc;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.NetworkLibLayerMetrics$Misc", "deecop", "org/json/JSONException", ProfileManager.VERSION);
            }
            return misc;
        }
    }

    public static class ImportantInnerSpan {
        public Deque<Long> innerSpanStart = new ArrayDeque();
        public long queryFilter = -1;
        public long constructConnection = -1;
        public long configureConnection = -1;
        public long executeConnection = -1;
        public long constructConfigureAndRetryConnection = -1;
        public long processResponseBody = -1;
        public long postProcessBody = -1;
        public long readResponseBody = -1;

        public void recordInnerSpanStart() {
            this.innerSpanStart.push(Long.valueOf(System.nanoTime()));
        }

        public long computeDurationNs() {
            try {
                return System.nanoTime() - this.innerSpanStart.pop().longValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.NetworkLibLayerMetrics$ImportantInnerSpan", "computeDurationNs", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return -1L;
            }
        }

        public ImportantInnerSpan deepCopy() {
            ImportantInnerSpan importantInnerSpan = new ImportantInnerSpan();
            importantInnerSpan.queryFilter = this.queryFilter;
            importantInnerSpan.constructConnection = this.constructConnection;
            importantInnerSpan.configureConnection = this.configureConnection;
            importantInnerSpan.executeConnection = this.executeConnection;
            importantInnerSpan.constructConfigureAndRetryConnection = this.constructConfigureAndRetryConnection;
            importantInnerSpan.processResponseBody = this.processResponseBody;
            importantInnerSpan.postProcessBody = this.postProcessBody;
            importantInnerSpan.readResponseBody = this.readResponseBody;
            if (!this.innerSpanStart.isEmpty()) {
                importantInnerSpan.innerSpanStart = new ArrayDeque();
                Iterator<Long> it = this.innerSpanStart.iterator();
                while (it.hasNext()) {
                    importantInnerSpan.innerSpanStart.push(it.next());
                }
            }
            return importantInnerSpan;
        }

        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("qry_flt", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.queryFilter)));
            jSONObject.put("last_cons_conn", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.constructConnection)));
            jSONObject.put("last_conf_conn", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.configureConnection)));
            jSONObject.put("last_exe_conn", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.executeConnection)));
            jSONObject.put("cons_conf_n_rty_conn", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.constructConfigureAndRetryConnection)));
            jSONObject.put("prc_rsp_bdy", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.processResponseBody)));
            jSONObject.put("post_prc_rsp_bdy", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.postProcessBody)));
            jSONObject.put("total_rd_rsp_bdy", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.readResponseBody)));
            return jSONObject;
        }
    }

    public static class ImportantKernelSpan {
        public long dns = -1;
        public long tcpConnect = -1;
        public long tls = -1;
        public long send = -1;
        public long push = -1;
        public long ttfb = -1;
        public long receiveBody = -1;
        public long total = -1;
        public long upperAddCookieDurationUs = -1;
        public long upperSaveCookieDurationUs = -1;

        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("add_cookie", String.valueOf(this.upperAddCookieDurationUs));
            jSONObject.put("save_cookie", String.valueOf(this.upperSaveCookieDurationUs));
            return jSONObject;
        }

        public ImportantKernelSpan deepCopy() {
            ImportantKernelSpan importantKernelSpan = new ImportantKernelSpan();
            importantKernelSpan.dns = this.dns;
            importantKernelSpan.tcpConnect = this.tcpConnect;
            importantKernelSpan.tls = this.tls;
            importantKernelSpan.send = this.send;
            importantKernelSpan.push = this.push;
            importantKernelSpan.ttfb = this.ttfb;
            importantKernelSpan.receiveBody = this.receiveBody;
            importantKernelSpan.total = this.total;
            importantKernelSpan.upperAddCookieDurationUs = this.upperAddCookieDurationUs;
            importantKernelSpan.upperSaveCookieDurationUs = this.upperSaveCookieDurationUs;
            return importantKernelSpan;
        }
    }

    public static class EventTimestamp {
        public long prepareConnectionStart = -1;
        public long prepareConnectionEnd = -1;
        public long executeConnectionStart = -1;
        public long executeConnectionEnd = -1;
        public long processResponseBodyStart = -1;
        public long processResponseBodyEnd = -1;
        public long firstReadResponseBodyStart = -1;
        public long latestReadResponseBodyEnd = -1;

        public EventTimestamp deepCopy() {
            EventTimestamp eventTimestamp = new EventTimestamp();
            eventTimestamp.prepareConnectionStart = this.prepareConnectionStart;
            eventTimestamp.prepareConnectionEnd = this.prepareConnectionEnd;
            eventTimestamp.executeConnectionStart = this.executeConnectionStart;
            eventTimestamp.executeConnectionEnd = this.executeConnectionEnd;
            eventTimestamp.processResponseBodyStart = this.processResponseBodyStart;
            eventTimestamp.processResponseBodyEnd = this.processResponseBodyEnd;
            eventTimestamp.firstReadResponseBodyStart = this.firstReadResponseBodyStart;
            eventTimestamp.latestReadResponseBodyEnd = this.latestReadResponseBodyEnd;
            return eventTimestamp;
        }

        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("prp_conn_s", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.prepareConnectionStart)));
            jSONObject.put("prp_conn_e", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.prepareConnectionEnd)));
            jSONObject.put("exe_conn_s", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.executeConnectionStart)));
            jSONObject.put("exe_conn_e", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.executeConnectionEnd)));
            jSONObject.put("prc_rsp_bdy_s", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.processResponseBodyStart)));
            jSONObject.put("prc_rsp_bdy_e", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.processResponseBodyEnd)));
            jSONObject.put("frs_rd_rsp_bdy_s", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.firstReadResponseBodyStart)));
            jSONObject.put("lst_rd_rsp_bdy_e", String.valueOf(TTMetricsUtil.nanoSecondsToMicroSeconds(this.latestReadResponseBodyEnd)));
            return jSONObject;
        }
    }

    public NetworkLibLayerMetrics deepCopy() {
        NetworkLibLayerMetrics networkLibLayerMetrics = new NetworkLibLayerMetrics();
        networkLibLayerMetrics.eventTs = this.eventTs.deepCopy();
        networkLibLayerMetrics.bizSpan = this.bizSpan.deepCopy();
        networkLibLayerMetrics.innerSpan = this.innerSpan.deepCopy();
        networkLibLayerMetrics.kernelSpan = this.kernelSpan.deepCopy();
        networkLibLayerMetrics.misc = this.misc.deepCopy();
        networkLibLayerMetrics.networkKernelRawRequestLog = this.networkKernelRawRequestLog;
        return networkLibLayerMetrics;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_ts", this.eventTs.toJson());
        jSONObject.put("biz_span", this.bizSpan.toJson());
        jSONObject.put("inner_span", this.innerSpan.toJson());
        jSONObject.put("misc", this.misc.toJson());
        return jSONObject;
    }
}
