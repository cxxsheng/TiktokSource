package com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.mime.ByteArrayRequestBody;
import com.bytedance.bdp.appbase.network.request.BdpRequestCallback;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsCreateInnerGatewayRequestApiHandler;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CreateInnerGatewayRequestApiHandler extends AbsCreateInnerGatewayRequestApiHandler {
    public final String TAG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateInnerGatewayRequestApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "CreateInnerGatewayRequestApiHandler";
    }

    private final BdpRequestBody buildRequestBody(String str, AbsCreateInnerGatewayRequestApiHandler.ParamParser paramParser) {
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

    private final BdpNetHeaders buildRequestHeaders(AbsCreateInnerGatewayRequestApiHandler.ParamParser paramParser, String str) {
        BdpNetHeaders.Builder builder = new BdpNetHeaders.Builder();
        JSONObject jSONObject = paramParser.header;
        if (jSONObject != null) {
            builder.setHeaders(jSONObject);
        }
        if (builder.getHeader("Content-Type").isEmpty()) {
            builder.addHeader("Content-Type", "application/json");
        }
        String appId = getContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        String str2 = paramParser.envID;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.envID");
        builder.replaceHeader("X-TT-ENVID", str2);
        builder.replaceHeader("X-TT-APPID", appId);
        builder.removeHeader("X-TT-SID");
        if (str != null) {
            builder.addHeader("X-TT-SID", str);
        }
        return builder.build();
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsCreateInnerGatewayRequestApiHandler
    public void handleApi(AbsCreateInnerGatewayRequestApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("path: ");
        sb.append(paramParser.path);
        sb.append(", evnId: ");
        sb.append(paramParser.envID);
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
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS572S0200000_47(this, paramParser, 24));
    }

    public final void realCall(AbsCreateInnerGatewayRequestApiHandler.ParamParser paramParser, String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        BdpNetHeaders bdpNetHeadersBuildRequestHeaders = buildRequestHeaders(paramParser, str);
        BdpRequestBody bdpRequestBodyBuildRequestBody = buildRequestBody(bdpNetHeadersBuildRequestHeaders.getHeaderString("Content-Type"), paramParser);
        BdpAppContext context = getContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://dycloud.volces.com");
        sb.append(paramParser.path);
        String string = Uri.parse(StringBuilderCache.release(sb)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "parse(GATEWAY_API_HOST +…amParser.path).toString()");
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(context, string, BdpFromSource.inner_gateway_request);
        builder.requestLibType(BdpRequestType.HOST);
        builder.setHeaders(bdpNetHeadersBuildRequestHeaders);
        String str2 = paramParser.method;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.method");
        builder.method(str2, bdpRequestBodyBuildRequestBody);
        builder.addHostMd5Stub(true);
        builder.addHostCommonParams(true);
        Long l = paramParser.timeout;
        Intrinsics.checkNotNullExpressionValue(l, "paramParser.timeout");
        builder.writeTimeOut(l.longValue());
        Long l2 = paramParser.timeout;
        Intrinsics.checkNotNullExpressionValue(l2, "paramParser.timeout");
        builder.readTimeOut(l2.longValue());
        Long l3 = paramParser.timeout;
        Intrinsics.checkNotNullExpressionValue(l3, "paramParser.timeout");
        builder.connectTimeOut(l3.longValue());
        BdpNetworkManager.Companion.with(getContext().getApplicationContext()).queueRequest(builder.build(), new BdpRequestCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CreateInnerGatewayRequestApiHandler.realCall.1
            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onStart(int i) {
                if (DebugUtil.DEBUG) {
                    String str3 = CreateInnerGatewayRequestApiHandler.this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onStart request id:");
                    sb2.append(i);
                    BdpLogger.d(str3, StringBuilderCache.release(sb2));
                }
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onCancel(int i, BdpNetRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
                if (DebugUtil.DEBUG) {
                    String str3 = CreateInnerGatewayRequestApiHandler.this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onCancel request id:");
                    sb2.append(i);
                    BdpLogger.d(str3, StringBuilderCache.release(sb2), request);
                }
                CreateInnerGatewayRequestApiHandler.this.callbackInternalError("request cancel");
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onFinish(int i, BdpNetRequest request, BdpNetResponse response) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                String str3 = CreateInnerGatewayRequestApiHandler.this.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onFinish duration = ");
                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb2.append("\nrequest:");
                sb2.append(request);
                sb2.append(", \nresponse:");
                sb2.append(response);
                BdpLogger.i(str3, StringBuilderCache.release(sb2));
                String headerString = response.getHeaders().getHeaderString("X-Status-Code");
                if ((!StringsKt__StringsKt.isBlank(headerString)) && !Intrinsics.areEqual(headerString, "0")) {
                    CreateInnerGatewayRequestApiHandler.this.callbackRequestFail(headerString, response.getHeaders().getHeaderString("X-Status-Message"));
                }
                if (response.isSuccessful()) {
                    JSONObject jSONObjectSafeToJsonObj = JsonUtils.Companion.safeToJsonObj(response.stringBody());
                    CreateInnerGatewayRequestApiHandler createInnerGatewayRequestApiHandler = CreateInnerGatewayRequestApiHandler.this;
                    AbsCreateInnerGatewayRequestApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCreateInnerGatewayRequestApiHandler.CallbackParamBuilder.create();
                    callbackParamBuilderCreate.statusCode(Integer.valueOf(jSONObjectSafeToJsonObj.optInt("status_code")));
                    callbackParamBuilderCreate.statusMessage(jSONObjectSafeToJsonObj.optString("status_message"));
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    callbackParamBuilderCreate.header(response.getHeaders().toJson(false));
                    JSONObject jSONObjectOptJSONObject = jSONObjectSafeToJsonObj.optJSONObject("data");
                    if (jSONObjectOptJSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    }
                    callbackParamBuilderCreate.data(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    createInnerGatewayRequestApiHandler.callbackOk(callbackParamBuilderCreate.build());
                    return;
                }
                switch (response.getCode()) {
                    case -108:
                    case -107:
                    case -106:
                    case -103:
                    case -102:
                    case -101:
                        CreateInnerGatewayRequestApiHandler.this.callbackNetworkError(BdpRequestHelper.INSTANCE.buildNativeErrorMsg(response.getCode()), String.valueOf(response.getCode()));
                        break;
                    case -105:
                    default:
                        CreateInnerGatewayRequestApiHandler.this.callbackRequestFail(response.getMessage(), String.valueOf(response.getCode()));
                        break;
                    case -104:
                        CreateInnerGatewayRequestApiHandler.this.callbackRequestTimeout();
                        break;
                }
            }
        });
    }
}
