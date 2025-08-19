package com.bytedance.retrofit2;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.InterceptorRecorder;
import com.bytedance.retrofit2.NetworkLibLayerMetrics;
import com.bytedance.retrofit2.RetrofitLayerMetrics;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.ttnet.TTInternalInterceptor;
import com.bytedance.retrofit2.ttnet.TTNetExceptionStorage;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class RetrofitMetrics {
    public static final Handler HANDLER;
    public static final HandlerThread HANDLER_THREAD;
    public static AppLaunchTimeStampProvider sAppStartTimeProvider;
    public static IRequestLogReporterBridge sRequestLogReporterBridge;
    public long appCreateRetrofitStart;
    public long appCreateRetrofitStartUpTime;
    public long appLevelRequestStart;
    public long beforeAllInterceptors;
    public long callExecuteStartTime;
    public long callServerInterceptorTime;
    public JSONObject concurrentRequest;
    public long createSsHttpCallTime;
    public String delayStateName;
    public boolean delayedWithState;
    public JSONArray dispatchQueryActionInfo;
    public long enqueueCallbackEndTime;
    public long enqueueCallbackStartTime;
    public long enqueueTime;
    public long executeCallEndTime;
    public long executeCallStartTime;
    public long executeEndTime;
    public long executeTime;
    public transient Throwable interceptorResponseThrowable;
    public boolean isConcurrent;
    public boolean isResponseStreaming;
    public int postBodyBufferSize;
    public JSONObject requestCompressInfo;
    public transient WeakReference<LegacyLogRecorder> requestInfo;
    public long responseChainTime;
    public long retrofitLogReportTime;
    public long retrofitMethodInvokeTime;
    public long toRequestEndTime;
    public long toRequestStartTime;
    public long toResponseEndTime;
    public long toResponseStartTime;
    public URL url;
    public int streamParserCopyCount = -1;
    public int responseReadType = -1;
    public EncryptType requestEncryptType = EncryptType.ENCRYPT_NONE;
    public int fallbackReason = -1;
    public String fallbackMessage = "";
    public int requestFallbackReason = -1;
    public String requestFallbackMessage = "";
    public String transactionId = "";
    public int delayState = -1;
    public long stateDelayTime = -1;
    public long syncDelayCount = -1;
    public long asyncDelayCount = -1;
    public long delayStartTimeStamp = -1;
    public long randomSendTime = -1;
    public Map<String, Long> requestInterceptDuration = new ConcurrentHashMap();
    public Map<String, Long> responseInterceptDuration = new ConcurrentHashMap();
    public long filterUrlDuration = -1;
    public long addCommonParamDuration = -1;
    public long requestVerifyDuration = -1;
    public long filterDupQueryDuration = -1;
    public long encryptRequestDuration = -1;
    public long genReqTicketDuration = -1;
    public long checkReqTicketDuration = -1;
    public long preCdnCacheVerifyDuration = -1;
    public long addClientKeyDuration = -1;
    public long updateClientKeyDuration = -1;
    public long postCdnCacheVerifyDuration = -1;
    public long commandListenerDuration = -1;
    public long queryFilterDuration = -1;
    public long bodyEncryptDuration = -1;
    public Map<String, Long> extra = new HashMap();
    public String ttnetVersion = "";
    public String traceCode = "";
    public boolean responseConvertSuccess = true;
    public int priorityLevel = -999;
    public int requestPriorityLevel = -1;
    public String responseCompressType = "";
    public String requestCompressType = "";
    public long setThrottleNetSpeedDuration = -1;
    public long tryNecessaryInitDuration = -1;
    public long openConnectionDuration = -1;
    public long prepareRequestDuration = -1;
    public long upperAddCookieDurationUs = -1;
    public long upperSaveCookieDurationUs = -1;
    public int requestCookieSourceType = -1;
    public Map<String, Object> bizExtraInfo = new HashMap();
    public JSONObject rotationHostRetryInfo = null;
    public int blockingQueueSize = 0;
    public List<InterceptorInfo> interceptorRequestInfos = new ArrayList();
    public List<InterceptorInfo> interceptorResponseInfos = new ArrayList();
    public RetrofitLayerMetrics retrofit = new RetrofitLayerMetrics();
    public NetworkLibLayerMetrics networklib = new NetworkLibLayerMetrics();
    public boolean hasNetworkKernelLog = false;
    public boolean hasRetrofitLog = false;

    public interface ExtraKeys {
    }

    public interface IRequestLogReporterBridge {
        boolean isAllErrorReport();

        void monitorApiError(String str, Object obj, Throwable th);

        void monitorApiOk(String str, Object obj);
    }

    /* loaded from: classes21.dex */
    public enum EncryptType {
        ENCRYPT_NONE(0),
        ENCRYPT_QUERY(1),
        ENCRYPT_BODY(2),
        ENCRYPT_BOTH_QUERY_AND_BODY(3);

        public final int type;

        public int getValue() {
            return this.type;
        }

        EncryptType(int i) {
            this.type = i;
        }
    }

    public EncryptType getEncryptType() {
        return this.requestEncryptType;
    }

    public void ResetNetworkLibMetrics() {
        this.networklib = new NetworkLibLayerMetrics();
    }

    public void accountRetryStart() {
        this.networklib.bizSpan.recordCallbackStart();
    }

    public void addClientKeyStart() {
        this.retrofit.innerSpan.recordInnerSpanStart();
    }

    public void addCommonParamStart() {
        this.retrofit.bizSpan.recordCallbackStart();
    }

    public void bdTuringStart() {
        this.networklib.bizSpan.recordCallbackStart();
    }

    public void bodyEncryptStart() {
        this.networklib.bizSpan.recordCallbackStart();
    }

    public void checkReqTicketStart() {
        this.retrofit.bizSpan.recordCallbackStart();
    }

    public void commandListenerStart() {
        this.retrofit.bizSpan.recordCallbackStart();
    }

    public long configureConnectionStart() {
        return System.nanoTime();
    }

    public long constructConnectionStart() {
        return System.nanoTime();
    }

    public void encryptRequestStart() {
        this.retrofit.bizSpan.recordCallbackStart();
    }

    public void filterDupQueryStart() {
        this.retrofit.innerSpan.recordInnerSpanStart();
    }

    public void filterUrlStart() {
        this.retrofit.bizSpan.recordCallbackStart();
    }

    public void genReqTicketStart() {
        this.retrofit.innerSpan.recordInnerSpanStart();
    }

    public void inputStreamProcessStart() {
        this.networklib.bizSpan.recordCallbackStart();
    }

    public void markNetworkKernelLogCollected() {
        this.hasNetworkKernelLog = true;
        maybeReportRequestLog();
    }

    public void markRetrofitLayerLogCollected() {
        this.hasRetrofitLog = true;
        maybeReportRequestLog();
    }

    public void monitorApiHttpAfterFilterStart() {
        this.retrofit.bizSpan.recordCallbackStart();
    }

    public void monitorApiHttpBeforeFilterStart() {
        this.retrofit.bizSpan.recordCallbackStart();
    }

    public void onTryInitStart() {
        this.networklib.bizSpan.recordCallbackStart();
    }

    public void postCdnCacheVerifyStart() {
        this.retrofit.bizSpan.recordCallbackStart();
    }

    public void postProcessBodyStart() {
        this.networklib.innerSpan.recordInnerSpanStart();
    }

    public void preCdnCacheVerifyStart() {
        this.retrofit.innerSpan.recordInnerSpanStart();
    }

    public void queryFilterStart() {
        this.networklib.innerSpan.recordInnerSpanStart();
    }

    public void requestVerifyStart() {
        this.retrofit.bizSpan.recordCallbackStart();
    }

    public void rotationRetryStart() {
        this.networklib.bizSpan.recordCallbackStart();
    }

    public void tryInitCookieManagerStart() {
        this.networklib.bizSpan.recordCallbackStart();
    }

    public void updateClientKeyStart() {
        this.retrofit.innerSpan.recordInnerSpanStart();
    }

    private boolean isRetrofitRequestEnd() {
        if (this.retrofit.eventTs.requestEnd != -1) {
            return true;
        }
        return false;
    }

    public void bizInvokeRetrofitRequestInterfaceEnd() {
        this.retrofit.eventTs.bizInvokeRetrofitRequestInterfaceEnd = System.nanoTime();
    }

    public void createHttpServiceMethodEnd() {
        RetrofitLayerMetrics.ImportantInnerSpan importantInnerSpan = this.retrofit.innerSpan;
        importantInnerSpan.createHttpServiceMethod = importantInnerSpan.computeDurationNs();
    }

    public void createHttpServiceMethodStart() {
        this.retrofit.innerSpan.recordInnerSpanStart();
        this.createSsHttpCallTime = SystemClock.uptimeMillis();
    }

    public void createRequestFactoryEnd() {
        RetrofitLayerMetrics.ImportantInnerSpan importantInnerSpan = this.retrofit.innerSpan;
        importantInnerSpan.createRequestFactory = importantInnerSpan.computeDurationNs();
    }

    public void createRequestFactoryStart() {
        this.retrofit.innerSpan.recordInnerSpanStart();
        this.retrofitMethodInvokeTime = SystemClock.uptimeMillis();
    }

    public RetrofitMetrics deepCopy() {
        RetrofitMetrics retrofitMetrics = new RetrofitMetrics();
        copyTo(retrofitMetrics);
        return retrofitMetrics;
    }

    public void enqueueCallbackStart() {
        this.retrofit.bizSpan.recordCallbackStart();
        this.enqueueCallbackStartTime = SystemClock.uptimeMillis();
    }

    public long executeConnectionStart() {
        long jNanoTime = System.nanoTime();
        this.networklib.eventTs.executeConnectionStart = jNanoTime;
        return jNanoTime;
    }

    public void inputStreamProcessEnd() {
        NetworkLibLayerMetrics.BizSpan bizSpan = this.networklib.bizSpan;
        bizSpan.inputStreamProcessDuration = bizSpan.computeDurationNs();
    }

    public void monitorApiHttpAfterFilterEnd() {
        RetrofitLayerMetrics.BizSpan bizSpan = this.retrofit.bizSpan;
        bizSpan.monitorApiHttpAfterFilter = bizSpan.computeDurationNs();
    }

    public void monitorApiHttpBeforeFilterEnd() {
        RetrofitLayerMetrics.BizSpan bizSpan = this.retrofit.bizSpan;
        bizSpan.monitorApiHttpBeforeFilter = bizSpan.computeDurationNs();
    }

    public void postProcessBodyEnd() {
        NetworkLibLayerMetrics.ImportantInnerSpan importantInnerSpan = this.networklib.innerSpan;
        importantInnerSpan.postProcessBody = importantInnerSpan.computeDurationNs();
    }

    public void prepareConnectionEnd() {
        this.networklib.eventTs.prepareConnectionEnd = System.nanoTime();
    }

    public void prepareConnectionStart() {
        this.networklib.eventTs.prepareConnectionStart = System.nanoTime();
    }

    public void toSsResponseStart() {
        this.retrofit.innerSpan.recordInnerSpanStart();
        this.toResponseStartTime = SystemClock.uptimeMillis();
    }

    static {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("TTNet-Log-Report");
        HANDLER_THREAD = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "RetrofitMetrics_<clinit>_HANDLER");
        HANDLER = transmitHandler;
        sRequestLogReporterBridge = null;
    }

    public void addClientKeyEnd() {
        RetrofitLayerMetrics.ImportantInnerSpan importantInnerSpan = this.retrofit.innerSpan;
        importantInnerSpan.addClientKey = importantInnerSpan.computeDurationNs();
        this.addClientKeyDuration = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.innerSpan.addClientKey);
    }

    public void addCommonParamEnd() {
        RetrofitLayerMetrics.BizSpan bizSpan = this.retrofit.bizSpan;
        bizSpan.addCommonParam = bizSpan.computeDurationNs();
        this.addCommonParamDuration = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.bizSpan.addCommonParam);
    }

    public void bizReceiveResponseHeader() {
        this.retrofit.eventTs.bizReceiveResponseHeaderTime = System.currentTimeMillis();
        this.retrofit.eventTs.bizReceiveResponseHeader = System.nanoTime();
    }

    public void bodyEncryptEnd() {
        NetworkLibLayerMetrics.BizSpan bizSpan = this.networklib.bizSpan;
        bizSpan.bodyEncrypt = bizSpan.computeDurationNs();
        this.bodyEncryptDuration = TTMetricsUtil.nanoSecondsToMilliSeconds(this.networklib.bizSpan.bodyEncrypt);
    }

    public void callServerInterceptorStart() {
        this.retrofit.misc.callServerExecutedTimes++;
        this.callServerInterceptorTime = SystemClock.uptimeMillis();
    }

    public void checkReqTicketEnd() {
        RetrofitLayerMetrics.BizSpan bizSpan = this.retrofit.bizSpan;
        bizSpan.checkReqTicket = bizSpan.computeDurationNs();
        this.checkReqTicketDuration = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.bizSpan.checkReqTicket);
    }

    public void commandListenerEnd() {
        RetrofitLayerMetrics.BizSpan bizSpan = this.retrofit.bizSpan;
        bizSpan.commandListener = bizSpan.computeDurationNs();
        this.commandListenerDuration = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.bizSpan.commandListener);
    }

    public void encryptRequestEnd() {
        RetrofitLayerMetrics.BizSpan bizSpan = this.retrofit.bizSpan;
        bizSpan.encryptRequest = bizSpan.computeDurationNs();
        this.encryptRequestDuration = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.bizSpan.encryptRequest);
    }

    public void enqueueCallbackEnd() {
        RetrofitLayerMetrics.BizSpan bizSpan = this.retrofit.bizSpan;
        bizSpan.enqueueCallback = bizSpan.computeDurationNs();
        this.enqueueCallbackEndTime = SystemClock.uptimeMillis();
    }

    public void executeSsCallEnd() {
        this.retrofit.eventTs.executeSsCallEnd = System.nanoTime();
        this.executeCallEndTime = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.eventTs.executeSsCallEnd);
    }

    public void filterDupQueryEnd() {
        RetrofitLayerMetrics.ImportantInnerSpan importantInnerSpan = this.retrofit.innerSpan;
        importantInnerSpan.filterDupQuery = importantInnerSpan.computeDurationNs();
        this.filterDupQueryDuration = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.innerSpan.filterDupQuery);
    }

    public void filterUrlEnd() {
        RetrofitLayerMetrics.BizSpan bizSpan = this.retrofit.bizSpan;
        bizSpan.filterUrl = bizSpan.computeDurationNs();
        this.filterUrlDuration = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.bizSpan.filterUrl);
    }

    public void genReqTicketEnd() {
        RetrofitLayerMetrics.ImportantInnerSpan importantInnerSpan = this.retrofit.innerSpan;
        importantInnerSpan.genReqTicket = importantInnerSpan.computeDurationNs();
        this.genReqTicketDuration = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.innerSpan.genReqTicket);
    }

    public void logReport() {
        this.retrofit.eventTs.logReport = System.nanoTime();
        this.retrofitLogReportTime = ConvertToWallClockTimeMs(this.retrofit.eventTs.logReport);
    }

    public void lowestInterceptorRequestEnd() {
        long jNanoTime = System.nanoTime();
        RetrofitLayerMetrics retrofitLayerMetrics = this.retrofit;
        retrofitLayerMetrics.eventTs.requestInterceptorEnd = jNanoTime;
        InterceptorRecorder.LogEntry logEntryPeek = retrofitLayerMetrics.interceptorRecorder.peek();
        if (logEntryPeek != null) {
            logEntryPeek.reqEndNs = jNanoTime;
        }
    }

    public void lowestInterceptorResponseStart() {
        long jNanoTime = System.nanoTime();
        RetrofitLayerMetrics retrofitLayerMetrics = this.retrofit;
        retrofitLayerMetrics.eventTs.responseInterceptorStart = jNanoTime;
        InterceptorRecorder.LogEntry logEntryPeek = retrofitLayerMetrics.interceptorRecorder.peek();
        if (logEntryPeek != null) {
            logEntryPeek.rspStartNs = jNanoTime;
        }
    }

    public void postCdnCacheVerifyEnd() {
        RetrofitLayerMetrics.BizSpan bizSpan = this.retrofit.bizSpan;
        bizSpan.postCdnCacheVerify = bizSpan.computeDurationNs();
        this.postCdnCacheVerifyDuration = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.bizSpan.postCdnCacheVerify);
    }

    public void preCdnCacheVerifyEnd() {
        RetrofitLayerMetrics.ImportantInnerSpan importantInnerSpan = this.retrofit.innerSpan;
        importantInnerSpan.preCdnCacheVerify = importantInnerSpan.computeDurationNs();
        this.preCdnCacheVerifyDuration = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.innerSpan.preCdnCacheVerify);
    }

    public void processResponseBodyEnd() {
        this.networklib.eventTs.processResponseBodyEnd = System.nanoTime();
        NetworkLibLayerMetrics.ImportantInnerSpan importantInnerSpan = this.networklib.innerSpan;
        importantInnerSpan.processResponseBody = importantInnerSpan.computeDurationNs();
    }

    public void processResponseBodyStart() {
        this.networklib.eventTs.processResponseBodyStart = System.nanoTime();
        this.networklib.innerSpan.recordInnerSpanStart();
    }

    public void queryFilterEnd() {
        NetworkLibLayerMetrics.ImportantInnerSpan importantInnerSpan = this.networklib.innerSpan;
        importantInnerSpan.queryFilter = importantInnerSpan.computeDurationNs();
        this.queryFilterDuration = TTMetricsUtil.nanoSecondsToMilliSeconds(this.networklib.innerSpan.queryFilter);
    }

    public void recordInterceptorRequestEnd() {
        if (this.interceptorRequestInfos.size() <= 0) {
            return;
        }
        this.interceptorRequestInfos.get(r1.size() - 1).end = SystemClock.uptimeMillis();
    }

    public void requestVerifyEnd() {
        RetrofitLayerMetrics.BizSpan bizSpan = this.retrofit.bizSpan;
        bizSpan.requestVerify = bizSpan.computeDurationNs();
        this.requestVerifyDuration = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.bizSpan.requestVerify);
    }

    public void rotationRetryEnd() {
        NetworkLibLayerMetrics.BizSpan bizSpan = this.networklib.bizSpan;
        if (bizSpan.rotationRetryAccumulatedDuration == -1) {
            bizSpan.rotationRetryAccumulatedDuration = 0L;
        }
        bizSpan.rotationRetryAccumulatedDuration += bizSpan.computeDurationNs();
    }

    public void ssHttpCallApiEnd() {
        this.retrofit.eventTs.ssHttpCallApiEnd = System.nanoTime();
        this.executeEndTime = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.eventTs.ssHttpCallApiEnd);
    }

    public void toRequestStart() {
        this.retrofit.innerSpan.recordInnerSpanStart();
        this.retrofit.eventTs.toRequestStart = System.nanoTime();
        this.toRequestStartTime = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.eventTs.toRequestStart);
    }

    public void toSsResponseEnd() {
        RetrofitLayerMetrics.ImportantInnerSpan importantInnerSpan = this.retrofit.innerSpan;
        importantInnerSpan.toSsResponse = importantInnerSpan.computeDurationNs();
        this.toResponseEndTime = SystemClock.uptimeMillis();
    }

    public void updateClientKeyEnd() {
        RetrofitLayerMetrics.ImportantInnerSpan importantInnerSpan = this.retrofit.innerSpan;
        importantInnerSpan.updateClientKey = importantInnerSpan.computeDurationNs();
        this.updateClientKeyDuration = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.innerSpan.updateClientKey);
    }

    private JSONObject getModelInfoWhenFallback() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("model", Build.MODEL);
            String string = "";
            String[] strArr = Build.SUPPORTED_ABIS;
            if (strArr != null && strArr.length > 0) {
                string = Arrays.asList(strArr).toString();
            }
            jSONObject.put("abis", string);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.RetrofitMetrics", "getModelInfoWhenFallback", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public void accountRetryEnd() {
        NetworkLibLayerMetrics.BizSpan bizSpan = this.networklib.bizSpan;
        bizSpan.accountRetryDuration = bizSpan.computeDurationNs();
        WeakReference<LegacyLogRecorder> weakReference = this.requestInfo;
        if (weakReference != null) {
            weakReference.get().setAccountRetryCallbackDuration(TTMetricsUtil.nanoSecondsToMilliSeconds(this.networklib.bizSpan.accountRetryDuration));
        }
    }

    public void bdTuringEnd() {
        NetworkLibLayerMetrics.BizSpan bizSpan = this.networklib.bizSpan;
        bizSpan.bdTuringDuration = bizSpan.computeDurationNs();
        WeakReference<LegacyLogRecorder> weakReference = this.requestInfo;
        if (weakReference != null) {
            weakReference.get().setBdTuringCallbackDuration(TTMetricsUtil.nanoSecondsToMilliSeconds(this.networklib.bizSpan.bdTuringDuration));
        }
    }

    public RetrofitMetrics cloneMetrics() {
        RetrofitMetrics retrofitMetrics = new RetrofitMetrics();
        retrofitMetrics.appCreateRetrofitStartUpTime = this.appCreateRetrofitStartUpTime;
        retrofitMetrics.appCreateRetrofitStart = this.appLevelRequestStart;
        retrofitMetrics.retrofitMethodInvokeTime = this.retrofitMethodInvokeTime;
        retrofitMetrics.createSsHttpCallTime = this.createSsHttpCallTime;
        retrofitMetrics.isResponseStreaming = this.isResponseStreaming;
        RetrofitLayerMetrics retrofitLayerMetrics = retrofitMetrics.retrofit;
        RetrofitLayerMetrics.EventTimestamp eventTimestamp = retrofitLayerMetrics.eventTs;
        RetrofitLayerMetrics retrofitLayerMetrics2 = this.retrofit;
        RetrofitLayerMetrics.EventTimestamp eventTimestamp2 = retrofitLayerMetrics2.eventTs;
        eventTimestamp.bizInvokeRetrofitRequestInterfaceStartTime = eventTimestamp2.bizInvokeRetrofitRequestInterfaceStartTime;
        eventTimestamp.bizInvokeRetrofitRequestInterfaceStart = eventTimestamp2.bizInvokeRetrofitRequestInterfaceStart;
        eventTimestamp.bizInvokeRetrofitRequestInterfaceEnd = eventTimestamp2.bizInvokeRetrofitRequestInterfaceEnd;
        RetrofitLayerMetrics.ImportantInnerSpan importantInnerSpan = retrofitLayerMetrics.innerSpan;
        RetrofitLayerMetrics.ImportantInnerSpan importantInnerSpan2 = retrofitLayerMetrics2.innerSpan;
        importantInnerSpan.createRequestFactory = importantInnerSpan2.createRequestFactory;
        importantInnerSpan.createHttpServiceMethod = importantInnerSpan2.createHttpServiceMethod;
        return retrofitMetrics;
    }

    public void executeSsCallStart() {
        this.retrofit.eventTs.executeSsCallStart = System.nanoTime();
        this.executeCallStartTime = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.eventTs.executeSsCallStart);
        this.callExecuteStartTime = ConvertToWallClockTimeMs(this.retrofit.eventTs.executeSsCallStart);
    }

    public void onTryInitEnd() {
        NetworkLibLayerMetrics.BizSpan bizSpan = this.networklib.bizSpan;
        bizSpan.onTryInit = bizSpan.computeDurationNs();
        if (this.tryNecessaryInitDuration == -1) {
            this.tryNecessaryInitDuration = 0L;
        }
        this.tryNecessaryInitDuration += TTMetricsUtil.nanoSecondsToMilliSeconds(this.networklib.bizSpan.onTryInit);
    }

    public void readResponseBodyEnd() {
        this.networklib.eventTs.latestReadResponseBodyEnd = System.nanoTime();
        if (!this.isResponseStreaming) {
            return;
        }
        NetworkLibLayerMetrics.ImportantInnerSpan importantInnerSpan = this.networklib.innerSpan;
        if (importantInnerSpan.readResponseBody == -1) {
            importantInnerSpan.readResponseBody = 0L;
        }
        importantInnerSpan.readResponseBody += importantInnerSpan.computeDurationNs();
        if (isRetrofitRequestEnd()) {
            requestEnd();
        }
    }

    public void requestEnd() {
        this.retrofit.eventTs.requestEnd = System.nanoTime();
        this.retrofit.eventTs.requestEndTime = System.currentTimeMillis();
        WeakReference<LegacyLogRecorder> weakReference = this.requestInfo;
        if (weakReference != null) {
            weakReference.get().setRequestEnd(this.retrofit.eventTs.requestEndTime);
        }
    }

    public void requestRealStart() {
        long jNanoTime = System.nanoTime();
        RetrofitLayerMetrics retrofitLayerMetrics = this.retrofit;
        RetrofitLayerMetrics.EventTimestamp eventTimestamp = retrofitLayerMetrics.eventTs;
        eventTimestamp.requestRealStart = jNanoTime;
        RetrofitLayerMetrics.ImportantInnerSpan importantInnerSpan = retrofitLayerMetrics.innerSpan;
        long j = eventTimestamp.ssHttpCallApiStart;
        long j2 = jNanoTime - j;
        importantInnerSpan.reqDelay = j2;
        if (eventTimestamp.toRequestStart > j) {
            long j3 = importantInnerSpan.toRequest;
            if (j3 != -1) {
                importantInnerSpan.reqDelay = j2 - j3;
            }
        }
    }

    public void toRequestEnd() {
        RetrofitLayerMetrics.ImportantInnerSpan importantInnerSpan = this.retrofit.innerSpan;
        importantInnerSpan.toRequest = importantInnerSpan.computeDurationNs();
        this.retrofit.eventTs.toRequestEnd = System.nanoTime();
        this.toRequestEndTime = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.eventTs.toRequestEnd);
    }

    public void tryInitCookieManagerEnd() {
        NetworkLibLayerMetrics.BizSpan bizSpan = this.networklib.bizSpan;
        bizSpan.tryInitCookieManager = bizSpan.computeDurationNs();
        if (this.tryNecessaryInitDuration == -1) {
            this.tryNecessaryInitDuration = 0L;
        }
        this.tryNecessaryInitDuration += TTMetricsUtil.nanoSecondsToMilliSeconds(this.networklib.bizSpan.tryInitCookieManager);
    }

    private void maybeReportRequestLog() {
        WeakReference<LegacyLogRecorder> weakReference;
        final Throwable th;
        if (this.hasRetrofitLog && this.hasNetworkKernelLog) {
            requestEnd();
            setRequestEndAppResumeState(AppActivityResumeSuspendRecorder.GetAppActivityResumeState());
            if (sRequestLogReporterBridge != null && (weakReference = this.requestInfo) != null && weakReference.get() != null) {
                final LegacyLogRecorder legacyLogRecorder = this.requestInfo.get();
                WeakReference<Throwable> weakReference2 = this.retrofit.misc.requestException;
                if (weakReference2 != null) {
                    th = weakReference2.get();
                } else {
                    th = null;
                }
                HANDLER.postDelayed(new Runnable() { // from class: com.bytedance.retrofit2.RetrofitMetrics.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        RetrofitMetrics.this.doReportRequestLog(legacyLogRecorder, th);
                    }
                }, 100L);
            }
        }
    }

    public JSONObject getRealChainInterceptorTimingInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            for (InterceptorInfo interceptorInfo : this.interceptorRequestInfos) {
                jSONObject.put(interceptorInfo.name, interceptorInfo.end - interceptorInfo.start);
            }
            for (InterceptorInfo interceptorInfo2 : this.interceptorResponseInfos) {
                jSONObject2.put(interceptorInfo2.name, interceptorInfo2.end - interceptorInfo2.start);
            }
            jSONObject3.put("interceptorRequestInfo", jSONObject);
            jSONObject3.put("interceptorResponseInfo", jSONObject2);
            return jSONObject3;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.RetrofitMetrics", "getRealChainInterceptorTimingInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject3;
        }
    }

    public void readResponseBodyStart() {
        NetworkLibLayerMetrics networkLibLayerMetrics = this.networklib;
        NetworkLibLayerMetrics.Misc misc = networkLibLayerMetrics.misc;
        if (misc.responseBodyReadTimes == -1) {
            misc.responseBodyReadTimes = 0L;
        }
        misc.responseBodyReadTimes++;
        if (!this.isResponseStreaming) {
            NetworkLibLayerMetrics.EventTimestamp eventTimestamp = networkLibLayerMetrics.eventTs;
            if (eventTimestamp.firstReadResponseBodyStart == -1) {
                eventTimestamp.firstReadResponseBodyStart = System.nanoTime();
                return;
            }
            return;
        }
        networkLibLayerMetrics.innerSpan.recordInnerSpanStart();
        NetworkLibLayerMetrics networkLibLayerMetrics2 = this.networklib;
        NetworkLibLayerMetrics.EventTimestamp eventTimestamp2 = networkLibLayerMetrics2.eventTs;
        if (eventTimestamp2.firstReadResponseBodyStart == -1) {
            eventTimestamp2.firstReadResponseBodyStart = System.nanoTime();
            long j = this.retrofit.eventTs.bizReceiveResponseHeader;
            if (j != -1) {
                NetworkLibLayerMetrics networkLibLayerMetrics3 = this.networklib;
                long j2 = networkLibLayerMetrics3.eventTs.firstReadResponseBodyStart;
                if (j2 > j) {
                    networkLibLayerMetrics3.bizSpan.waitReadResponseBody = j2 - j;
                    return;
                }
                return;
            }
            return;
        }
        NetworkLibLayerMetrics.BizSpan bizSpan = networkLibLayerMetrics2.bizSpan;
        if (bizSpan.readResponseBodyInterval == -1) {
            bizSpan.readResponseBodyInterval = 0L;
        }
        if (eventTimestamp2.latestReadResponseBodyEnd != -1) {
            bizSpan.readResponseBodyInterval += System.nanoTime() - this.networklib.eventTs.latestReadResponseBodyEnd;
        }
    }

    public RetrofitMetrics() {
        new RetrofitMetrics(null);
    }

    private JSONObject getCallbackTimingInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("filterUrl", this.filterUrlDuration);
            jSONObject.put("addCommonParam", this.addCommonParamDuration);
            jSONObject.put("requestVerify", this.requestVerifyDuration);
            jSONObject.put("encryptRequest", this.encryptRequestDuration);
            jSONObject.put("genReqTicket", this.genReqTicketDuration);
            jSONObject.put("checkReqTicket", this.checkReqTicketDuration);
            jSONObject.put("preCdnVerify", this.preCdnCacheVerifyDuration);
            jSONObject.put("postCdnVerify", this.postCdnCacheVerifyDuration);
            jSONObject.put("addClientKey", this.addClientKeyDuration);
            jSONObject.put("updateClientKey", this.updateClientKeyDuration);
            jSONObject.put("commandListener", this.commandListenerDuration);
            jSONObject.put("filterDupQuery", this.filterDupQueryDuration);
            jSONObject.put("queryFilter", this.queryFilterDuration);
            long j = this.bodyEncryptDuration;
            if (j >= 0) {
                jSONObject.put("bodyEncrypt", j);
            }
            jSONObject.put("setSpeed", this.setThrottleNetSpeedDuration);
            jSONObject.put("tryInit", this.tryNecessaryInitDuration);
            jSONObject.put("openConn", this.openConnectionDuration);
            jSONObject.put("prepareReq", this.prepareRequestDuration);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.RetrofitMetrics", "getCallbackTimingInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    private JSONObject getInterceptorTimingInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.requestInterceptDuration.isEmpty()) {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, Long> entry : this.requestInterceptDuration.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("request", jSONObject2);
            }
            if (!this.responseInterceptDuration.isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                for (Map.Entry<String, Long> entry2 : this.responseInterceptDuration.entrySet()) {
                    jSONObject3.put(entry2.getKey(), entry2.getValue());
                }
                jSONObject.put("response", jSONObject3);
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.RetrofitMetrics", "getInterceptorTimingInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }

    public String getRetrofitLog() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.fallbackReason != -1) {
                jSONObject.put("model", getModelInfoWhenFallback());
            }
            JSONObject jSONObject2 = this.concurrentRequest;
            if (jSONObject2 != null) {
                jSONObject.put("concurrentRequest", jSONObject2);
            }
            jSONObject.put("concurrent", this.isConcurrent);
            jSONObject.put("base", getBaseTimingInfo());
            jSONObject.put("callback", getCallbackTimingInfo());
            jSONObject.put("interceptor", getInterceptorTimingInfo());
            jSONObject.put("ttnetVersion", this.ttnetVersion);
            JSONArray jSONArray = this.dispatchQueryActionInfo;
            if (jSONArray != null && jSONArray.length() > 0) {
                jSONObject.put("actionInfo", this.dispatchQueryActionInfo);
            }
            JSONObject jSONObject3 = this.requestCompressInfo;
            if (jSONObject3 != null) {
                jSONObject.put("compress", jSONObject3);
            }
            int i = this.postBodyBufferSize;
            if (i > 0) {
                jSONObject.put("postBufferSize", i);
            }
            int i2 = this.blockingQueueSize;
            if (i2 > 0) {
                jSONObject.put("blockingQueueSize", i2);
            }
            long j = this.networklib.misc.responseBodyReadTimes;
            if (j > 0) {
                jSONObject.put("apiStreamReadCount", j);
            }
            jSONObject.put("stateDelayed", this.delayedWithState);
            jSONObject.put("stateDelayTime", this.stateDelayTime);
            jSONObject.put("syncCount", this.syncDelayCount);
            jSONObject.put("asyncCount", this.asyncDelayCount);
            jSONObject.put("delayState", this.delayState);
            jSONObject.put("random", this.randomSendTime);
            if (!TextUtils.isEmpty(this.delayStateName)) {
                jSONObject.put("stateName", this.delayStateName);
            }
            if (this.addClientKeyDuration >= 0) {
                jSONObject.put("cli_key", true);
            }
            int i3 = this.streamParserCopyCount;
            if (i3 >= 0) {
                jSONObject.put("cp_cnt", i3);
            }
            int i4 = this.responseReadType;
            if (i4 >= 0) {
                jSONObject.put("read_type", i4);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.RetrofitMetrics", "getRetrofitLog", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    private JSONObject getBaseTimingInfo() throws JSONException {
        boolean zValidateAndSetTimingValue;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("fallback", this.fallbackReason);
            if (!TextUtils.isEmpty(this.fallbackMessage)) {
                jSONObject.put("fallbackMessage", this.fallbackMessage);
            }
            jSONObject.put("reqFallback", this.requestFallbackReason);
            if (!TextUtils.isEmpty(this.requestFallbackMessage)) {
                jSONObject.put("reqFallbackMsg", this.requestFallbackMessage);
            }
            jSONObject.put("createRetrofitTime", this.appCreateRetrofitStart);
            jSONObject.put("appRequestStartTime", this.appLevelRequestStart);
            jSONObject.put("beforeAllInterceptTime", this.beforeAllInterceptors);
            jSONObject.put("callServerInterceptTime", this.callServerInterceptorTime);
            jSONObject.put("callExecuteStartTime", this.callExecuteStartTime);
            jSONObject.put("reportTime", this.retrofitLogReportTime);
            EncryptType encryptType = this.requestEncryptType;
            if (encryptType != EncryptType.ENCRYPT_NONE) {
                jSONObject.put("encrypt", encryptType.getValue());
            }
            if (!TextUtils.isEmpty(this.transactionId)) {
                jSONObject.put("transactionId", this.transactionId);
            }
            long j = this.upperAddCookieDurationUs;
            if (j >= 0) {
                jSONObject.put("upper_add_cookie_us", j);
            }
            long j2 = this.upperSaveCookieDurationUs;
            if (j2 >= 0) {
                jSONObject.put("upper_save_cookie_us", j2);
            }
            jSONObject.put("request_cookie_source", this.requestCookieSourceType);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.RetrofitMetrics", "getBaseTimingInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        boolean zValidateAndSetTimingValue2 = validateAndSetTimingValue(jSONObject, "loadServiceMethod", this.retrofitMethodInvokeTime, this.createSsHttpCallTime, true);
        long j3 = this.enqueueTime;
        if (j3 > 0) {
            zValidateAndSetTimingValue = validateAndSetTimingValue(jSONObject, "enqueueWait", j3, this.responseChainTime, zValidateAndSetTimingValue2);
        } else {
            zValidateAndSetTimingValue = validateAndSetTimingValue(jSONObject, "executeWait", this.executeTime, this.responseChainTime, zValidateAndSetTimingValue2);
        }
        RetrofitLayerMetrics.EventTimestamp eventTimestamp = this.retrofit.eventTs;
        validateAndSetTimingValue(jSONObject, "biz_start_after_cronet_start", eventTimestamp.cronetInitStart / 1000, eventTimestamp.ssHttpCallApiStart / 1000, true);
        RetrofitLayerMetrics.EventTimestamp eventTimestamp2 = this.retrofit.eventTs;
        validateAndSetTimingValue(jSONObject, "biz_start_before_cronet_end", eventTimestamp2.ssHttpCallApiEnd / 1000, eventTimestamp2.cronetInitEnd / 1000, true);
        validateAndSetTimingValue(jSONObject, "responseParse", this.toResponseStartTime, this.toResponseEndTime, validateAndSetTimingValue(jSONObject, "requestParse", this.toRequestStartTime, this.toRequestEndTime, validateAndSetTimingValue(jSONObject, "executeCall", this.executeCallStartTime, this.executeCallEndTime, zValidateAndSetTimingValue)));
        return jSONObject;
    }

    public static void setRequestLogReporterBridge(IRequestLogReporterBridge iRequestLogReporterBridge) {
        sRequestLogReporterBridge = iRequestLogReporterBridge;
    }

    public void setEncryptType(EncryptType encryptType) {
        this.requestEncryptType = encryptType;
    }

    public void setRequestExtraInfo(Object obj) {
        this.networklib.misc.requestExtraInfo = obj;
    }

    public long ConvertToWallClockTimeMs(long j) {
        RetrofitLayerMetrics.EventTimestamp eventTimestamp = this.retrofit.eventTs;
        return TTMetricsUtil.calculateWallClockTimeMs(eventTimestamp.bizInvokeRetrofitRequestInterfaceStartTime, eventTimestamp.bizInvokeRetrofitRequestInterfaceStart, j);
    }

    public void executeConnectionEnd(long j) {
        long jNanoTime = System.nanoTime();
        NetworkLibLayerMetrics networkLibLayerMetrics = this.networklib;
        networkLibLayerMetrics.eventTs.executeConnectionEnd = jNanoTime;
        networkLibLayerMetrics.innerSpan.executeConnection = jNanoTime - j;
    }

    public void setBlockingQueueSize(int i) {
        this.retrofit.misc.blockingQueueSize = i;
        this.blockingQueueSize = i;
    }

    public void setConstructConfigureAndRetryConnection(long j) {
        this.networklib.innerSpan.constructConfigureAndRetryConnection = System.nanoTime() - j;
    }

    public void setInterceptorResponseThrowable(Throwable th) {
        this.retrofit.misc.interceptorResponseThrowable = th;
        this.interceptorResponseThrowable = th;
    }

    public void setPriorityLevel(int i) {
        if (this.priorityLevel == -999) {
            this.priorityLevel = i;
        }
    }

    public void setRequestCookieSourceType(int i) {
        this.networklib.misc.requestCookieSourceType = i;
        this.requestCookieSourceType = i;
    }

    public void setRotationHostRetryInfo(JSONObject jSONObject) {
        this.networklib.misc.rotationHostRetryInfo = jSONObject;
        this.rotationHostRetryInfo = jSONObject;
    }

    public void setUpperAddCookieDurationUs(long j) {
        this.networklib.kernelSpan.upperAddCookieDurationUs = j;
        this.upperAddCookieDurationUs = j;
    }

    public void setUpperSaveCookieDurationUs(long j) {
        this.networklib.kernelSpan.upperSaveCookieDurationUs = j;
        this.upperSaveCookieDurationUs = j;
    }

    public void configureConnectionEnd(long j) {
        this.networklib.innerSpan.configureConnection = System.nanoTime() - j;
        this.prepareRequestDuration = TTMetricsUtil.nanoSecondsToMilliSeconds(this.networklib.innerSpan.configureConnection);
    }

    public void constructConnectionEnd(long j) {
        this.networklib.innerSpan.constructConnection = System.nanoTime() - j;
        this.openConnectionDuration = TTMetricsUtil.nanoSecondsToMilliSeconds(this.networklib.innerSpan.constructConnection);
    }

    public void setKernelDns(long j) {
        this.networklib.kernelSpan.dns = j;
        WeakReference<LegacyLogRecorder> weakReference = this.requestInfo;
        if (weakReference != null) {
            weakReference.get().setKernelDns(j);
        }
    }

    public void setKernelPush(long j) {
        this.networklib.kernelSpan.push = j;
        WeakReference<LegacyLogRecorder> weakReference = this.requestInfo;
        if (weakReference != null) {
            weakReference.get().setKernelPush(j);
        }
    }

    public void setKernelReceiveBody(long j) {
        this.networklib.kernelSpan.receiveBody = j;
        WeakReference<LegacyLogRecorder> weakReference = this.requestInfo;
        if (weakReference != null) {
            weakReference.get().setKernelReceiveBody(j);
        }
    }

    public void setKernelSend(long j) {
        this.networklib.kernelSpan.send = j;
        WeakReference<LegacyLogRecorder> weakReference = this.requestInfo;
        if (weakReference != null) {
            weakReference.get().setKernelSend(j);
        }
    }

    public void setKernelTCPConnect(long j) {
        this.networklib.kernelSpan.tcpConnect = j;
        WeakReference<LegacyLogRecorder> weakReference = this.requestInfo;
        if (weakReference != null) {
            weakReference.get().setKernelTCPConnect(j);
        }
    }

    public void setKernelTTFB(long j) {
        this.networklib.kernelSpan.ttfb = j;
        WeakReference<LegacyLogRecorder> weakReference = this.requestInfo;
        if (weakReference != null) {
            weakReference.get().setKernelTTFB(j);
        }
    }

    public void setKernelTls(long j) {
        this.networklib.kernelSpan.tls = j;
        WeakReference<LegacyLogRecorder> weakReference = this.requestInfo;
        if (weakReference != null) {
            weakReference.get().setKernelTls(j);
        }
    }

    public void setKernelTotal(long j) {
        this.networklib.kernelSpan.total = j;
        WeakReference<LegacyLogRecorder> weakReference = this.requestInfo;
        if (weakReference != null) {
            weakReference.get().setKernelTotal(j);
        }
    }

    public void setNetworkKernelRawRequestLog(String str) {
        this.networklib.networkKernelRawRequestLog = str;
        WeakReference<LegacyLogRecorder> weakReference = this.requestInfo;
        if (weakReference != null) {
            weakReference.get().setNetworkKernelRawRequestLog(str);
        }
    }

    public void setRequestEndAppResumeState(long j) {
        this.retrofit.misc.requestEndAppResumeState = j;
        WeakReference<LegacyLogRecorder> weakReference = this.requestInfo;
        if (weakReference != null) {
            weakReference.get().setRequestEndAppResumeState(j);
        }
    }

    public void toJson(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        WeakReference<LegacyLogRecorder> weakReference = this.requestInfo;
        if (weakReference != null) {
            weakReference.get().generateOldFormatLog(jSONObject);
        }
        generateTTNetLog(jSONObject);
    }

    private void generateTTNetLog(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("retrofit", this.retrofit.toJson());
        jSONObject2.put("networklib", this.networklib.toJson());
        jSONObject.put("ttnet", jSONObject2);
    }

    public void bizInvokeRetrofitRequestInterfaceStart(boolean z) {
        RetrofitLayerMetrics.EventTimestamp eventTimestamp = this.retrofit.eventTs;
        long jCurrentTimeMillis = System.currentTimeMillis();
        eventTimestamp.bizInvokeRetrofitRequestInterfaceStartTime = jCurrentTimeMillis;
        this.appCreateRetrofitStart = jCurrentTimeMillis;
        this.retrofit.eventTs.bizInvokeRetrofitRequestInterfaceStart = System.nanoTime();
        long jNanoSecondsToMilliSeconds = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.eventTs.bizInvokeRetrofitRequestInterfaceStart);
        this.appCreateRetrofitStartUpTime = jNanoSecondsToMilliSeconds;
        if (z) {
            this.createSsHttpCallTime = jNanoSecondsToMilliSeconds;
            this.retrofitMethodInvokeTime = jNanoSecondsToMilliSeconds;
        }
    }

    public void recordInterceptorRequestStart(Interceptor interceptor) {
        String name = interceptor.getClass().getName();
        if (!TextUtils.isEmpty(name)) {
            this.interceptorRequestInfos.add(new InterceptorInfo(name.substring(name.lastIndexOf(46) + 1), SystemClock.uptimeMillis()));
        }
    }

    public void recordInterceptorResponseEnd(Exception exc) {
        if (this.interceptorResponseInfos.size() <= 0) {
            return;
        }
        this.interceptorResponseInfos.get(r1.size() - 1).end = SystemClock.uptimeMillis();
        if (exc != null) {
            this.interceptorResponseInfos.get(r1.size() - 1).exception_name = exc.getClass().getSimpleName();
        }
    }

    public void recordInterceptorResponseStart(Interceptor interceptor) {
        String name = interceptor.getClass().getName();
        if (!TextUtils.isEmpty(name)) {
            this.interceptorResponseInfos.add(new InterceptorInfo(name.substring(name.lastIndexOf(46) + 1), SystemClock.uptimeMillis()));
        }
    }

    public void afterInterceptorExecute(Throwable th) {
        long jNanoTime = System.nanoTime();
        InterceptorRecorder.LogEntry logEntryPop = this.retrofit.interceptorRecorder.pop();
        if (logEntryPop != null) {
            if (logEntryPop.reqEndNs == -1) {
                logEntryPop.reqEndNs = jNanoTime;
                if (th != null) {
                    logEntryPop.exception_name = th.getClass().getSimpleName();
                }
            } else if (logEntryPop.rspStartNs != -1) {
                logEntryPop.rspEndNs = jNanoTime;
                if (th != null) {
                    logEntryPop.exception_name = th.getClass().getSimpleName();
                }
            }
            if (!logEntryPop.isInternalInterceptor) {
                long j = logEntryPop.rspStartNs;
                if (j != -1) {
                    long j2 = logEntryPop.rspEndNs;
                    if (j2 != -1) {
                        RetrofitLayerMetrics.BizSpan bizSpan = this.retrofit.bizSpan;
                        if (bizSpan.bizResponseInterceptor == -1) {
                            bizSpan.bizResponseInterceptor = 0L;
                        }
                        bizSpan.bizResponseInterceptor += j2 - j;
                    }
                }
            }
        }
        InterceptorRecorder.LogEntry logEntryPeek = this.retrofit.interceptorRecorder.peek();
        if (logEntryPeek == null) {
            this.retrofit.eventTs.responseInterceptorEnd = jNanoTime;
        } else {
            if (th != null) {
                return;
            }
            logEntryPeek.rspStartNs = jNanoTime;
        }
    }

    public void beforeInterceptorExecute(Interceptor interceptor) {
        String name = interceptor.getClass().getName();
        if (!TextUtils.isEmpty(name)) {
            long jNanoTime = System.nanoTime();
            InterceptorRecorder.LogEntry logEntryPeek = this.retrofit.interceptorRecorder.peek();
            if (logEntryPeek != null) {
                if (logEntryPeek.reqEndNs == -1) {
                    logEntryPeek.reqEndNs = jNanoTime;
                }
                if (!logEntryPeek.isInternalInterceptor) {
                    RetrofitLayerMetrics.BizSpan bizSpan = this.retrofit.bizSpan;
                    if (bizSpan.bizRequestInterceptor == -1) {
                        bizSpan.bizRequestInterceptor = 0L;
                    }
                    bizSpan.bizRequestInterceptor += logEntryPeek.reqEndNs - logEntryPeek.reqStartNs;
                }
            } else {
                this.retrofit.eventTs.requestInterceptorStart = jNanoTime;
                this.responseChainTime = TTMetricsUtil.nanoSecondsToMilliSeconds(jNanoTime);
                this.beforeAllInterceptors = ConvertToWallClockTimeMs(jNanoTime);
            }
            this.retrofit.interceptorRecorder.push(new InterceptorRecorder.LogEntry(name.substring(name.lastIndexOf(46) + 1), interceptor instanceof TTInternalInterceptor, jNanoTime));
        }
    }

    public void ssHttpCallApiStart(boolean z) {
        RetrofitLayerMetrics.EventTimestamp eventTimestamp = this.retrofit.eventTs;
        long jCurrentTimeMillis = System.currentTimeMillis();
        eventTimestamp.ssHttpCallApiStartTime = jCurrentTimeMillis;
        this.appLevelRequestStart = jCurrentTimeMillis;
        this.retrofit.eventTs.ssHttpCallApiStart = System.nanoTime();
        if (z) {
            this.enqueueTime = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.eventTs.ssHttpCallApiStart);
        } else {
            this.executeTime = TTMetricsUtil.nanoSecondsToMilliSeconds(this.retrofit.eventTs.ssHttpCallApiStart);
        }
        this.retrofit.misc.requestStartAppResumeState = AppActivityResumeSuspendRecorder.GetAppActivityResumeState();
        RetrofitLayerMetrics retrofitLayerMetrics = this.retrofit;
        RetrofitLayerMetrics.BizSpan bizSpan = retrofitLayerMetrics.bizSpan;
        RetrofitLayerMetrics.EventTimestamp eventTimestamp2 = retrofitLayerMetrics.eventTs;
        long j = eventTimestamp2.ssHttpCallApiStart;
        long j2 = j - eventTimestamp2.bizInvokeRetrofitRequestInterfaceEnd;
        bizSpan.waitSsHttpCallApiExecute = j2;
        long j3 = eventTimestamp2.toRequestEnd;
        if (j3 != -1 && j3 < j) {
            long j4 = retrofitLayerMetrics.innerSpan.toRequest;
            if (j4 != -1) {
                bizSpan.waitSsHttpCallApiExecute = j2 - j4;
            }
        }
    }

    public RetrofitMetrics(LegacyLogRecorder legacyLogRecorder) {
        this.requestInfo = new WeakReference<>(legacyLogRecorder);
    }

    public void copyTo(RetrofitMetrics retrofitMetrics) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (retrofitMetrics == null) {
            return;
        }
        try {
            if (this.url != null) {
                retrofitMetrics.url = new URL(this.url.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.RetrofitMetrics", "copt", "java/lang/Exception", ProfileManager.VERSION);
        }
        retrofitMetrics.isResponseStreaming = this.isResponseStreaming;
        retrofitMetrics.streamParserCopyCount = this.streamParserCopyCount;
        retrofitMetrics.responseReadType = this.responseReadType;
        retrofitMetrics.requestEncryptType = this.requestEncryptType;
        retrofitMetrics.fallbackReason = this.fallbackReason;
        retrofitMetrics.fallbackMessage = this.fallbackMessage;
        retrofitMetrics.requestFallbackReason = this.requestFallbackReason;
        retrofitMetrics.requestFallbackMessage = this.requestFallbackMessage;
        JSONObject jSONObject3 = null;
        try {
            if (this.concurrentRequest != null) {
                jSONObject2 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.concurrentRequest));
            } else {
                jSONObject2 = null;
            }
            retrofitMetrics.concurrentRequest = jSONObject2;
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ret.RetrofitMetrics", "copt", "org/json/JSONException", ProfileManager.VERSION);
        }
        retrofitMetrics.transactionId = this.transactionId;
        retrofitMetrics.isConcurrent = this.isConcurrent;
        retrofitMetrics.appCreateRetrofitStart = this.appCreateRetrofitStart;
        retrofitMetrics.appLevelRequestStart = this.appLevelRequestStart;
        retrofitMetrics.beforeAllInterceptors = this.beforeAllInterceptors;
        retrofitMetrics.callServerInterceptorTime = this.callServerInterceptorTime;
        retrofitMetrics.callExecuteStartTime = this.callExecuteStartTime;
        retrofitMetrics.retrofitLogReportTime = this.retrofitLogReportTime;
        retrofitMetrics.retrofitMethodInvokeTime = this.retrofitMethodInvokeTime;
        retrofitMetrics.createSsHttpCallTime = this.createSsHttpCallTime;
        retrofitMetrics.appCreateRetrofitStartUpTime = this.appCreateRetrofitStartUpTime;
        retrofitMetrics.enqueueTime = this.enqueueTime;
        retrofitMetrics.executeTime = this.executeTime;
        retrofitMetrics.delayState = this.delayState;
        retrofitMetrics.delayStateName = this.delayStateName;
        retrofitMetrics.delayedWithState = this.delayedWithState;
        retrofitMetrics.stateDelayTime = this.stateDelayTime;
        retrofitMetrics.syncDelayCount = this.syncDelayCount;
        retrofitMetrics.asyncDelayCount = this.asyncDelayCount;
        retrofitMetrics.delayStartTimeStamp = this.delayStartTimeStamp;
        retrofitMetrics.randomSendTime = this.randomSendTime;
        retrofitMetrics.responseChainTime = this.responseChainTime;
        retrofitMetrics.toRequestStartTime = this.toRequestStartTime;
        retrofitMetrics.toRequestEndTime = this.toRequestEndTime;
        retrofitMetrics.executeCallStartTime = this.executeCallStartTime;
        retrofitMetrics.executeCallEndTime = this.executeCallEndTime;
        retrofitMetrics.toResponseStartTime = this.toResponseStartTime;
        retrofitMetrics.toResponseEndTime = this.toResponseEndTime;
        if (this.interceptorResponseThrowable != null) {
            Throwable th = new Throwable(this.interceptorResponseThrowable.getMessage());
            th.setStackTrace(this.interceptorResponseThrowable.getStackTrace());
            retrofitMetrics.interceptorResponseThrowable = th;
        }
        if (this.requestInterceptDuration != null) {
            retrofitMetrics.requestInterceptDuration = new ConcurrentHashMap();
            for (Map.Entry<String, Long> entry : this.requestInterceptDuration.entrySet()) {
                retrofitMetrics.requestInterceptDuration.put(entry.getKey(), entry.getValue());
            }
        }
        if (this.responseInterceptDuration != null) {
            retrofitMetrics.responseInterceptDuration = new ConcurrentHashMap();
            for (Map.Entry<String, Long> entry2 : this.responseInterceptDuration.entrySet()) {
                retrofitMetrics.responseInterceptDuration.put(entry2.getKey(), entry2.getValue());
            }
        }
        retrofitMetrics.filterUrlDuration = this.filterUrlDuration;
        retrofitMetrics.addCommonParamDuration = this.addCommonParamDuration;
        retrofitMetrics.requestVerifyDuration = this.requestVerifyDuration;
        retrofitMetrics.filterDupQueryDuration = this.filterDupQueryDuration;
        retrofitMetrics.encryptRequestDuration = this.encryptRequestDuration;
        retrofitMetrics.genReqTicketDuration = this.genReqTicketDuration;
        retrofitMetrics.checkReqTicketDuration = this.checkReqTicketDuration;
        retrofitMetrics.preCdnCacheVerifyDuration = this.preCdnCacheVerifyDuration;
        retrofitMetrics.addClientKeyDuration = this.addClientKeyDuration;
        retrofitMetrics.updateClientKeyDuration = this.updateClientKeyDuration;
        retrofitMetrics.postCdnCacheVerifyDuration = this.postCdnCacheVerifyDuration;
        retrofitMetrics.commandListenerDuration = this.commandListenerDuration;
        retrofitMetrics.queryFilterDuration = this.queryFilterDuration;
        retrofitMetrics.bodyEncryptDuration = this.bodyEncryptDuration;
        if (this.extra != null) {
            retrofitMetrics.extra = new ConcurrentHashMap();
            for (Map.Entry<String, Long> entry3 : this.extra.entrySet()) {
                retrofitMetrics.extra.put(entry3.getKey(), entry3.getValue());
            }
        }
        retrofitMetrics.ttnetVersion = this.ttnetVersion;
        try {
            if (this.dispatchQueryActionInfo != null) {
                retrofitMetrics.dispatchQueryActionInfo = new JSONArray(this.dispatchQueryActionInfo.toString());
            }
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ret.RetrofitMetrics", "copt", "org/json/JSONException", ProfileManager.VERSION);
        }
        retrofitMetrics.traceCode = this.traceCode;
        retrofitMetrics.responseConvertSuccess = this.responseConvertSuccess;
        retrofitMetrics.enqueueCallbackStartTime = this.enqueueCallbackStartTime;
        retrofitMetrics.enqueueCallbackEndTime = this.enqueueCallbackEndTime;
        retrofitMetrics.executeEndTime = this.executeEndTime;
        retrofitMetrics.priorityLevel = this.priorityLevel;
        retrofitMetrics.requestPriorityLevel = this.requestPriorityLevel;
        retrofitMetrics.responseCompressType = this.responseCompressType;
        retrofitMetrics.requestCompressType = this.requestCompressType;
        try {
            if (this.requestCompressInfo != null) {
                jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.requestCompressInfo));
            } else {
                jSONObject = null;
            }
            retrofitMetrics.requestCompressInfo = jSONObject;
        } catch (JSONException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ret.RetrofitMetrics", "copt", "org/json/JSONException", ProfileManager.VERSION);
        }
        retrofitMetrics.postBodyBufferSize = this.postBodyBufferSize;
        retrofitMetrics.setThrottleNetSpeedDuration = this.setThrottleNetSpeedDuration;
        retrofitMetrics.tryNecessaryInitDuration = this.tryNecessaryInitDuration;
        retrofitMetrics.openConnectionDuration = this.openConnectionDuration;
        retrofitMetrics.prepareRequestDuration = this.prepareRequestDuration;
        retrofitMetrics.upperAddCookieDurationUs = this.upperAddCookieDurationUs;
        retrofitMetrics.upperSaveCookieDurationUs = this.upperSaveCookieDurationUs;
        retrofitMetrics.requestCookieSourceType = this.requestCookieSourceType;
        if (this.bizExtraInfo != null) {
            retrofitMetrics.bizExtraInfo = new HashMap();
            for (Map.Entry<String, Object> entry4 : this.bizExtraInfo.entrySet()) {
                retrofitMetrics.bizExtraInfo.put(entry4.getKey(), entry4.getValue());
            }
        }
        try {
            if (this.rotationHostRetryInfo != null) {
                jSONObject3 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.rotationHostRetryInfo));
            }
            retrofitMetrics.rotationHostRetryInfo = jSONObject3;
        } catch (JSONException e5) {
            CatcherTrace.reportThrowable(e5, "c.b.ret.RetrofitMetrics", "copt", "org/json/JSONException", ProfileManager.VERSION);
        }
        retrofitMetrics.blockingQueueSize = this.blockingQueueSize;
        List<InterceptorInfo> list = this.interceptorRequestInfos;
        if (list != null) {
            for (InterceptorInfo interceptorInfo : list) {
                InterceptorInfo interceptorInfo2 = new InterceptorInfo(interceptorInfo.name, interceptorInfo.start);
                interceptorInfo2.end = interceptorInfo.end;
                interceptorInfo2.exception_name = interceptorInfo.exception_name;
                retrofitMetrics.interceptorRequestInfos.add(interceptorInfo2);
            }
        }
        List<InterceptorInfo> list2 = this.interceptorResponseInfos;
        if (list2 != null) {
            for (InterceptorInfo interceptorInfo3 : list2) {
                InterceptorInfo interceptorInfo4 = new InterceptorInfo(interceptorInfo3.name, interceptorInfo3.start);
                interceptorInfo4.end = interceptorInfo3.end;
                interceptorInfo4.exception_name = interceptorInfo3.exception_name;
                retrofitMetrics.interceptorResponseInfos.add(interceptorInfo4);
            }
        }
        retrofitMetrics.hasNetworkKernelLog = this.hasNetworkKernelLog;
        retrofitMetrics.hasRetrofitLog = this.hasRetrofitLog;
        retrofitMetrics.requestInfo = this.requestInfo;
        retrofitMetrics.retrofit = this.retrofit.deepCopy();
        retrofitMetrics.networklib = this.networklib.deepCopy();
    }

    public void doReportRequestLog(Object obj, Throwable th) {
        String string;
        URL url = this.url;
        if (url != null) {
            string = url.toString();
        } else {
            string = "";
        }
        if (th == null) {
            sRequestLogReporterBridge.monitorApiOk(string, obj);
            return;
        }
        if (th instanceof TTNetExceptionStorage) {
            TTNetExceptionStorage tTNetExceptionStorage = (TTNetExceptionStorage) th;
            if (tTNetExceptionStorage.reportMonitorOk) {
                sRequestLogReporterBridge.monitorApiOk(string, obj);
            }
            if (!tTNetExceptionStorage.reportMonitorError) {
                return;
            }
            sRequestLogReporterBridge.monitorApiError(string, obj, th);
            return;
        }
        if (this.retrofit.misc.executeSsCallSuccess) {
            setInterceptorResponseThrowable(th);
            sRequestLogReporterBridge.monitorApiOk(string, obj);
        } else {
            if (!sRequestLogReporterBridge.isAllErrorReport()) {
                return;
            }
            sRequestLogReporterBridge.monitorApiError(string, obj, th);
        }
    }

    public RetrofitMetrics(long j, long j2) {
        this.appLevelRequestStart = j;
        this.beforeAllInterceptors = j2;
    }

    /* loaded from: classes21.dex */
    public class InterceptorInfo {
        public long end;
        public String exception_name;
        public String name;
        public long start;

        public InterceptorInfo(String str, long j) {
            this.name = str;
            this.start = j;
            this.end = j;
        }
    }

    private boolean validateAndSetTimingValue(JSONObject jSONObject, String str, long j, long j2, boolean z) throws JSONException {
        try {
            if (z && j <= j2) {
                jSONObject.put(str, j2 - j);
                return true;
            }
            jSONObject.put(str, -1);
            return false;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.RetrofitMetrics", "validateAndSetTimingValue", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }
}
