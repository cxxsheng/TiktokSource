package com.bytedance.retrofit2;

import O.O;
import X.C1280160jJD;
import X.C1280170jJE;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.intercept.RealInterceptorChain;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl;
import com.ss.android.ugc.aweme.lancet.NetGetStackInfoLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes21.dex */
public class SsHttpCall<T> implements Call<T>, IMetricsCollect, IRequestInfo {
    public static ICustomInterceptorControl sCustomInterceptorControl;
    public static IHttpCallPriorityControl sPriorityControl;
    public static IRequestFlagHandler sRequestFlagHandler;
    public static IHttpCallThrottleControl sThrottleControl;
    public final Object[] args;
    public final CallServerInterceptor callServerInterceptor;
    public Request delayRequest;
    public final RetrofitMetrics metrics;
    public Request originalRequest;
    public String qssStackInfo;
    public final RequestFactory<T> requestFactory;

    public interface ICustomInterceptorControl {
        List<Interceptor> getInterceptors(Request request, List<Interceptor> list);
    }

    public interface IHttpCallPriorityControl {
        int getPriority(String str, int i);
    }

    public interface IRequestFlagHandler {
        int getPriorityInContext(Request request);

        Request handleFlag(Request request);

        boolean shouldBypassInterceptor(Request request);

        boolean shouldUseCustomInterceptor(Request request);
    }

    @Override // com.bytedance.retrofit2.IMetricsCollect
    public void doCollect() {
    }

