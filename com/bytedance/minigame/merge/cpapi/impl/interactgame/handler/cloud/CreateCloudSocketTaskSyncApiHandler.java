package com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud;

import android.net.Uri;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.request.IWebSocketInterceptor;
import com.bytedance.bdp.appbase.service.protocol.request.NetRequestService;
import com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.builder.OnCloudSocketStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsCreateCloudSocketTaskSyncApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.interactgame.cloud.AwemeCloudHelper;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CreateCloudSocketTaskSyncApiHandler extends AbsCreateCloudSocketTaskSyncApiHandler {
    public final String TAG;
    public final Lazy cloudHelper$delegate;

    private final AwemeCloudHelper getCloudHelper() {
        return (AwemeCloudHelper) this.cloudHelper$delegate.getValue();
    }

    private final String buildRequestType() {
        if (Intrinsics.areEqual(getCloudHelper().LIZLLL.getValue(), "wss://cloud-ws.douyin.com/ws/connect/")) {
            return "ttnet";
        }
        return "tradition";
    }

    public final JSONObject buildResponseHeader(JSONObject jSONObject) {
        BdpNetHeaders.Builder builder = new BdpNetHeaders.Builder();
        builder.setHeaders(jSONObject);
        builder.removeHeader("X-Status-Code");
        builder.removeHeader("X-Status-Message");
        builder.removeHeader("X-Now");
        builder.removeHeader("X-Tt-Logid");
        return builder.build().toJson(false);
    }

    private final String buildUrl(AbsCreateCloudSocketTaskSyncApiHandler.ParamParser paramParser) {
        String appId = getContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        String string = Uri.parse((String) getCloudHelper().LIZLLL.getValue()).buildUpon().appendQueryParameter("envid", paramParser.envID).appendQueryParameter("serviceid", paramParser.serviceID).appendQueryParameter(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, Uri.encode(paramParser.path)).appendQueryParameter("appid", appId).appendQueryParameter("device_id", BdpAppInfoUtil.getInstance().getDeviceId(appId)).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.build().toString()");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateCloudSocketTaskSyncApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "CreateCloudSocketTaskSyncApiHandler";
        this.cloudHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 112));
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsCreateCloudSocketTaskSyncApiHandler
    public ApiCallbackData handleApi(AbsCreateCloudSocketTaskSyncApiHandler.ParamParser paramParser, final ApiInvokeInfo apiInvokeInfo) {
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
        sb.append(", header: ");
        sb.append(paramParser.header);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        SocketRequest.RequestResult requestResultAddSocketRequest = ((NetRequestService) getContext().getService(NetRequestService.class)).addSocketRequest(new SocketRequest.RequestTask(buildUrl(paramParser), paramParser.header, null, buildRequestType()), new SocketRequest.Callback() { // from class: com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CreateCloudSocketTaskSyncApiHandler$handleApi$result$1

            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[SocketRequest.StateType.values().length];
                    try {
                        iArr[SocketRequest.StateType.ON_OPEN.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.int4.ha.clo3.CreateCloudSocketTaskSyncApiHandler$handleApi$result$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[SocketRequest.StateType.ON_MESSAGE.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.int4.ha.clo3.CreateCloudSocketTaskSyncApiHandler$handleApi$result$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[SocketRequest.StateType.ON_CLOSING.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.int4.ha.clo3.CreateCloudSocketTaskSyncApiHandler$handleApi$result$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[SocketRequest.StateType.ON_CLOSED.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.int4.ha.clo3.CreateCloudSocketTaskSyncApiHandler$handleApi$result$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[SocketRequest.StateType.ON_FAIL.ordinal()] = 5;
                    } catch (NoSuchFieldError e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.int4.ha.clo3.CreateCloudSocketTaskSyncApiHandler$handleApi$result$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest.Callback
            public void onStateChanged(SocketRequest.RequestState requestState) {
                Intrinsics.checkNotNullParameter(requestState, "requestState");
                OnCloudSocketStateChangeApiInvokeParamBuilder onCloudSocketStateChangeApiInvokeParamBuilderCreate = OnCloudSocketStateChangeApiInvokeParamBuilder.create();
                onCloudSocketStateChangeApiInvokeParamBuilderCreate.socketTaskId(Integer.valueOf(requestState.socketTaskId));
                int i = WhenMappings.$EnumSwitchMapping$0[requestState.stateType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3 && i != 4) {
                            if (i == 5) {
                                BdpLogger.i(this.this$0.TAG, "onStateChanged", requestState);
                                onCloudSocketStateChangeApiInvokeParamBuilderCreate.state("error");
                                onCloudSocketStateChangeApiInvokeParamBuilderCreate.errMsg(requestState.reason);
                            }
                        } else {
                            BdpLogger.i(this.this$0.TAG, "onStateChanged", requestState);
                            onCloudSocketStateChangeApiInvokeParamBuilderCreate.state("close");
                            onCloudSocketStateChangeApiInvokeParamBuilderCreate.code(requestState.code);
                            onCloudSocketStateChangeApiInvokeParamBuilderCreate.reason(requestState.reason);
                        }
                    } else {
                        if (DebugUtil.DEBUG) {
                            BdpLogger.d(this.this$0.TAG, "onStateChanged", requestState);
                        }
                        onCloudSocketStateChangeApiInvokeParamBuilderCreate.state("message");
                        String str2 = requestState.text;
                        if (str2 != null) {
                            onCloudSocketStateChangeApiInvokeParamBuilderCreate.data(str2);
                        }
                        byte[] bArr = requestState.bytes;
                        if (bArr != null) {
                            onCloudSocketStateChangeApiInvokeParamBuilderCreate.__nativeBuffers__(ArrayBufferUtil.fillDataInArrayBuffer(bArr));
                        }
                    }
                } else {
                    BdpLogger.i(this.this$0.TAG, "onStateChanged", requestState);
                    onCloudSocketStateChangeApiInvokeParamBuilderCreate.state("open");
                    if (requestState.jsonHeaders.length() > 0) {
                        onCloudSocketStateChangeApiInvokeParamBuilderCreate.header(this.this$0.buildResponseHeader(requestState.jsonHeaders));
                    }
                }
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                IApiRuntimeBase currentApiRuntime = this.this$0.getCurrentApiRuntime();
                BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onCloudSocketStateChangeApiInvokeParamBuilderCreate.build();
                Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "paramBuilder.build()");
                apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onCloudSocketStateChange", bdpCpApiInvokeParamBuild).build());
            }
        }, new IWebSocketInterceptor[]{new CloudSocketInterceptor()});
        if (requestResultAddSocketRequest.socketTaskId != -1) {
            AbsCreateCloudSocketTaskSyncApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCreateCloudSocketTaskSyncApiHandler.CallbackParamBuilder.create();
            callbackParamBuilderCreate.socketTaskId(Integer.valueOf(requestResultAddSocketRequest.socketTaskId));
            return buildOkResult(callbackParamBuilderCreate.build());
        }
        return buildInternalError("create socket task fail");
    }
}
