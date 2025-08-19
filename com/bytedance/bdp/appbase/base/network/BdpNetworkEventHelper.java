package com.bytedance.bdp.appbase.base.network;

import android.app.Application;
import android.net.Uri;
import android.util.Log;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.defaults.page.MiniAppPageService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS320S0300000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes43.dex */
public final class BdpNetworkEventHelper {
    public static final BdpNetworkEventHelper INSTANCE = new BdpNetworkEventHelper();

    public final void mpNetMonitor(BdpRequest request, BdpResponse response, BdpNetworkMetric metric) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(metric, "metric");
        BdpPool.executeQuickly(new ALambdaS320S0300000_47(response, request, metric, 10));
    }

    public final void mpNetworkFailMonitor(final IAppInfo iAppInfo, final SchemaInfo schemaInfo, final String str, final String str2, final String str3, final String str4, final Integer num, final String str5, final Integer num2, final String str6, final String str7, final String str8, final String str9, final String str10, final Float f, final String str11, final Integer num3, final String paramsForSpecial) {
        Intrinsics.checkNotNullParameter(paramsForSpecial, "paramsForSpecial");
        BdpPool.executeQuickly(new Function0<Unit>() { // from class: com.bytedance.bdp.appbase.base.network.BdpNetworkEventHelper.mpNetworkFailMonitor.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                BdpAppEvent.Builder builder;
                String appId;
                MiniAppPageService miniAppPageService;
                Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
                IAppInfo iAppInfo2 = iAppInfo;
                if (iAppInfo2 != null) {
                    builder = new BdpAppEvent.Builder("mp_network_fail_monitor", iAppInfo2);
                } else {
                    builder = new BdpAppEvent.Builder("mp_network_fail_monitor", schemaInfo, null);
                }
                if (paramsForSpecial.length() > 0) {
                    builder.kv("_param_for_special", paramsForSpecial);
                }
                IAppInfo iAppInfo3 = iAppInfo;
                if (iAppInfo3 != null && (appId = iAppInfo3.getAppId()) != null && (miniAppPageService = (MiniAppPageService) BdpManager.getInst().getService(MiniAppPageService.class)) != null) {
                    builder.kv("page_path", miniAppPageService.pagePath(appId));
                    builder.kv("page_url", miniAppPageService.pageUrl(appId));
                }
                builder.kv("url", str2);
                builder.kv("scheme", str);
                builder.kv("host", str3);
                builder.kv(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str4);
                builder.kv("http_status_code", num);
                builder.kv("error_msg", str5);
                builder.kv("error_code", num2);
                builder.kv("error_stacks", str6);
                builder.kv("network_available", Integer.valueOf(NetUtil.isNetworkAvailable(hostApplication) ? 1 : 0));
                builder.kv("x_tt_logid", str7);
                builder.kv("network_lib", str8);
                builder.kv("from", str9);
                builder.kv("network_type", str10);
                builder.kv("duration", f);
                builder.kv("redirect_url", str11);
                builder.kv("connect_duration", num3);
                builder.build().flush();
                return Unit.INSTANCE;
            }
        });
    }

    public final void mpNetMonitor(final SchemaInfo schemaInfo, final int i, final int i2, final int i3, final int i4, final int i5, final int i6, final int i7, final int i8, final int i9, final String str, final String str2, final String str3, final String str4, final int i10, final String str5, final Throwable th, final String str6, final Boolean bool, final Boolean bool2, final String str7, final String str8, final Integer num, final String str9, final String paramsForSpecial) {
        Intrinsics.checkNotNullParameter(paramsForSpecial, "paramsForSpecial");
        final Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        BdpPool.executeQuickly(new Function0<Unit>() { // from class: com.bytedance.bdp.appbase.base.network.BdpNetworkEventHelper.mpNetMonitor.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String message;
                boolean z;
                boolean zBooleanValue;
                Uri uri = Uri.parse(str);
                IBdpService service = BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
                Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(\n  …eInfoService::class.java)");
                Application context = hostApplication;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                String newNetType = ((BdpBpeaDeviceInfoService) service).getNewNetType(context, "bpea-miniapp_mpNetMonitor_getNetworkType");
                Throwable th2 = th;
                if (th2 != null) {
                    message = th2.getMessage();
                } else {
                    message = null;
                }
                String stackTraceString = Log.getStackTraceString(th);
                Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(throwable)");
                int i11 = i10;
                if ((i11 < 200 || i11 >= 400) && message == null) {
                    message = str5;
                }
                BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_net_monitor", schemaInfo, null);
                builder.addNetworkCommonParams();
                String str10 = str;
                Intrinsics.checkNotNull(str10);
                String str11 = "https";
                if (!StringsKt__StringsJVMKt.startsWith$default(str10, "https", false, 2, null)) {
                    str11 = "http";
                }
                builder.kv("scheme", str11);
                builder.kv("host", uri.getHost());
                builder.kv(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, NetUtil.removeTrailingSlash(uri.getPath()));
                builder.kv("method", str2);
                builder.kv("from", str3);
                builder.kv("net_lib", str4);
                builder.kv("net_code", Integer.valueOf(i10));
                builder.kv("net_msg", str5);
                if (message == null) {
                    z = true;
                } else {
                    z = false;
                }
                builder.kv("net_result_type", Boolean.valueOf(z));
                builder.kv("x_tt_logid", str6);
                builder.kv("exe_duration", Integer.valueOf(i));
                builder.kv("dns_duration", Integer.valueOf(i2));
                builder.kv("ssl_duration", Integer.valueOf(i3));
                builder.kv("connect_duration", Integer.valueOf(i4));
                builder.kv("tcp_duration", Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(i4 - i3, 0)));
                builder.kv("send_duration", Integer.valueOf(i5));
                builder.kv("wait_duration", Integer.valueOf(i6));
                builder.kv("recv_duration", Integer.valueOf(i7));
                builder.kv("metric_duration", Integer.valueOf(i8));
                builder.kv("client_type", Integer.valueOf(i9));
                builder.kv("socket_reused", bool);
                Boolean bool3 = bool2;
                if (bool3 != null) {
                    zBooleanValue = bool3.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                builder.kv("cancel", Boolean.valueOf(zBooleanValue));
                builder.kv("protocol", str7);
                builder.kv("content_encoding", str8);
                builder.kv("estimate_net_type", newNetType);
                builder.kv("throughput_kbps", num);
                builder.kv("redirect_url", str9);
                if (message != null) {
                    builder.kv("error_code", Integer.valueOf(i10));
                    builder.kv("error_msg", message);
                    builder.kv("err_stack", stackTraceString);
                    BdpNetworkEventHelper.INSTANCE.mpNetworkFailMonitor(null, schemaInfo, str, uri.getScheme(), uri.getHost(), uri.getPath(), Integer.valueOf(i10), message, Integer.valueOf(i10), stackTraceString, str6, str4, str3, newNetType, Float.valueOf(i), str9, Integer.valueOf(i4), paramsForSpecial);
                }
                if (paramsForSpecial.length() > 0) {
                    builder.kv("_param_for_special", paramsForSpecial);
                }
                builder.build().flush();
                return Unit.INSTANCE;
            }
        });
    }
}
