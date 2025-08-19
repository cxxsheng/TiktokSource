package com.bytedance.bdp.appbase.network.preconnect;

import X.C1A72;
import X.C1A73;
import X.C1C4A;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.client.BdpOkClient;
import com.bytedance.bdp.appbase.network.dns.BdpDnsManager;
import com.bytedance.bdp.appbase.network.preconnect.PreConnectManager;
import com.bytedance.bdp.appbase.network.wrapper.BdpHostCallWrapper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ReflectUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.CertificatePinner;
import okhttp3.ConnectionPool;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.connection.RouteSelector;
import okio.Timeout;

/* loaded from: classes41.dex */
public final class PreConnectManager {
    public static final PreConnectManager INSTANCE = new PreConnectManager();
    public static final C1A72 LIZ = new Call() { // from class: X.1A72
        @Override // okhttp3.Call
        public final void cancel() {
        }

        public final Object clone() {
            return this;
        }

        @Override // okhttp3.Call
        public final Call clone() {
            return this;
        }

        @Override // okhttp3.Call
        public final void enqueue(Callback callback) {
        }

        @Override // okhttp3.Call
        public final Response execute() {
            return null;
        }

        @Override // okhttp3.Call
        public final boolean isCanceled() {
            return false;
        }

        @Override // okhttp3.Call
        public final boolean isExecuted() {
            return false;
        }

        @Override // okhttp3.Call
        public final Request request() {
            return null;
        }

        @Override // okhttp3.Call
        public final Timeout timeout() {
            return null;
        }
    };

    public interface PreConnectListener {
        void onFailed(String str, boolean z, Throwable th);

        void onSuccess(String str, long j, boolean z, boolean z2);
    }

    public static Address LIZ(OkHttpClient okHttpClient, HttpUrl httpUrl) {
        SSLSocketFactory sslSocketFactory;
        HostnameVerifier hostnameVerifier;
        CertificatePinner certificatePinner;
        if (httpUrl.isHttps()) {
            sslSocketFactory = okHttpClient.sslSocketFactory();
            hostnameVerifier = okHttpClient.hostnameVerifier();
            certificatePinner = okHttpClient.certificatePinner();
        } else {
            sslSocketFactory = null;
            hostnameVerifier = null;
            certificatePinner = null;
        }
        return new Address(httpUrl.host(), httpUrl.port(), okHttpClient.dns(), okHttpClient.socketFactory(), sslSocketFactory, hostnameVerifier, certificatePinner, okHttpClient.proxyAuthenticator(), okHttpClient.proxy(), okHttpClient.protocols(), okHttpClient.connectionSpecs(), okHttpClient.proxySelector());
    }

    public static void LIZJ(ConnectionPool connectionPool, RealConnection realConnection) {
        Object field = ReflectUtil.getField(connectionPool, "routeDatabase");
        Intrinsics.checkNotNullExpressionValue(field, "getField(connectionPool, \"routeDatabase\")");
        ((RouteDatabase) field).connected(realConnection.route());
        synchronized (connectionPool) {
            ReflectUtil.callMethodOrThrow(connectionPool, "put", realConnection);
        }
    }

