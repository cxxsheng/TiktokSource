package com.squareup.okhttp;

import X.C1292090jcS;
import X.C1A6F;
import X.C1A71;
import X.C1A77;
import X.C1A79;
import X.C1A7B;
import X.C1A7E;
import X.C1A7J;
import X.C1A7N;
import X.C1A81;
import X.C1A89;
import X.C21753619y7;
import X.C2395101Iif;
import X.C460330Hue;
import X.InterfaceC2178601A7z;
import com.bytedance.memoryx.StringBuilderCache;
import java.net.CookieHandler;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes41.dex */
public class OkHttpClient implements Cloneable {
    public static SSLSocketFactory defaultSslSocketFactory;
    public C1A71 authenticator;
    public Cache cache;
    public C21753619y7 certificatePinner;
    public int connectTimeout;
    public C1A77 connectionPool;
    public List<C2395101Iif> connectionSpecs;
    public CookieHandler cookieHandler;
    public C1A7J dispatcher;
    public C1A81 dns;
    public boolean followRedirects;
    public boolean followSslRedirects;
    public HostnameVerifier hostnameVerifier;
    public final List<InterfaceC2178601A7z> interceptors;
    public C1A89 internalCache;
    public final List<InterfaceC2178601A7z> networkInterceptors;
    public List<Protocol> protocols;
    public Proxy proxy;
    public ProxySelector proxySelector;
    public int readTimeout;
    public boolean retryOnConnectionFailure;
    public final C1A6F routeDatabase;
    public SocketFactory socketFactory;
    public SSLSocketFactory sslSocketFactory;
    public int writeTimeout;
    public static final List<Protocol> DEFAULT_PROTOCOLS = C1292090jcS.LJII(Protocol.HTTP_2, Protocol.SPDY_3, Protocol.HTTP_1_1);
    public static final List<C2395101Iif> DEFAULT_CONNECTION_SPECS = C1292090jcS.LJII(C2395101Iif.LJ, C2395101Iif.LJFF, C2395101Iif.LJI);

    public C1A71 getAuthenticator() {
        return this.authenticator;
    }

    public Cache getCache() {
        return this.cache;
    }

    public C21753619y7 getCertificatePinner() {
        return this.certificatePinner;
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    public C1A77 getConnectionPool() {
        return this.connectionPool;
    }

    public List<C2395101Iif> getConnectionSpecs() {
        return this.connectionSpecs;
    }

    public CookieHandler getCookieHandler() {
        return this.cookieHandler;
    }

    public C1A7J getDispatcher() {
        return this.dispatcher;
    }

    public C1A81 getDns() {
        return this.dns;
    }

    public boolean getFollowRedirects() {
        return this.followRedirects;
    }

    public boolean getFollowSslRedirects() {
        return this.followSslRedirects;
    }

    public HostnameVerifier getHostnameVerifier() {
        return this.hostnameVerifier;
    }

    public List<Protocol> getProtocols() {
        return this.protocols;
    }

    public Proxy getProxy() {
        return this.proxy;
    }

    public ProxySelector getProxySelector() {
        return this.proxySelector;
    }

    public int getReadTimeout() {
        return this.readTimeout;
    }

    public boolean getRetryOnConnectionFailure() {
        return this.retryOnConnectionFailure;
    }

    public SocketFactory getSocketFactory() {
        return this.socketFactory;
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.sslSocketFactory;
    }

    public int getWriteTimeout() {
        return this.writeTimeout;
    }

    public List<InterfaceC2178601A7z> interceptors() {
        return this.interceptors;
    }

    public C1A89 internalCache() {
        return this.internalCache;
    }

    public List<InterfaceC2178601A7z> networkInterceptors() {
        return this.networkInterceptors;
    }

    public C1A6F routeDatabase() {
        return this.routeDatabase;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public OkHttpClient m752clone() {
        return new OkHttpClient(this);
    }

    static {
        C1A7B.LIZIZ = new C1A79();
    }

    public OkHttpClient() {
        this.interceptors = new ArrayList();
        this.networkInterceptors = new ArrayList();
        this.followSslRedirects = true;
        this.followRedirects = true;
        this.retryOnConnectionFailure = true;
        this.connectTimeout = 10000;
        this.readTimeout = 10000;
        this.writeTimeout = 10000;
        this.routeDatabase = new C1A6F();
        this.dispatcher = new C1A7J();
    }

    private synchronized SSLSocketFactory getDefaultSSLSocketFactory() {
        if (defaultSslSocketFactory == null) {
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, null);
                defaultSslSocketFactory = sSLContext.getSocketFactory();
            } catch (GeneralSecurityException unused) {
                throw new AssertionError();
            }
        }
        return defaultSslSocketFactory;
    }

