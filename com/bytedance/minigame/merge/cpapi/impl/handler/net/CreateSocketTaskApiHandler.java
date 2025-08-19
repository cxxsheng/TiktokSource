package com.bytedance.minigame.merge.cpapi.impl.handler.net;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.permission.entity.UrlPermissionError;
import com.bytedance.bdp.appbase.service.protocol.request.NetRequestService;
import com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnSocketTaskStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateSocketTaskApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes43.dex */
public final class CreateSocketTaskApiHandler extends AbsCreateSocketTaskApiHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UrlPermissionError.values().length];
            try {
                iArr[UrlPermissionError.INVALID_DOMAIN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.ne.CreateSocketTaskApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[UrlPermissionError.INVALID_URL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.ne.CreateSocketTaskApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[UrlPermissionError.PROTOCOL_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.ne.CreateSocketTaskApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateSocketTaskApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    public final void appendCommonParams(SocketRequest.RequestState requestState, OnSocketTaskStateChangeApiInvokeParamBuilder onSocketTaskStateChangeApiInvokeParamBuilder) {
        onSocketTaskStateChangeApiInvokeParamBuilder.socketTaskId(Integer.valueOf(requestState.socketTaskId));
        onSocketTaskStateChangeApiInvokeParamBuilder.errMsg("onSocketTaskStateChange:ok");
        onSocketTaskStateChangeApiInvokeParamBuilder.protocolType(requestState.protocolType);
        onSocketTaskStateChangeApiInvokeParamBuilder.socketType(requestState.socketType);
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateSocketTaskApiHandler
    public ApiCallbackData handleApi(AbsCreateSocketTaskApiHandler.ParamParser paramParser, final ApiInvokeInfo apiInvokeInfo) {
        int i;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (!getContext().getAppInfo().isSCGame()) {
            PermissionService permissionService = (PermissionService) getContext().getService(PermissionService.class);
            String str = paramParser.url;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.url");
            ExtendOperateResult<UrlPermissionError> extendOperateResultCheckUrlPermission = permissionService.checkUrlPermission("socket", str);
            if (!extendOperateResultCheckUrlPermission.isSuccess()) {
                UrlPermissionError urlPermissionError = (UrlPermissionError) extendOperateResultCheckUrlPermission.getFailType();
                if (urlPermissionError == null) {
                    i = -1;
                } else {
                    i = WhenMappings.$EnumSwitchMapping$0[urlPermissionError.ordinal()];
                    if (i == 1) {
                        ApiCallbackData apiCallbackDataBuildInvalidDomain = buildInvalidDomain(paramParser.url);
                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidDomain, "buildInvalidDomain(paramParser.url)");
                        return apiCallbackDataBuildInvalidDomain;
                    }
                }
                if (i != 2) {
                    if (i != 3) {
                        return AbsApiHandler.buildUnknownError$default(this, getApiName(), null, 2, null);
                    }
                    ApiCallbackData apiCallbackDataBuildInvalidProtocol = buildInvalidProtocol(paramParser.url, extendOperateResultCheckUrlPermission.getErrMsg());
                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidProtocol, "buildInvalidProtocol(\n  …Msg\n                    )");
                    return apiCallbackDataBuildInvalidProtocol;
                }
                ApiCallbackData apiCallbackDataBuildInvalidUrl = buildInvalidUrl(paramParser.url);
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidUrl, "buildInvalidUrl(paramParser.url)");
                return apiCallbackDataBuildInvalidUrl;
            }
        }
        NetRequestService netRequestService = (NetRequestService) getContext().getService(NetRequestService.class);
        String str2 = paramParser.url;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.url");
        SocketRequest.RequestResult requestResultAddSocketRequest = netRequestService.addSocketRequest(new SocketRequest.RequestTask(str2, paramParser.header, paramParser.protocols, paramParser.socketType), new SocketRequest.Callback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.net.CreateSocketTaskApiHandler$handleApi$result$1

            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[SocketRequest.StateType.values().length];
                    try {
                        iArr[SocketRequest.StateType.ON_OPEN.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.ne.CreateSocketTaskApiHandler$handleApi$result$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[SocketRequest.StateType.ON_MESSAGE.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.ne.CreateSocketTaskApiHandler$handleApi$result$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[SocketRequest.StateType.ON_CLOSING.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.ne.CreateSocketTaskApiHandler$handleApi$result$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[SocketRequest.StateType.ON_CLOSED.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.ne.CreateSocketTaskApiHandler$handleApi$result$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[SocketRequest.StateType.ON_FAIL.ordinal()] = 5;
                    } catch (NoSuchFieldError e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.ne.CreateSocketTaskApiHandler$handleApi$result$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest.Callback
            public void onStateChanged(SocketRequest.RequestState requestState) {
                Intrinsics.checkNotNullParameter(requestState, "requestState");
                OnSocketTaskStateChangeApiInvokeParamBuilder onSocketTaskStateChangeApiInvokeParamBuilderCreate = OnSocketTaskStateChangeApiInvokeParamBuilder.create();
                Intrinsics.checkNotNullExpressionValue(onSocketTaskStateChangeApiInvokeParamBuilderCreate, "create()");
                this.this$0.appendCommonParams(requestState, onSocketTaskStateChangeApiInvokeParamBuilderCreate);
                int i2 = WhenMappings.$EnumSwitchMapping$0[requestState.stateType.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3 && i2 != 4) {
                            if (i2 == 5) {
                                BdpLogger.i("CreateSocketTaskApiHandler", "onStateChanged", requestState);
                                onSocketTaskStateChangeApiInvokeParamBuilderCreate.state("error");
                                onSocketTaskStateChangeApiInvokeParamBuilderCreate.reason(requestState.reason);
                                onSocketTaskStateChangeApiInvokeParamBuilderCreate.errMsg(requestState.reason);
                            }
                        } else {
                            BdpLogger.i("CreateSocketTaskApiHandler", "onStateChanged", requestState);
                            onSocketTaskStateChangeApiInvokeParamBuilderCreate.state("close");
                            onSocketTaskStateChangeApiInvokeParamBuilderCreate.code(requestState.code);
                            onSocketTaskStateChangeApiInvokeParamBuilderCreate.reason(requestState.reason);
                            onSocketTaskStateChangeApiInvokeParamBuilderCreate.errMsg(requestState.reason);
                        }
                    } else {
                        if (DebugUtil.DEBUG) {
                            BdpLogger.d("CreateSocketTaskApiHandler", "onStateChanged", requestState);
                        }
                        onSocketTaskStateChangeApiInvokeParamBuilderCreate.state("message");
                        String str3 = requestState.text;
                        if (str3 != null) {
                            onSocketTaskStateChangeApiInvokeParamBuilderCreate.data(str3);
                        }
                        byte[] bArr = requestState.bytes;
                        if (bArr != null) {
                            onSocketTaskStateChangeApiInvokeParamBuilderCreate.__nativeBuffers__(ArrayBufferUtil.fillDataInArrayBuffer(bArr));
                        }
                    }
                } else {
                    BdpLogger.i("CreateSocketTaskApiHandler", "onStateChanged", requestState);
                    onSocketTaskStateChangeApiInvokeParamBuilderCreate.state("open");
                    if (!StringsKt__StringsKt.isBlank(requestState.stringHeaders)) {
                        onSocketTaskStateChangeApiInvokeParamBuilderCreate.header(requestState.stringHeaders);
                    } else if (requestState.jsonHeaders.length() > 0) {
                        onSocketTaskStateChangeApiInvokeParamBuilderCreate.header(requestState.jsonHeaders);
                    }
                }
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                IApiRuntimeBase currentApiRuntime = this.this$0.getCurrentApiRuntime();
                BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onSocketTaskStateChangeApiInvokeParamBuilderCreate.build();
                Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "paramBuilder.build()");
                apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onSocketTaskStateChange", bdpCpApiInvokeParamBuild).build());
            }
        }, null);
        AbsCreateSocketTaskApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCreateSocketTaskApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.socketTaskId(Integer.valueOf(requestResultAddSocketRequest.socketTaskId));
        callbackParamBuilderCreate.socketType(requestResultAddSocketRequest.socketType);
        return buildOkResult(callbackParamBuilderCreate.build());
    }
}