    @Override // com.bytedance.retrofit2.Call
    public void enqueue(Callback callback) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        com_bytedance_retrofit2_SsHttpCall_com_ss_android_ugc_aweme_lancet_NetGetStackInfoLancet_enqueue(this, callback);
    }

    @Override // com.bytedance.retrofit2.Call
    public SsResponse execute() {
        return com_bytedance_retrofit2_SsHttpCall_com_ss_android_ugc_aweme_lancet_NetIOCheckLancet_execute(this);
    }

    public RetrofitMetrics getRetrofitMetrics() {
        return this.metrics;
    }

    public class AsyncRequestRunnable implements SsRunnable {
        public CallbackRunnable _d_p;
        public final Callback<T> callback;
        public final ExpandCallback expandCallback;

        @Override // com.bytedance.retrofit2.SsRunnable
        public int getRequestDelayTime() {
            return 0;
        }

        @Override // com.bytedance.retrofit2.SsRunnable
        public RetrofitMetrics getRetrofitMetrics() {
            return SsHttpCall.this.getRetrofitMetrics();
        }

        @Override // com.bytedance.retrofit2.SsRunnable
        public boolean isStreaming() {
            return SsHttpCall.this.isStreaming().booleanValue();
        }

        @Override // com.bytedance.retrofit2.SsRunnable
        public int priority() {
            Request request;
            int priorityInContext;
            IRequestFlagHandler iRequestFlagHandler = SsHttpCall.sRequestFlagHandler;
            if (iRequestFlagHandler != null && (priorityInContext = iRequestFlagHandler.getPriorityInContext(SsHttpCall.this.originalRequest)) != -999) {
                SsHttpCall.this.metrics.setPriorityLevel(priorityInContext);
                return priorityInContext;
            }
            IHttpCallPriorityControl iHttpCallPriorityControl = SsHttpCall.sPriorityControl;
            if (iHttpCallPriorityControl != null && (request = SsHttpCall.this.originalRequest) != null) {
                int priority = iHttpCallPriorityControl.getPriority(request.getPath(), SsHttpCall.this.requestFactory.priorityLevel);
                SsHttpCall.this.metrics.setPriorityLevel(priority);
                return priority;
            }
            SsHttpCall ssHttpCall = SsHttpCall.this;
            Request request2 = ssHttpCall.originalRequest;
            if (request2 != null) {
                return request2.getPriorityLevel();
            }
            return ssHttpCall.requestFactory.priorityLevel;
        }

        @Override // java.lang.Runnable
        public void run() {
            SsResponse responseWithInterceptorChain;
            WeakReference<Throwable> weakReference;
            try {
                SsHttpCall.this.metrics.requestRealStart();
                responseWithInterceptorChain = SsHttpCall.this.getResponseWithInterceptorChain();
                IHttpCallThrottleControl iHttpCallThrottleControl = SsHttpCall.sThrottleControl;
                if (iHttpCallThrottleControl != null) {
                    iHttpCallThrottleControl.notifyRequestCompleted(SsHttpCall.this.delayRequest);
                }
                SsHttpCall.this.metrics.bizReceiveResponseHeader();
                SsHttpCall.this.metrics.enqueueCallbackStart();
                weakReference = SsHttpCall.this.metrics.retrofit.misc.requestException;
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.ret.SsHttpCall$AsyncRequestRunnable", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    SsHttpCall.this.metrics.retrofit.misc.requestException = new WeakReference<>(th);
                    IHttpCallThrottleControl iHttpCallThrottleControl2 = SsHttpCall.sThrottleControl;
                    if (iHttpCallThrottleControl2 != null) {
                        iHttpCallThrottleControl2.notifyRequestCompleted(SsHttpCall.this.delayRequest);
                    }
                    SsHttpCall.this.metrics.bizReceiveResponseHeader();
                    SsHttpCall.this.metrics.enqueueCallbackStart();
                    WeakReference<Throwable> weakReference2 = SsHttpCall.this.metrics.retrofit.misc.requestException;
                    if (weakReference2 == null || weakReference2.get() == null) {
                        callSuccess(null);
                    }
                } catch (Throwable th2) {
                    IHttpCallThrottleControl iHttpCallThrottleControl3 = SsHttpCall.sThrottleControl;
                    if (iHttpCallThrottleControl3 != null) {
                        iHttpCallThrottleControl3.notifyRequestCompleted(SsHttpCall.this.delayRequest);
                    }
                    SsHttpCall.this.metrics.bizReceiveResponseHeader();
                    SsHttpCall.this.metrics.enqueueCallbackStart();
                    WeakReference<Throwable> weakReference3 = SsHttpCall.this.metrics.retrofit.misc.requestException;
                    if (weakReference3 != null && weakReference3.get() != null) {
                        callFailure(SsHttpCall.this.metrics.retrofit.misc.requestException.get());
                    } else {
                        callSuccess(null);
                    }
                    SsHttpCall.this.metrics.enqueueCallbackEnd();
                    SsHttpCall.this.metrics.markRetrofitLayerLogCollected();
                    throw th2;
                }
            }
            if (weakReference != null && weakReference.get() != null) {
                callFailure(SsHttpCall.this.metrics.retrofit.misc.requestException.get());
            } else {
                callSuccess(responseWithInterceptorChain);
            }
            SsHttpCall.this.metrics.enqueueCallbackEnd();
            SsHttpCall.this.metrics.markRetrofitLayerLogCollected();
        }

        private void callFailure(Throwable th) {
            try {
                this.callback.onFailure(SsHttpCall.this, th);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ret.SsHttpCall$AsyncRequestRunnable", "callFailure", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
        }

        private void callSuccess(SsResponse<T> ssResponse) {
            try {
                this.callback.onResponse(SsHttpCall.this, ssResponse);
                ExpandCallback expandCallback = this.expandCallback;
                if (expandCallback != null) {
                    expandCallback.onAsyncResponse(SsHttpCall.this, ssResponse);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ret.SsHttpCall$AsyncRequestRunnable", "callSuccess", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }

        public AsyncRequestRunnable(Callback<T> callback) {
            ExpandCallback expandCallback;
            this.callback = callback;
            if (callback instanceof ExpandCallback) {
                expandCallback = (ExpandCallback) callback;
            } else {
                expandCallback = null;
            }
            this.expandCallback = expandCallback;
        }
    }

    @Override // com.bytedance.retrofit2.Call
    public void cancel() {
        CallServerInterceptor callServerInterceptor = this.callServerInterceptor;
        if (callServerInterceptor != null) {
            callServerInterceptor.cancel();
        }
    }

    @Override // com.bytedance.retrofit2.IRequestInfo
    public Object getRequestInfo() {
        CallServerInterceptor callServerInterceptor = this.callServerInterceptor;
        if (callServerInterceptor != null) {
            return callServerInterceptor.getRequestInfo();
        }
        return null;
    }

    @Override // com.bytedance.retrofit2.Call
    public boolean isCanceled() {
        CallServerInterceptor callServerInterceptor = this.callServerInterceptor;
        if (callServerInterceptor != null && callServerInterceptor.isCanceled()) {
            return true;
        }
        return false;
    }

    public Boolean isStreaming() {
        return Boolean.valueOf(this.requestFactory.isResponseStreaming);
    }

    @Override // com.bytedance.retrofit2.Call
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public SsHttpCall<T> m625clone() {
        return new SsHttpCall<>(this.requestFactory, this.args);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d  */
    @Override // com.bytedance.retrofit2.Call
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isExecuted() {
        /*
            r1 = this;
            monitor-enter(r1)
            com.bytedance.retrofit2.CallServerInterceptor r0 = r1.callServerInterceptor     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Ld
            boolean r0 = r0.isExecuted()     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            monitor-exit(r1)
            return r0
        L10:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.retrofit2.SsHttpCall.isExecuted():boolean");
    }

    @Override // com.bytedance.retrofit2.Call
    public Request request() {
        Request request;
        CallServerInterceptor callServerInterceptor = this.callServerInterceptor;
        if (callServerInterceptor != null && (request = callServerInterceptor.request()) != null) {
            return request;
        }
        ensureOriginalRequestCreated();
        return this.originalRequest;
    }

    public SsResponse getResponseWithInterceptorChain() {
        SsResponse ssResponseProceed;
        Logger.debug();
        List<Interceptor> listConstructInterceptorList = constructInterceptorList();
        if (Logger.debug()) {
            this.originalRequest = addDebugMetricsInfoToRequest(this.originalRequest);
        }
        RealInterceptorChain realInterceptorChain = new RealInterceptorChain(listConstructInterceptorList, 0, this.originalRequest, this);
        if (RealInterceptorChain.isProceedWithoutHookEnabled()) {
            ssResponseProceed = realInterceptorChain.proceedWithoutHook(this.originalRequest);
        } else {
            ssResponseProceed = realInterceptorChain.proceed(this.originalRequest);
        }
        ssResponseProceed.setRetrofitMetrics(this.metrics);
        return ssResponseProceed;
    }

    private List<Interceptor> constructInterceptorList() {
        IRequestFlagHandler iRequestFlagHandler;
        LinkedList linkedList = new LinkedList();
        IRequestFlagHandler iRequestFlagHandler2 = sRequestFlagHandler;
        if (iRequestFlagHandler2 != null) {
            this.originalRequest = iRequestFlagHandler2.handleFlag(this.originalRequest);
        }
        if (sCustomInterceptorControl != null && (iRequestFlagHandler = sRequestFlagHandler) != null && iRequestFlagHandler.shouldUseCustomInterceptor(this.originalRequest)) {
            List<Interceptor> interceptors = sCustomInterceptorControl.getInterceptors(this.originalRequest, this.requestFactory.interceptors);
            if (interceptors != null) {
                linkedList.addAll(interceptors);
            }
        } else if (shouldAddInterceptors(this.originalRequest)) {
            linkedList.addAll(this.requestFactory.interceptors);
        }
        linkedList.add(this.callServerInterceptor);
        return linkedList;
    }

    private synchronized void ensureOriginalRequestCreated() {
        if (this.originalRequest != null) {
            return;
        }
        try {
            this.metrics.toRequestStart();
            this.originalRequest = this.requestFactory.toRequest(null, this.args);
            this.metrics.toRequestEnd();
            Request request = this.originalRequest;
            if (request != null) {
                request.setMetrics(this.metrics);
                Logger.debug();
                return;
            }
            throw new RuntimeException("Unable to create request.");
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.SsHttpCall", "ensureOriginalRequestCreated", "java/io/IOException", ProfileManager.VERSION);
            throw new RuntimeException("Unable to create request.", e);
        }
    }

    public SsResponse<T> com_bytedance_retrofit2_SsHttpCall__execute$___twin___() {
        this.metrics.ssHttpCallApiStart(false);
        ensureOriginalRequestCreated();
        try {
            IHttpCallThrottleControl iHttpCallThrottleControl = sThrottleControl;
            if (iHttpCallThrottleControl != null) {
                Request originalRequestProperties = iHttpCallThrottleControl.setOriginalRequestProperties(this.originalRequest);
                this.originalRequest = originalRequestProperties;
                this.delayRequest = originalRequestProperties;
                sThrottleControl.maybeDropRequestOrBlockingDelay(originalRequestProperties);
            }
            this.metrics.requestRealStart();
            return getResponseWithInterceptorChain();
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.ret.SsHttpCall", "com_bytedance_retrofit2_SsHttpCall__execute$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                this.metrics.retrofit.misc.requestException = new WeakReference<>(th);
                throw th;
            } finally {
                IHttpCallThrottleControl iHttpCallThrottleControl2 = sThrottleControl;
                if (iHttpCallThrottleControl2 != null) {
                    iHttpCallThrottleControl2.notifyRequestCompleted(this.delayRequest);
                }
                this.metrics.bizReceiveResponseHeader();
                this.metrics.ssHttpCallApiEnd();
                this.metrics.markRetrofitLayerLogCollected();
            }
        }
    }

    public static void setCustomInterceptorControl(ICustomInterceptorControl iCustomInterceptorControl) {
        sCustomInterceptorControl = iCustomInterceptorControl;
    }

    public static void setPriorityControl(IHttpCallPriorityControl iHttpCallPriorityControl) {
        sPriorityControl = iHttpCallPriorityControl;
    }

    public static void setRequestFlagHandler(IRequestFlagHandler iRequestFlagHandler) {
        sRequestFlagHandler = iRequestFlagHandler;
    }

    public static void setThrottleControl(IHttpCallThrottleControl iHttpCallThrottleControl) {
        sThrottleControl = iHttpCallThrottleControl;
    }

    public T toResponseBody(TypedInput typedInput) {
        return this.requestFactory.toResponse(typedInput);
    }

    public boolean setThrottleNetSpeed(long j) {
        CallServerInterceptor callServerInterceptor = this.callServerInterceptor;
        if (callServerInterceptor != null) {
            return callServerInterceptor.setThrottleNetSpeed(j);
        }
        return false;
    }

    private boolean shouldAddInterceptors(Request request) {
        if (request.isPureRequest()) {
            return false;
        }
        IRequestFlagHandler iRequestFlagHandler = sRequestFlagHandler;
        if (iRequestFlagHandler != null && iRequestFlagHandler.shouldBypassInterceptor(request)) {
            return false;
        }
        return true;
    }

    private Request addDebugMetricsInfoToRequest(Request request) {
        if (request.getMetrics().stateDelayTime >= 0) {
            Request.Builder builderNewBuilder = request.newBuilder();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(request.getHeaders());
            arrayList.add(new Header("state-delay", String.valueOf(request.getMetrics().stateDelayTime)));
            builderNewBuilder.headers(arrayList);
            return builderNewBuilder.build();
        }
        return request;
    }

    public static SsResponse com_bytedance_retrofit2_SsHttpCall_com_ss_android_ugc_aweme_lancet_NetGetStackInfoLancet_execute(SsHttpCall ssHttpCall) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C1280160jJD c1280160jJD = (C1280160jJD) SettingsManager.getInstance().getValueSafely("net_res_settings_config", C1280160jJD.class, C1280170jJE.LIZ);
        if (System.currentTimeMillis() - NetGetStackInfoLancet.STARTUP_TIME.longValue() <= 60000 && c1280160jJD != null && c1280160jJD.LIZ && new SecureRandom().nextInt(100) < c1280160jJD.LIZJ) {
            try {
                Field declaredField = ssHttpCall.getClass().getDeclaredField("qssStackInfo");
                declaredField.setAccessible(true);
                declaredField.set(ssHttpCall, NetGetStackInfoLancet.getStackTraceToString());
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.SsHttpCall", "com_bytedance_retrofit2_SsHttpCall_com_ss_android_ugc_aweme_lancet_NetGetStackInfoLancet_execute", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            } catch (NoSuchFieldException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ret.SsHttpCall", "com_bytedance_retrofit2_SsHttpCall_com_ss_android_ugc_aweme_lancet_NetGetStackInfoLancet_execute", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            }
        }
        return ssHttpCall.com_bytedance_retrofit2_SsHttpCall__execute$___twin___();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SsResponse com_bytedance_retrofit2_SsHttpCall_com_ss_android_ugc_aweme_lancet_NetIOCheckLancet_execute(SsHttpCall ssHttpCall) throws NoSuchFieldException, SecurityException {
        String url;
        String method = "";
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            return com_bytedance_retrofit2_SsHttpCall_com_ss_android_ugc_aweme_lancet_NetGetStackInfoLancet_execute(ssHttpCall);
        }
        try {
            Field declaredField = SsResponse.class.getDeclaredField("originalRequest");
            declaredField.setAccessible(true);
            Request request = (Request) declaredField.get((SsResponse) ssHttpCall);
            url = request.getUrl();
            try {
                method = request.getMethod();
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.ret.SsHttpCall", "com_bytedance_retrofit2_SsHttpCall_com_ss_android_ugc_aweme_lancet_NetIOCheckLancet_execute", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(O.C("UI线程执行了网络请求，请尽快处理，url#method=", url, "#", method));
            }
        } catch (Exception e2) {
            e = e2;
            url = "";
        }
        throw new RuntimeException(O.C("UI线程执行了网络请求，请尽快处理，url#method=", url, "#", method));
    }

    public void com_bytedance_retrofit2_SsHttpCall__enqueue$___twin___(Callback<T> callback) {
        WeakReference<Throwable> weakReference;
        Throwable th;
        if (callback != null) {
            if (!isExecuted()) {
                this.metrics.ssHttpCallApiStart(true);
                AsyncRequestRunnable asyncRequestRunnable = new AsyncRequestRunnable(callback);
                try {
                    ensureOriginalRequestCreated();
                    IHttpCallThrottleControl iHttpCallThrottleControl = sThrottleControl;
                    if (iHttpCallThrottleControl != null) {
                        Request originalRequestProperties = iHttpCallThrottleControl.setOriginalRequestProperties(this.originalRequest);
                        this.originalRequest = originalRequestProperties;
                        this.delayRequest = originalRequestProperties;
                        if (sThrottleControl.maybeDropRequestOrAsyncDelay(originalRequestProperties, this.requestFactory.httpExecutor, asyncRequestRunnable)) {
                            if (weakReference != null) {
                                if (th != null) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    this.requestFactory.httpExecutor.execute(asyncRequestRunnable);
                    this.metrics.ssHttpCallApiEnd();
                    WeakReference<Throwable> weakReference2 = this.metrics.retrofit.misc.requestException;
                    if (weakReference2 == null || weakReference2.get() == null) {
                        return;
                    }
                } catch (Throwable th2) {
                    try {
                        CatcherTrace.reportThrowable(th2, "c.b.ret.SsHttpCall", "com_bytedance_retrofit2_SsHttpCall__enqueue$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                        this.metrics.retrofit.misc.requestException = new WeakReference<>(th2);
                        this.metrics.enqueueCallbackStart();
                        callback.onFailure(this, th2);
                        this.metrics.enqueueCallbackEnd();
                        IHttpCallThrottleControl iHttpCallThrottleControl2 = sThrottleControl;
                        if (iHttpCallThrottleControl2 != null) {
                            iHttpCallThrottleControl2.notifyRequestCompleted(this.delayRequest);
                        }
                        this.metrics.ssHttpCallApiEnd();
                        WeakReference<Throwable> weakReference3 = this.metrics.retrofit.misc.requestException;
                        if (weakReference3 == null || weakReference3.get() == null) {
                            return;
                        }
                    } finally {
                        this.metrics.ssHttpCallApiEnd();
                        weakReference = this.metrics.retrofit.misc.requestException;
                        if (weakReference != null && weakReference.get() != null) {
                            this.metrics.markNetworkKernelLogCollected();
                            this.metrics.markRetrofitLayerLogCollected();
                        }
                    }
                }
                this.metrics.markNetworkKernelLogCollected();
                this.metrics.markRetrofitLayerLogCollected();
                return;
            }
            throw new IllegalStateException("Already executed.");
        }
        throw new NullPointerException("callback == null");
    }

    public SsHttpCall(RequestFactory<T> requestFactory, Object[] objArr) {
        this.requestFactory = requestFactory;
        this.args = objArr;
        this.callServerInterceptor = new CallServerInterceptor(requestFactory);
        RetrofitMetrics retrofitMetricsCloneMetrics = requestFactory.getRetrofitMetrics().cloneMetrics();
        this.metrics = retrofitMetricsCloneMetrics;
        retrofitMetricsCloneMetrics.bizInvokeRetrofitRequestInterfaceEnd();
    }

    public static void com_bytedance_retrofit2_SsHttpCall_com_ss_android_ugc_aweme_lancet_NetGetStackInfoLancet_enqueue(SsHttpCall ssHttpCall, Callback callback) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C1280160jJD c1280160jJD = (C1280160jJD) SettingsManager.getInstance().getValueSafely("net_res_settings_config", C1280160jJD.class, C1280170jJE.LIZ);
        if (System.currentTimeMillis() - NetGetStackInfoLancet.STARTUP_TIME.longValue() <= 60000 && c1280160jJD != null && c1280160jJD.LIZ && new SecureRandom().nextInt(100) < c1280160jJD.LIZJ) {
            try {
                Field declaredField = ssHttpCall.getClass().getDeclaredField("qssStackInfo");
                declaredField.setAccessible(true);
                declaredField.set(ssHttpCall, (ThreadMethodProxy.currentThread().getId() + ";;" + System.currentTimeMillis() + "\n") + NetGetStackInfoLancet.getStackTraceToString());
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.ret.SsHttpCall", "com_bytedance_retrofit2_SsHttpCall_com_ss_android_ugc_aweme_lancet_NetGetStackInfoLancet_enqueue", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            } catch (NoSuchFieldException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ret.SsHttpCall", "com_bytedance_retrofit2_SsHttpCall_com_ss_android_ugc_aweme_lancet_NetGetStackInfoLancet_enqueue", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            }
        }
        ssHttpCall.com_bytedance_retrofit2_SsHttpCall__enqueue$___twin___(callback);
    }

    public void cancelNormalRequest(boolean z, Throwable th, boolean z2) {
        CallServerInterceptor callServerInterceptor = this.callServerInterceptor;
        if (callServerInterceptor != null) {
            callServerInterceptor.cancelNormalRequest(z, th, z2);
        }
    }
}
