package com.bytedance.ies.ckresource_combined_impl.tasks;

import X.AbstractC2317351FgY;
import X.C2317751FhC;
import X.C2318031Fhe;
import X.C2318661Fif;
import X.InterfaceC2317801FhH;
import android.accounts.NetworkErrorException;
import android.util.Pair;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.ies.ckresource_combined_impl.tasks.CKNetworkTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.ckresource.CkABConfig;
import com.ss.ugc.android.davinciresource.jni.CKHttpRequest;
import com.ss.ugc.android.davinciresource.jni.CKHttpResponse;
import com.ss.ugc.android.davinciresource.jni.CKLogger;
import com.ss.ugc.android.davinciresource.jni.CKMonitor;
import com.ss.ugc.android.davinciresource.jni.CKMonitorParams;
import com.ss.ugc.android.davinciresource.jni.CKNetworkManagerWrapper;
import com.ss.ugc.android.davinciresource.jni.CKRequestCallback;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import com.ss.ugc.effectplatform.exception.JsonException;
import com.ss.ugc.effectplatform.exception.NetException;
import com.ss.ugc.effectplatform.exception.StatusCodeException;
import com.ss.ugc.effectplatform.listener.CallbackManager;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.task.BaseTask;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public abstract class CKNetworkTask<T, R extends AbstractC2317351FgY<T>> extends BaseTask {
    public String LJIIIZ;
    public final CKHttpRequest LJIIJ;
    public final CallbackManager LJIIJJI;
    public final String LJIIL;
    public final InterfaceC2317801FhH LJIILIIL;

    public abstract R LJIILIIL(String str);

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
        LJIIIIZZ(new ALambdaS881S0100000_50((CKNetworkTask) this, 94));
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() throws NetworkErrorException, IOException {
        CkABConfig ckABConfig = CkABConfig.INSTANCE;
        if (!ckABConfig.isClientHttpRequest() && CKNetworkManagerWrapper.getNetworkManager() == null) {
            CKLogger.obtain().e("CKNetworkManager is null!!! Please check if CKConfig.context is null either, see CKResource.init()");
            this.LJIIJ.getUrl();
            ExceptionResult exceptionResult = new ExceptionResult(-60001);
            exceptionResult.LIZIZ = "CKNetworkManager is null!!! Please check if CKConfig.context is null either, see CKResource.init()";
            LJIIJJI(exceptionResult);
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = BuildConfig.VERSION_CODE;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        CKRequestCallback cKRequestCallback = new CKRequestCallback() { // from class: X.1FhB
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v55, types: [T, java.lang.String] */
            @Override // com.ss.ugc.android.davinciresource.jni.CKRequestCallback
            public final void onFinish(CKHttpResponse cKHttpResponse) throws NetException, JsonException, StatusCodeException {
                try {
                    if (cKHttpResponse != null) {
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("request net end: ");
                        sb.append(cKHttpResponse);
                        String strRelease = StringBuilderCache.release(sb);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZ("CKNetworkTask", strRelease);
                        if (cKHttpResponse.getErrorCode() == 0) {
                            CKNetworkTask cKNetworkTask = this.LIZ;
                            cKNetworkTask.getClass();
                            String strLJIIIZ = CKNetworkTask.LJIIIZ(cKHttpResponse);
                            if (strLJIIIZ == null) {
                                strLJIIIZ = "";
                            }
                            cKNetworkTask.LJIIIZ = strLJIIIZ;
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            CKNetworkTask cKNetworkTask2 = this.LIZ;
                            String jsonContent = cKHttpResponse.getJsonContent();
                            Intrinsics.checkExpressionValueIsNotNull(jsonContent, "response.jsonContent");
                            AbstractC2317351FgY abstractC2317351FgYLJIILIIL = cKNetworkTask2.LJIILIIL(jsonContent);
                            if (abstractC2317351FgYLJIILIIL != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("parse response end: ");
                                sb2.append(abstractC2317351FgYLJIILIIL);
                                C2318031Fhe.LIZ("CKNetworkTask", StringBuilderCache.release(sb2));
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                if (abstractC2317351FgYLJIILIIL.getStatusCode() == 0) {
                                    if (abstractC2317351FgYLJIILIIL.checkValue()) {
                                        CKNetworkTask cKNetworkTask3 = this.LIZ;
                                        long j = jCurrentTimeMillis;
                                        String jsonContent2 = cKHttpResponse.getJsonContent();
                                        Intrinsics.checkExpressionValueIsNotNull(jsonContent2, "response.jsonContent");
                                        cKNetworkTask3.LJIIL(j, jCurrentTimeMillis2, jCurrentTimeMillis3, jsonContent2, abstractC2317351FgYLJIILIIL, this.LIZ.LJIIIZ);
                                        this.LIZ.LJIIJ(jCurrentTimeMillis, jCurrentTimeMillis2, jCurrentTimeMillis3);
                                        return;
                                    }
                                    C2318031Fhe.LIZIZ("CKNetworkTask", "response.data is null!", null);
                                    intRef.element = 10003;
                                    Ref.ObjectRef objectRef2 = objectRef;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("logId: ");
                                    sb3.append(this.LIZ.LJIIIZ);
                                    sb3.append(", response data is null");
                                    objectRef2.element = StringBuilderCache.release(sb3);
                                    CKNetworkTask cKNetworkTask4 = this.LIZ;
                                    cKNetworkTask4.LJIIJ.getUrl();
                                    ExceptionResult exceptionResult2 = new ExceptionResult(intRef.element);
                                    exceptionResult2.LIZIZ = (String) objectRef.element;
                                    cKNetworkTask4.LJIIJJI(exceptionResult2);
                                    return;
                                }
                                intRef.element = abstractC2317351FgYLJIILIIL.getStatusCode();
                                int statusCode = abstractC2317351FgYLJIILIIL.getStatusCode();
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append('[');
                                sb4.append(this.LIZ.getTag());
                                sb4.append("][LogId:");
                                sb4.append(this.LIZ.LJIIIZ);
                                sb4.append("], ");
                                sb4.append(abstractC2317351FgYLJIILIIL.getResponseMessage());
                                throw new StatusCodeException(statusCode, StringBuilderCache.release(sb4));
                            }
                            intRef.element = 10008;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append('[');
                            sb5.append(this.LIZ.getTag());
                            sb5.append("][json parser returned null!][LogId:");
                            sb5.append(this.LIZ.LJIIIZ);
                            sb5.append(']');
                            throw new JsonException(StringBuilderCache.release(sb5));
                        }
                        intRef.element = cKHttpResponse.getErrorCode();
                        int errorCode = cKHttpResponse.getErrorCode();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append('[');
                        sb6.append(this.LIZ.getTag());
                        sb6.append("][Net request failed! ");
                        sb6.append(cKHttpResponse.getErrorMsg());
                        sb6.append(']');
                        throw new NetException(errorCode, StringBuilderCache.release(sb6));
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append('[');
                    sb7.append(this.LIZ.getTag());
                    sb7.append("][Net request failed!: response is null!");
                    throw new NetException(-1, StringBuilderCache.release(sb7));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.ckr.tas.CKNetworkTask$execute$requestCallback$1", "ofin1", "java/lang/Exception", ProfileManager.VERSION);
                    ExceptionResult exceptionResult3 = new ExceptionResult(intRef.element);
                    String str = (String) objectRef.element;
                    if (str != null && str.length() != 0) {
                        exceptionResult3.LIZIZ = (String) objectRef.element;
                    } else {
                        exceptionResult3.LIZIZ = e.getMessage();
                    }
                    CKNetworkTask cKNetworkTask5 = this.LIZ;
                    exceptionResult3.LIZJ = cKNetworkTask5.LJIIIZ;
                    cKNetworkTask5.LJIIJ.getUrl();
                    cKNetworkTask5.LJIIJJI(exceptionResult3);
                }
            }
        };
        if (ckABConfig.isClientHttpRequest()) {
            C2318661Fif.LIZ(this.LJIIJ, cKRequestCallback);
        } else {
            CKNetworkManagerWrapper.getNetworkManager().requestForJson(this.LJIIJ, cKRequestCallback);
        }
        cKRequestCallback.delete();
    }

    public static String LJIIIZ(CKHttpResponse cKHttpResponse) {
        Set<String> setKeySet;
        MapStringString headers;
        String str;
        MapStringString headers2;
        MapStringString headers3 = cKHttpResponse.getHeaders();
        if (headers3 == null || (setKeySet = headers3.keySet()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (T t2 : setKeySet) {
            String it = (String) t2;
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            Locale locale = Locale.getDefault();
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
            String lowerCase = it.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            if (Intrinsics.areEqual(lowerCase, "x-tt-logid")) {
                arrayList.add(t2);
            }
        }
        if (!(!arrayList.isEmpty()) || (headers = cKHttpResponse.getHeaders()) == null || (str = (String) headers.get(arrayList.get(0))) == null || StringsKt__StringsKt.isBlank(str) || (headers2 = cKHttpResponse.getHeaders()) == null) {
            return null;
        }
        return (String) headers2.get(arrayList.get(0));
    }

    public final void LJIIJJI(ExceptionResult exceptionResult) {
        LJIIIIZZ(new ALambdaS575S0200000_50((CKNetworkTask) this, exceptionResult, 20));
        Pair<String, String> url = UrlUtils.parseUrl(this.LJIIJ.getUrl(), null);
        CKMonitorParams cKMonitorParams = new CKMonitorParams();
        cKMonitorParams.putInt64("status", 1L);
        cKMonitorParams.putString("log_id", this.LJIIIZ);
        cKMonitorParams.putString("url_path", (String) url.second);
        cKMonitorParams.putInt64("error_code", exceptionResult.LIZ);
        cKMonitorParams.putString("error_msg", exceptionResult.LIZIZ);
        CKMonitor.onEvent("ep_common_event", exceptionResult.LIZ, exceptionResult.LIZIZ, cKMonitorParams);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CKNetworkTask(CKHttpRequest cKHttpRequest, CallbackManager callbackManager, C2317751FhC c2317751FhC) {
        String signature = cKHttpRequest.getSignature();
        Intrinsics.checkExpressionValueIsNotNull(signature, "request.signature");
        super(signature, callbackManager);
        this.LJIIJ = cKHttpRequest;
        this.LJIIJJI = callbackManager;
        this.LJIIL = signature;
        this.LJIILIIL = c2317751FhC;
        this.LJIIIZ = "";
    }

    public final void LJIIJ(long j, long j2, long j3) {
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[CKNetworkTask][ID: ");
        sb.append(this.LJIIL);
        sb.append("][");
        sb.append(getTag());
        sb.append(']');
        sb.append("[Net - ");
        sb.append(j2 - j);
        sb.append(']');
        sb.append("[Json - ");
        sb.append(j3 - j2);
        sb.append(']');
        sb.append("[Disk - ");
        sb.append(System.currentTimeMillis() - j3);
        sb.append(']');
        sb.append("[Total - ");
        sb.append(System.currentTimeMillis() - j);
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZLLL("JKL", strRelease);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1FhF] */
    public final void LJIIL(long j, long j2, long j3, String str, R r, String str2) {
        InterfaceC2317801FhH interfaceC2317801FhH = this.LJIILIIL;
        if (interfaceC2317801FhH != 0) {
            interfaceC2317801FhH.LIZ(new Runnable() { // from class: X.1FhF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CKNetworkTask cKNetworkTask = this.a;
                    ExceptionResult exceptionResult = new ExceptionResult(-60002);
                    exceptionResult.LIZIZ = "Common Resource fetch failed";
                    cKNetworkTask.LJIIJJI(exceptionResult);
                }
            });
        }
        Object responseData = r.getResponseData();
        if (responseData != null) {
            LJIIIIZZ(new ALambdaS575S0200000_50(this, responseData, 21));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Pair<String, String> url = UrlUtils.parseUrl(this.LJIIJ.getUrl(), null);
        CKMonitorParams cKMonitorParams = new CKMonitorParams();
        cKMonitorParams.putInt64("status", 0L);
        cKMonitorParams.putString("log_id", str2);
        cKMonitorParams.putInt64("duration", jCurrentTimeMillis - j);
        cKMonitorParams.putInt64("network_time", j2 - j);
        cKMonitorParams.putInt64("json_time", j3 - j2);
        cKMonitorParams.putInt64("io_time", jCurrentTimeMillis - j3);
        cKMonitorParams.putInt64("size", str.length());
        cKMonitorParams.putString("url_path", (String) url.second);
        CKMonitor.onEvent("ep_common_event", 0, "", cKMonitorParams);
    }
}
