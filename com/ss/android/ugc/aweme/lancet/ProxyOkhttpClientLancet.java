package com.ss.android.ugc.aweme.lancet;

import X.C1146530fpg;
import X.C399760Ff9;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes21.dex */
public class ProxyOkhttpClientLancet {
    public static boolean sForceHttps;
    public static boolean sRetainRedirect;

    public static class ForceHttpsNetworkInterceptor implements Interceptor {
        @Override // okhttp3.Interceptor
        public Response intercept(Interceptor.Chain chain) {
            Response responseProceed = chain.proceed(chain.request());
            if (ProxyOkhttpClientLancet.sForceHttps) {
                return httpslize(responseProceed);
            }
            return responseProceed;
        }

        private Response httpslize(Response response) {
            if (response != null && response.code() == 302) {
                String strHeader = response.header("Location");
                String strHttpsify = ProxyOkhttpClientLancet.httpsify(strHeader);
                if (!C1146530fpg.LIZ(strHttpsify, strHeader)) {
                    Headers.Builder builderNewBuilder = response.headers().newBuilder();
                    builderNewBuilder.set("Location", strHttpsify);
                    Headers headersBuild = builderNewBuilder.build();
                    Response.Builder builderNewBuilder2 = response.newBuilder();
                    builderNewBuilder2.headers(headersBuild);
                    return builderNewBuilder2.build();
                }
                return response;
            }
            return response;
        }
    }

    public static class RetainRedirectNetworkInterceptor implements Interceptor {
        @Override // okhttp3.Interceptor
        public Response intercept(Interceptor.Chain chain) {
            Response responseProceed = chain.proceed(chain.request());
            if (ProxyOkhttpClientLancet.sRetainRedirect) {
                retainRedirect(chain.request(), responseProceed);
            }
            return responseProceed;
        }

        private Response retainRedirect(Request request, Response response) {
            if (response != null && response.code() == 302 && response.header("Location") != null && request != null) {
                String strQueryParameter = request.url().queryParameter("local_redirect_key");
                if (!TextUtils.isEmpty(strQueryParameter)) {
                    SystemClock.elapsedRealtime();
                    UnitUtils.min2Mill(55L);
                    ((ConcurrentHashMap) C399760Ff9.LIZ).put(strQueryParameter, new Object() { // from class: X.0jGv
                    });
                }
            }
            return response;
        }
    }

    public static String httpsify(String str) {
        if (str != null && str.startsWith("http") && !str.startsWith("https")) {
            return str.replaceFirst("http", "https");
        }
        return str;
    }
}
