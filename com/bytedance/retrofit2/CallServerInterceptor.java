package com.bytedance.retrofit2;

import X.C1241500iIr;
import X.C1259950imc;
import X.C1292650jdM;
import X.C997103oM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.cache.ICacheServer;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.client.SsCall;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.ttnet.TTInternalInterceptor;
import com.ss.android.token.TTTokenMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.experiment.ALogControlOptAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.network.NetworkUtilsLancet;
import com.ss.android.ugc.aweme.services.ApiMonitorService;
import java.io.IOException;
import java.util.List;

/* loaded from: classes21.dex */
public class CallServerInterceptor<T> implements TTInternalInterceptor, IMetricsCollect, IRequestInfo {
    public volatile boolean mCanceled;
    public Throwable mCreationFailure;
    public volatile boolean mExecuted;
    public Request mOriginalRequest;
    public volatile SsCall mRawCall;
    public final RequestFactory<T> mRequestFactory;
    public volatile long mThrottleNetSpeed;

    public static SsResponse com_bytedance_retrofit2_CallServerInterceptor_1073868077_com_bytedance_retrofit2_CallServerInterceptor_parseResponse(CallServerInterceptor callServerInterceptor, Response response, RetrofitMetrics retrofitMetrics) {
        if (HeliosOptimize.shouldSkip(8400101, callServerInterceptor)) {
            return callServerInterceptor.parseResponse(response, retrofitMetrics);
        }
        Object[] objArr = {response, retrofitMetrics};
        if (HeliosOptimize.shouldSkip(8400101, callServerInterceptor, objArr)) {
            return callServerInterceptor.parseResponse(response, retrofitMetrics);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Lcom/bytedance/retrofit2/client/Response;Lcom/bytedance/retrofit2/RetrofitMetrics;)Lcom/bytedance/retrofit2/SsResponse;");
        extraInfo.setHashTokenValue(1073868077);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400101, "com/bytedance/retrofit2/CallServerInterceptor", "parseResponse", callServerInterceptor, objArr, "com.bytedance.retrofit2.SsResponse", extraInfo);
        return resultPreInvoke.isIntercept() ? (SsResponse) resultPreInvoke.getReturnValue() : callServerInterceptor.parseResponse(response, retrofitMetrics);
    }

    private SsCall createRawCall(Request request) {
        return com_bytedance_retrofit2_CallServerInterceptor_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_createRawCall(this, request);
    }

    private Response executeCall(SsCall ssCall) {
        return com_bytedance_retrofit2_CallServerInterceptor_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_executeCall(this, ssCall);
    }

    @Override // com.bytedance.retrofit2.IMetricsCollect
    public void doCollect() {
    }

    public SsResponse parseResponse(Response response, RetrofitMetrics retrofitMetrics) {
        return com_bytedance_retrofit2_CallServerInterceptor_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_parseResponse(this, response, retrofitMetrics);
    }

    public boolean isCanceled() {
        return this.mCanceled;
    }

    public Request request() {
        return this.mOriginalRequest;
    }

    public synchronized boolean isExecuted() {
        return this.mExecuted;
    }

    public void cancel() {
        this.mCanceled = true;
        if (this.mRawCall != null) {
            this.mRawCall.cancel();
        }
    }

    public synchronized void resetExecuted() {
        this.mExecuted = false;
    }

    @Override // com.bytedance.retrofit2.IRequestInfo
    public Object getRequestInfo() {
        if (this.mRawCall instanceof IRequestInfo) {
            return ((IRequestInfo) this.mRawCall).getRequestInfo();
        }
        return null;
    }

    public CallServerInterceptor(RequestFactory<T> requestFactory) {
        this.mRequestFactory = requestFactory;
    }

    public Response com_bytedance_retrofit2_CallServerInterceptor__executeCall$___twin___(SsCall ssCall) {
        return ssCall.execute();
    }

    public SsCall com_bytedance_retrofit2_CallServerInterceptor__createRawCall$___twin___(Request request) {
        return this.mRequestFactory.clientProvider.get().newSsCall(request);
    }

    public boolean setThrottleNetSpeed(long j) {
        this.mThrottleNetSpeed = j;
        if (this.mRawCall != null) {
            return this.mRawCall.setThrottleNetSpeed(j);
        }
        return false;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public SsResponse intercept(Interceptor.Chain chain) throws Exception {
        Response responseExecuteCall;
        Response responsePutCacheResponse;
        Request request = chain.request();
        this.mOriginalRequest = request;
        request.getMetrics().callServerInterceptorStart();
        this.mOriginalRequest.getMetrics().setPriorityLevel(this.mOriginalRequest.getPriorityLevel());
        this.mOriginalRequest.getMetrics().requestPriorityLevel = this.mOriginalRequest.getRequestPriorityLevel();
        synchronized (this) {
            if (!this.mExecuted) {
                this.mExecuted = true;
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        Throwable th = this.mCreationFailure;
        if (th != null) {
            if (th instanceof IOException) {
                throw th;
            }
            throw new Exception(this.mCreationFailure);
        }
        ICacheServer iCacheServer = this.mRequestFactory.cacheServer;
        if (iCacheServer != null) {
            responseExecuteCall = iCacheServer.getCacheResponse(this.mOriginalRequest);
            if (responseExecuteCall != null) {
                this.mOriginalRequest.getMetrics().recordInterceptorRequestEnd();
                this.mOriginalRequest.getMetrics().lowestInterceptorRequestEnd();
            }
        } else {
            responseExecuteCall = null;
        }
        if (responseExecuteCall == null) {
            try {
                this.mRawCall = createRawCall(this.mOriginalRequest);
                if (this.mThrottleNetSpeed > 0) {
                    this.mRawCall.setThrottleNetSpeed(this.mThrottleNetSpeed);
                }
                if (this.mCanceled) {
                    this.mRawCall.cancel();
                }
                List<Header> listHeaders = this.mOriginalRequest.headers("content-encoding");
                if (listHeaders != null && listHeaders.size() > 0) {
                    this.mOriginalRequest.getMetrics().requestCompressType = this.mOriginalRequest.headers("content-encoding").get(0).getValue();
                }
                try {
                    this.mOriginalRequest.getMetrics().recordInterceptorRequestEnd();
                    this.mOriginalRequest.getMetrics().lowestInterceptorRequestEnd();
                    this.mOriginalRequest.getMetrics().executeSsCallStart();
                    responseExecuteCall = executeCall(this.mRawCall);
                    this.mOriginalRequest.getMetrics().executeSsCallEnd();
                    this.mOriginalRequest.getMetrics().lowestInterceptorResponseStart();
                    this.mOriginalRequest.getMetrics().recordInterceptorResponseStart(this);
                    this.mOriginalRequest.getMetrics().retrofit.misc.executeSsCallSuccess = true;
                    ICacheServer iCacheServer2 = this.mRequestFactory.cacheServer;
                    if (iCacheServer2 != null && (responsePutCacheResponse = iCacheServer2.putCacheResponse(this.mOriginalRequest, responseExecuteCall)) != null) {
                        responseExecuteCall = responsePutCacheResponse;
                    }
                } catch (Throwable th2) {
                    this.mOriginalRequest.getMetrics().executeSsCallEnd();
                    this.mOriginalRequest.getMetrics().lowestInterceptorResponseStart();
                    this.mOriginalRequest.getMetrics().recordInterceptorResponseStart(this);
                    throw th2;
                }
            } catch (IOException e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.ret.CallServerInterceptor", "int", "java/io/IOException", ProfileManager.VERSION);
                this.mCreationFailure = e;
                throw e;
            } catch (RuntimeException e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.ret.CallServerInterceptor", "int", "java/io/IOException", ProfileManager.VERSION);
                this.mCreationFailure = e;
                throw e;
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.ret.CallServerInterceptor", "int", "java/lang/Throwable", ProfileManager.VERSION);
                this.mCreationFailure = th3;
                if (th3 instanceof Exception) {
                    throw th3;
                }
                throw new Exception(th3);
            }
        }
        List<Header> listHeaders2 = responseExecuteCall.headers("content-encoding");
        if (listHeaders2 != null) {
            this.mOriginalRequest.getMetrics().responseCompressType = listHeaders2.get(0).getValue();
        }
        return com_bytedance_retrofit2_CallServerInterceptor_1073868077_com_bytedance_retrofit2_CallServerInterceptor_parseResponse(this, responseExecuteCall, this.mOriginalRequest.getMetrics());
    }

    public static Response com_bytedance_retrofit2_CallServerInterceptor_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_executeCall(CallServerInterceptor callServerInterceptor, SsCall ssCall) throws Exception {
        Request request = callServerInterceptor.mOriginalRequest;
        NetworkUtilsLancet.statNetworkStart(request);
        try {
            return callServerInterceptor.com_bytedance_retrofit2_CallServerInterceptor__executeCall$___twin___(ssCall);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.CallServerInterceptor", "com_bytedance_retrofit2_CallServerInterceptor_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_executeCall", "java/lang/Exception", ProfileManager.VERSION);
            if (request != null) {
                C1292650jdM c1292650jdM = C1292650jdM.LIZ;
                C1292650jdM.LIZ(request, e);
            }
            throw e;
        }
    }

    public static SsCall com_bytedance_retrofit2_CallServerInterceptor_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_createRawCall(CallServerInterceptor callServerInterceptor, Request request) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SsCall ssCallCom_bytedance_retrofit2_CallServerInterceptor__createRawCall$___twin___ = callServerInterceptor.com_bytedance_retrofit2_CallServerInterceptor__createRawCall$___twin___(request);
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJ && NetworkUtilsLancet.getFeedRequestVersion(request) != -1) {
            c1259950imc.LJ(System.currentTimeMillis() - jCurrentTimeMillis, "feed_create_sslcall");
        }
        if (!((Boolean) ALogControlOptAB.LIZ.getValue()).booleanValue()) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createRawCall: start for->");
                sb.append(request.getUrl());
                CrashlyticsWrapper.log(3, "API_URL", StringBuilderCache.release(sb));
                return ssCallCom_bytedance_retrofit2_CallServerInterceptor__createRawCall$___twin___;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.CallServerInterceptor", "com_bytedance_retrofit2_CallServerInterceptor_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_createRawCall", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
        return ssCallCom_bytedance_retrofit2_CallServerInterceptor__createRawCall$___twin___;
    }

    public SsResponse<T> com_bytedance_retrofit2_CallServerInterceptor__parseResponse$___twin___(Response response, RetrofitMetrics retrofitMetrics) throws IOException {
        if (response != null) {
            TypedInput body = response.getBody();
            int status = response.getStatus();
            if (status >= 200 && status < 300) {
                if (status != 204 && status != 205) {
                    if (retrofitMetrics != null) {
                        try {
                            retrofitMetrics.toSsResponseStart();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ret.CallServerInterceptor", "com_bytedance_retrofit2_CallServerInterceptor__parseResponse$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                            if (retrofitMetrics != null) {
                                retrofitMetrics.responseConvertSuccess = false;
                            }
                            throw th;
                        }
                    }
                    try {
                        return SsResponse.success(this.mRequestFactory.toResponse(body), response);
                    } finally {
                        if (retrofitMetrics != null) {
                            retrofitMetrics.toSsResponseEnd();
                        }
                    }
                }
                return SsResponse.success(null, response);
            }
            return SsResponse.error(body, response);
        }
        throw new IOException("SsResponse is null");
    }

    public void cancelNormalRequest(boolean z, Throwable th, boolean z2) {
        cancel();
        this.mCanceled = z;
    }

    public static SsResponse com_bytedance_retrofit2_CallServerInterceptor_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_parseResponse(CallServerInterceptor callServerInterceptor, Response response, RetrofitMetrics retrofitMetrics) {
        Request request = callServerInterceptor.mOriginalRequest;
        boolean z = C997103oM.LIZ.LJ;
        boolean z2 = !C1241500iIr.LIZ;
        NetworkUtilsLancet.statParseStart(request, z, z2);
        try {
            SsResponse<T> ssResponseCom_bytedance_retrofit2_CallServerInterceptor__parseResponse$___twin___ = callServerInterceptor.com_bytedance_retrofit2_CallServerInterceptor__parseResponse$___twin___(response, retrofitMetrics);
            NetworkUtilsLancet.statParseEnd(request, z, z2);
            if (request != null) {
                ApiMonitorService.Companion.getInstance().addALog(request.getUrl(), ssResponseCom_bytedance_retrofit2_CallServerInterceptor__parseResponse$___twin___);
            }
            return ssResponseCom_bytedance_retrofit2_CallServerInterceptor__parseResponse$___twin___;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ret.CallServerInterceptor", "com_bytedance_retrofit2_CallServerInterceptor_com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_parseResponse", "java/lang/Throwable", ProfileManager.VERSION);
            if ((th instanceof ApiServerException) && response != null && th.getErrorCode() == 8) {
                TTTokenMonitor.LJII(response.getUrl(), response.getHeaders(), AccountProxyService.userService().isLogin());
            }
            throw th;
        }
    }
}
