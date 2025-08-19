package com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud;

import X.C1898930zPE;
import X.C1898960zPH;
import X.C1899750zQY;
import X.C1C58;
import X.C1C59;
import X.C1C5B;
import X.C1C5L;
import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestHelper;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$RefreshFromSource;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$ResultType;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudHelper;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.mime.ByteArrayRequestBody;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.cloud.ApiMetric;
import com.tt.miniapp.cloud.CallContainerService;
import com.tt.miniapp.cloud.CloudPrefetchTask;
import com.tt.miniapp.cloud.CloudRequest;
import com.tt.miniapp.jsworker.WorkerPrefetchSetting;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchDetail;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS184S0400000_47;
import kotlin.jvm.internal.ALambdaS50S1400000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CallContainerApiHandler extends C1C59 {
    public final String LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallContainerApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = "CallContainerApiHandler";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 53));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 54));
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CallContainerApiHandler$handleApi$cloudRequestListener$1] */
    @Override // X.C1C59
    public final void LIZ(final C1C58 paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String type = apiInvokeInfo.getApiRuntime().getType();
        String str = paramParser.LIZIZ;
        if (Intrinsics.areEqual(type, "WORKER")) {
            String appId = this.LIZ.getAppInfo().getAppId();
            if (appId != null && WorkerPrefetchSetting.isRequestEnable(appId)) {
                if (str == null || StringsKt__StringsKt.isBlank(str)) {
                    callbackData(ApiCallbackData.Builder.Companion.createFail(getApiName(), "server error : worker callContainer missing id", 10401, 91, "F").build());
                    return;
                }
            } else {
                callbackData(ApiCallbackData.Builder.Companion.createFail(getApiName(), "server error : worker request disabled", 10401, 91, "F").build());
                return;
            }
        }
        Boolean bool = paramParser.LJFF;
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        boolean zBooleanValue = bool.booleanValue();
        if (DebugUtil.DEBUG) {
            BdpAppContextLogger log = this.LIZ.getLog();
            String str2 = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[CALL_CONTAINER] apiRuntime=");
            sb.append(type);
            sb.append(" usePrefetchCache=");
            sb.append(zBooleanValue);
            sb.append(" id=");
            sb.append(str);
            sb.append(" method=");
            sb.append(paramParser.LJII);
            sb.append(" path=");
            sb.append(paramParser.LIZJ);
            sb.append(" envId=");
            sb.append(paramParser.LIZLLL);
            sb.append(" serviceId=");
            sb.append(paramParser.LJ);
            sb.append(" timeout=");
            sb.append(paramParser.LJIIIZ.longValue());
            sb.append(" header=");
            sb.append(paramParser.LJI);
            sb.append(" body=");
            sb.append(paramParser.LJIIIIZZ);
            log.i(str2, StringBuilderCache.release(sb));
        }
        CallContainerService callContainerService = (CallContainerService) this.LIZLLL.getValue();
        String str3 = paramParser.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(str3, "paramParser.envID");
        String str4 = paramParser.LJ;
        Intrinsics.checkNotNullExpressionValue(str4, "paramParser.serviceID");
        String str5 = paramParser.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str5, "paramParser.path");
        CloudPrefetchTask orCreatePrefetchTask = callContainerService.getOrCreatePrefetchTask(str3, str4, str5, str);
        ApiMetric apiMetric = new ApiMetric();
        apiMetric.clientStartTs = System.currentTimeMillis();
        final CloudRequest cloudRequest = new CloudRequest(apiMetric, zBooleanValue, orCreatePrefetchTask, type);
        BdpNetResponse second = ((CallContainerService) this.LIZLLL.getValue()).queryPrefetchResult(cloudRequest).getSecond();
        if (second != null) {
            LIZIZ(cloudRequest, second, "cached");
            return;
        }
        orCreatePrefetchTask.setRequesting(true);
        final ?? r0 = new C1C5L() { // from class: com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CallContainerApiHandler$handleApi$cloudRequestListener$1
            @Override // X.C1C5L
            public final void LIZ(AwemeCloudConstant$ResultType resultType, String str6, Integer num, JSONObject extra) {
                Intrinsics.checkNotNullParameter(resultType, "resultType");
                Intrinsics.checkNotNullParameter(extra, "extra");
                cloudRequest.getApiMetric().sidCostMs = System.currentTimeMillis() - cloudRequest.getApiMetric().taskCreateTs;
                if (DebugUtil.DEBUG) {
                    String str7 = this.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("refreshSid - 完成，onComplete回调开始 resultType=");
                    sb2.append(resultType);
                    sb2.append(" errMsg=");
                    sb2.append(str6);
                    sb2.append(" errNo=");
                    sb2.append(num);
                    sb2.append(" extra=");
                    sb2.append(extra);
                    BdpLogger.i(str7, StringBuilderCache.release(sb2));
                }
                C1898930zPE.LIZ(resultType, extra);
                switch (C1899750zQY.LIZ[resultType.ordinal()]) {
                    case 1:
                    case 2:
                        String prefetchKey = cloudRequest.getTask().getPrefetchKey();
                        if (prefetchKey != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("execute-");
                            sb3.append(prefetchKey);
                            String strRelease = StringBuilderCache.release(sb3);
                            Chain<Object> chainCreate = Chain.Companion.create();
                            chainCreate.postOnIO();
                            chainCreate.lock(strRelease);
                            Chain<N> map = chainCreate.map(new ALambdaS184S0400000_47(this, cloudRequest, paramParser, extra, 0));
                            map.unlock(strRelease);
                            map.start();
                            break;
                        } else {
                            CallContainerApiHandler callContainerApiHandler = this;
                            C1C58 c1c58 = paramParser;
                            String strOptString = extra.optString("sid");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "extra.optString(AwemeCloudConstant.Extra.SID)");
                            callContainerApiHandler.LIZJ(c1c58, strOptString, cloudRequest);
                            break;
                        }
                    case 3:
                        CallContainerApiHandler callContainerApiHandler2 = this;
                        callContainerApiHandler2.callbackData(ApiCallbackData.Builder.createFail(callContainerApiHandler2.getApiName(), "request time out", 21101, 2, "D").build());
                        break;
                    case 4:
                        this.callbackNetworkError(str6, String.valueOf(num));
                        break;
                    case 5:
                        this.callbackRequestFail(str6, GeckoXAdapter.INVALID_BUCKET_ID);
                        break;
                    case 6:
                        this.callbackRequestFail(str6, "-2");
                        break;
                    default:
                        if (str6 != null) {
                            this.callbackInternalError(str6);
                            if (Unit.INSTANCE != null) {
                            }
                        }
                        CallContainerApiHandler callContainerApiHandler3 = this;
                        callContainerApiHandler3.callbackUnknownError(callContainerApiHandler3.getApiName());
                        break;
                }
            }
        };
        Runnable runnable = new Runnable() { // from class: X.1C5A
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                cloudRequest.getApiMetric().taskCreateTs = System.currentTimeMillis();
                BdpAppContext context = this.LIZ;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                new AwemeCloudRequester(context).LJI(AwemeCloudConstant$RefreshFromSource.CallContainer, r0);
            }
        };
        String prefetchKey = orCreatePrefetchTask.getPrefetchKey();
        if (prefetchKey != null) {
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.postOnIO();
            chainCreate.lock(prefetchKey);
            Chain<N> map = chainCreate.map(new ALambdaS50S1400000_47(this, cloudRequest, type, runnable, orCreatePrefetchTask, 0));
            map.unlock(prefetchKey);
            map.start();
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, runnable);
    }

    public final void LIZIZ(CloudRequest cloudRequest, BdpNetResponse bdpNetResponse, String str) {
        BdpNetHeaders headers = bdpNetResponse.getHeaders();
        BdpNetHeaders.Builder builder = new BdpNetHeaders.Builder();
        builder.setHeaders(headers.getHeaderList());
        builder.removeHeader("X-Status-Code");
        builder.removeHeader("X-Status-Message");
        builder.removeHeader("X-Now");
        builder.removeHeader("X-Tt-Logid");
        JSONObject json = builder.build().toJson(true);
        String strStringBody = bdpNetResponse.stringBody();
        BdpNetworkMetric metric = bdpNetResponse.getMetric();
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        JSONObject jSONObjectLIZLLL = CpRequestHelper.LIZLLL(application, bdpNetResponse.getLibType().getValue(), metric.protocol);
        ApiMetric apiMetric = cloudRequest.getApiMetric();
        JSONObject jSONObjectLJ = CpRequestHelper.LJ(metric);
        long jCurrentTimeMillis = System.currentTimeMillis();
        apiMetric.clientEndTs = jCurrentTimeMillis;
        jSONObjectLJ.put("clientStart", apiMetric.clientStartTs);
        jSONObjectLJ.put("taskCreate", apiMetric.taskCreateTs);
        jSONObjectLJ.put("networkStart", apiMetric.networkStartTs);
        jSONObjectLJ.put("networkEnd", apiMetric.networkEndTs);
        jSONObjectLJ.put("clientEnd", jCurrentTimeMillis);
        jSONObjectLJ.put("sidCost", apiMetric.sidCostMs);
        C1C5B c1c5b = new C1C5B();
        c1c5b.LIZ.put("statusCode", Integer.valueOf(bdpNetResponse.getCode()));
        c1c5b.LIZ.put("header", json);
        c1c5b.LIZ.put("data", strStringBody);
        c1c5b.LIZ.put("profile", jSONObjectLJ);
        c1c5b.LIZ.put("networkInfo", jSONObjectLIZLLL);
        CloudPrefetchTask task = cloudRequest.getTask();
        PrefetchDetail prefetchDetail = task.getPrefetchDetail();
        c1c5b.LIZ.put("isPrefetch", Boolean.valueOf(prefetchDetail.isSuccess()));
        c1c5b.LIZ.put("prefetchDetail", Integer.valueOf(prefetchDetail.detail));
        JSONObject infoOrNull = prefetchDetail.getInfoOrNull();
        if (infoOrNull == null) {
            infoOrNull = new JSONObject();
        }
        infoOrNull.put("prefetchKey", task.getPrefetchKey());
        infoOrNull.put("hitCount", task.getHitCount().get());
        infoOrNull.put("waitCount", task.getWaitCount().get());
        c1c5b.LIZ.put("prefetchInfo", infoOrNull);
        SandboxJsonObject sandboxJsonObject = c1c5b.LIZ;
        Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "builder.build()");
        if (DebugUtil.DEBUG) {
            String str2 = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#onCallbackResponse apiRtType=");
            sb.append(cloudRequest.getApiRtType());
            sb.append(' ');
            sb.append(str);
            sb.append(' ');
            sb.append(sandboxJsonObject);
            BdpLogger.i(str2, StringBuilderCache.release(sb));
        }
        callbackOk(sandboxJsonObject);
    }

    public final void LIZJ(C1C58 c1c58, String str, CloudRequest cloudRequest) {
        byte[] bytes;
        BdpRequestType bdpRequestType;
        int code;
        String openId;
        cloudRequest.getApiMetric().networkStartTs = System.currentTimeMillis();
        BdpAppContext context = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        BdpNetHeaders.Builder builder = new BdpNetHeaders.Builder();
        JSONObject jSONObject = c1c58.LJI;
        if (jSONObject != null) {
            builder.setHeaders(jSONObject);
        }
        if (builder.getHeader("Content-Type").isEmpty()) {
            builder.addHeader("Content-Type", "application/json");
        }
        String appId = context.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        String str2 = c1c58.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.envID");
        builder.replaceHeader("X-TT-ENVID", str2);
        String str3 = c1c58.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str3, "paramParser.path");
        builder.replaceHeader("X-TT-PATH", str3);
        String str4 = c1c58.LJ;
        Intrinsics.checkNotNullExpressionValue(str4, "paramParser.serviceID");
        builder.replaceHeader("X-TT-SERVICEID", str4);
        String str5 = c1c58.LJII;
        Intrinsics.checkNotNullExpressionValue(str5, "paramParser.method");
        builder.replaceHeader("X-TT-METHOD", str5);
        builder.replaceHeader("X-TT-APPID", appId);
        builder.replaceHeader("Referer", CpRequestHelper.buildRequestReferer(context));
        builder.replaceHeader("User-Agent", CpRequestHelper.buildRequestUserAgent(context));
        builder.removeHeader("X-TT-SID");
        if (!TextUtils.isEmpty(str)) {
            builder.addHeader("X-TT-SID", str);
        }
        if (!Intrinsics.areEqual(((AwemeCloudHelper) this.LIZJ.getValue()).LIZJ.getValue(), "https://dycloud.volces.com/api/gateway/service/v1/") && (openId = ((SandboxAppService) context.getService(SandboxAppService.class)).getOpenId()) != null) {
            builder.addHeader("X-TT-OPENID", openId);
        }
        BdpNetHeaders bdpNetHeadersBuild = builder.build();
        String headerString = bdpNetHeadersBuild.getHeaderString("Content-Type");
        JSONArray jSONArray = c1c58.LJIIJ;
        if (jSONArray == null || (bytes = ArrayBufferUtil.getDataFromArrayBuffer(jSONArray)) == null) {
            String str6 = c1c58.LJIIIIZZ;
            if (str6 != null) {
                bytes = str6.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            } else {
                bytes = new byte[0];
            }
        }
        ByteArrayRequestBody byteArrayRequestBody = new ByteArrayRequestBody(headerString, bytes, null);
        BdpAppContext bdpAppContext = this.LIZ;
        String string = Uri.parse((String) ((AwemeCloudHelper) this.LIZJ.getValue()).LIZJ.getValue()).buildUpon().appendQueryParameter("device_platform", BdpAppInfoUtil.getInstance().getDevicePlatform()).appendQueryParameter("version_code", BdpAppInfoUtil.getInstance().getVersionCode()).appendQueryParameter("aid", BdpAppInfoUtil.getInstance().getAppId()).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "parse(cloudHelper.callCo…      .build().toString()");
        BdpNetRequest.Builder builder2 = new BdpNetRequest.Builder(bdpAppContext, string, BdpFromSource.call_container);
        if (Intrinsics.areEqual(((AwemeCloudHelper) this.LIZJ.getValue()).LIZJ.getValue(), "https://dycloud.volces.com/api/gateway/service/v1/")) {
            bdpRequestType = BdpRequestType.HOST;
        } else {
            bdpRequestType = BdpRequestType.PURETTNET;
        }
        builder2.requestLibType(bdpRequestType);
        builder2.setHeaders(bdpNetHeadersBuild);
        builder2.post(byteArrayRequestBody);
        builder2.addHostMd5Stub(true);
        Long l = c1c58.LJIIIZ;
        Intrinsics.checkNotNullExpressionValue(l, "paramParser.timeout");
        builder2.writeTimeOut(l.longValue());
        Long l2 = c1c58.LJIIIZ;
        Intrinsics.checkNotNullExpressionValue(l2, "paramParser.timeout");
        builder2.readTimeOut(l2.longValue());
        Long l3 = c1c58.LJIIIZ;
        Intrinsics.checkNotNullExpressionValue(l3, "paramParser.timeout");
        builder2.connectTimeOut(l3.longValue());
        BdpNetRequest bdpNetRequestBuild = builder2.build();
        BdpNetResponse bdpNetResponseExecute = BdpNetworkManager.Companion.with(this.LIZ.getApplicationContext()).newCall(bdpNetRequestBuild).execute();
        ApiMetric apiMetric = cloudRequest.getApiMetric();
        apiMetric.networkEndTs = System.currentTimeMillis();
        if (DebugUtil.DEBUG) {
            String str7 = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFinish duration=");
            sb.append(apiMetric.networkEndTs - apiMetric.networkStartTs);
            sb.append(" request:");
            sb.append(bdpNetRequestBuild);
            sb.append(", \nresponse:");
            sb.append(bdpNetResponseExecute);
            BdpLogger.i(str7, StringBuilderCache.release(sb));
        }
        String headerString2 = bdpNetResponseExecute.getHeaders().getHeaderString("X-Status-Code");
        if (bdpNetResponseExecute.isSuccessful()) {
            if ((!StringsKt__StringsKt.isBlank(headerString2)) && !Intrinsics.areEqual(headerString2, "0")) {
                String str8 = this.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" 调用失败 statusCode=");
                sb2.append(headerString2);
                BdpLogger.e(str8, StringBuilderCache.release(sb2));
                callbackRequestFail(bdpNetResponseExecute.getHeaders().getHeaderString("X-Status-Message"), headerString2);
                if (Intrinsics.areEqual(headerString2, "13001")) {
                    BdpAppContext context2 = this.LIZ;
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    new AwemeCloudRequester(context2).LJI(AwemeCloudConstant$RefreshFromSource.Server, new C1898960zPH());
                }
                return;
            }
            CloudPrefetchTask task = cloudRequest.getTask();
            String str9 = this.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("#doFinish 请求成功 apiRtType=");
            sb3.append(cloudRequest.getApiRtType());
            sb3.append(" prefetchKey=");
            sb3.append(task.getPrefetchKey());
            sb3.append(" task=");
            sb3.append(task);
            sb3.append(((CallContainerService) this.LIZLLL.getValue()).getPrefetchTaskMap());
            BdpLogger.w(str9, StringBuilderCache.release(sb3));
            if (cloudRequest.getTask().getPrefetchKey() != null) {
                task.setResp(bdpNetResponseExecute);
            }
            LIZIZ(cloudRequest, bdpNetResponseExecute, "realTask");
            return;
        }
        BdpLogger.e(this.LIZIZ, " 请求异常", bdpNetResponseExecute.getThrowable());
        Throwable throwable = bdpNetResponseExecute.getThrowable();
        if (throwable != null) {
            code = BdpRequestHelper.INSTANCE.buildNativeErrorCode(throwable);
        } else {
            code = bdpNetResponseExecute.getCode();
        }
        switch (code) {
            case -108:
            case -107:
            case -106:
            case -103:
            case -102:
            case -101:
                callbackNetworkError(BdpRequestHelper.INSTANCE.buildNativeErrorMsg(code), String.valueOf(code));
                break;
            case -105:
            default:
                callbackData(CallbackDataHelper.buildServerError(getApiName(), String.valueOf(bdpNetResponseExecute.getCode()), bdpNetResponseExecute.getMessage()));
                break;
            case -104:
                callbackData(ApiCallbackData.Builder.createFail(getApiName(), "request time out", 21101, 2, "D").build());
                break;
        }
    }
}