    public OkHttpClient copyWithDefaults() {
        OkHttpClient okHttpClient = new OkHttpClient(this);
        if (okHttpClient.proxySelector == null) {
            okHttpClient.proxySelector = ProxySelector.getDefault();
        }
        if (okHttpClient.cookieHandler == null) {
            okHttpClient.cookieHandler = CookieHandler.getDefault();
        }
        if (okHttpClient.socketFactory == null) {
            okHttpClient.socketFactory = SocketFactory.getDefault();
        }
        if (okHttpClient.sslSocketFactory == null) {
            okHttpClient.sslSocketFactory = getDefaultSSLSocketFactory();
        }
        if (okHttpClient.hostnameVerifier == null) {
            okHttpClient.hostnameVerifier = C460330Hue.LIZ;
        }
        if (okHttpClient.certificatePinner == null) {
            okHttpClient.certificatePinner = C21753619y7.LIZIZ;
        }
        if (okHttpClient.authenticator == null) {
            okHttpClient.authenticator = new C1A71() { // from class: X.1A83
            };
        }
        if (okHttpClient.connectionPool == null) {
            okHttpClient.connectionPool = C1A77.LJI;
        }
        if (okHttpClient.protocols == null) {
            okHttpClient.protocols = DEFAULT_PROTOCOLS;
        }
        if (okHttpClient.connectionSpecs == null) {
            okHttpClient.connectionSpecs = DEFAULT_CONNECTION_SPECS;
        }
        if (okHttpClient.dns == null) {
            okHttpClient.dns = C1A81.LIZ;
        }
        return okHttpClient;
    }

    public OkHttpClient setAuthenticator(C1A71 c1a71) {
        this.authenticator = c1a71;
        return this;
    }

    public OkHttpClient setCertificatePinner(C21753619y7 c21753619y7) {
        this.certificatePinner = c21753619y7;
        return this;
    }

    public OkHttpClient setConnectionPool(C1A77 c1a77) {
        this.connectionPool = c1a77;
        return this;
    }

    public OkHttpClient setCookieHandler(CookieHandler cookieHandler) {
        this.cookieHandler = cookieHandler;
        return this;
    }

    public OkHttpClient setDns(C1A81 c1a81) {
        this.dns = c1a81;
        return this;
    }

    public void setFollowRedirects(boolean z) {
        this.followRedirects = z;
    }

    public OkHttpClient setFollowSslRedirects(boolean z) {
        this.followSslRedirects = z;
        return this;
    }

    public OkHttpClient setHostnameVerifier(HostnameVerifier hostnameVerifier) {
        this.hostnameVerifier = hostnameVerifier;
        return this;
    }

    public OkHttpClient setProxy(Proxy proxy) {
        this.proxy = proxy;
        return this;
    }

    public OkHttpClient setProxySelector(ProxySelector proxySelector) {
        this.proxySelector = proxySelector;
        return this;
    }

    public void setRetryOnConnectionFailure(boolean z) {
        this.retryOnConnectionFailure = z;
    }

    public OkHttpClient setSocketFactory(SocketFactory socketFactory) {
        this.socketFactory = socketFactory;
        return this;
    }

