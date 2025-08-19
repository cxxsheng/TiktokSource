package okhttp3.internal.http;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.HttpRetryException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.CertificatePinner;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.ttnet.TTConfigManager;
import okhttp3.ttnet.TTNetDnsRetryHelper;
import okhttp3.ttnet.TTNetUtils;
import okhttp3.ttnet.TTOkHttpConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class RetryAndFollowUpInterceptor implements Interceptor {
    public static final List<String> SAFE_STANDARD_REQUEST_HEADERS = Util.immutableList("Accept", "Accept-Charset", "Accept-Encoding", "Accept-Language", "Authorization", "Cache-Control", "Connection", "Content-Length", "Content-Type", "Host", "If-Match", "If-Modified-Since", "If-None-Match", "If-Range", "If-Unmodified-Since", "Origin", "Pragma", "Proxy-Authorization", "Proxy-Connection", "Range", "Referer", "Transfer-Encoding", "User-Agent");
    public Object callStackTrace;
    public volatile boolean canceled;
    public volatile int canceledReason = TTOkHttpConstants.ERR_TTNET_UNKNOWN;
    public final OkHttpClient client;
    public final boolean forWebSocket;
    public volatile boolean hasTriedForceHttpDns;
    public volatile StreamAllocation streamAllocation;

    private boolean needRedirectToPost(int i) {
        return i == 308 || i == 307;
    }

    public boolean canceledReason() {
        return this.canceled;
    }

    public boolean isCanceled() {
        return this.canceled;
    }

    public StreamAllocation streamAllocation() {
        return this.streamAllocation;
    }

    public void setCallStackTrace(Object obj) {
        this.callStackTrace = obj;
    }

    private void removeCookieHeader(Request.Builder builder) {
        builder.removeHeader("Cookie");
        builder.removeHeader("Cookie2");
        builder.removeHeader("X-SS-Cookie");
    }

    public void cancel(int i) {
        this.canceledReason = i;
        this.canceled = true;
        StreamAllocation streamAllocation = this.streamAllocation;
        if (streamAllocation != null) {
            streamAllocation.cancel(i);
        }
    }

    private Address createAddress(HttpUrl httpUrl) {
        SSLSocketFactory sslSocketFactory;
        HostnameVerifier hostnameVerifier;
        CertificatePinner certificatePinner;
        if (httpUrl.isHttps()) {
            sslSocketFactory = this.client.sslSocketFactory();
            hostnameVerifier = this.client.hostnameVerifier();
            certificatePinner = this.client.certificatePinner();
        } else {
            sslSocketFactory = null;
            hostnameVerifier = null;
            certificatePinner = null;
        }
        return new Address(httpUrl.host(), httpUrl.port(), this.client.dns(), this.client.socketFactory(), sslSocketFactory, hostnameVerifier, certificatePinner, this.client.proxyAuthenticator(), this.client.proxy(), this.client.protocols(), this.client.connectionSpecs(), this.client.proxySelector(), this.client.ttnetDns());
    }

    private boolean isInSecureRedirectBlackList(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator<String> it = TTConfigManager.inst().getRedirectRequestControlConfig().mSecureRedirectBlackList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (str.equals(next)) {
                return true;
            }
            if (!next.startsWith(".")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(".");
                sb.append(next);
                next = StringBuilderCache.release(sb);
            }
            if (str.toLowerCase().endsWith(next.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    private boolean isInSecureRedirectWhiteList(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator<String> it = TTConfigManager.inst().getRedirectRequestControlConfig().mSecureRedirectWhiteList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (str.equals(next)) {
                return true;
            }
            if (!next.startsWith(".")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(".");
                sb.append(next);
                next = StringBuilderCache.release(sb);
            }
            if (str.toLowerCase().endsWith(next.toLowerCase())) {
                return true;
            }
        }
        TTConfigManager.inst();
        return TTConfigManager.inCookieHostList(str);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws JSONException, IOException {
        boolean z;
        Response responseProceed;
        Request request = chain.request();
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Call call = realInterceptorChain.call();
        EventListener eventListener = realInterceptorChain.eventListener();
        StreamAllocation streamAllocation = new StreamAllocation(this.client.connectionPool(), createAddress(request.url()), call, eventListener, this.callStackTrace);
        this.streamAllocation = streamAllocation;
        int i = 0;
        Response response = null;
        while (!this.canceled) {
            try {
                try {
                    try {
                        responseProceed = realInterceptorChain.proceed(request, streamAllocation, null, null);
                        if (response != null) {
                            Response.Builder builderNewBuilder = responseProceed.newBuilder();
                            Response.Builder builderNewBuilder2 = response.newBuilder();
                            builderNewBuilder2.body(null);
                            builderNewBuilder.priorResponse(builderNewBuilder2.build());
                            responseProceed = builderNewBuilder.build();
                        }
                    } catch (RouteException e) {
                        if (!recover(e.getLastConnectException(), streamAllocation, false, request)) {
                            throw e.getFirstConnectException();
                        }
                    }
                } catch (IOException e2) {
                    if (!(e2 instanceof ConnectionShutdownException)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!recover(e2, streamAllocation, z, request)) {
                        throw e2;
                    }
                }
                try {
                    request = followUpRequest(responseProceed, streamAllocation.route(), call, eventListener);
                    if (request != null) {
                        Util.closeQuietly(responseProceed.body());
                        i++;
                        if (i <= 20) {
                            if (!(request.body() instanceof UnrepeatableRequestBody)) {
                                if (!sameConnection(responseProceed, request.url())) {
                                    streamAllocation.release();
                                    streamAllocation = new StreamAllocation(this.client.connectionPool(), createAddress(request.url()), call, eventListener, this.callStackTrace);
                                    this.streamAllocation = streamAllocation;
                                } else if (streamAllocation.codec() != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Closing the body of ");
                                    sb.append(responseProceed);
                                    sb.append(" didn't close its backing stream. Bad interceptor?");
                                    throw new IllegalStateException(StringBuilderCache.release(sb));
                                }
                                response = responseProceed;
                            } else {
                                streamAllocation.release();
                                throw new HttpRetryException("Cannot retry streamed HTTP body", responseProceed.code());
                            }
                        } else {
                            streamAllocation.release();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Too many follow-up requests: ");
                            sb2.append(i);
                            throw new ProtocolException(StringBuilderCache.release(sb2));
                        }
                    } else {
                        streamAllocation.release();
                        return responseProceed;
                    }
                } catch (IOException e3) {
                    streamAllocation.release();
                    throw e3;
                }
            } catch (Throwable th) {
                streamAllocation.streamFailed(null);
                streamAllocation.release();
                throw th;
            }
        }
        streamAllocation.release();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Canceled#Reason=");
        sb3.append(this.canceledReason);
        throw new IOException(StringBuilderCache.release(sb3));
    }

    public RetryAndFollowUpInterceptor(OkHttpClient okHttpClient, boolean z) {
        this.client = okHttpClient;
        this.forWebSocket = z;
    }

    private boolean requestIsUnrepeatable(IOException iOException, Request request) {
        if (!(request.body() instanceof UnrepeatableRequestBody) && !(iOException instanceof FileNotFoundException)) {
            return false;
        }
        return true;
    }

    private int retryAfter(Response response, int i) {
        String strHeader = response.header("Retry-After");
        if (strHeader == null) {
            return i;
        }
        if (strHeader.matches("\\d+")) {
            return Integer.valueOf(strHeader).intValue();
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    private boolean isRecoverable(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            if (!(iOException instanceof SocketTimeoutException) || z) {
                return false;
            }
            return true;
        }
        if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        return true;
    }

    private boolean sameConnection(Response response, HttpUrl httpUrl) {
        HttpUrl httpUrlUrl = response.request().url();
        if (httpUrlUrl.host().equals(httpUrl.host()) && httpUrlUrl.port() == httpUrl.port() && httpUrlUrl.scheme().equals(httpUrl.scheme())) {
            return true;
        }
        return false;
    }

    private boolean shouldRetryForceHttpDnsOnError(IOException iOException, Request request) {
        if (this.hasTriedForceHttpDns) {
            return false;
        }
        this.hasTriedForceHttpDns = true;
        int iConvertExceptionToErrorCode = TTNetUtils.convertExceptionToErrorCode(iOException);
        if (!TTConfigManager.inst().shouldRetryForceHttpdnsOnError(iOException, request, iConvertExceptionToErrorCode)) {
            return false;
        }
        this.streamAllocation.resetRouteSelector(iConvertExceptionToErrorCode);
        TTNetDnsRetryHelper.inst().setForceHttpDns(request, true);
        return true;
    }

    public boolean shouldSkipRemoveHeader(String str, List<String> list, List<String> list2) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.equalsIgnoreCase(it.next())) {
                return true;
            }
        }
        Iterator<String> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (str.equalsIgnoreCase(it2.next())) {
                return false;
            }
        }
        Iterator<String> it3 = SAFE_STANDARD_REQUEST_HEADERS.iterator();
        while (it3.hasNext()) {
            if (str.equalsIgnoreCase(it3.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean recover(IOException iOException, StreamAllocation streamAllocation, boolean z, Request request) throws IOException {
        streamAllocation.streamFailed(iOException);
        if (!this.client.retryOnConnectionFailure()) {
            return false;
        }
        if (z && requestIsUnrepeatable(iOException, request)) {
            return false;
        }
        if (!isRecoverable(iOException, z)) {
            return shouldRetryForceHttpDnsOnError(iOException, request);
        }
        if (!streamAllocation().hasMoreRoutes()) {
            return shouldRetryForceHttpDnsOnError(iOException, request);
        }
        return true;
    }

    private Request followUpRequest(Response response, Route route, Call call, EventListener eventListener) throws ProtocolException, JSONException {
        String strHeader;
        HttpUrl httpUrlResolve;
        if (response != null) {
            int iCode = response.code();
            String strMethod = response.request().method();
            boolean z = false;
            RequestBody requestBodyBody = null;
            if (iCode != 307 && iCode != 308) {
                if (iCode != 401) {
                    if (iCode != 503) {
                        if (iCode != 407) {
                            if (iCode != 408) {
                                switch (iCode) {
                                    case 300:
                                    case 301:
                                    case 302:
                                    case 303:
                                        break;
                                    default:
                                        return null;
                                }
                            } else {
                                if (!this.client.retryOnConnectionFailure() || (response.request().body() instanceof UnrepeatableRequestBody)) {
                                    return null;
                                }
                                if ((response.priorResponse() != null && response.priorResponse().code() == 408) || retryAfter(response, 0) > 0) {
                                    return null;
                                }
                                return response.request();
                            }
                        } else {
                            if (route.proxy().type() == Proxy.Type.HTTP) {
                                return this.client.proxyAuthenticator().authenticate(route, response);
                            }
                            throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                        }
                    } else {
                        if ((response.priorResponse() != null && response.priorResponse().code() == 503) || retryAfter(response, UserPublishActiveness.INVALID_VALUE) != 0) {
                            return null;
                        }
                        return response.request();
                    }
                } else {
                    return this.client.authenticator().authenticate(route, response);
                }
            }
            if (!this.client.followRedirects() || (strHeader = response.header("Location")) == null || (httpUrlResolve = response.request().url().resolve(strHeader)) == null) {
                return null;
            }
            if (!httpUrlResolve.scheme().equals(response.request().url().scheme()) && !this.client.followSslRedirects()) {
                return null;
            }
            Request.Builder builderNewBuilder = response.request().newBuilder();
            if (HttpMethod.permitsRequestBody(strMethod)) {
                if (HttpMethod.redirectsWithBody(strMethod) || needRedirectToPost(iCode)) {
                    z = true;
                }
                if (!needRedirectToPost(iCode) && HttpMethod.redirectsToGet(strMethod)) {
                    builderNewBuilder.method("GET", null);
                } else {
                    if (z) {
                        requestBodyBody = response.request().body();
                    }
                    builderNewBuilder.method(strMethod, requestBodyBody);
                }
                if (!z) {
                    builderNewBuilder.removeHeader("Transfer-Encoding");
                    builderNewBuilder.removeHeader("Content-Length");
                    builderNewBuilder.removeHeader("Content-Type");
                }
            }
            if (!sameConnection(response, httpUrlResolve)) {
                builderNewBuilder.removeHeader("Authorization");
            }
            handleRedirectHeaders(call, response.request(), httpUrlResolve, builderNewBuilder, eventListener);
            builderNewBuilder.url(httpUrlResolve);
            return builderNewBuilder.build();
        }
        throw new IllegalStateException();
    }

    private void handleRedirectHeaders(Call call, Request request, HttpUrl httpUrl, Request.Builder builder, EventListener eventListener) throws JSONException {
        if (request != null && httpUrl != null && !TextUtils.isEmpty(httpUrl.host()) && !this.client.enableBoe()) {
            if ((request.isHttps() || (request.originUrl() != null && request.originUrl().isHttps())) && !httpUrl.isHttps()) {
                tryRemoveInsecureRequestHeader(call, request, httpUrl, true, builder, eventListener);
                if (TTConfigManager.inCookieHostList(httpUrl.host())) {
                    builder.addHeader("x-metasec-ok-bypass-downgrade-cookie", ProfileManager.VERSION);
                    return;
                }
                return;
            }
            if (TTConfigManager.inst().getRedirectRequestControlConfig().mOnlyControlWebview.get() || request.url().host().equals(httpUrl.host())) {
                return;
            }
            if ((request.originUrl() != null && httpUrl.host().equals(request.originUrl().host())) || isInSecureRedirectWhiteList(httpUrl.host())) {
                return;
            }
            tryRemoveInsecureRequestHeader(call, request, httpUrl, false, builder, eventListener);
        }
    }

    private void tryRemoveInsecureRequestHeader(Call call, Request request, HttpUrl httpUrl, boolean z, Request.Builder builder, EventListener eventListener) throws JSONException {
        TTConfigManager.RedirectRequestControlConfig redirectRequestControlConfig = TTConfigManager.inst().getRedirectRequestControlConfig();
        ArrayList arrayList = new ArrayList();
        boolean z2 = true;
        if (!redirectRequestControlConfig.mV2On.get()) {
            if (!redirectRequestControlConfig.mRmInsecureRedirectHeadersOutWhiteList.get() && !isInSecureRedirectBlackList(httpUrl.host())) {
                z2 = false;
            }
            if (!TextUtils.isEmpty(request.header("x-tt-token"))) {
                arrayList.add("x-tt-token");
            }
            if (!TextUtils.isEmpty(request.header("Cookie"))) {
                arrayList.add("Cookie");
            }
            if (!TextUtils.isEmpty(request.header("Cookie2"))) {
                arrayList.add("Cookie2");
            }
            if (!TextUtils.isEmpty(request.header("X-SS-Cookie"))) {
                arrayList.add("X-SS-Cookie");
            }
            Iterator<String> it = redirectRequestControlConfig.mSecureHeaders.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (!TextUtils.isEmpty(request.header(next))) {
                    arrayList.add(next);
                }
            }
        } else {
            Iterator<Map.Entry<String, List<String>>> it2 = request.headers().toMultimap().entrySet().iterator();
            while (it2.hasNext()) {
                String key = it2.next().getKey();
                if (!shouldSkipRemoveHeader(key, redirectRequestControlConfig.mKeepHeadersV2, redirectRequestControlConfig.mRmStdKeepHeadersV2)) {
                    arrayList.add(key);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z3 = z2 | z;
        if (z3) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                builder.removeHeader((String) it3.next());
            }
        }
        if (redirectRequestControlConfig.mDisableReportInsecureRedirect.get()) {
            return;
        }
        reportInsecureRequestHeader(call, request, httpUrl, eventListener, z3, z, arrayList, redirectRequestControlConfig);
    }

    private void reportInsecureRequestHeader(Call call, Request request, HttpUrl httpUrl, EventListener eventListener, boolean z, boolean z2, List<String> list, TTConfigManager.RedirectRequestControlConfig redirectRequestControlConfig) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("src", "ttok");
            if (redirectRequestControlConfig.mReportFullUrl.get()) {
                jSONObject.put("origin_url", request.url());
                jSONObject.put("rect_url", httpUrl.url());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(request.url().scheme());
            sb.append("://");
            sb.append(request.url().host());
            jSONObject.put("origin_host", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(httpUrl.scheme());
            sb2.append("://");
            sb2.append(httpUrl.host());
            jSONObject.put("rect_host", StringBuilderCache.release(sb2));
            jSONObject.put("origin_path", request.url().encodedPath());
            jSONObject.put("rect_path", httpUrl.encodedPath());
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.put("scy_headers", jSONArray);
            jSONObject.put("remove_scy_header", z);
            jSONObject.put("downgrade", z2);
            if (redirectRequestControlConfig.mV2On.get()) {
                jSONObject.put("ctl_ver", "v2");
            }
            if (eventListener != null) {
                eventListener.callInSecureRedirect(call, jSONObject);
            }
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
