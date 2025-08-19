package com.ss.android.ugc.aweme.di;

import X.C1280850jKK;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.Authenticator;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.CertificatePinner;
import okhttp3.ConnectionPool;
import okhttp3.ConnectionSpec;
import okhttp3.CookieJar;
import okhttp3.Dispatcher;
import okhttp3.Dns;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;

/* loaded from: classes41.dex */
public class OkHttpClientImpl extends OkHttpClient {
    public final OkHttpClient a = C1280850jKK.LIZLLL.LIZ();

    @Override // okhttp3.OkHttpClient
    public final Authenticator authenticator() {
        return this.a.authenticator();
    }

    @Override // okhttp3.OkHttpClient
    public final Cache cache() {
        return this.a.cache();
    }

    @Override // okhttp3.OkHttpClient
    public final CertificatePinner certificatePinner() {
        return this.a.certificatePinner();
    }

    @Override // okhttp3.OkHttpClient
    public final int connectTimeoutMillis() {
        return this.a.connectTimeoutMillis();
    }

    @Override // okhttp3.OkHttpClient
    public final ConnectionPool connectionPool() {
        return this.a.connectionPool();
    }

    @Override // okhttp3.OkHttpClient
    public final List<ConnectionSpec> connectionSpecs() {
        return this.a.connectionSpecs();
    }

    @Override // okhttp3.OkHttpClient
    public final CookieJar cookieJar() {
        return this.a.cookieJar();
    }

    @Override // okhttp3.OkHttpClient
    public final Dispatcher dispatcher() {
        return this.a.dispatcher();
    }

    @Override // okhttp3.OkHttpClient
    public final Dns dns() {
        return this.a.dns();
    }

    @Override // okhttp3.OkHttpClient
    public final EventListener.Factory eventListenerFactory() {
        return this.a.eventListenerFactory();
    }

    @Override // okhttp3.OkHttpClient
    public final boolean followRedirects() {
        return this.a.followRedirects();
    }

    @Override // okhttp3.OkHttpClient
    public final boolean followSslRedirects() {
        return this.a.followSslRedirects();
    }

    @Override // okhttp3.OkHttpClient
    public final HostnameVerifier hostnameVerifier() {
        return this.a.hostnameVerifier();
    }

    @Override // okhttp3.OkHttpClient
    public final List<Interceptor> interceptors() {
        return this.a.interceptors();
    }

    @Override // okhttp3.OkHttpClient
    public final List<Interceptor> networkInterceptors() {
        return this.a.networkInterceptors();
    }

    @Override // okhttp3.OkHttpClient
    public final OkHttpClient.Builder newBuilder() {
        return this.a.newBuilder();
    }

    @Override // okhttp3.OkHttpClient
    public final int pingIntervalMillis() {
        return this.a.pingIntervalMillis();
    }

    @Override // okhttp3.OkHttpClient
    public final List<Protocol> protocols() {
        return this.a.protocols();
    }

    @Override // okhttp3.OkHttpClient
    public final Proxy proxy() {
        return this.a.proxy();
    }

    @Override // okhttp3.OkHttpClient
    public final Authenticator proxyAuthenticator() {
        return this.a.proxyAuthenticator();
    }

    @Override // okhttp3.OkHttpClient
    public final ProxySelector proxySelector() {
        return this.a.proxySelector();
    }

    @Override // okhttp3.OkHttpClient
    public final int readTimeoutMillis() {
        return this.a.readTimeoutMillis();
    }

    @Override // okhttp3.OkHttpClient
    public final boolean retryOnConnectionFailure() {
        return this.a.retryOnConnectionFailure();
    }

    @Override // okhttp3.OkHttpClient
    public final SocketFactory socketFactory() {
        return this.a.socketFactory();
    }

    @Override // okhttp3.OkHttpClient
    public final SSLSocketFactory sslSocketFactory() {
        return this.a.sslSocketFactory();
    }

    @Override // okhttp3.OkHttpClient
    public final int writeTimeoutMillis() {
        return this.a.writeTimeoutMillis();
    }

    @Override // okhttp3.OkHttpClient, okhttp3.Call.Factory
    public final Call newCall(Request request) {
        return this.a.newCall(request);
    }

    @Override // okhttp3.OkHttpClient, okhttp3.WebSocket.Factory
    public final WebSocket newWebSocket(Request request, WebSocketListener webSocketListener) {
        return this.a.newWebSocket(request, webSocketListener);
    }
}