    public OkHttpClient setSslSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.sslSocketFactory = sSLSocketFactory;
        return this;
    }

    public Call newCall(Request request) {
        return new Call(this, request);
    }

    public OkHttpClient setCache(Cache cache) {
        this.cache = cache;
        this.internalCache = null;
        return this;
    }

    public OkHttpClient setConnectionSpecs(List<C2395101Iif> list) {
        this.connectionSpecs = C1292090jcS.LJI(list);
        return this;
    }

    public void setInternalCache(C1A89 c1a89) {
        this.internalCache = c1a89;
        this.cache = null;
    }

    public OkHttpClient setDispatcher(C1A7J c1a7j) {
        if (c1a7j != null) {
            this.dispatcher = c1a7j;
            return this;
        }
        throw new IllegalArgumentException("dispatcher == null");
    }

    public OkHttpClient setProtocols(List<Protocol> list) {
        List listLJI = C1292090jcS.LJI(list);
        if (listLJI.contains(Protocol.HTTP_1_1)) {
            if (!listLJI.contains(Protocol.HTTP_1_0)) {
                if (!listLJI.contains(null)) {
                    this.protocols = C1292090jcS.LJI(listLJI);
                    return this;
                }
                throw new IllegalArgumentException("protocols must not contain null");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("protocols must not contain http/1.0: ");
            sb.append(listLJI);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("protocols doesn't contain http/1.1: ");
        sb2.append(listLJI);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public OkHttpClient(OkHttpClient okHttpClient) {
        C1A89 c1a89;
        ArrayList arrayList = new ArrayList();
        this.interceptors = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.networkInterceptors = arrayList2;
        this.followSslRedirects = true;
        this.followRedirects = true;
        this.retryOnConnectionFailure = true;
        this.connectTimeout = 10000;
        this.readTimeout = 10000;
        this.writeTimeout = 10000;
        this.routeDatabase = okHttpClient.routeDatabase;
        this.dispatcher = okHttpClient.dispatcher;
        this.proxy = okHttpClient.proxy;
        this.protocols = okHttpClient.protocols;
        this.connectionSpecs = okHttpClient.connectionSpecs;
        arrayList.addAll(okHttpClient.interceptors);
        arrayList2.addAll(okHttpClient.networkInterceptors);
        this.proxySelector = okHttpClient.proxySelector;
        this.cookieHandler = okHttpClient.cookieHandler;
        Cache cache = okHttpClient.cache;
        this.cache = cache;
        if (cache != null) {
            c1a89 = cache.internalCache;
        } else {
            c1a89 = okHttpClient.internalCache;
        }
        this.internalCache = c1a89;
        this.socketFactory = okHttpClient.socketFactory;
        this.sslSocketFactory = okHttpClient.sslSocketFactory;
        this.hostnameVerifier = okHttpClient.hostnameVerifier;
        this.certificatePinner = okHttpClient.certificatePinner;
        this.authenticator = okHttpClient.authenticator;
        this.connectionPool = okHttpClient.connectionPool;
        this.dns = okHttpClient.dns;
        this.followSslRedirects = okHttpClient.followSslRedirects;
        this.followRedirects = okHttpClient.followRedirects;
        this.retryOnConnectionFailure = okHttpClient.retryOnConnectionFailure;
        this.connectTimeout = okHttpClient.connectTimeout;
        this.readTimeout = okHttpClient.readTimeout;
        this.writeTimeout = okHttpClient.writeTimeout;
    }

    public OkHttpClient cancel(Object obj) {
        C1A7J dispatcher = getDispatcher();
        synchronized (dispatcher) {
            Iterator it = ((ArrayDeque) dispatcher.LIZIZ).iterator();
            while (it.hasNext()) {
                C1A7N c1a7n = (C1A7N) it.next();
                if (C1292090jcS.LJ(obj, c1a7n.c.originalRequest.tag())) {
                    c1a7n.c.cancel();
                }
            }
            Iterator it2 = ((ArrayDeque) dispatcher.LIZJ).iterator();
            while (it2.hasNext()) {
                C1A7N c1a7n2 = (C1A7N) it2.next();
                if (C1292090jcS.LJ(obj, c1a7n2.c.originalRequest.tag())) {
                    c1a7n2.c.canceled = true;
                    C1A7E c1a7e = c1a7n2.c.engine;
                    if (c1a7e != null) {
                        c1a7e.LIZ();
                    }
                }
            }
            Iterator it3 = ((ArrayDeque) dispatcher.LIZLLL).iterator();
            while (it3.hasNext()) {
                Call call = (Call) it3.next();
                if (C1292090jcS.LJ(obj, call.tag())) {
                    call.cancel();
                }
            }
        }
        return this;
    }

    public void setConnectTimeout(long j, TimeUnit timeUnit) {
        if (j >= 0) {
            if (timeUnit != null) {
                long millis = timeUnit.toMillis(j);
                if (millis <= 2147483647L) {
                    if (millis == 0 && j > 0) {
                        throw new IllegalArgumentException("Timeout too small.");
                    }
                    this.connectTimeout = (int) millis;
                    return;
                }
                throw new IllegalArgumentException("Timeout too large.");
            }
            throw new IllegalArgumentException("unit == null");
        }
        throw new IllegalArgumentException("timeout < 0");
    }

    public void setReadTimeout(long j, TimeUnit timeUnit) {
        if (j >= 0) {
            if (timeUnit != null) {
                long millis = timeUnit.toMillis(j);
                if (millis <= 2147483647L) {
                    if (millis == 0 && j > 0) {
                        throw new IllegalArgumentException("Timeout too small.");
                    }
                    this.readTimeout = (int) millis;
                    return;
                }
                throw new IllegalArgumentException("Timeout too large.");
            }
            throw new IllegalArgumentException("unit == null");
        }
        throw new IllegalArgumentException("timeout < 0");
    }

    public void setWriteTimeout(long j, TimeUnit timeUnit) {
        if (j >= 0) {
            if (timeUnit != null) {
                long millis = timeUnit.toMillis(j);
                if (millis <= 2147483647L) {
                    if (millis == 0 && j > 0) {
                        throw new IllegalArgumentException("Timeout too small.");
                    }
                    this.writeTimeout = (int) millis;
                    return;
                }
                throw new IllegalArgumentException("Timeout too large.");
            }
            throw new IllegalArgumentException("unit == null");
        }
        throw new IllegalArgumentException("timeout < 0");
    }
}
