package com.bytedance.geckox.net;

import X.C1557480qWV;
import X.C1559850qaK;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.iesgurd.core.ResCdnCode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ttnet.http.RequestContext;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class TTNetImpl {

    /* loaded from: classes21.dex */
    public interface NetApi {
        @GET
        Call<TypedInput> doGet(@Url String str, @ExtraInfo Object obj, @AddCommonParam boolean z);

        @POST
        Call<String> doPost(@Url String str, @ExtraInfo Object obj, @Body TypedOutput typedOutput, @HeaderMap Map<String, String> map, @AddCommonParam boolean z);
    }

    public static C1557480qWV LIZ(String str) throws JSONException {
        Object objCreateFailure;
        Object extraInfo;
        try {
            RequestContext requestContext = new RequestContext();
            requestContext.protect_timeout = 1000 * 20;
            com.bytedance.retrofit2.client.Response res = ((NetApi) RetrofitUtils.createSsService(str, NetApi.class)).doGet(str, requestContext, false).execute().raw();
            Intrinsics.checkExpressionValueIsNotNull(res, "res");
            C1557480qWV c1557480qWV = new C1557480qWV(res.getStatus(), res.getReason(), res);
            if (res.getStatus() != 200) {
                try {
                    extraInfo = res.getExtraInfo();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.gec5.ne.TTNetImpl", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (extraInfo != null) {
                    objCreateFailure = (BaseHttpRequestInfo) extraInfo;
                    Result.m1866constructorimpl(objCreateFailure);
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    LIZIZ(str, c1557480qWV, (BaseHttpRequestInfo) objCreateFailure);
                    return c1557480qWV;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo<*>");
            }
            return c1557480qWV;
        } catch (CronetIOException e) {
            CatcherTrace.reportThrowable(e, "c.b.gec5.ne.TTNetImpl", "exe", "com/bytedance/frameworks/baselib/network/http/cronet/impl/CronetIOException", ProfileManager.VERSION);
            int statusCode = e.getStatusCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CronetIOException: ");
            sb.append(e.getMessage());
            C1557480qWV c1557480qWV2 = new C1557480qWV(statusCode, StringBuilderCache.release(sb), null);
            LIZIZ(str, c1557480qWV2, e.getRequestInfo());
            return c1557480qWV2;
        } catch (HttpResponseException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.gec5.ne.TTNetImpl", "exe", "com/bytedance/frameworks/baselib/network/http/exception/HttpResponseException", ProfileManager.VERSION);
            int statusCode2 = e2.getStatusCode();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("HttpResponseException: ");
            sb2.append(e2.getMessage());
            C1557480qWV c1557480qWV3 = new C1557480qWV(statusCode2, StringBuilderCache.release(sb2), null);
            LIZIZ(str, c1557480qWV3, null);
            return c1557480qWV3;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.gec5.ne.TTNetImpl", "exe", "java/lang/Throwable", ProfileManager.VERSION);
            int type = ResCdnCode.CDN_UNKNOWN_ERROR.getType();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("unknownException: ");
            sb3.append(th2.getMessage());
            C1557480qWV c1557480qWV4 = new C1557480qWV(type, StringBuilderCache.release(sb3), null);
            LIZIZ(str, c1557480qWV4, null);
            return c1557480qWV4;
        }
    }

    public static void LIZIZ(String str, C1557480qWV c1557480qWV, BaseHttpRequestInfo baseHttpRequestInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Uri uri = Uri.parse(str);
        jSONObject.put("url", str);
        Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
        jSONObject.put("cdn_domain", uri.getHost());
        jSONObject.put("cdn_path", uri.getPath());
        jSONObject.put("http_status", c1557480qWV.LIZ);
        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, c1557480qWV.LIZIZ);
        if (baseHttpRequestInfo == null) {
            C1559850qaK.LIZJ("geckosdk_cdn_stats", jSONObject);
            return;
        }
        jSONObject.put("server_ip", baseHttpRequestInfo.remoteIp);
        String str2 = baseHttpRequestInfo.requestLog;
        if (str2 != null && str2.length() != 0) {
            jSONObject.put("request_log", baseHttpRequestInfo.requestLog);
            jSONObject.put("error_code", new JSONObject(baseHttpRequestInfo.requestLog).optLong("net_error"));
        }
        String str3 = baseHttpRequestInfo.responseHeaders;
        if (str3 != null && str3.length() != 0) {
            JSONObject jSONObject2 = new JSONObject(str3);
            Object objOpt = jSONObject2.opt("x-tt-trace-tag");
            if (objOpt != null) {
                jSONObject.put("x_tt_trace_tag", objOpt);
            }
            Object objOpt2 = jSONObject2.opt("x-response-cache");
            if (objOpt2 != null) {
                jSONObject.put("x_response_cache", objOpt2);
            }
        }
        if (baseHttpRequestInfo.httpClientType == 0) {
            jSONObject.put("timing_dns", baseHttpRequestInfo.dnsTime);
            jSONObject.put("timing_connect", baseHttpRequestInfo.connectTime);
            jSONObject.put("timing_send", baseHttpRequestInfo.sendTime);
            jSONObject.put("timing_ssl", baseHttpRequestInfo.sslTime);
            jSONObject.put("timing_wait", baseHttpRequestInfo.ttfbMs);
            jSONObject.put("timing_receive", baseHttpRequestInfo.receiveTime);
            jSONObject.put("timing_total", baseHttpRequestInfo.totalTime);
            jSONObject.put("download_duration", baseHttpRequestInfo.totalTime - baseHttpRequestInfo.sendTime);
            String strValueOf = String.valueOf(baseHttpRequestInfo.isSocketReused);
            if (strValueOf.length() > 0) {
                jSONObject.put("timing_isSocketReused", strValueOf);
            }
        }
        C1559850qaK.LIZJ("geckosdk_cdn_stats", jSONObject);
    }
}