    public static boolean LIZIZ(ConnectionPool connectionPool, Address address, Route route) {
        synchronized (connectionPool) {
            Object field = ReflectUtil.getField(connectionPool, "connections");
            Intrinsics.checkNotNullExpressionValue(field, "getField(connectionPool, \"connections\")");
            Iterator it = ((Deque) field).iterator();
            while (it.hasNext()) {
                if (((RealConnection) it.next()).isEligible(address, route)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [X.1A73] */
    public final void preConnect(final BdpAppContext bdpAppContext, final BdpFromSource from, List<String> urls, BdpRequestType type, boolean z, boolean z2, final boolean z3, final PreConnectListener preConnectListener) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(type, "type");
        if (urls.isEmpty()) {
            return;
        }
        if (type == BdpRequestType.OK) {
            final ?? r11 = new EventListener() { // from class: X.1A73
            };
            for (final String str : urls) {
                OkHttpClient.Builder builderNewBuilder = BdpOkClient.getClient(str).newBuilder();
                if (z) {
                    builderNewBuilder.dns(BdpDnsManager.INSTANCE);
                }
                if (z2) {
                    builderNewBuilder.protocols(CollectionsKt__CollectionsKt.arrayListOf(Protocol.HTTP_1_1, Protocol.HTTP_2));
                } else {
                    builderNewBuilder.protocols(CollectionsKt__CollectionsKt.arrayListOf(Protocol.HTTP_1_1));
                }
                builderNewBuilder.interceptors().clear();
                builderNewBuilder.networkInterceptors().clear();
                final OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.nonCancel();
                builder.onIO();
                builder.priority(BdpTask.Priority.LOW);
                builder.runnable(new Function0<Unit>() { // from class: com.bytedance.bdp.appbase.network.preconnect.PreConnectManager$preConnectOkHttp$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        Object objCreateFailure;
                        long jElapsedRealtime;
                        HttpUrl httpUrl;
                        RouteSelector.Selection next;
                        String str2 = str;
                        OkHttpClient okHttpClient = okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build;
                        PreConnectManager.PreConnectListener preConnectListener2 = preConnectListener;
                        boolean z4 = z3;
                        C1A73 c1a73 = r11;
                        try {
                            jElapsedRealtime = SystemClock.elapsedRealtime();
                            httpUrl = HttpUrl.parse(str2);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.bd.app.n.pre15.PreConnectManager$preConnectOkHttp$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (httpUrl != null) {
                            PreConnectManager preConnectManager = PreConnectManager.INSTANCE;
                            Intrinsics.checkNotNullExpressionValue(okHttpClient, "okHttpClient");
                            preConnectManager.getClass();
                            Address addressLIZ = PreConnectManager.LIZ(okHttpClient, httpUrl);
                            ConnectionPool connectionPool = okHttpClient.connectionPool();
                            Intrinsics.checkNotNullExpressionValue(connectionPool, "okHttpClient.connectionPool()");
                            if (PreConnectManager.LIZIZ(connectionPool, addressLIZ, null)) {
                                if (preConnectListener2 != null) {
                                    preConnectListener2.onSuccess(str2, jElapsedRealtime, z4, true);
                                }
                            } else {
                                Object field = ReflectUtil.getField(connectionPool, "routeDatabase");
                                Intrinsics.checkNotNullExpressionValue(field, "getField(connectionPool, \"routeDatabase\")");
                                RouteSelector routeSelector = new RouteSelector(addressLIZ, (RouteDatabase) field, PreConnectManager.LIZ, EventListener.NONE);
                                if (routeSelector.hasNext() && (next = routeSelector.next()) != null) {
                                    List<Route> all = next.getAll();
                                    Intrinsics.checkNotNullExpressionValue(all, "routeSelector.all");
                                    Iterator<T> it = all.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            Route route = (Route) it.next();
                                            PreConnectManager.INSTANCE.getClass();
                                            if (PreConnectManager.LIZIZ(connectionPool, addressLIZ, route)) {
                                                if (preConnectListener2 != null) {
                                                    preConnectListener2.onSuccess(str2, jElapsedRealtime, z4, true);
                                                }
                                            }
                                        } else {
                                            RealConnection realConnection = new RealConnection(connectionPool, next.next());
                                            realConnection.connect(okHttpClient.connectTimeoutMillis(), okHttpClient.readTimeoutMillis(), okHttpClient.writeTimeoutMillis(), okHttpClient.pingIntervalMillis(), okHttpClient.retryOnConnectionFailure(), PreConnectManager.LIZ, c1a73);
                                            PreConnectManager.INSTANCE.getClass();
                                            PreConnectManager.LIZJ(connectionPool, realConnection);
                                            if (preConnectListener2 != null) {
                                                preConnectListener2.onSuccess(str2, jElapsedRealtime, z4, false);
                                            }
                                        }
                                    }
                                } else {
                                    throw new IllegalArgumentException("no routeSelector find");
                                }
                            }
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                PreConnectManager.PreConnectListener preConnectListener3 = preConnectListener;
                                String str3 = str;
                                boolean z5 = z3;
                                if (preConnectListener3 != null) {
                                    preConnectListener3.onFailed(str3, z5, thM1869exceptionOrNullimpl);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        throw new IllegalArgumentException("url parse error");
                    }
                });
                builder.build().start();
            }
            return;
        }
        final BdpNetworkService bdpNetworkService = (BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class);
        for (final String str2 : urls) {
            BdpTask.Builder builder2 = new BdpTask.Builder();
            builder2.nonCancel();
            builder2.onIO();
            builder2.priority(BdpTask.Priority.LOW);
            builder2.runnable(new Function0<Unit>() { // from class: com.bytedance.bdp.appbase.network.preconnect.PreConnectManager$preConnectHost$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    BdpFromSource bdpFromSource;
                    IAppInfo appInfo;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        if (BdpHostCallWrapper.LJIIIIZZ.getValue().booleanValue() && (bdpFromSource = from) != BdpFromSource.preconnect_sdk) {
                            BdpNetworkService bdpNetworkService2 = bdpNetworkService;
                            String str3 = str2;
                            PreConnectManager preConnectManager = PreConnectManager.INSTANCE;
                            BdpAppContext bdpAppContext2 = bdpAppContext;
                            preConnectManager.getClass();
                            BdpNetHeaders.Builder builder3 = new BdpNetHeaders.Builder();
                            String appId = null;
                            if (bdpAppContext2 != null && (appInfo = bdpAppContext2.getAppInfo()) != null) {
                                appId = appInfo.getAppId();
                            }
                            C1C4A.LIZ(builder3, appId, bdpFromSource);
                            bdpNetworkService2.preConnect(str3, builder3.build().toMap(false, true));
                        } else {
                            bdpNetworkService.preConnect(str2);
                        }
                        PreConnectManager.PreConnectListener preConnectListener2 = preConnectListener;
                        if (preConnectListener2 != null) {
                            preConnectListener2.onSuccess(str2, jElapsedRealtime, false, false);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.bd.app.n.pre15.PreConnectManager$preConnectHost$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        PreConnectManager.PreConnectListener preConnectListener3 = preConnectListener;
                        if (preConnectListener3 != null) {
                            preConnectListener3.onFailed(str2, false, th);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            builder2.build().start();
        }
    }
}
