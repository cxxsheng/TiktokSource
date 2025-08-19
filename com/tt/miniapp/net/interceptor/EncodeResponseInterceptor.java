package com.tt.miniapp.net.interceptor;

import com.bytedance.brotli.Brotli;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RealResponseBody;
import okio.GzipSource;
import okio.Okio;
import okio.Source;

/* loaded from: classes21.dex */
public class EncodeResponseInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        request.headers().get("Cookie");
        builderNewBuilder.addHeader("Accept-Encoding", "br, gzip");
        Response responseProceed = chain.proceed(builderNewBuilder.build());
        Response.Builder builderNewBuilder2 = responseProceed.newBuilder();
        builderNewBuilder2.request(request);
        String strHeader = responseProceed.header("Content-Encoding");
        String strHeader2 = responseProceed.header("Content-Type");
        if ("br".equalsIgnoreCase(strHeader) && HttpHeaders.hasBody(responseProceed)) {
            Source source = Okio.source(Brotli.decompress(responseProceed.body().source().inputStream()));
            Headers.Builder builderNewBuilder3 = responseProceed.headers().newBuilder();
            builderNewBuilder3.removeAll("Content-Encoding");
            builderNewBuilder3.removeAll("Content-Length");
            builderNewBuilder2.headers(builderNewBuilder3.build());
            builderNewBuilder2.body(new RealResponseBody(strHeader2, -1L, Okio.buffer(source)));
        } else if ("gzip".equalsIgnoreCase(strHeader) && HttpHeaders.hasBody(responseProceed)) {
            GzipSource gzipSource = new GzipSource(responseProceed.body().source());
            Headers.Builder builderNewBuilder4 = responseProceed.headers().newBuilder();
            builderNewBuilder4.removeAll("Content-Encoding");
            builderNewBuilder4.removeAll("Content-Length");
            builderNewBuilder2.headers(builderNewBuilder4.build());
            builderNewBuilder2.body(new RealResponseBody(strHeader2, -1L, Okio.buffer(gzipSource)));
        }
        return builderNewBuilder2.build();
    }
}
