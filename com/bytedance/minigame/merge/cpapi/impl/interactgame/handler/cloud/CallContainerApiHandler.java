package com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud;

import android.net.Uri;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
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
import com.bytedance.bdp.appbase.network.request.BdpRequestCallback;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsCallContainerApiHandler;
import com.minigame.merge.interactgame.cloud.AwemeCloudConstant$RefreshFromSource;
import com.minigame.merge.interactgame.cloud.AwemeCloudHelper;
import com.minigame.merge.interactgame.cloud.AwemeCloudRequester;
import com.minigame.merge.miniapp.net.impl.CpRequestHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CallContainerApiHandler extends AbsCallContainerApiHandler {
    public final String TAG;
    public final Lazy cloudHelper$delegate;

    private final AwemeCloudHelper getCloudHelper() {
        return (AwemeCloudHelper) this.cloudHelper$delegate.getValue();
    }

    private final BdpRequestType buildRequestType() {
        if (Intrinsics.areEqual(getCloudHelper().LIZJ.getValue(), "https://dycloud.volces.com/api/gateway/service/v1/")) {
            return BdpRequestType.HOST;
        }
        return BdpRequestType.PURETTNET;
    }

    private final String buildUrl() {
        String string = Uri.parse((String) getCloudHelper().LIZJ.getValue()).buildUpon().appendQueryParameter("device_platform", BdpAppInfoUtil.getInstance().getDevicePlatform()).appendQueryParameter("version_code", BdpAppInfoUtil.getInstance().getVersionCode()).appendQueryParameter("aid", BdpAppInfoUtil.getInstance().getAppId()).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "parse(cloudHelper.callCo…      .build().toString()");
        return string;
    }

    public final JSONObject buildResponseHeader(BdpNetHeaders bdpNetHeaders) {
        BdpNetHeaders.Builder builder = new BdpNetHeaders.Builder();
        builder.setHeaders(bdpNetHeaders.getHeaderList());
        builder.removeHeader("X-Status-Code");
        builder.removeHeader("X-Status-Message");
        builder.removeHeader("X-Now");
        builder.removeHeader("X-Tt-Logid");
        return builder.build().toJson(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallContainerApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "CallContainerApiHandler";
        this.cloudHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 108));
    }

    private final BdpRequestBody buildRequestBody(String str, AbsCallContainerApiHandler.ParamParser paramParser) {
        byte[] bytes;
        JSONArray jSONArray = paramParser.__nativeBuffers__;
        if (jSONArray == null || (bytes = ArrayBufferUtil.getDataFromArrayBuffer(jSONArray)) == null) {
            String str2 = paramParser.body;
            if (str2 != null) {
                bytes = str2.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            } else {
                bytes = new byte[0];
            }
        }
        return new ByteArrayRequestBody(str, bytes, null);
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsCallContainerApiHandler
    public void handleApi(AbsCallContainerApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("path: ");
        sb.append(paramParser.path);
        sb.append(", evnId: ");
        sb.append(paramParser.envID);
        sb.append(", serviceId: ");
        sb.append(paramParser.serviceID);
        sb.append(", method: ");
        sb.append(paramParser.method);
        sb.append(", header: ");
        sb.append(paramParser.header);
        sb.append(", body: ");
        sb.append(paramParser.body);
        sb.append(", __nativeBuffers__: ");
        sb.append(paramParser.__nativeBuffers__);
        sb.append(", timeout: ");
        sb.append(paramParser.timeout.longValue());
        BdpLogger.i(str, StringBuilderCache.release(sb));
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS572S0200000_47(this, paramParser, 23));
    }

    public final void realCall(AbsCallContainerApiHandler.ParamParser paramParser, String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        BdpLogger.i(this.TAG, "real call container start");
        BdpAppContext context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        BdpNetHeaders bdpNetHeadersBuildRequestHeaders = buildRequestHeaders(context, paramParser, str);
        BdpRequestBody bdpRequestBodyBuildRequestBody = buildRequestBody(bdpNetHeadersBuildRequestHeaders.getHeaderString("Content-Type"), paramParser);
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(getContext(), buildUrl(), BdpFromSource.call_container);
        builder.requestLibType(buildRequestType());
        builder.setHeaders(bdpNetHeadersBuildRequestHeaders);
        builder.post(bdpRequestBodyBuildRequestBody);
        builder.addHostMd5Stub(true);
        Long l = paramParser.timeout;
        Intrinsics.checkNotNullExpressionValue(l, "paramParser.timeout");
        builder.writeTimeOut(l.longValue());
        Long l2 = paramParser.timeout;
        Intrinsics.checkNotNullExpressionValue(l2, "paramParser.timeout");
        builder.readTimeOut(l2.longValue());
        Long l3 = paramParser.timeout;
        Intrinsics.checkNotNullExpressionValue(l3, "paramParser.timeout");
        builder.connectTimeOut(l3.longValue());
        BdpNetworkManager.Companion.with(getContext().getApplicationContext()).queueRequest(builder.build(), new BdpRequestCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CallContainerApiHandler.realCall.1
            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onStart(int i) {
                if (DebugUtil.DEBUG) {
                    String str2 = CallContainerApiHandler.this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onStart request id:");
                    sb.append(i);
                    BdpLogger.d(str2, StringBuilderCache.release(sb));
                }
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onCancel(int i, BdpNetRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
                if (DebugUtil.DEBUG) {
                    String str2 = CallContainerApiHandler.this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCancel request id:");
                    sb.append(i);
                    BdpLogger.d(str2, StringBuilderCache.release(sb), request);
                }
                CallContainerApiHandler.this.callbackInternalError("request cancel");
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onFinish(int i, BdpNetRequest request, BdpNetResponse response) {
                int code;
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                String str2 = CallContainerApiHandler.this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFinish duration = ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append("\nrequest:");
                sb.append(request);
                sb.append(", \nresponse:");
                sb.append(response);
                BdpLogger.i(str2, StringBuilderCache.release(sb));
                String headerString = response.getHeaders().getHeaderString("X-Status-Code");
                if (response.isSuccessful()) {
                    if ((!StringsKt__StringsKt.isBlank(headerString)) && !Intrinsics.areEqual(headerString, "0")) {
                        CallContainerApiHandler.this.callbackRequestFail(response.getHeaders().getHeaderString("X-Status-Message"), headerString);
                        if (Intrinsics.areEqual(headerString, "13001")) {
                            BdpAppContext context2 = CallContainerApiHandler.this.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "context");
                            new AwemeCloudRequester(context2).LIZLLL(AwemeCloudConstant$RefreshFromSource.Server, null);
                        }
                        return;
                    }
                    CallContainerApiHandler callContainerApiHandler = CallContainerApiHandler.this;
                    AbsCallContainerApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCallContainerApiHandler.CallbackParamBuilder.create();
                    callbackParamBuilderCreate.statusCode(Integer.valueOf(response.getCode()));
                    callbackParamBuilderCreate.header(CallContainerApiHandler.this.buildResponseHeader(response.getHeaders()));
                    callbackParamBuilderCreate.data(response.stringBody());
                    callContainerApiHandler.callbackOk(callbackParamBuilderCreate.build());
                    return;
                }
                Throwable throwable = response.getThrowable();
                if (throwable != null) {
                    code = BdpRequestHelper.INSTANCE.buildNativeErrorCode(throwable);
                } else {
                    code = response.getCode();
                }
                switch (code) {
                    case -108:
                    case -107:
                    case -106:
                    case -103:
                    case -102:
                    case -101:
                        CallContainerApiHandler.this.callbackNetworkError(BdpRequestHelper.INSTANCE.buildNativeErrorMsg(code), String.valueOf(code));
                        break;
                    case -105:
                    default:
                        CallContainerApiHandler callContainerApiHandler2 = CallContainerApiHandler.this;
                        callContainerApiHandler2.callbackData(CallbackDataHelper.buildServerError(callContainerApiHandler2.getApiName(), String.valueOf(response.getCode()), response.getMessage()));
                        break;
                    case -104:
                        CallContainerApiHandler.this.callbackRequestTimeout();
                        break;
                }
            }
        });
    }

    private final BdpNetHeaders buildRequestHeaders(BdpAppContext bdpAppContext, AbsCallContainerApiHandler.ParamParser paramParser, String str) {
        String openId;
        BdpNetHeaders.Builder builder = new BdpNetHeaders.Builder();
        JSONObject jSONObject = paramParser.header;
        if (jSONObject != null) {
            builder.setHeaders(jSONObject);
        }
        if (builder.getHeader("Content-Type").isEmpty()) {
            builder.addHeader("Content-Type", "application/json");
        }
        String appId = bdpAppContext.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        String str2 = paramParser.envID;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.envID");
        builder.replaceHeader("X-TT-ENVID", str2);
        String str3 = paramParser.path;
        Intrinsics.checkNotNullExpressionValue(str3, "paramParser.path");
        builder.replaceHeader("X-TT-PATH", str3);
        String str4 = paramParser.serviceID;
        Intrinsics.checkNotNullExpressionValue(str4, "paramParser.serviceID");
        builder.replaceHeader("X-TT-SERVICEID", str4);
        String str5 = paramParser.method;
        Intrinsics.checkNotNullExpressionValue(str5, "paramParser.method");
        builder.replaceHeader("X-TT-METHOD", str5);
        builder.replaceHeader("X-TT-APPID", appId);
        builder.replaceHeader("Referer", CpRequestHelper.LJ(bdpAppContext));
        builder.replaceHeader("User-Agent", CpRequestHelper.LJFF(bdpAppContext));
        builder.removeHeader("X-TT-SID");
        if (str != null) {
            builder.addHeader("X-TT-SID", str);
        }
        if (!Intrinsics.areEqual(getCloudHelper().LIZJ.getValue(), "https://dycloud.volces.com/api/gateway/service/v1/") && (openId = ((SandboxAppService) bdpAppContext.getService(SandboxAppService.class)).getOpenId()) != null) {
            builder.addHeader("X-TT-OPENID", openId);
        }
        return builder.build();
    }
}
