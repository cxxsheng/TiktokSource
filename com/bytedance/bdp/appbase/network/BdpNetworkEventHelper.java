package com.bytedance.bdp.appbase.network;

import android.net.Uri;
import android.util.Log;
import com.byted.mgl.merge.service.api.timeline.IGameTimelineService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.network.BdpNetRespFilter;
import com.bytedance.bdp.appbase.network.BdpNetworkEventHelper;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.bdp.appbase.network.upload.BdpUploadRequest;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class BdpNetworkEventHelper {
    public static final BdpNetworkEventHelper INSTANCE = new BdpNetworkEventHelper();

    public final void mpNetPathBlackMonitor(final HttpRequestTask request, final BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(request, "request");
        BdpPoolUtils.postEventTask(new Runnable() { // from class: X.1C3i
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IAppInfo appInfo;
                String query;
                Uri uri = Uri.parse(request.url);
                BdpAppContext bdpAppContext2 = bdpAppContext;
                if (bdpAppContext2 != null) {
                    appInfo = bdpAppContext2.getAppInfo();
                } else {
                    appInfo = null;
                }
                BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_net_monitor", appInfo);
                builder.addNetworkCommonParams();
                String str = request.url;
                Intrinsics.checkNotNullExpressionValue(str, "request.url");
                String str2 = "https";
                if (!StringsKt__StringsJVMKt.startsWith$default(str, "https", false, 2, null)) {
                    str2 = "http";
                }
                builder.kv("scheme", str2);
                builder.kv("host", uri.getHost());
                builder.kv(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, NetUtil.removeTrailingSlash(uri.getPath()));
                builder.kv("method", request.method);
                builder.kv("priority", request.priority);
                builder.kv("from", request.getExtraParam().fromSource);
                builder.kv("net_type", "");
                builder.kv("net_lib", "");
                builder.kv("net_code", -1);
                builder.kv("net_msg", "path in black is not valid");
                builder.kv("content_length", -1);
                Boolean bool = Boolean.FALSE;
                builder.kv("net_result_type", bool);
                builder.kv("x_tt_logid", "");
                builder.kv("read_body_finish", bool);
                builder.kv("cancel", Boolean.TRUE);
                builder.kv("cache_control", bool);
                builder.kv("host_common_params", Boolean.valueOf(request.getExtraParam().useTTNetWithHostParams));
                builder.kv("host_md5_stub", bool);
                builder.kv("device_score", BdpNetworkManager.Companion.getDeviceScore());
                if (StringsKt__StringsJVMKt.equals(request.method, "GET", true) && ((query = uri.getQuery()) == null || query.length() <= 256)) {
                    builder.kv("query", uri.getQuery());
                }
                builder.kv("error_code", -1);
                builder.kv("error_msg", "path in black is not valid");
                builder.kv("err_stack", "path in black is not valid");
                builder.build().flush();
            }
        });
    }

    public final void mpDownloadMonitor(final BdpDownloadRequest request, final BdpDownloadResponse response, final int i) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        BdpPoolUtils.postEventTask(new Runnable() { // from class: X.1C3t
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String message;
                boolean z;
                boolean z2;
                SchemaInfo schemeInfo;
                IAppInfo appInfo;
                String appId;
                Throwable thRealCause;
                String headerString = response.getHeaders().getHeaderString("x-tt-logid");
                Uri uri = Uri.parse(request.getUrl());
                BdpNetworkMetric metric = response.getMetric();
                String headerString2 = response.getHeaders().getHeaderString("Content-Encoding");
                Throwable throwable = response.getThrowable();
                if (throwable != null && (thRealCause = BdpRequestHelper.INSTANCE.realCause(throwable)) != null) {
                    message = thRealCause.getMessage();
                } else {
                    message = null;
                }
                String stackTraceString = Log.getStackTraceString(response.getThrowable());
                Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(response.throwable)");
                if ((response.getCode() < 200 || response.getCode() >= 400) && message == null) {
                    message = response.getMessage();
                }
                BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_net_monitor", request.getAppInfo());
                builder.addNetworkCommonParams();
                String str = "https";
                if (!StringsKt__StringsJVMKt.startsWith$default(request.getUrl(), "https", false, 2, null)) {
                    str = "http";
                }
                builder.kv("scheme", str);
                builder.kv("host", uri.getHost());
                builder.kv(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, NetUtil.removeTrailingSlash(uri.getPath()));
                builder.kv("method", "GET");
                builder.kv("from", request.getFrom().getFrom());
                builder.kv("net_type", metric.estimateNetType);
                builder.kv("net_lib", response.getLibType().getValue());
                builder.kv("net_code", Integer.valueOf(response.getCode()));
                builder.kv("net_msg", response.getMessage());
                builder.kv("content_length", Long.valueOf(response.getContentLength()));
                builder.kv("content_encoding", headerString2);
                if (message == null) {
                    z = true;
                } else {
                    z = false;
                }
                builder.kv("net_result_type", Boolean.valueOf(z));
                builder.kv("x_tt_logid", headerString);
                builder.kv("exe_duration", Integer.valueOf(metric.exeDuration));
                builder.kv("dns_duration", Integer.valueOf(metric.dnsDuration));
                builder.kv("ssl_duration", Integer.valueOf(metric.sslDuration));
                builder.kv("connect_duration", Integer.valueOf(metric.connectDuration));
                builder.kv("tcp_duration", Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(metric.connectDuration - metric.sslDuration, 0)));
                builder.kv("send_duration", Integer.valueOf(metric.sendDuration));
                builder.kv("wait_duration", Integer.valueOf(metric.waitDuration));
                builder.kv("recv_duration", Integer.valueOf(metric.receiveDuration));
                builder.kv("metric_duration", Integer.valueOf(metric.metricDuration));
                builder.kv("client_type", Integer.valueOf(metric.httpClientType));
                builder.kv("socket_reused", Boolean.valueOf(metric.socketReused));
                builder.kv("protocol", metric.protocol);
                builder.kv("send_bytes", Long.valueOf(metric.sentBytesCount));
                builder.kv("recevice_bytes", Long.valueOf(metric.receivedBytesCount));
                builder.kv("connection", metric.connection);
                if (i == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                builder.kv("cancel", Boolean.valueOf(z2));
                builder.kv("estimate_net_type", Integer.valueOf(metric.estimateNetLevel));
                builder.kv("throughput_kbps", Integer.valueOf(metric.throughputKbps));
                builder.kv("device_score", BdpNetworkManager.Companion.getDeviceScore());
                builder.kv("redirect_url", metric.redirectUrl);
                builder.kv("quic_race_result", Integer.valueOf(metric.quicRaceResult));
                IAppInfo appInfo2 = request.getAppInfo();
                if (appInfo2 != null && (schemeInfo = appInfo2.getSchemeInfo()) != null && schemeInfo.isGame() && (appInfo = request.getAppInfo()) != null && (appId = appInfo.getAppId()) != null) {
                    Pair<Boolean, Boolean> pairIsFpAndTTIReady = ((IGameTimelineService) BdpManager.getInst().getService(IGameTimelineService.class)).isFpAndTTIReady(appId);
                    boolean zBooleanValue = pairIsFpAndTTIReady.getFirst().booleanValue();
                    boolean zBooleanValue2 = pairIsFpAndTTIReady.getSecond().booleanValue();
                    builder.kv("fp", Integer.valueOf(zBooleanValue ? 1 : 0));
                    builder.kv("tti", Integer.valueOf(zBooleanValue2 ? 1 : 0));
                }
                if (message != null) {
                    builder.kv("error_code", Integer.valueOf(response.getCode()));
                    builder.kv("error_msg", message);
                    builder.kv("err_stack", stackTraceString);
                    BdpNetworkEventHelper.INSTANCE.mpNetworkFailMonitor(request.getAppInfo(), request.getUrl(), uri.getScheme(), uri.getHost(), NetUtil.removeTrailingSlash(uri.getPath()), Integer.valueOf(response.getCode()), message, Integer.valueOf(response.getCode()), stackTraceString, headerString, response.getLibType().getValue(), request.getFrom().getFrom(), metric.estimateNetType, Float.valueOf(metric.exeDuration), metric.redirectUrl, Integer.valueOf(metric.connectDuration), null);
                }
                builder.build().flush();
            }
        });
    }

    public final void mpNetMonitor(final BdpNetRequest request, final BdpNetResponse response, final boolean z) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        BdpPoolUtils.postEventTask(new Runnable() { // from class: X.1C3r
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:145:0x0590  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0374  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException, java.io.UnsupportedEncodingException {
                /*
                    Method dump skipped, instructions count: 1544
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2228441C3r.run():void");
            }
        });
    }

    public final void mpUploadMonitor(final BdpUploadRequest request, final BdpNetResponse response, final int i) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        BdpPoolUtils.postEventTask(new Runnable() { // from class: X.1C3s
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String message;
                IAppInfo appInfo;
                boolean z;
                Throwable thRealCause;
                String headerString = response.getHeaders().getHeaderString("x-tt-logid");
                Uri uri = Uri.parse(request.getUrl());
                BdpNetworkMetric metric = response.getMetric();
                String headerString2 = response.getHeaders().getHeaderString("Content-Encoding");
                Throwable throwable = response.getThrowable();
                IAppInfo appInfo2 = null;
                if (throwable != null && (thRealCause = BdpRequestHelper.INSTANCE.realCause(throwable)) != null) {
                    message = thRealCause.getMessage();
                } else {
                    message = null;
                }
                String stackTraceString = Log.getStackTraceString(response.getThrowable());
                Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(response.throwable)");
                if ((response.getCode() < 200 || response.getCode() >= 400) && message == null) {
                    message = response.getMessage();
                }
                BdpAppContext appContext = request.getAppContext();
                if (appContext != null) {
                    appInfo = appContext.getAppInfo();
                } else {
                    appInfo = null;
                }
                BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_net_monitor", appInfo);
                builder.addNetworkCommonParams();
                String str = "https";
                boolean z2 = false;
                if (!StringsKt__StringsJVMKt.startsWith$default(request.getUrl(), "https", false, 2, null)) {
                    str = "http";
                }
                builder.kv("scheme", str);
                builder.kv("host", uri.getHost());
                builder.kv(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, NetUtil.removeTrailingSlash(uri.getPath()));
                builder.kv("method", request.getMethod());
                builder.kv("from", request.getFrom().getFrom());
                builder.kv("net_type", metric.estimateNetType);
                builder.kv("net_lib", response.getLibType().getValue());
                builder.kv("net_code", Integer.valueOf(response.getCode()));
                builder.kv("net_msg", response.getMessage());
                builder.kv("content_length", Long.valueOf(response.contentLength()));
                builder.kv("content_encoding", headerString2);
                if (message == null) {
                    z = true;
                } else {
                    z = false;
                }
                builder.kv("net_result_type", Boolean.valueOf(z));
                builder.kv("x_tt_logid", headerString);
                builder.kv("exe_duration", Integer.valueOf(metric.exeDuration));
                builder.kv("dns_duration", Integer.valueOf(metric.dnsDuration));
                builder.kv("ssl_duration", Integer.valueOf(metric.sslDuration));
                builder.kv("connect_duration", Integer.valueOf(metric.connectDuration));
                builder.kv("tcp_duration", Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(metric.connectDuration - metric.sslDuration, 0)));
                builder.kv("send_duration", Integer.valueOf(metric.sendDuration));
                builder.kv("wait_duration", Integer.valueOf(metric.waitDuration));
                builder.kv("recv_duration", Integer.valueOf(metric.receiveDuration));
                builder.kv("metric_duration", Integer.valueOf(metric.metricDuration));
                builder.kv("client_type", Integer.valueOf(metric.httpClientType));
                builder.kv("socket_reused", Boolean.valueOf(metric.socketReused));
                builder.kv("protocol", metric.protocol);
                builder.kv("send_bytes", Long.valueOf(metric.sentBytesCount));
                builder.kv("recevice_bytes", Long.valueOf(metric.receivedBytesCount));
                builder.kv("connection", metric.connection);
                if (i == 4) {
                    z2 = true;
                }
                builder.kv("cancel", Boolean.valueOf(z2));
                builder.kv("estimate_net_type", Integer.valueOf(metric.estimateNetLevel));
                builder.kv("throughput_kbps", Integer.valueOf(metric.throughputKbps));
                builder.kv("device_score", BdpNetworkManager.Companion.getDeviceScore());
                builder.kv("redirect_url", metric.redirectUrl);
                builder.kv("quic_race_result", Integer.valueOf(metric.quicRaceResult));
                if (message != null) {
                    builder.kv("error_code", Integer.valueOf(response.getCode()));
                    builder.kv("error_msg", message);
                    builder.kv("err_stack", stackTraceString);
                }
                builder.build().flush();
                Lazy lazy = BdpNetRespFilter.LIZ;
                JSONObject jSONObjectLIZ = BdpNetRespFilter.LIZ(request.getFrom(), uri.getHost(), NetUtil.removeTrailingSlash(uri.getPath()), response.getCode(), response.getBody());
                if (message != null || Intrinsics.areEqual(jSONObjectLIZ.get("is_abnormal_response"), (Object) 1)) {
                    BdpNetworkEventHelper bdpNetworkEventHelper = BdpNetworkEventHelper.INSTANCE;
                    BdpAppContext appContext2 = request.getAppContext();
                    if (appContext2 != null) {
                        appInfo2 = appContext2.getAppInfo();
                    }
                    bdpNetworkEventHelper.mpNetworkFailMonitor(appInfo2, request.getUrl(), uri.getScheme(), uri.getHost(), NetUtil.removeTrailingSlash(uri.getPath()), Integer.valueOf(response.getCode()), message, Integer.valueOf(response.getCode()), stackTraceString, headerString, response.getLibType().getValue(), request.getFrom().getFrom(), metric.estimateNetType, Float.valueOf(metric.exeDuration), metric.redirectUrl, Integer.valueOf(metric.connectDuration), jSONObjectLIZ);
                }
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0149, code lost:
    
        if (r0 == false) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01de A[EDGE_INSN: B:69:0x01c1->B:70:0x01de BREAK  A[LOOP:1: B:65:0x01a8->B:85:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mpNetworkFailMonitor(final com.bytedance.bdp.appbase.core.IAppInfo r32, final java.lang.String r33, final java.lang.String r34, final java.lang.String r35, final java.lang.String r36, final java.lang.Integer r37, final java.lang.String r38, final java.lang.Integer r39, final java.lang.String r40, final java.lang.String r41, final java.lang.String r42, final java.lang.String r43, final java.lang.String r44, final java.lang.Float r45, final java.lang.String r46, final java.lang.Integer r47, final org.json.JSONObject r48) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.network.BdpNetworkEventHelper.mpNetworkFailMonitor(com.bytedance.bdp.appbase.core.IAppInfo, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Float, java.lang.String, java.lang.Integer, org.json.JSONObject):void");
    }
}
