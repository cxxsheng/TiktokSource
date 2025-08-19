package com.ss.android.ugc.aweme.lancet.ssretrofitchain;

import X.C818220VwX;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.FormUrlEncodedTypedOutput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ttnet.http.RequestContext;
import com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode;
import com.ss.android.ugc.aweme.network.INetwork;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class VerifyInterceptor implements Interceptor {
    public static final boolean DEBUG = false;

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public SsResponse intercept(Interceptor.Chain chain) {
        return realHandleInterceptor(chain, 3, chain.request());
    }

    private Request addParamToRequestBody(Request request, ChainNode.Result result) {
        Request.Builder builderNewBuilder = request.newBuilder();
        builderNewBuilder.method(request.getMethod(), makeBody(request, result));
        builderNewBuilder.url(request.getUrl());
        return builderNewBuilder.build();
    }

    private Request newRequest(Request request, ChainNode.Result result) {
        if (result.newParameters == null) {
            Request.Builder builderNewBuilder = request.newBuilder();
            builderNewBuilder.url(request.getUrl());
            return builderNewBuilder.build();
        }
        TypedOutput body = request.getBody();
        if (result.addToBody && "post".equalsIgnoreCase(request.getMethod()) && (body == null || (body instanceof FormUrlEncodedTypedOutput))) {
            return addParamToRequestBody(request, result);
        }
        return addParamsToRequestUrl(request, result);
    }

    private boolean addMonitorInfo(Request request, INetwork iNetwork) throws JSONException {
        if (!iNetwork.LIZ()) {
            return false;
        }
        if (request.getExtraInfo() == null) {
            request.setExtraInfo(C818220VwX.LIZ);
            return true;
        }
        if (!(request.getExtraInfo() instanceof RequestContext)) {
            return false;
        }
        RequestContext requestContext = (RequestContext) request.getExtraInfo();
        if (requestContext.headers == null) {
            requestContext.headers = new JSONObject();
        }
        try {
            requestContext.headers.put("add_monitor_refactor_flag", true);
            return true;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ssr.ver4", "addMonitorInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return true;
        }
    }

    private Request addParamsToRequestUrl(Request request, ChainNode.Result result) {
        Uri.Builder builderBuildUpon = Uri.parse(request.getUrl()).buildUpon();
        for (Map.Entry<String, String> entry : result.newParameters.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        Request.Builder builderNewBuilder = request.newBuilder();
        builderNewBuilder.url(builderBuildUpon.build().toString());
        return builderNewBuilder.build();
    }

    private boolean filter(Request request, SsResponse ssResponse) {
        if (request.isResponseStreaming()) {
            return true;
        }
        Header firstHeader = ssResponse.raw().getFirstHeader("Content-Type");
        String path = request.getPath();
        if (firstHeader == null || (!TextUtils.isEmpty(path) && (path.contains("/effect/api") || path.contains("/model/api")))) {
            return true;
        }
        if (!TextUtils.isEmpty(path) && path.contains("/webcast/wallet_api/diamond_buy")) {
            return false;
        }
        String value = firstHeader.getValue();
        if (!TextUtils.isEmpty(value) && !value.contains("json")) {
            return true;
        }
        return false;
    }

    private TypedOutput makeBody(Request request, ChainNode.Result result) throws IOException {
        Map<String, String> map = result.newParameters;
        if (map != null && !map.isEmpty()) {
            TypedOutput body = request.getBody();
            if (body != null && !(body instanceof FormUrlEncodedTypedOutput)) {
                return body;
            }
            HashMap map2 = new HashMap();
            if (body != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        try {
                            body.writeTo(byteArrayOutputStream);
                            for (String str : byteArrayOutputStream.toString().split("&")) {
                                String[] strArrSplit = str.split("=");
                                if (strArrSplit.length == 2) {
                                    map2.put(strArrSplit[0], strArrSplit[1]);
                                }
                            }
                            byteArrayOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                byteArrayOutputStream.close();
                                throw th;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ssr.ver4", "makeBody", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                throw th;
                            }
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.la.ssr.ver4", "makeBody", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        byteArrayOutputStream.close();
                    }
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.la.ssr.ver4", "makeBody", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
            }
            map2.putAll(result.newParameters);
            FormUrlEncodedTypedOutput formUrlEncodedTypedOutput = new FormUrlEncodedTypedOutput();
            if (ABManager.getInstance().getBooleanValue(true, "verify_interceptor_retry", 31744, true)) {
                for (String str2 : map2.keySet()) {
                    String str3 = (String) map2.get(str2);
                    try {
                        formUrlEncodedTypedOutput.addField(str2, str2.equals(URLDecoder.decode(str2, "UTF-8")), str3, str3.equals(URLDecoder.decode(str3, "UTF-8")));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.la.ssr.ver4", "makeBody", "java/lang/Throwable", ProfileManager.VERSION);
                        formUrlEncodedTypedOutput.addField(str2, str3);
                    }
                }
            } else {
                for (String str4 : map2.keySet()) {
                    formUrlEncodedTypedOutput.addField(str4, (String) map2.get(str4));
                }
            }
            return formUrlEncodedTypedOutput;
        }
        return request.getBody();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00de A[Catch: all -> 0x0122, TryCatch #3 {all -> 0x0122, blocks: (B:46:0x00cc, B:48:0x00de, B:51:0x00ec, B:53:0x00f0), top: B:82:0x00cc }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ff A[Catch: all -> 0x0120, TryCatch #0 {all -> 0x0120, blocks: (B:54:0x00f2, B:56:0x00fb, B:58:0x00ff, B:60:0x0109, B:63:0x0114, B:65:0x011f), top: B:79:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0114 A[Catch: all -> 0x0120, TryCatch #0 {all -> 0x0120, blocks: (B:54:0x00f2, B:56:0x00fb, B:58:0x00ff, B:60:0x0109, B:63:0x0114, B:65:0x011f), top: B:79:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011f A[Catch: all -> 0x0120, TRY_LEAVE, TryCatch #0 {all -> 0x0120, blocks: (B:54:0x00f2, B:56:0x00fb, B:58:0x00ff, B:60:0x0109, B:63:0x0114, B:65:0x011f), top: B:79:0x00dc }] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.bytedance.retrofit2.SsResponse realHandleInterceptor(com.bytedance.retrofit2.intercept.Interceptor.Chain r18, int r19, com.bytedance.retrofit2.client.Request r20) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lancet.ssretrofitchain.VerifyInterceptor.realHandleInterceptor(com.bytedance.retrofit2.intercept.Interceptor$Chain, int, com.bytedance.retrofit2.client.Request):com.bytedance.retrofit2.SsResponse");
    }

    private void monitor(boolean z, INetwork iNetwork, SsResponse ssResponse, int i, String str) {
        if (!z) {
            return;
        }
        iNetwork.LIZIZ(i, ssResponse);
    }
}
