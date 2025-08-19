package com.tt.miniapp.net;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.network.BdpNetworkEventHelper;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.client.BdpOkClient;
import com.bytedance.bdp.appbase.network.wrapper.BdpOkMetricListener;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.tt.miniapp.net.interceptor.EncodeResponseInterceptor;
import com.tt.miniapphost.util.StorageUtil;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.Dispatcher;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;

/* loaded from: classes41.dex */
public class NetBus extends ContextService<BdpAppContext> {
    public static EventListener.Factory factory = new AnonymousClass1();
    public static volatile OkHttpClient sBusinessClient;
    public static volatile OkHttpClient sDebugClient;
    public static volatile OkHttpClient sDefaultClient;
    public OkHttpClient okHttpClient;

    public OkHttpClient getOkHttpClient() {
        return this.okHttpClient;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        this.okHttpClient = getBusinessClient();
    }

    public static OkHttpClient getBusinessClient() {
        if (sBusinessClient == null) {
            synchronized (NetBus.class) {
                if (sBusinessClient == null) {
                    OkHttpClient.Builder builderNewBuilder = getDefaultClient().newBuilder();
                    builderNewBuilder.addInterceptor(new EncodeResponseInterceptor());
                    sBusinessClient = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
                }
            }
        }
        return sBusinessClient;
    }

    public static OkHttpClient getDebugClient() {
        if (sDebugClient == null) {
            synchronized (NetBus.class) {
                if (sDebugClient == null) {
                    OkHttpClient.Builder builder = new OkHttpClient.Builder();
                    builder.eventListenerFactory(factory);
                    OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
                    Dispatcher dispatcher = okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build.dispatcher();
                    if (dispatcher != null) {
                        setDispatcherThreadFactoryName(dispatcher, "DebugOkHttp Dispatcher");
                    }
                    sDebugClient = okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build;
                }
            }
        }
        return sDebugClient;
    }

    public static OkHttpClient getDefaultClient() {
        OkHttpClient.Builder builder;
        if (sDefaultClient == null) {
            synchronized (NetBus.class) {
                if (sDefaultClient == null) {
                    OkHttpClient internalClient = BdpOkClient.getInternalClient();
                    if (internalClient != null) {
                        builder = internalClient.newBuilder();
                    } else {
                        builder = new OkHttpClient.Builder();
                    }
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    builder.connectTimeout(60000L, timeUnit);
                    builder.writeTimeout(60000L, timeUnit);
                    builder.readTimeout(60000L, timeUnit);
                    builder.protocols(Arrays.asList(Protocol.HTTP_1_1, Protocol.HTTP_2));
                    builder.eventListenerFactory(factory);
                    OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
                    Dispatcher dispatcher = okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build.dispatcher();
                    if (dispatcher != null) {
                        setDispatcherThreadFactoryName(dispatcher, "TmaOkHttp Dispatcher");
                        dispatcher.setMaxRequestsPerHost(10);
                    }
                    sDefaultClient = okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build;
                }
            }
        }
        return sDefaultClient;
    }

    /* renamed from: com.tt.miniapp.net.NetBus$1, reason: invalid class name */
    /* loaded from: classes43.dex */
    public class AnonymousClass1 implements EventListener.Factory {
        public BdpNetworkMetric metric = new BdpNetworkMetric();

        @Override // okhttp3.EventListener.Factory
        public EventListener create(Call call) {
            return new BdpOkMetricListener(this.metric) { // from class: com.tt.miniapp.net.NetBus.1.1
                public Response response;

                @Override // com.bytedance.bdp.appbase.network.wrapper.BdpOkMetricListener, okhttp3.EventListener
                public void callEnd(Call call2) {
                    int iCode;
                    String strMessage;
                    super.callEnd(call2);
                    Request request = call2.request();
                    String string = request.url().toString();
                    Response response = this.response;
                    if (response != null) {
                        iCode = response.code();
                    } else {
                        iCode = -1;
                    }
                    Response response2 = this.response;
                    String strHeader = "";
                    if (response2 == null) {
                        strMessage = "";
                    } else {
                        strMessage = response2.message();
                    }
                    Response response3 = this.response;
                    if (response3 != null) {
                        strHeader = response3.header("Content-Encoding");
                    }
                    BdpNetworkEventHelper bdpNetworkEventHelper = BdpNetworkEventHelper.INSTANCE;
                    BdpNetworkMetric bdpNetworkMetric = AnonymousClass1.this.metric;
                    bdpNetworkEventHelper.mpNetMonitor(null, bdpNetworkMetric.exeDuration, bdpNetworkMetric.dnsDuration, bdpNetworkMetric.sslDuration, bdpNetworkMetric.connectDuration, bdpNetworkMetric.sendDuration, bdpNetworkMetric.waitDuration, bdpNetworkMetric.receiveDuration, bdpNetworkMetric.metricDuration, BdpNetworkMetric.DEFAULT_HTTP_CLIENT, string, request.method(), BdpFromSource.netbus.getFrom(), BdpRequestType.OK.getValue(), iCode, strMessage, null, null, Boolean.valueOf(AnonymousClass1.this.metric.socketReused), null, AnonymousClass1.this.metric.protocol, strHeader, null, null, "");
                }

                @Override // com.bytedance.bdp.appbase.network.wrapper.BdpOkMetricListener, okhttp3.EventListener
                public void responseHeadersEnd(Call call2, Response response) {
                    super.responseHeadersEnd(call2, response);
                    this.response = response;
                }
            };
        }
    }

    public static boolean isWhiteUrl(String str) {
        Iterator<String> it = NetBusFlavor.getInnerDomainList().iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    public NetBus(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        Cache cache = new Cache(new File(StorageUtil.getExternalCacheDir(bdpAppContext.getApplicationContext()).toString(), "TT/http_cache"), 10485760);
        OkHttpClient.Builder builderNewBuilder = getDefaultClient().newBuilder();
        builderNewBuilder.addInterceptor(new EncodeResponseInterceptor());
        builderNewBuilder.cache(cache);
        this.okHttpClient = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
    }

    public static void setDispatcherThreadFactoryName(Dispatcher dispatcher, String str) {
        ExecutorService executorService = dispatcher.executorService();
        if (executorService instanceof ThreadPoolExecutor) {
            ((ThreadPoolExecutor) executorService).setThreadFactory(Util.threadFactory(str, false));
        }
    }
}
