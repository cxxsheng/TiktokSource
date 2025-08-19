package okhttp3.internal.cache;

import com.bytedance.common.profilesdk.ProfileManager;
import com.vivo.push.BuildConfig;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.RealResponseBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* loaded from: classes41.dex */
public final class CacheInterceptor implements Interceptor {
    public final InternalCache cache;

    public CacheInterceptor(InternalCache internalCache) {
        this.cache = internalCache;
    }

    public static boolean isContentSpecificHeader(String str) {
        if (!"Content-Length".equalsIgnoreCase(str) && !"Content-Encoding".equalsIgnoreCase(str) && !"Content-Type".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public static Response stripBody(Response response) {
        if (response != null && response.body() != null) {
            Response.Builder builderNewBuilder = response.newBuilder();
            builderNewBuilder.body(null);
            return builderNewBuilder.build();
        }
        return response;
    }

    public static boolean isEndToEnd(String str) {
        if (!"Connection".equalsIgnoreCase(str) && !"Keep-Alive".equalsIgnoreCase(str) && !"Proxy-Authenticate".equalsIgnoreCase(str) && !"Proxy-Authorization".equalsIgnoreCase(str) && !"TE".equalsIgnoreCase(str) && !"Trailers".equalsIgnoreCase(str) && !"Transfer-Encoding".equalsIgnoreCase(str) && !"Upgrade".equalsIgnoreCase(str)) {
            return true;
        }
        return false;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Response response;
        InternalCache internalCache = this.cache;
        if (internalCache != null) {
            response = internalCache.get(chain.request());
        } else {
            response = null;
        }
        CacheStrategy cacheStrategy = new CacheStrategy.Factory(System.currentTimeMillis(), chain.request(), response).get();
        Request request = cacheStrategy.networkRequest;
        Response response2 = cacheStrategy.cacheResponse;
        InternalCache internalCache2 = this.cache;
        if (internalCache2 != null) {
            internalCache2.trackResponse(cacheStrategy);
        }
        if (response != null && response2 == null) {
            Util.closeQuietly(response.body());
        }
        if (request == null) {
            if (response2 == null) {
                Response.Builder builder = new Response.Builder();
                builder.request(chain.request());
                builder.protocol(Protocol.HTTP_1_1);
                builder.code(BuildConfig.VERSION_CODE);
                builder.message("Unsatisfiable Request (only-if-cached)");
                builder.body(Util.EMPTY_RESPONSE);
                builder.sentRequestAtMillis(-1L);
                builder.receivedResponseAtMillis(System.currentTimeMillis());
                return builder.build();
            }
            Response.Builder builderNewBuilder = response2.newBuilder();
            builderNewBuilder.cacheResponse(stripBody(response2));
            return builderNewBuilder.build();
        }
        try {
            Response responseProceed = chain.proceed(request);
            if (responseProceed == null && response != null) {
            }
            if (response2 != null) {
                if (responseProceed.code() == 304) {
                    Response.Builder builderNewBuilder2 = response2.newBuilder();
                    builderNewBuilder2.headers(combine(response2.headers(), responseProceed.headers()));
                    builderNewBuilder2.sentRequestAtMillis(responseProceed.sentRequestAtMillis());
                    builderNewBuilder2.receivedResponseAtMillis(responseProceed.receivedResponseAtMillis());
                    builderNewBuilder2.cacheResponse(stripBody(response2));
                    builderNewBuilder2.networkResponse(stripBody(responseProceed));
                    Response responseBuild = builderNewBuilder2.build();
                    responseProceed.body().close();
                    this.cache.trackConditionalCacheHit();
                    this.cache.update(response2, responseBuild);
                    return responseBuild;
                }
                Util.closeQuietly(response2.body());
            }
            Response.Builder builderNewBuilder3 = responseProceed.newBuilder();
            builderNewBuilder3.cacheResponse(stripBody(response2));
            builderNewBuilder3.networkResponse(stripBody(responseProceed));
            Response responseBuild2 = builderNewBuilder3.build();
            if (this.cache != null) {
                if (HttpHeaders.hasBody(responseBuild2) && CacheStrategy.isCacheable(responseBuild2, request)) {
                    return cacheWritingResponse(this.cache.put(responseBuild2), responseBuild2);
                }
                if (HttpMethod.invalidatesCache(request.method())) {
                    try {
                        this.cache.remove(request);
                    } catch (IOException unused) {
                    }
                }
            }
            return responseBuild2;
        } finally {
            if (response != null) {
                Util.closeQuietly(response.body());
            }
        }
    }

    private Response cacheWritingResponse(final CacheRequest cacheRequest, Response response) {
        Sink sinkBody;
        if (cacheRequest == null || (sinkBody = cacheRequest.body()) == null) {
            return response;
        }
        final BufferedSource bufferedSourceSource = response.body().source();
        final BufferedSink bufferedSinkBuffer = Okio.buffer(sinkBody);
        Source source = new Source() { // from class: okhttp3.internal.cache.CacheInterceptor.1
            public boolean cacheRequestClosed;

            @Override // okio.Source
            public Timeout timeout() {
                return bufferedSourceSource.timeout();
            }

            @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                if (!this.cacheRequestClosed && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                    this.cacheRequestClosed = true;
                    cacheRequest.abort();
                }
                bufferedSourceSource.close();
            }

            @Override // okio.Source
            public long read(Buffer buffer, long j) throws IOException {
                try {
                    long j2 = bufferedSourceSource.read(buffer, j);
                    if (j2 == -1) {
                        if (!this.cacheRequestClosed) {
                            this.cacheRequestClosed = true;
                            bufferedSinkBuffer.close();
                        }
                        return -1L;
                    }
                    buffer.copyTo(bufferedSinkBuffer.buffer(), buffer.size() - j2, j2);
                    bufferedSinkBuffer.emitCompleteSegments();
                    return j2;
                } catch (IOException e) {
                    if (!this.cacheRequestClosed) {
                        this.cacheRequestClosed = true;
                        cacheRequest.abort();
                    }
                    throw e;
                }
            }
        };
        String strHeader = response.header("Content-Type");
        long jContentLength = response.body().contentLength();
        Response.Builder builderNewBuilder = response.newBuilder();
        builderNewBuilder.body(new RealResponseBody(strHeader, jContentLength, Okio.buffer(source)));
        return builderNewBuilder.build();
    }

    public static Headers combine(Headers headers, Headers headers2) {
        Headers.Builder builder = new Headers.Builder();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            String strName = headers.name(i);
            String strValue = headers.value(i);
            if ((!"Warning".equalsIgnoreCase(strName) || !strValue.startsWith(ProfileManager.VERSION)) && (isContentSpecificHeader(strName) || !isEndToEnd(strName) || headers2.get(strName) == null)) {
                Internal.instance.addLenient(builder, strName, strValue);
            }
        }
        int size2 = headers2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            String strName2 = headers2.name(i2);
            if (!isContentSpecificHeader(strName2) && isEndToEnd(strName2)) {
                Internal.instance.addLenient(builder, strName2, headers2.value(i2));
            }
        }
        return builder.build();
    }
}
