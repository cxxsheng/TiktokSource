package com.bytedance.caijing.sdk.infra.base.impl.ttnet;

import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.network.ICJNetCall;
import com.android.ttcjpaysdk.base.network.ICJPayHeader;
import com.android.ttcjpaysdk.base.network.ICJPayInterceptor;
import com.android.ttcjpaysdk.base.network.ICJPayRequest;
import com.android.ttcjpaysdk.base.network.ICJPayResponse;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetCallBack;
import com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetResponse;
import com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedString;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class TTNetServiceImpl implements TTNetService {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(105));

    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService
    public final int getEffectiveConnectionType() {
        return TTNetInit.getEffectiveConnectionType();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService
    public final void addInterceptorWhenPluginRequest() {
        if (!CJPayTTNetInterceptorManager.LIZIZ) {
            SaasTTInterceptor saasTTInterceptor = new SaasTTInterceptor();
            List<Interceptor> list = CJPayTTNetInterceptorManager.LIZ;
            ((ArrayList) list).add(saasTTInterceptor);
            ((ArrayList) list).add(new CJPayWithoutLoginTTInterceptor());
            CJPayTTNetInterceptorManager.LIZIZ = true;
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService
    public final void preconnectUrl(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                TTNetInit.preconnectUrl(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.ttn.ttn9", "pre17ur", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static TTNetResponse LIZ(SsResponse ssResponse) {
        TTNetResponse tTNetResponse = new TTNetResponse();
        if (ssResponse != null) {
            tTNetResponse.setCode(ssResponse.code());
            tTNetResponse.setBody((String) ssResponse.body());
            tTNetResponse.setUrl(ssResponse.raw().getUrl());
            tTNetResponse.setStatus(ssResponse.raw().getStatus());
            tTNetResponse.setReason(ssResponse.raw().getReason());
            tTNetResponse.setHeaders(LIZJ(ssResponse));
        }
        return tTNetResponse;
    }

    public static Map LIZJ(SsResponse ssResponse) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<Header> listHeaders = ssResponse.headers();
        if (listHeaders != null && (!listHeaders.isEmpty())) {
            for (Header header : listHeaders) {
                String name = header.getName();
                if (name != null) {
                    linkedHashMap.put(name, header.getValue());
                }
            }
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService
    public final Map<String, String> getTTNetRequestHeader(Throwable th) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            if (th instanceof CronetIOException) {
                JSONObject jSONObject = new JSONObject(((CronetIOException) th).getRequestInfo().requestHeaders);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    linkedHashMap.put(next, jSONObject.optString(next));
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.cai.sd.inf1.ba.im.ttn.ttn9", "getTTNetRequestHeader", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return linkedHashMap;
    }

    public static List LIZIZ(Map map) {
        ArrayList arrayList = new ArrayList();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Intrinsics.checkNotNull(entry, "null cannot be cast to non-null type kotlin.collections.Map.Entry<*, *>");
                arrayList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        arrayList.add(new Header("CJPAY_NETWORK", "TTNet"));
        return arrayList;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService
    public final void addInterceptor(String str, final ICJPayInterceptor iCJPayInterceptor) {
        ((ArrayList) CJPayTTNetInterceptorManager.LIZ).add(new Interceptor() { // from class: com.bytedance.caijing.sdk.infra.base.impl.ttnet.TTNetServiceImpl$generateTTNetInterceptor$1
            @Override // com.bytedance.retrofit2.intercept.Interceptor
            public final SsResponse intercept(final Interceptor.Chain chain) {
                final SsResponse ssResponseProceed = chain.proceed(chain.request());
                ICJPayInterceptor iCJPayInterceptor2 = iCJPayInterceptor;
                if (iCJPayInterceptor2 != null) {
                    iCJPayInterceptor2.intercept(new ICJPayResponse() { // from class: com.bytedance.caijing.sdk.infra.base.impl.ttnet.TTNetServiceImpl$generateTTNetInterceptor$1.1
                        @Override // com.android.ttcjpaysdk.base.network.ICJPayResponse
                        public final String getPath() {
                            try {
                                String path = chain.request().getPath();
                                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                                return path;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.ttn.TTNetServiceImpl$generateTTNetInterceptor$1$1", "gpat", "java/lang/Exception", ProfileManager.VERSION);
                                return "";
                            }
                        }

                        @Override // com.android.ttcjpaysdk.base.network.ICJPayResponse
                        public final List<ICJPayHeader> headers() {
                            ArrayList arrayList = new ArrayList();
                            List<Header> listHeaders = ssResponseProceed.headers();
                            Intrinsics.checkNotNull(listHeaders, "null cannot be cast to non-null type kotlin.collections.List<com.bytedance.retrofit2.client.Header>");
                            for (final Header header : listHeaders) {
                                arrayList.add(new ICJPayHeader() { // from class: com.bytedance.caijing.sdk.infra.base.impl.ttnet.TTNetServiceImpl$generateTTNetInterceptor$1$1$headers$1
                                    @Override // com.android.ttcjpaysdk.base.network.ICJPayHeader
                                    public final String getName() {
                                        String name = header.getName();
                                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                        return name;
                                    }

                                    @Override // com.android.ttcjpaysdk.base.network.ICJPayHeader
                                    public final String getValue() {
                                        String value = header.getValue();
                                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                        return value;
                                    }
                                });
                            }
                            return arrayList;
                        }
                    });
                }
                return ssResponseProceed;
            }
        });
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService
    public final void addInterceptor(String str, Object obj) {
        if (obj instanceof Interceptor) {
            ((ArrayList) CJPayTTNetInterceptorManager.LIZ).add(obj);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService
    public final int getTTNetErrorCode(int i, Throwable th) {
        try {
            if (th instanceof CronetIOException) {
                i = ((CronetIOException) th).getStatusCode();
                return i;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.cai.sd.inf1.ba.im.ttn.ttn9", "gttnet1ercod", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return i;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService
    public final int getTTNetInternalErrorCode(int i, Throwable th) {
        try {
            if (th instanceof CronetIOException) {
                i = ((CronetIOException) th).getCronetInternalErrorCode();
                return i;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.cai.sd.inf1.ba.im.ttn.ttn9", "getTTNetInternalErrorCode", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return i;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService
    public final void downloadFileTTNet(String str, String str2, final TTNetCallBack tTNetCallBack) {
        CJPayTTNetApi cJPayTTNetApi = (CJPayTTNetApi) CJPayTTNetService.LIZIZ(str, CJPayTTNetApi.class);
        if (cJPayTTNetApi != null) {
            Call<TypedInput> callDownloadFile = cJPayTTNetApi.downloadFile(str2);
            Intrinsics.checkNotNullExpressionValue(callDownloadFile, "downloadFile(...)");
            callDownloadFile.enqueue(new Callback<TypedInput>() { // from class: com.bytedance.caijing.sdk.infra.base.impl.ttnet.TTNetServiceImpl$downloadFileTTNet$ttNetCallback$1
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<TypedInput> call, Throwable th) {
                    TTNetCallBack tTNetCallBack2 = tTNetCallBack;
                    if (tTNetCallBack2 != null) {
                        tTNetCallBack2.onFailure(th);
                    }
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<TypedInput> call, SsResponse<TypedInput> ssResponse) {
                    InputStream inputStreamIn;
                    TTNetCallBack tTNetCallBack2 = tTNetCallBack;
                    if (tTNetCallBack2 != null) {
                        this.getClass();
                        TTNetResponse tTNetResponse = new TTNetResponse();
                        if (ssResponse != null) {
                            tTNetResponse.setCode(ssResponse.code());
                            TypedInput typedInputBody = ssResponse.body();
                            if (typedInputBody != null) {
                                inputStreamIn = typedInputBody.in();
                            } else {
                                inputStreamIn = null;
                            }
                            tTNetResponse.setInputSteam(inputStreamIn);
                            tTNetResponse.setUrl(ssResponse.raw().getUrl());
                            tTNetResponse.setStatus(ssResponse.raw().getStatus());
                            tTNetResponse.setReason(ssResponse.raw().getReason());
                            tTNetResponse.setHeaders(TTNetServiceImpl.LIZJ(ssResponse));
                        }
                        tTNetCallBack2.onResponse(tTNetResponse);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService
    public final ICJPayRequest getTTNet(String str, Map<String, String> map, int i, final TTNetCallBack tTNetCallBack) {
        CJPayTTNetApi cJPayTTNetApi = (CJPayTTNetApi) CJPayTTNetService.LIZIZ(str, CJPayTTNetApi.class);
        if (cJPayTTNetApi != null) {
            Call<String> callDoGet = cJPayTTNetApi.doGet(i, false, str, null, LIZIZ(map));
            callDoGet.enqueue(new Callback<String>() { // from class: com.bytedance.caijing.sdk.infra.base.impl.ttnet.TTNetServiceImpl$getTTNet$ttNetCallback$1
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<String> call, Throwable th) {
                    TTNetCallBack tTNetCallBack2 = tTNetCallBack;
                    if (tTNetCallBack2 != null) {
                        tTNetCallBack2.onFailure(th);
                    }
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<String> call, SsResponse<String> response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    TTNetCallBack tTNetCallBack2 = tTNetCallBack;
                    if (tTNetCallBack2 != null) {
                        this.getClass();
                        tTNetCallBack2.onResponse(TTNetServiceImpl.LIZ(response));
                    }
                }
            });
            return new CJPayTTNetRequest(callDoGet);
        }
        return null;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService
    public final ICJNetCall<JSONObject> postFormTTNetSync(String url, Map<String, String> fieldMap, int i, Map<String, String> headerMap) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        Intrinsics.checkNotNullParameter(headerMap, "headerMap");
        final Call<String> callDoPost = ((CJPayTTNetApi) CJPayTTNetService.LIZIZ(url, CJPayTTNetApi.class)).doPost(i, url, null, fieldMap, LIZIZ(headerMap));
        return new ICJNetCall<JSONObject>() { // from class: com.bytedance.caijing.sdk.infra.base.impl.ttnet.TTNetServiceImpl.postFormTTNetSync.1
            @Override // com.android.ttcjpaysdk.base.network.CancelAble
            public final void cancel() {
                callDoPost.cancel();
            }

            @Override // com.android.ttcjpaysdk.base.network.ICJNetCall
            public final JSONObject execute() {
                try {
                    return new JSONObject(callDoPost.execute().body());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.ttn.TTNetServiceImpl$postFormTTNetSync$1", "exe", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        };
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService
    public final ICJPayRequest postFormTTNet(String str, Map<String, String> map, Map<String, String> map2, int i, final TTNetCallBack tTNetCallBack) {
        CJPayTTNetApi cJPayTTNetApi = (CJPayTTNetApi) CJPayTTNetService.LIZIZ(str, CJPayTTNetApi.class);
        if (cJPayTTNetApi != null) {
            Call<String> callDoPost = cJPayTTNetApi.doPost(i, str, null, map, LIZIZ(map2));
            Callback<String> callback = new Callback<String>() { // from class: com.bytedance.caijing.sdk.infra.base.impl.ttnet.TTNetServiceImpl$postFormTTNet$ttNetCallback$1
                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<String> call, SsResponse<String> response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    TTNetCallBack tTNetCallBack2 = tTNetCallBack;
                    if (tTNetCallBack2 != null) {
                        this.getClass();
                        tTNetCallBack2.onResponse(TTNetServiceImpl.LIZ(response));
                    }
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<String> call, Throwable th) {
                    ALogService aLogService = (ALogService) this.a.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFailure, throwable is ");
                    sb.append(th);
                    sb.append(", stackTrack is ");
                    sb.append(Log.getStackTraceString(th));
                    aLogService.i("TTNetServiceImpl", StringBuilderCache.release(sb));
                    ALogService aLogService2 = (ALogService) this.a.getValue();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("from ");
                    sb2.append(Log.getStackTraceString(new Error("request failure")));
                    aLogService2.i("TTNetServiceImpl", StringBuilderCache.release(sb2));
                    TTNetCallBack tTNetCallBack2 = tTNetCallBack;
                    if (tTNetCallBack2 != null) {
                        tTNetCallBack2.onFailure(th);
                    }
                }
            };
            ((ALogService) this.a.getValue()).i("TTNetServiceImpl", "start request");
            callDoPost.enqueue(callback);
            return new CJPayTTNetRequest(callDoPost);
        }
        return null;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService
    public final ICJPayRequest postFormTTNetHighPriority(String str, Map<String, String> map, Map<String, String> map2, int i, final TTNetCallBack tTNetCallBack) {
        Object objCreateService;
        synchronized (CJPayTTNetService.class) {
            objCreateService = RetrofitUtils.createService(CJPayTTNetService.LIZLLL(str), CJPayTTNetApi.class);
        }
        CJPayTTNetApi cJPayTTNetApi = (CJPayTTNetApi) objCreateService;
        if (cJPayTTNetApi != null) {
            Call<String> callDoPostHighPriority = cJPayTTNetApi.doPostHighPriority(i, str, null, map, LIZIZ(map2));
            callDoPostHighPriority.enqueue(new Callback<String>() { // from class: com.bytedance.caijing.sdk.infra.base.impl.ttnet.TTNetServiceImpl$postFormTTNetHighPriority$ttNetCallback$1
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<String> call, Throwable th) {
                    TTNetCallBack tTNetCallBack2 = tTNetCallBack;
                    if (tTNetCallBack2 != null) {
                        tTNetCallBack2.onFailure(th);
                    }
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<String> call, SsResponse<String> response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    TTNetCallBack tTNetCallBack2 = tTNetCallBack;
                    if (tTNetCallBack2 != null) {
                        this.getClass();
                        tTNetCallBack2.onResponse(TTNetServiceImpl.LIZ(response));
                    }
                }
            });
            return new CJPayTTNetRequest(callDoPostHighPriority);
        }
        return null;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService
    public final ICJPayRequest postJsonTTNet(String str, Map<String, String> map, Map<String, String> map2, String str2, int i, final TTNetCallBack tTNetCallBack) {
        CJPayTTNetApi cJPayTTNetApi = (CJPayTTNetApi) CJPayTTNetService.LIZIZ(str, CJPayTTNetApi.class);
        if (cJPayTTNetApi != null) {
            if (map2 instanceof HashMap) {
                ((HashMap) map2).put("Content-Type", "application/json");
            }
            Call<String> callPostBody = cJPayTTNetApi.postBody(i, str, map, new TypedString(str2), LIZIZ(map2));
            callPostBody.enqueue(new Callback<String>() { // from class: com.bytedance.caijing.sdk.infra.base.impl.ttnet.TTNetServiceImpl$postJsonTTNet$ttNetCallback$1
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<String> call, Throwable th) {
                    TTNetCallBack tTNetCallBack2 = tTNetCallBack;
                    if (tTNetCallBack2 != null) {
                        tTNetCallBack2.onFailure(th);
                    }
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<String> call, SsResponse<String> ssResponse) {
                    TTNetCallBack tTNetCallBack2 = tTNetCallBack;
                    if (tTNetCallBack2 != null) {
                        this.getClass();
                        tTNetCallBack2.onResponse(TTNetServiceImpl.LIZ(ssResponse));
                    }
                }
            });
            return new CJPayTTNetRequest(callPostBody);
        }
        return null;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService
    public final ICJPayRequest postMultipartTTNet(String str, Map<String, String> map, Map<String, String> map2, byte[] bArr, int i, final TTNetCallBack tTNetCallBack) {
        CJPayTTNetApi cJPayTTNetApi = (CJPayTTNetApi) CJPayTTNetService.LIZIZ(str, CJPayTTNetApi.class);
        if (cJPayTTNetApi != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("img_data", new TypedByteArray("application/octet-stream", bArr, new String[0]));
            Call<String> callPostMultiPart = cJPayTTNetApi.postMultiPart(i, str, map, LIZIZ(map2), linkedHashMap);
            callPostMultiPart.enqueue(new Callback<String>() { // from class: com.bytedance.caijing.sdk.infra.base.impl.ttnet.TTNetServiceImpl$postMultipartTTNet$ttNetCallback$1
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<String> call, Throwable th) {
                    TTNetCallBack tTNetCallBack2 = tTNetCallBack;
                    if (tTNetCallBack2 != null) {
                        tTNetCallBack2.onFailure(th);
                    }
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<String> call, SsResponse<String> ssResponse) {
                    TTNetCallBack tTNetCallBack2 = tTNetCallBack;
                    if (tTNetCallBack2 != null) {
                        this.getClass();
                        tTNetCallBack2.onResponse(TTNetServiceImpl.LIZ(ssResponse));
                    }
                }
            });
            return new CJPayTTNetRequest(callPostMultiPart);
        }
        return null;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService
    public final ICJPayRequest postJsonTTNetHighPriority(String str, Map<String, String> map, Map<String, String> map2, String str2, int i, final TTNetCallBack tTNetCallBack) {
        Object objCreateService;
        synchronized (CJPayTTNetService.class) {
            objCreateService = RetrofitUtils.createService(CJPayTTNetService.LIZLLL(str), CJPayTTNetApi.class);
        }
        CJPayTTNetApi cJPayTTNetApi = (CJPayTTNetApi) objCreateService;
        if (cJPayTTNetApi != null) {
            if (map2 instanceof HashMap) {
                ((HashMap) map2).put("Content-Type", "application/json");
            }
            Call<String> callPostBodyHighPriority = cJPayTTNetApi.postBodyHighPriority(i, str, map, new TypedString(str2), LIZIZ(map2));
            callPostBodyHighPriority.enqueue(new Callback<String>() { // from class: com.bytedance.caijing.sdk.infra.base.impl.ttnet.TTNetServiceImpl$postJsonTTNetHighPriority$ttNetCallback$1
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<String> call, Throwable th) {
                    TTNetCallBack tTNetCallBack2 = tTNetCallBack;
                    if (tTNetCallBack2 != null) {
                        tTNetCallBack2.onFailure(th);
                    }
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<String> call, SsResponse<String> ssResponse) {
                    TTNetCallBack tTNetCallBack2 = tTNetCallBack;
                    if (tTNetCallBack2 != null) {
                        this.getClass();
                        tTNetCallBack2.onResponse(TTNetServiceImpl.LIZ(ssResponse));
                    }
                }
            });
            return new CJPayTTNetRequest(callPostBodyHighPriority);
        }
        return null;
    }
}
