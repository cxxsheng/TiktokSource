package com.bytedance.frameworks.baselib.network.http;

import X.C20318214Vl;
import X.InterfaceC20147713lg;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.LegacyLogRecorder;
import com.bytedance.retrofit2.RetrofitLayerMetrics;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class BaseHttpRequestInfo<T extends BaseRequestContext> implements LegacyLogRecorder {
    public static volatile InterfaceC20147713lg sCreate = new InterfaceC20147713lg() { // from class: X.13li
        @Override // X.InterfaceC20147713lg
        public final BaseHttpRequestInfo create() {
            return new BaseHttpRequestInfo();
        }
    };
    public long appLevelRequestStart;
    public long beforeAllInterceptors;
    public boolean bypassApiReport;
    public long completeReadResponse;
    public long connectTime;
    public long dnsTime;
    public boolean hasSampled;
    public boolean isSocketReused;
    public long nativeRequestStartTime;
    public long pushTime;
    public long receiveTime;
    public long receivedByteCount;
    public String remoteIp;
    public T reqContext;
    public long requestEnd;
    public String requestHeaders;
    public long requestRetryStart;
    public long responseBack;
    public long responseBodyByteCount;
    public String responseHeaders;
    public long retryAttempts;
    public String retryByHeaderFilterKey;
    public C20318214Vl rotationHostPathRetryHandler;
    public long sendTime;
    public long sentByteCount;
    public long sslTime;
    public long totalTime;
    public long ttfbMs;
    public URL url;
    public boolean useCronetInputStreamWithTTBuffer;
    public int customInputStreamSize = -1;
    public RetrofitMetrics metrics = new RetrofitMetrics(this);
    public long requestStart = System.currentTimeMillis();
    public long nativePostTaskStartTime = -1;
    public long nativeWaitContext = -1;
    public long requestStartAppResumeState = -1;
    public long requestEndAppResumeState = -1;
    public int recycleCount = -1;
    public boolean fromCache = false;
    public int httpClientType = -1;
    public int fallbackReason = -1;
    public String fallbackMessage = "";
    public String requestLog = "";
    public JSONObject extraInfo = new JSONObject();
    public boolean downloadFile = false;
    public String contentType = "";
    public String traceCode = "";
    public boolean executeTuringCallback = false;
    public boolean bdTuringRetry = false;
    public long turingCallbackDuration = -1;
    public boolean accountRetry = false;
    public long retryForAccountCallbackDuration = -1;
    public boolean rotationHostRetry = false;
    public boolean useDeprecatedApi = false;
    public boolean reported = false;

    public static BaseHttpRequestInfo createHttpRequestInfo() {
        return sCreate.create();
    }

    public long getRequestDurationMs() {
        return this.metrics.retrofit.getRequestDurationMs();
    }

    @Override // com.bytedance.retrofit2.LegacyLogRecorder
    public void setAccountRetryCallbackDuration(long j) {
        this.retryForAccountCallbackDuration = j;
    }

    @Override // com.bytedance.retrofit2.LegacyLogRecorder
    public void setBdTuringCallbackDuration(long j) {
        this.turingCallbackDuration = j;
    }

    @Override // com.bytedance.retrofit2.LegacyLogRecorder
    public void setKernelDns(long j) {
        this.dnsTime = j;
    }

    @Override // com.bytedance.retrofit2.LegacyLogRecorder
    public void setKernelPush(long j) {
        this.pushTime = j;
    }

    @Override // com.bytedance.retrofit2.LegacyLogRecorder
    public void setKernelReceiveBody(long j) {
        this.receiveTime = j;
    }

    @Override // com.bytedance.retrofit2.LegacyLogRecorder
    public void setKernelSend(long j) {
        this.sendTime = j;
    }

    @Override // com.bytedance.retrofit2.LegacyLogRecorder
    public void setKernelTCPConnect(long j) {
        this.connectTime = j;
    }

    @Override // com.bytedance.retrofit2.LegacyLogRecorder
    public void setKernelTTFB(long j) {
        this.ttfbMs = j;
    }

    @Override // com.bytedance.retrofit2.LegacyLogRecorder
    public void setKernelTls(long j) {
        this.sslTime = j;
    }

    @Override // com.bytedance.retrofit2.LegacyLogRecorder
    public void setKernelTotal(long j) {
        this.totalTime = j;
    }

    @Override // com.bytedance.retrofit2.LegacyLogRecorder
    public void setNetworkKernelRawRequestLog(String str) {
        this.requestLog = str;
    }

    @Override // com.bytedance.retrofit2.LegacyLogRecorder
    public void setRequestEnd(long j) {
        this.requestEnd = j;
    }

    @Override // com.bytedance.retrofit2.LegacyLogRecorder
    public void setRequestEndAppResumeState(long j) {
        this.requestEndAppResumeState = j;
    }

    public static void setCreate(InterfaceC20147713lg interfaceC20147713lg) {
        if (interfaceC20147713lg != null) {
            sCreate = interfaceC20147713lg;
        }
    }

    @Override // com.bytedance.retrofit2.LegacyLogRecorder
    public void generateOldFormatLog(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        packageRequestParamters(jSONObject);
        addMoreBizData(jSONObject);
    }

    public static JSONObject getABTestInfo(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        JSONArray jSONArray = new JSONArray();
        for (String str2 : strArrSplit) {
            jSONArray.put(str2);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("hit", jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.BaseHttpRequestInfo", "getABTestInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public void attachMetrics(RetrofitMetrics retrofitMetrics) {
        retrofitMetrics.requestInfo = new WeakReference<>(this);
        this.metrics = retrofitMetrics;
        RetrofitLayerMetrics.EventTimestamp eventTimestamp = retrofitMetrics.retrofit.eventTs;
        long j = eventTimestamp.ssHttpCallApiStartTime;
        this.requestStart = j;
        this.appLevelRequestStart = j;
        this.beforeAllInterceptors = retrofitMetrics.ConvertToWallClockTimeMs(eventTimestamp.requestInterceptorStart);
        this.requestStartAppResumeState = retrofitMetrics.retrofit.misc.requestStartAppResumeState;
    }

    private void packageRequestParamters(JSONObject jSONObject) throws JSONException {
        jSONObject.put("requestStart", this.requestStart);
        jSONObject.put("responseBack", this.responseBack);
        jSONObject.put("completeReadResponse", this.completeReadResponse);
        jSONObject.put("appLevelRequestStart", this.appLevelRequestStart);
        jSONObject.put("beforeAllInterceptors", this.beforeAllInterceptors);
        jSONObject.put("requestEnd", this.requestEnd);
        jSONObject.put("recycleCount", this.recycleCount);
        jSONObject.put("timing_dns", this.dnsTime);
        jSONObject.put("timing_connect", this.connectTime);
        jSONObject.put("timing_ssl", this.sslTime);
        jSONObject.put("timing_send", this.sendTime);
        jSONObject.put("timing_waiting", this.ttfbMs);
        jSONObject.put("timing_receive", this.receiveTime);
        jSONObject.put("timing_total", this.totalTime);
        jSONObject.put("timing_isSocketReused", this.isSocketReused);
        jSONObject.put("timing_totalSendBytes", this.sentByteCount);
        jSONObject.put("timing_totalReceivedBytes", this.receivedByteCount);
        jSONObject.put("timing_remoteIP", this.remoteIp);
        jSONObject.put("request_log", this.requestLog);
        JSONObject jSONObject2 = this.extraInfo;
        if (jSONObject2 != null) {
            jSONObject.put("req_info", jSONObject2);
        }
        jSONObject.put("download", this.downloadFile);
        jSONObject.put("addExecutorToAllInterceptors", this.beforeAllInterceptors - this.appLevelRequestStart);
        jSONObject.put("addExecutorTime", this.appLevelRequestStart);
        jSONObject.put("allInterceptorsTime", this.beforeAllInterceptors);
        jSONObject.put("fallback", this.fallbackReason);
        jSONObject.put("requestHeader", this.requestHeaders);
        jSONObject.put("responseHeader", this.responseHeaders);
        if (this.hasSampled) {
            jSONObject.put("hit_rules", 1);
        }
    }

    private void addMoreBizData(JSONObject jSONObject) throws JSONException {
        long jLongValue;
        jSONObject.put("use_deprecated_api", this.useDeprecatedApi);
        T t2 = this.reqContext;
        if (t2 != null) {
            long j = t2.protect_timeout;
            if (j > 0) {
                jSONObject.put("protect_timeout", j);
                jSONObject.put("connect_timeout", this.reqContext.socket_connect_timeout);
                jSONObject.put("read_timeout", this.reqContext.socket_read_timeout);
                jSONObject.put("write_timeout", this.reqContext.socket_write_timeout);
            } else {
                jSONObject.put("connect_timeout", t2.timeout_connect);
                jSONObject.put("read_timeout", this.reqContext.timeout_read);
                jSONObject.put("write_timeout", this.reqContext.timeout_write);
            }
        }
        RetrofitMetrics retrofitMetrics = this.metrics;
        if (retrofitMetrics == null) {
            return;
        }
        jSONObject.put("resp_comp", retrofitMetrics.responseCompressType);
        jSONObject.put("req_comp", this.metrics.requestCompressType);
        Long l = this.metrics.responseInterceptDuration.get("CallServerInterceptor");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        jSONObject.put("parse_time", jLongValue);
        jSONObject.put("priority_level", this.metrics.priorityLevel);
        jSONObject.put("req_priority_level", this.metrics.requestPriorityLevel);
        jSONObject.put("thread_priority", ThreadMethodProxy.currentThread().getPriority());
        RetrofitMetrics retrofitMetrics2 = this.metrics;
        long j2 = retrofitMetrics2.executeTime;
        if (j2 > 0) {
            jSONObject.put("biz_before_time", j2 - retrofitMetrics2.appCreateRetrofitStartUpTime);
            RetrofitMetrics retrofitMetrics3 = this.metrics;
            jSONObject.put("queue_time", retrofitMetrics3.responseChainTime - retrofitMetrics3.executeTime);
            RetrofitMetrics retrofitMetrics4 = this.metrics;
            jSONObject.put("preprocess_time", retrofitMetrics4.executeCallStartTime - retrofitMetrics4.responseChainTime);
            RetrofitMetrics retrofitMetrics5 = this.metrics;
            jSONObject.put("realcall_time", retrofitMetrics5.executeCallEndTime - retrofitMetrics5.executeCallStartTime);
            jSONObject.put("is_async", 0);
            if (this.downloadFile) {
                RetrofitMetrics retrofitMetrics6 = this.metrics;
                if (retrofitMetrics6.executeEndTime > 0) {
                    if (retrofitMetrics6.interceptorResponseInfos.size() > 0) {
                        RetrofitMetrics retrofitMetrics7 = this.metrics;
                        jSONObject.put("postprocess_time", retrofitMetrics7.executeEndTime - retrofitMetrics7.interceptorResponseInfos.get(0).start);
                    }
                    RetrofitMetrics retrofitMetrics8 = this.metrics;
                    jSONObject.put("cb_time", retrofitMetrics8.executeCallEndTime - retrofitMetrics8.executeEndTime);
                } else {
                    jSONObject.put("postprocess_time", -1);
                    jSONObject.put("cb_time", -1);
                    jSONObject.put("executeCallEndTime", this.metrics.executeCallEndTime);
                    jSONObject.put("executeEndTime", this.metrics.executeEndTime);
                }
                RetrofitMetrics retrofitMetrics9 = this.metrics;
                jSONObject.put("biz_total_time", retrofitMetrics9.executeCallEndTime - retrofitMetrics9.appCreateRetrofitStartUpTime);
            } else {
                RetrofitMetrics retrofitMetrics10 = this.metrics;
                jSONObject.put("postprocess_time", retrofitMetrics10.executeEndTime - retrofitMetrics10.executeCallEndTime);
                RetrofitMetrics retrofitMetrics11 = this.metrics;
                jSONObject.put("biz_total_time", retrofitMetrics11.executeEndTime - retrofitMetrics11.appCreateRetrofitStartUpTime);
            }
        } else {
            long j3 = retrofitMetrics2.enqueueTime;
            if (j3 > 0) {
                jSONObject.put("biz_before_time", j3 - retrofitMetrics2.appCreateRetrofitStartUpTime);
                RetrofitMetrics retrofitMetrics12 = this.metrics;
                jSONObject.put("queue_time", retrofitMetrics12.responseChainTime - retrofitMetrics12.enqueueTime);
                RetrofitMetrics retrofitMetrics13 = this.metrics;
                jSONObject.put("preprocess_time", retrofitMetrics13.executeCallStartTime - retrofitMetrics13.responseChainTime);
                RetrofitMetrics retrofitMetrics14 = this.metrics;
                jSONObject.put("realcall_time", retrofitMetrics14.executeCallEndTime - retrofitMetrics14.executeCallStartTime);
                jSONObject.put("is_async", 1);
                if (this.downloadFile) {
                    RetrofitMetrics retrofitMetrics15 = this.metrics;
                    if (retrofitMetrics15.enqueueCallbackStartTime > 0) {
                        if (retrofitMetrics15.interceptorResponseInfos.size() > 0) {
                            RetrofitMetrics retrofitMetrics16 = this.metrics;
                            jSONObject.put("postprocess_time", retrofitMetrics16.enqueueCallbackStartTime - retrofitMetrics16.interceptorResponseInfos.get(0).start);
                        }
                        RetrofitMetrics retrofitMetrics17 = this.metrics;
                        jSONObject.put("cb_time", retrofitMetrics17.executeCallEndTime - retrofitMetrics17.enqueueCallbackStartTime);
                    } else {
                        jSONObject.put("postprocess_time", -1);
                        jSONObject.put("cb_time", -1);
                        jSONObject.put("enqueueCallbackStartTime", this.metrics.enqueueCallbackStartTime);
                        jSONObject.put("executeCallEndTime", this.metrics.executeCallEndTime);
                    }
                    RetrofitMetrics retrofitMetrics18 = this.metrics;
                    jSONObject.put("biz_total_time", retrofitMetrics18.executeCallEndTime - retrofitMetrics18.appCreateRetrofitStartUpTime);
                } else {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    RetrofitMetrics retrofitMetrics19 = this.metrics;
                    jSONObject.put("postprocess_time", retrofitMetrics19.enqueueCallbackStartTime - retrofitMetrics19.executeCallEndTime);
                    jSONObject.put("cb_time", jUptimeMillis - this.metrics.enqueueCallbackStartTime);
                    jSONObject.put("biz_total_time", jUptimeMillis - this.metrics.appCreateRetrofitStartUpTime);
                }
            }
        }
        if (this.metrics.interceptorRequestInfos.size() > 0) {
            HashMap map = new HashMap();
            for (int i = 0; i < this.metrics.interceptorRequestInfos.size(); i++) {
                RetrofitMetrics.InterceptorInfo interceptorInfo = this.metrics.interceptorRequestInfos.get(i);
                long j4 = interceptorInfo.end - interceptorInfo.start;
                Long l2 = (Long) map.get(interceptorInfo.name);
                if (l2 == null) {
                    map.put(interceptorInfo.name, Long.valueOf(j4));
                } else {
                    map.put(interceptorInfo.name, Long.valueOf(l2.longValue() + j4));
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            for (String str : map.keySet()) {
                jSONObject2.put(str, map.get(str));
            }
            jSONObject.put("request_interceptors_time", jSONObject2);
            HashMap map2 = new HashMap();
            for (int i2 = 0; i2 < this.metrics.interceptorResponseInfos.size(); i2++) {
                RetrofitMetrics.InterceptorInfo interceptorInfo2 = this.metrics.interceptorResponseInfos.get(i2);
                long j5 = interceptorInfo2.end - interceptorInfo2.start;
                Long l3 = (Long) map2.get(interceptorInfo2.name);
                if (l3 == null) {
                    map2.put(interceptorInfo2.name, Long.valueOf(j5));
                } else {
                    map2.put(interceptorInfo2.name, Long.valueOf(l3.longValue() + j5));
                }
            }
            JSONObject jSONObject3 = new JSONObject();
            for (String str2 : map2.keySet()) {
                jSONObject3.put(str2, map2.get(str2));
            }
            jSONObject.put("response_interceptors_time", jSONObject3);
        }
    }
}
