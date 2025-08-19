package com.bytedance.bdp.appbase.network.wrapper;

import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.TlsVersion;

/* loaded from: classes43.dex */
public class BdpOkMetricListener extends EventListener {
    public final int BYTES_TO_BITS;
    public final String TAG;
    public final BdpNetworkMetric metric;
    public long requestBodyEnd;
    public long requestBodyStart;
    public long requestHeaderEnd;
    public long requestHeaderStart;
    public long responseBodyEnd;
    public long responseBodyStart;
    public long responseHeaderEnd;
    public long responseHeaderStart;

    /* renamed from: com_bytedance_bdp_appbase_network_wrapper_BdpOkMetricListener_-1329789052_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m372x6b3ffa42(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1329789052);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public static String com_bytedance_bdp_appbase_network_wrapper_BdpOkMetricListener_1500421566_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1500421566);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public static String com_bytedance_bdp_appbase_network_wrapper_BdpOkMetricListener_623894864_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(623894864);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    private final int getDuration(long j, long j2) {
        if (1 > j2 || j2 > j) {
            return 0;
        }
        return (int) (j - j2);
    }

    @Override // okhttp3.EventListener
    public void requestBodyStart(Call call) {
        this.requestBodyStart = System.currentTimeMillis();
    }

    @Override // okhttp3.EventListener
    public void requestHeadersStart(Call call) {
        this.requestHeaderStart = System.currentTimeMillis();
    }

    @Override // okhttp3.EventListener
    public void responseBodyStart(Call call) {
        this.responseBodyStart = System.currentTimeMillis();
    }

    @Override // okhttp3.EventListener
    public void secureConnectStart(Call call) {
        this.metric.sslConnectionStart = System.currentTimeMillis();
    }

    public BdpOkMetricListener(BdpNetworkMetric metric) {
        Intrinsics.checkNotNullParameter(metric, "metric");
        this.metric = metric;
        this.TAG = "BdpOkMetricListener";
        this.BYTES_TO_BITS = 8;
    }

    @Override // okhttp3.EventListener
    public void callEnd(Call call) {
        this.metric.requestEnd = System.currentTimeMillis();
        BdpNetworkMetric bdpNetworkMetric = this.metric;
        bdpNetworkMetric.exeDuration = getDuration(bdpNetworkMetric.requestEnd, bdpNetworkMetric.requestStart);
    }

    @Override // okhttp3.EventListener
    public void responseHeadersStart(Call call) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.requestHeaderStart = jCurrentTimeMillis;
        BdpNetworkMetric bdpNetworkMetric = this.metric;
        bdpNetworkMetric.responseStart = jCurrentTimeMillis;
        bdpNetworkMetric.waitDuration = getDuration(jCurrentTimeMillis, this.requestHeaderEnd);
    }

    @Override // okhttp3.EventListener
    public void callStart(Call call) {
        Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        BdpBpeaDeviceInfoService bdpBpeaDeviceInfoService = (BdpBpeaDeviceInfoService) BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
        BdpNetworkMetric bdpNetworkMetric = this.metric;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        bdpNetworkMetric.estimateNetType = bdpBpeaDeviceInfoService.getNewNetType(context, "bpea-miniapp_bdpOkMetricListener_getNetworkType");
        this.metric.requestStart = System.currentTimeMillis();
        BdpNetworkMetric bdpNetworkMetric2 = this.metric;
        bdpNetworkMetric2.metricDuration = 0;
        bdpNetworkMetric2.httpClientType(BdpNetworkMetric.DEFAULT_HTTP_CLIENT);
    }

    @Override // okhttp3.EventListener
    public void connectionReleased(Call call, Connection connection) {
        this.metric.connectRelease = System.currentTimeMillis();
    }

    @Override // okhttp3.EventListener
    public void dnsStart(Call call, String str) {
        this.metric.domainLookupStart = System.currentTimeMillis();
    }

    private final int calculateRttWithTls(int i, String str) {
        if (i > 0 && str != null) {
            if (!Intrinsics.areEqual(str, TlsVersion.TLS_1_3.javaName())) {
                return i / 2;
            }
            return i;
        }
        return 0;
    }

    private final int calculateThroughput(long j, long j2) {
        if (j <= 0) {
            return 0;
        }
        return Math.max((int) (((j2 * 1.0d) / j) * this.BYTES_TO_BITS), 0);
    }

    @Override // okhttp3.EventListener
    public void callFailed(Call call, IOException iOException) {
        this.metric.exeDuration = getDuration(System.currentTimeMillis(), this.metric.requestStart);
    }

    @Override // okhttp3.EventListener
    public void requestBodyEnd(Call call, long j) {
        this.requestHeaderEnd = System.currentTimeMillis();
        this.requestBodyEnd = System.currentTimeMillis();
        BdpNetworkMetric bdpNetworkMetric = this.metric;
        bdpNetworkMetric.sentBytesCount += j;
        bdpNetworkMetric.sendDuration = getDuration(this.requestHeaderEnd, this.requestHeaderStart);
    }

    @Override // okhttp3.EventListener
    public void secureConnectEnd(Call call, Handshake handshake) {
        this.metric.sslConnectionEnd = System.currentTimeMillis();
        BdpNetworkMetric bdpNetworkMetric = this.metric;
        bdpNetworkMetric.sslDuration = getDuration(bdpNetworkMetric.sslConnectionEnd, bdpNetworkMetric.sslConnectionStart);
    }

    @Override // okhttp3.EventListener
    public void requestHeadersEnd(Call call, Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.requestHeaderEnd = System.currentTimeMillis();
        this.metric.sentBytesCount += request.headers().byteCount();
        this.metric.sendDuration = getDuration(this.requestHeaderEnd, this.requestHeaderStart);
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(Call call, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.responseBodyEnd = jCurrentTimeMillis;
        BdpNetworkMetric bdpNetworkMetric = this.metric;
        bdpNetworkMetric.responseEnd = jCurrentTimeMillis;
        bdpNetworkMetric.receiveDuration = getDuration(jCurrentTimeMillis, bdpNetworkMetric.responseStart);
        BdpNetworkMetric bdpNetworkMetric2 = this.metric;
        bdpNetworkMetric2.receivedBytesCount += j;
        bdpNetworkMetric2.throughputKbps = calculateThroughput(this.responseBodyEnd - this.responseBodyStart, j);
    }

    @Override // okhttp3.EventListener
    public void connectionAcquired(Call call, Connection connection) {
        boolean z;
        String str;
        Handshake handshake;
        TlsVersion tlsVersion;
        String strM372x6b3ffa42;
        int port;
        Socket socket;
        Socket socket2;
        InetAddress inetAddress;
        this.metric.connectDuration = getDuration(System.currentTimeMillis(), this.metric.connectStart);
        BdpNetworkMetric bdpNetworkMetric = this.metric;
        String strJavaName = null;
        if (bdpNetworkMetric.peerIP == null) {
            if (connection != null && (socket2 = connection.socket()) != null && (inetAddress = socket2.getInetAddress()) != null) {
                strM372x6b3ffa42 = m372x6b3ffa42(inetAddress);
            } else {
                strM372x6b3ffa42 = null;
            }
            bdpNetworkMetric.peerIP = strM372x6b3ffa42;
            BdpNetworkMetric bdpNetworkMetric2 = this.metric;
            if (connection != null && (socket = connection.socket()) != null) {
                port = socket.getPort();
            } else {
                port = -1;
            }
            bdpNetworkMetric2.port = port;
        }
        BdpNetworkMetric bdpNetworkMetric3 = this.metric;
        if (connection != null && (handshake = connection.handshake()) != null && (tlsVersion = handshake.tlsVersion()) != null) {
            strJavaName = tlsVersion.javaName();
        }
        bdpNetworkMetric3.tlsVersion = strJavaName;
        BdpNetworkMetric bdpNetworkMetric4 = this.metric;
        if (bdpNetworkMetric4.domainLookupStart == 0) {
            z = true;
        } else {
            z = false;
        }
        bdpNetworkMetric4.socketReused = z;
        if (bdpNetworkMetric4.connectRelease > 0) {
            str = "recreate";
        } else if (bdpNetworkMetric4.connectStart <= 0) {
            str = "reuse";
        } else {
            str = "create";
        }
        bdpNetworkMetric4.connection = str;
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(Call call, Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.responseHeaderStart = System.currentTimeMillis();
        long jByteCount = response.headers().byteCount();
        BdpNetworkMetric bdpNetworkMetric = this.metric;
        long j = this.responseHeaderEnd;
        bdpNetworkMetric.responseEnd = j;
        bdpNetworkMetric.receiveDuration = getDuration(j, bdpNetworkMetric.responseStart);
        BdpNetworkMetric bdpNetworkMetric2 = this.metric;
        bdpNetworkMetric2.receivedBytesCount += jByteCount;
        bdpNetworkMetric2.throughputKbps = calculateThroughput(this.responseHeaderEnd - this.responseHeaderStart, jByteCount);
        int iCalculateRttWithServerTiming = calculateRttWithServerTiming(response, this.metric.waitDuration);
        if (iCalculateRttWithServerTiming <= 0) {
            BdpNetworkMetric bdpNetworkMetric3 = this.metric;
            iCalculateRttWithServerTiming = calculateRttWithTls(bdpNetworkMetric3.sslDuration, bdpNetworkMetric3.tlsVersion);
        }
        BdpNetworkMetric bdpNetworkMetric4 = this.metric;
        bdpNetworkMetric4.rtt = iCalculateRttWithServerTiming;
        if (bdpNetworkMetric4.protocol == null) {
            bdpNetworkMetric4.protocol = response.protocol().toString();
        }
        this.metric.redirectUrl = response.request().url().toString();
    }

    private final int calculateRttWithServerTiming(Response response, int i) throws NumberFormatException {
        int i2 = 0;
        int i3 = 0;
        for (String serverTiming : response.headers("server-timing")) {
            if (!TextUtils.isEmpty(serverTiming)) {
                Intrinsics.checkNotNullExpressionValue(serverTiming, "serverTiming");
                for (String str : (String[]) new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(serverTiming, 0).toArray(new String[0])) {
                    if (!TextUtils.isEmpty(str) && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ";", false, 2, (Object) null)) {
                        String[] strArr = (String[]) new Regex(";").split(str, 0).toArray(new String[0]);
                        if (strArr.length >= 2) {
                            String strReplace$default = StringsKt__StringsJVMKt.replace$default(strArr[0], " ", "", false, 4, (Object) null);
                            String strReplace$default2 = StringsKt__StringsJVMKt.replace$default(strArr[1], " ", "", false, 4, (Object) null);
                            if (Intrinsics.areEqual(strReplace$default, "edge")) {
                                if (!TextUtils.isEmpty(strReplace$default2)) {
                                    String[] strArr2 = (String[]) new Regex("=").split(strReplace$default2, 0).toArray(new String[0]);
                                    if (strArr2.length >= 2) {
                                        if (!TextUtils.isEmpty(strArr2[1])) {
                                            i2 = Integer.parseInt(strArr2[1]);
                                        } else {
                                            i2 = 0;
                                        }
                                    }
                                }
                            } else if (Intrinsics.areEqual(strReplace$default, "origin") && !TextUtils.isEmpty(strReplace$default2)) {
                                String[] strArr3 = (String[]) new Regex("=").split(strReplace$default2, 0).toArray(new String[0]);
                                if (strArr3.length >= 2) {
                                    if (!TextUtils.isEmpty(strArr3[1])) {
                                        i3 = Integer.parseInt(strArr3[1]);
                                    } else {
                                        i3 = 0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return RangesKt___RangesKt.coerceAtLeast((i - i2) - i3, 0);
    }

    @Override // okhttp3.EventListener
    public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        this.metric.connectStart = System.currentTimeMillis();
    }

    @Override // okhttp3.EventListener
    public void dnsEnd(Call call, String str, List<? extends InetAddress> list) {
        this.metric.domainLookupEnd = System.currentTimeMillis();
        BdpNetworkMetric bdpNetworkMetric = this.metric;
        bdpNetworkMetric.dnsDuration = getDuration(bdpNetworkMetric.domainLookupEnd, bdpNetworkMetric.domainLookupStart);
    }

    @Override // okhttp3.EventListener
    public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        String strCom_bytedance_bdp_appbase_network_wrapper_BdpOkMetricListener_623894864_java_net_InetAddress_getHostAddress;
        this.metric.connectEnd = System.currentTimeMillis();
        if (protocol != null) {
            this.metric.protocol = protocol.toString();
        }
        if (inetSocketAddress != null && inetSocketAddress.getAddress() != null) {
            BdpNetworkMetric bdpNetworkMetric = this.metric;
            InetAddress address = inetSocketAddress.getAddress();
            if (address != null) {
                strCom_bytedance_bdp_appbase_network_wrapper_BdpOkMetricListener_623894864_java_net_InetAddress_getHostAddress = com_bytedance_bdp_appbase_network_wrapper_BdpOkMetricListener_623894864_java_net_InetAddress_getHostAddress(address);
            } else {
                strCom_bytedance_bdp_appbase_network_wrapper_BdpOkMetricListener_623894864_java_net_InetAddress_getHostAddress = null;
            }
            bdpNetworkMetric.peerIP = strCom_bytedance_bdp_appbase_network_wrapper_BdpOkMetricListener_623894864_java_net_InetAddress_getHostAddress;
            this.metric.port = inetSocketAddress.getPort();
        }
    }

    @Override // okhttp3.EventListener
    public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        String strCom_bytedance_bdp_appbase_network_wrapper_BdpOkMetricListener_1500421566_java_net_InetAddress_getHostAddress;
        int port;
        InetAddress address;
        this.metric.connectDuration = getDuration(System.currentTimeMillis(), this.metric.connectStart);
        if (protocol != null) {
            this.metric.protocol = protocol.toString();
        }
        BdpNetworkMetric bdpNetworkMetric = this.metric;
        if (bdpNetworkMetric.peerIP == null) {
            if (inetSocketAddress != null && (address = inetSocketAddress.getAddress()) != null) {
                strCom_bytedance_bdp_appbase_network_wrapper_BdpOkMetricListener_1500421566_java_net_InetAddress_getHostAddress = com_bytedance_bdp_appbase_network_wrapper_BdpOkMetricListener_1500421566_java_net_InetAddress_getHostAddress(address);
            } else {
                strCom_bytedance_bdp_appbase_network_wrapper_BdpOkMetricListener_1500421566_java_net_InetAddress_getHostAddress = null;
            }
            bdpNetworkMetric.peerIP = strCom_bytedance_bdp_appbase_network_wrapper_BdpOkMetricListener_1500421566_java_net_InetAddress_getHostAddress;
            BdpNetworkMetric bdpNetworkMetric2 = this.metric;
            if (inetSocketAddress != null) {
                port = inetSocketAddress.getPort();
            } else {
                port = -1;
            }
            bdpNetworkMetric2.port = port;
        }
    }
}
