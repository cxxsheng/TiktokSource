package com.bytedance.forest.pollyfill;

import X.AbstractC1531060ppt;
import X.C1529550pnS;
import X.C1530850ppY;
import X.C1531030ppq;
import X.C1531040ppr;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.pollyfill.ForestNetAPI;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HEAD;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.bytedance.ttnet.http.RequestContext;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class DefaultForestNetAPI extends ForestNetAPI {
    public static final /* synthetic */ int LIZ = 0;

    public interface NetApi {
        @GET
        @Streaming
        Call<TypedInput> doGet(@Url String str, @HeaderMap Map<String, String> map, @ExtraInfo Object obj);

        @HEAD
        @Streaming
        Call<Void> doHead(@Url String str, @HeaderMap Map<String, String> map, @ExtraInfo Object obj);
    }

    public final C1531040ppr LIZ(String str, Map map) {
        return new C1531040ppr(StringsKt__StringsKt.substringBefore$default(str, '#', (String) null, 2, (Object) null), map, 0);
    }

    public static void LIZJ(Response response, C1530850ppY c1530850ppY) {
        Object extraInfo = response.getExtraInfo();
        if (!(extraInfo instanceof HttpRequestInfo)) {
            extraInfo = null;
        }
        BaseHttpRequestInfo baseHttpRequestInfo = (BaseHttpRequestInfo) extraInfo;
        if (baseHttpRequestInfo != null) {
            c1530850ppY.LIZIZ(Long.valueOf(baseHttpRequestInfo.appLevelRequestStart), new String[]{"cdn_ttnet_app_level_request_start"});
            c1530850ppY.LIZIZ(Long.valueOf(baseHttpRequestInfo.beforeAllInterceptors), new String[]{"cdn_ttnet_before_all_interceptors"});
            c1530850ppY.LIZIZ(Long.valueOf(baseHttpRequestInfo.requestStart), new String[]{"cdn_ttnet_request_start"});
            c1530850ppY.LIZIZ(Long.valueOf(baseHttpRequestInfo.responseBack), new String[]{"cdn_ttnet_response_back"});
        }
        List<Header> headers = response.getHeaders();
        Intrinsics.checkExpressionValueIsNotNull(headers, "response.headers");
        c1530850ppY.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : headers) {
            if (ArraysKt___ArraysKt.contains(C1530850ppY.LJII, ((Header) obj).getName())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Header header = (Header) it.next();
            ConcurrentHashMap<String, String> concurrentHashMap = c1530850ppY.LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cdn-ttnet-");
            sb.append(header.getName());
            String strRelease = StringBuilderCache.release(sb);
            String value = header.getValue();
            Intrinsics.checkExpressionValueIsNotNull(value, "header.value");
            concurrentHashMap.put(strRelease, value);
        }
    }

    public final C1531030ppq LIZIZ(AbstractC1531060ppt abstractC1531060ppt, C1530850ppY c1530850ppY) throws ForestNetAPI.HttpResponse.Companion.ForestNetException {
        AbstractC1531060ppt abstractC1531060ppt2;
        String message;
        Throwable th = null;
        if (!(abstractC1531060ppt instanceof C1531040ppr)) {
            abstractC1531060ppt2 = null;
        } else {
            abstractC1531060ppt2 = abstractC1531060ppt;
        }
        C1531040ppr c1531040ppr = (C1531040ppr) abstractC1531060ppt2;
        if (c1531040ppr != null) {
            try {
                RequestContext requestContext = new RequestContext();
                requestContext.protect_timeout = C1529550pnS.LIZJ;
                Call<TypedInput> callDoGet = ((NetApi) RetrofitUtils.createSsService(abstractC1531060ppt.LIZJ, NetApi.class)).doGet(abstractC1531060ppt.LIZJ, abstractC1531060ppt.LIZIZ, requestContext);
                if (callDoGet != null) {
                    c1531040ppr.LIZLLL = callDoGet;
                    Response response = callDoGet.execute().raw();
                    Intrinsics.checkExpressionValueIsNotNull(response, "response");
                    LIZJ(response, c1530850ppY);
                    return new C1531030ppq(response, (C1531040ppr) abstractC1531060ppt, c1530850ppY);
                }
                throw new ForestNetAPI.HttpResponse.Companion.ForestNetException("create response failed");
            } catch (CronetIOException e) {
                CatcherTrace.reportThrowable(e, "c.b.for2.pollyfill.DefaultForestNetAPI", "g", "com/bytedance/frameworks/baselib/network/http/cronet/impl/CronetIOException", ProfileManager.VERSION);
                Throwable cause = e.getCause();
                if (cause instanceof HttpResponseException) {
                    th = cause;
                }
                HttpResponseException httpResponseException = (HttpResponseException) th;
                if (httpResponseException == null) {
                    int statusCode = e.getStatusCode();
                    Throwable cause2 = e.getCause();
                    if (cause2 == null || (message = cause2.getMessage()) == null) {
                        message = e.getMessage();
                    }
                    httpResponseException = new HttpResponseException(statusCode, message);
                }
                return new C1531030ppq(httpResponseException, (C1531040ppr) abstractC1531060ppt, c1530850ppY);
            } catch (HttpResponseException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.for2.pollyfill.DefaultForestNetAPI", "g", "com/bytedance/frameworks/baselib/network/http/exception/HttpResponseException", ProfileManager.VERSION);
                return new C1531030ppq(e2, (C1531040ppr) abstractC1531060ppt, c1530850ppY);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.for2.pollyfill.DefaultForestNetAPI", "g", "java/lang/Throwable", ProfileManager.VERSION);
                throw th2;
            }
        }
        throw new ForestNetAPI.HttpResponse.Companion.ForestNetException("The HTTP request is not expected type");
    }
}
