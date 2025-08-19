package com.bytedance.bdp.appbase.netapi.base;

import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.bdptask.TaskLifecycle;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.network.BdpMultipart;
import com.bytedance.bdp.appbase.base.network.BdpMultipartBody;
import com.bytedance.bdp.appbase.base.network.BdpNetworkEventHelper;
import com.bytedance.bdp.appbase.base.utils.CpuUsageUtil;
import com.bytedance.bdp.appbase.base.utils.MemoryUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.errorcode.NetErrorUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class AbsNetRequester {
    public static final Companion Companion = new Companion();
    public final String POST_DATA_KEY;
    public final BdpAppContext appContext;
    public final Lazy deviceScore$delegate;
    public final Lazy quicHost$delegate;

    public static final class Companion {
    }

    public BdpTask.Builder buildTask(String reqName) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        return null;
    }

    public String getAmemvUrl(String reqName) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        return "https://api.amemv.com";
    }

    public String getFeedBackHostUrl() {
        return "https://feedback-c.zijieapi.com/";
    }

    public String getGameHostUrl(String reqName) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        return "https://minigame.zijieapi.com";
    }

    public String getGatewayApiUrl(String reqName) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        return "https://dycloud.volces.com";
    }

    public String getGatewayWsUrl(String reqName) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        return "https://cloud-ws.douyin.com";
    }

    public String getOSTypeParam() {
        return "android";
    }

    public String getSnsSdkUrl(String reqName) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        return "https://i.snssdk.com";
    }

    public String getTestServerUrl(String reqName) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        return "https://open-admin.bytedance.net";
    }

    public String getHostSessionParam() throws ReqParamError {
        throw new ReqParamError("must override HostSession param!");
    }

    public String getPlatformSessionParam() throws ReqParamError {
        throw new ReqParamError("must override PlatformSession param!");
    }

    private final String getQuicHost() {
        return (String) this.quicHost$delegate.getValue();
    }

    public final Double getDeviceScore() {
        return (Double) this.deviceScore$delegate.getValue();
    }

    public String getAppIdParam() throws ReqParamError {
        IAppInfo appInfo;
        String appId;
        BdpAppContext bdpAppContext = this.appContext;
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null && (appId = appInfo.getAppId()) != null && appId.length() > 0) {
            return appId;
        }
        throw new ReqParamError("appid is empty!");
    }

    public AbsNetRequester() {
        this.POST_DATA_KEY = "__post_request_data_need_remove__";
        this.deviceScore$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(206));
        this.quicHost$delegate = LazyKt__LazyJVMKt.lazy((AbsNetRequester$quicHost$2) new Function0<String>() { // from class: com.bytedance.bdp.appbase.netapi.base.AbsNetRequester$quicHost$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                String strOptString;
                JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_network_quic_ab");
                if (settingJson == null || (strOptString = settingJson.optString("host", "https://ma.zijieapi.com")) == null) {
                    return "https://ma.zijieapi.com";
                }
                return strOptString;
            }
        });
        this.appContext = null;
    }

    public String getAidParam() throws ReqParamError {
        String appId = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getAppId();
        if (appId != null && appId.length() > 0) {
            return appId;
        }
        throw new ReqParamError("aid is empty!");
    }

    public String getChannelParam() throws ReqParamError {
        String channel = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getChannel();
        if (channel != null && channel.length() > 0) {
            return channel;
        }
        throw new ReqParamError("channel is empty!");
    }

    public String getHostVersionCodeParam() throws ReqParamError {
        String versionCode = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getVersionCode();
        if (versionCode != null && versionCode.length() > 0) {
            return versionCode;
        }
        throw new ReqParamError("versionCode is empty!");
    }

    public String getDeviceIdParam() throws ReqParamError {
        String appId;
        IAppInfo appInfo;
        BdpAppInfoUtil bdpAppInfoUtil = BdpAppInfoUtil.getInstance();
        BdpAppContext bdpAppContext = this.appContext;
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null) {
            appId = appInfo.getAppId();
        } else {
            appId = null;
        }
        String deviceId = bdpAppInfoUtil.getDeviceId(appId);
        if (deviceId != null && deviceId.length() != 0 && !Intrinsics.areEqual(deviceId, "0") && !StringsKt__StringsJVMKt.equals(deviceId, "null", true)) {
            return deviceId;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deviceId is invalid:");
        sb.append(deviceId);
        throw new ReqParamError(StringBuilderCache.release(sb));
    }

    public String getQuicUrl(String reqName) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        return getQuicHost();
    }

    public final void stageCreate(ReqInfoCollect info) {
        Intrinsics.checkNotNullParameter(info, "info");
        info.createTime = System.nanoTime() / 1000;
    }

    private final String getClzSimpleName(Class<?> cls) {
        String clzName = cls.getName();
        if (TextUtils.isEmpty(clzName)) {
            return "";
        }
        Intrinsics.checkNotNullExpressionValue(clzName, "clzName");
        if (StringsKt__StringsKt.lastIndexOf$default((CharSequence) clzName, ".", 0, false, 6, (Object) null) > 0) {
            String strSubstring = clzName.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) clzName, ".", 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return clzName;
    }

    public String getHostUrl(String reqName) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        String domainToReplace = ((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).replaceOpenApiDomain();
        if (!TextUtils.isEmpty(domainToReplace)) {
            Intrinsics.checkNotNullExpressionValue(domainToReplace, "domainToReplace");
            return domainToReplace;
        }
        return "https://developer.toutiao.com";
    }

    public String getNewHostUrl(String reqName) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        String domainToReplace = ((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).replaceSnssdkApiDomain();
        if (!TextUtils.isEmpty(domainToReplace)) {
            Intrinsics.checkNotNullExpressionValue(domainToReplace, "domainToReplace");
            return domainToReplace;
        }
        return "https://ma.zijieapi.com";
    }

    public final void insertCommonParams(BdpRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Uri uri = Uri.parse(request.getUrl());
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (!queryParameterNames.contains("aid")) {
            builderBuildUpon.appendQueryParameter("aid", getAidParam());
        }
        if (!queryParameterNames.contains("device_id")) {
            builderBuildUpon.appendQueryParameter("device_id", getDeviceIdParam());
        }
        request.setUrl(builderBuildUpon.build().toString());
    }

    public AbsNetRequester(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.POST_DATA_KEY = "__post_request_data_need_remove__";
        this.deviceScore$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(206));
        this.quicHost$delegate = LazyKt__LazyJVMKt.lazy((AbsNetRequester$quicHost$2) new Function0<String>() { // from class: com.bytedance.bdp.appbase.netapi.base.AbsNetRequester$quicHost$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                String strOptString;
                JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_network_quic_ab");
                if (settingJson == null || (strOptString = settingJson.optString("host", "https://ma.zijieapi.com")) == null) {
                    return "https://ma.zijieapi.com";
                }
                return strOptString;
            }
        });
        this.appContext = context;
    }

    public BdpResponse doRequest(String reqName, BdpRequest request) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        Intrinsics.checkNotNullParameter(request, "request");
        insertCommonParams(request);
        BdpResponse bdpResponseRequest = ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).request(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), request);
        if (bdpResponseRequest != null) {
            return bdpResponseRequest;
        }
        throw new IllegalArgumentException("response is null!");
    }

    public byte[] postJsonToBytes(JSONObject json, BdpRequest request) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(request, "request");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "json.toString()");
        Map<String, String> headers = request.getHeaders();
        Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
        headers.put(this.POST_DATA_KEY, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    public byte[] postMultiPartToBytes(BdpMultipart multiPart, BdpRequest request) {
        Intrinsics.checkNotNullParameter(multiPart, "multiPart");
        Intrinsics.checkNotNullParameter(request, "request");
        BdpMultipartBody bdpMultipartBodyCreate = BdpMultipartBody.create(multiPart);
        request.getHeaders().remove("Content-Type");
        request.addHeader("Content-Type", bdpMultipartBodyCreate.contentType().toString());
        byte[] bytes = bdpMultipartBodyCreate.toBytes();
        Intrinsics.checkNotNullExpressionValue(bytes, "body.toBytes()");
        return bytes;
    }

    public byte[] postMapToBytes(Map<String, String> map, BdpRequest request) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(request, "request");
        StringBuilder sb = new StringBuilder();
        AFLambdaS363S0000000_10 aFLambdaS363S0000000_10 = AFLambdaS363S0000000_10.get$arr$(13);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append((String) aFLambdaS363S0000000_10.invoke(key));
            sb.append('=');
            sb.append((String) aFLambdaS363S0000000_10.invoke(value));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        Map<String, String> headers = request.getHeaders();
        Intrinsics.checkNotNullExpressionValue(headers, "request.headers");
        headers.put(this.POST_DATA_KEY, string);
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    public final void stageResponse(ReqInfoCollect info, BdpResponse response) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(response, "response");
        info.netCode = Integer.valueOf(response.getCode());
        info.netMsg = response.getMessage();
        info.respHeaders = response.getHeaders();
        info.xTTLogId = response.getHeader("x-tt-logid");
        info.dnsDuration = response.getNetworkMetric().dnsDuration;
        info.sslDuration = response.getNetworkMetric().sslDuration;
        info.connectDuration = response.getNetworkMetric().connectDuration;
        info.sendDuration = response.getNetworkMetric().sendDuration;
        info.waitDuration = response.getNetworkMetric().waitDuration;
        info.receiveDuration = response.getNetworkMetric().receiveDuration;
        info.metricDuration = response.getNetworkMetric().metricDuration;
        info.httpClientType = response.getNetworkMetric().httpClientType;
        info.socketReused = response.getNetworkMetric().socketReused;
        info.protocol = response.getNetworkMetric().protocol;
        info.estimateNetLevel = response.getNetworkMetric().estimateNetLevel;
        info.throughputKbps = Integer.valueOf(response.getNetworkMetric().throughputKbps);
        info.redirectUrl = response.getNetworkMetric().redirectUrl;
        info.quicRaceResult = Integer.valueOf(response.getNetworkMetric().quicRaceResult);
        if (response.isSuccessful()) {
            info.respResult = response.getStringBody();
        }
    }

    public final void stageStartUp(ReqInfoCollect info, String host, String path) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        info.startUpTime = System.nanoTime() / 1000;
        info.path = path;
        info.trace = BdpTrace.getSimpleTrace();
        info.host = Uri.parse(host).getHost();
    }

    public ErrorInfo createNetErrorInfo(int i, String netMsg, Throwable th) {
        String message;
        TaskLifecycle taskLifecycle;
        TaskLifecycle.State curState;
        String name;
        Intrinsics.checkNotNullParameter(netMsg, "netMsg");
        NetError netError = null;
        if (i == -1) {
            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            if (NetErrorUtil.isNetworkDisable(hostApplication, message)) {
                ErrorCode errorCode = DefLocalErrorCode.netNotAvailableError;
                ErrorInfo errorInfo = new ErrorInfo(errorCode.code, errorCode.msg);
                if (th != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(th);
                    sb.append(BdpTrace.getTraceString());
                    netError = new NetError(StringBuilderCache.release(sb), th);
                }
                errorInfo.tr = netError;
                return errorInfo;
            }
            if (th instanceof InterruptedException) {
                BdpTask bdpTaskCurThreadTask = BdpPool.curThreadTask();
                if (bdpTaskCurThreadTask != null && (taskLifecycle = bdpTaskCurThreadTask.lifecycle) != null && (curState = taskLifecycle.getCurState()) != null && (name = curState.getName()) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(netMsg);
                    sb2.append(" Lifecycle State:");
                    sb2.append(name);
                    netMsg = StringBuilderCache.release(sb2);
                }
                return new ErrorInfo(DefLocalErrorCode.interruptError.code, netMsg);
            }
        }
        ErrorCode errorCode2 = DefLocalErrorCode.netError;
        ErrorInfo errorInfo2 = new ErrorInfo(errorCode2.code, errorCode2.msg);
        errorInfo2.netCode = Integer.valueOf(i);
        errorInfo2.netMsg = netMsg;
        if (th != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(th);
            sb3.append(BdpTrace.getTraceString());
            netError = new NetError(StringBuilderCache.release(sb3), th);
        }
        errorInfo2.tr = netError;
        return errorInfo2;
    }

    public final void stageRequest(ReqInfoCollect info, Map<String, String> queries, BdpRequest request) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(request, "request");
        info.postData = request.getHeaders().remove(this.POST_DATA_KEY);
        info.queries = queries;
        info.reqHeaders = request.getHeaders();
        String url = request.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "request.url");
        String str = "https";
        if (!StringsKt__StringsJVMKt.startsWith$default(url, "https", false, 2, null)) {
            str = "http";
        }
        info.scheme = str;
        info.method = request.getMethod();
        Boolean isCancel = request.getIsCancel();
        Intrinsics.checkNotNullExpressionValue(isCancel, "request.isCancel");
        info.isCancel = isCancel.booleanValue();
        info.url = request.getUrl();
        Application application = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        info.netAvailable = NetUtil.isNetworkAvailable(application);
        IBdpService service = BdpManager.getInst().getService(BdpBpeaDeviceInfoService.class);
        Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(\n  …eInfoService::class.java)");
        Intrinsics.checkNotNullExpressionValue(application, "application");
        String newNetType = ((BdpBpeaDeviceInfoService) service).getNewNetType(application, "bpea-miniapp_absNetRequester_getNetworkType");
        if (newNetType != null && newNetType.length() > 0) {
            info.netType = newNetType;
        }
    }

    public final void stageFinish(final ReqInfoCollect info, final NetResult<?> result, final String paramsForSpecial) {
        long jLongValue;
        Application applicationContext;
        IAppInfo appInfo;
        IAppInfo appInfo2;
        Long[] elapsedTimeDurationUs;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(paramsForSpecial, "paramsForSpecial");
        final CpuUsageUtil.InstantCpuTimes instantCpuTimes = CpuUsageUtil.getInstantCpuTimes();
        BdpTask bdpTaskCurThreadTask = BdpPool.curThreadTask();
        if (bdpTaskCurThreadTask != null && (elapsedTimeDurationUs = bdpTaskCurThreadTask.getElapsedTimeDurationUs()) != null) {
            jLongValue = elapsedTimeDurationUs[1].longValue();
        } else {
            jLongValue = info.startUpTime - info.createTime;
        }
        final float fNanoTime = ((System.nanoTime() / 1000) - info.startUpTime) / 1000.0f;
        String libName = ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).getLibName();
        Intrinsics.checkNotNullExpressionValue(libName, "getInst().getService(Bdp…vice::class.java).libName");
        info.netLib = libName;
        BdpAppContext bdpAppContext = this.appContext;
        if (bdpAppContext != null) {
            applicationContext = bdpAppContext.getApplicationContext();
        } else {
            applicationContext = null;
        }
        final PerformanceEntity.MemoryInfo memoryInfo = MemoryUtil.getMemoryInfo(applicationContext);
        if (result.data == 0) {
            BdpNetworkEventHelper bdpNetworkEventHelper = BdpNetworkEventHelper.INSTANCE;
            BdpAppContext bdpAppContext2 = this.appContext;
            if (bdpAppContext2 != null) {
                appInfo2 = bdpAppContext2.getAppInfo();
            } else {
                appInfo2 = null;
            }
            String str = info.redirectUrl;
            String str2 = info.scheme;
            String str3 = info.host;
            String str4 = info.path;
            Integer num = info.netCode;
            ErrorInfo errorInfo = result.errInfo;
            bdpNetworkEventHelper.mpNetworkFailMonitor(appInfo2, null, str, str2, str3, str4, num, errorInfo.msg, Integer.valueOf(errorInfo.errCode), Log.getStackTraceString(result.errInfo.tr), info.xTTLogId, info.netLib, BdpRequest.FromSource.requester.getValue(), info.netType, Float.valueOf(fNanoTime), info.redirectUrl, Integer.valueOf(info.connectDuration), paramsForSpecial);
        }
        BdpAppContext bdpAppContext3 = this.appContext;
        if (bdpAppContext3 != null) {
            appInfo = bdpAppContext3.getAppInfo();
        } else {
            appInfo = null;
        }
        if (!(appInfo instanceof AppInfo)) {
            appInfo = null;
        }
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_net_monitor", appInfo);
        builder.addNetworkCommonParams();
        final long j = jLongValue;
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.bytedance.bdp.appbase.netapi.base.AbsNetRequester.stageFinish.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() throws JSONException {
                boolean z;
                Object objValueOf;
                Object objValueOf2;
                Object objValueOf3;
                kv("scheme", info.scheme);
                kv("host", info.host);
                kv(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, NetUtil.removeTrailingSlash(info.path));
                kv("method", info.method);
                kv("from", BdpRequest.FromSource.requester);
                kv("net_type", info.netType);
                kv("net_available", Integer.valueOf(info.netAvailable ? 1 : 0));
                kv("net_lib", info.netLib);
                kv("net_code", info.netCode);
                kv("net_msg", info.netMsg);
                if (result.data != 0) {
                    z = true;
                } else {
                    z = false;
                }
                kv("net_result_type", Boolean.valueOf(z));
                kv("x_tt_logid", info.xTTLogId);
                kv("pre_duration", Float.valueOf(j / 1000.0f));
                kv("exe_duration", Float.valueOf(fNanoTime));
                kv("dns_duration", Integer.valueOf(info.dnsDuration));
                kv("ssl_duration", Integer.valueOf(info.sslDuration));
                kv("connect_duration", Integer.valueOf(info.connectDuration));
                ReqInfoCollect reqInfoCollect = info;
                kv("tcp_duration", Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(reqInfoCollect.connectDuration - reqInfoCollect.sslDuration, 0)));
                kv("send_duration", Integer.valueOf(info.sendDuration));
                kv("wait_duration", Integer.valueOf(info.waitDuration));
                kv("recv_duration", Integer.valueOf(info.receiveDuration));
                kv("metric_duration", Integer.valueOf(info.metricDuration));
                kv("client_type", Integer.valueOf(info.httpClientType));
                kv("socket_reused", Boolean.valueOf(info.socketReused));
                kv("protocol", info.protocol);
                kv("cancel", Boolean.valueOf(info.isCancel));
                kv("error_code", Integer.valueOf(result.errInfo.errCode));
                kv("error_msg", result.errInfo.msg);
                kv("estimate_net_type", Integer.valueOf(info.estimateNetLevel));
                kv("throughput_kbps", info.throughputKbps);
                kv("redirect_url", info.redirectUrl);
                kv("quic_race_result", info.quicRaceResult);
                kv("device_score", this.getDeviceScore());
                PerformanceEntity.MemoryInfo memoryInfo2 = memoryInfo;
                Object objValueOf4 = null;
                if (memoryInfo2 != null) {
                    objValueOf = Long.valueOf(memoryInfo2.javaHeapUsedSize);
                } else {
                    objValueOf = null;
                }
                kv("memory_java_heap_used", objValueOf);
                PerformanceEntity.MemoryInfo memoryInfo3 = memoryInfo;
                if (memoryInfo3 != null) {
                    objValueOf2 = Long.valueOf(memoryInfo3.nativePss);
                } else {
                    objValueOf2 = null;
                }
                kv("memory_native_pss", objValueOf2);
                PerformanceEntity.MemoryInfo memoryInfo4 = memoryInfo;
                if (memoryInfo4 != null) {
                    objValueOf3 = Long.valueOf(memoryInfo4.totalPss);
                } else {
                    objValueOf3 = null;
                }
                kv("memory_total_pss", objValueOf3);
                PerformanceEntity.MemoryInfo memoryInfo5 = memoryInfo;
                if (memoryInfo5 != null) {
                    objValueOf4 = Float.valueOf(memoryInfo5.memoryUsedRate());
                }
                kv("memory_ratio", objValueOf4);
                kv("cpu_ratio", Double.valueOf(CpuUsageUtil.getCpuRate(instantCpuTimes, CpuUsageUtil.getInstantCpuTimes(), true)));
                NetResult<?> netResult = result;
                if (netResult.data == 0) {
                    if (netResult.errInfo.errCode == DefLocalErrorCode.resultParseError.code) {
                        kv("resp_result", info.respResult);
                    }
                    if (result.errInfo.isServerErrCode) {
                        Map<String, String> map = info.queries;
                        if (map != null) {
                            JSONObject jSONObject = new JSONObject();
                            for (Map.Entry<String, String> entry : map.entrySet()) {
                                jSONObject.put(entry.getKey(), entry.getValue());
                            }
                            kv("queries", jSONObject);
                        }
                        Map<String, String> map2 = info.reqHeaders;
                        if (map2 != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                                jSONObject2.put(entry2.getKey(), entry2.getValue());
                            }
                            kv("headers", jSONObject2);
                        }
                        kv("post_data", info.postData);
                        kv("resp_result", info.respResult);
                    }
                    Throwable th = result.errInfo.tr;
                    if (th != null) {
                        kv("err_stack", Log.getStackTraceString(th));
                    }
                    kv("simple_trace", info.trace);
                }
                if (paramsForSpecial.length() > 0) {
                    kv("_param_for_special", paramsForSpecial);
                }
            }
        });
        builder.build().flush();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.bdp.appbase.netapi.base.ErrorInfo createErrorInfo(java.lang.Integer r6, java.lang.String r7, java.util.List<com.bytedance.bdp.appbase.netapi.base.ErrorCode> r8, java.lang.Throwable r9) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.netapi.base.AbsNetRequester.createErrorInfo(java.lang.Integer, java.lang.String, java.util.List, java.lang.Throwable):com.bytedance.bdp.appbase.netapi.base.ErrorInfo");
    }

    public static /* synthetic */ void stageFinish$default(AbsNetRequester absNetRequester, ReqInfoCollect reqInfoCollect, NetResult netResult, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                str = "";
            }
            absNetRequester.stageFinish(reqInfoCollect, netResult, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stageFinish");
    }
}
