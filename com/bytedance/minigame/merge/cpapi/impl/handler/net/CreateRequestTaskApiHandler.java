package com.bytedance.minigame.merge.cpapi.impl.handler.net;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.bdp.appbase.service.protocol.identifier.IdentifierService;
import com.bytedance.bdp.appbase.service.protocol.permission.entity.UrlPermissionError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnRequestTaskStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateRequestTaskApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CreateRequestTaskApiHandler extends AbsCreateRequestTaskApiHandler {
    public static final Companion Companion = new Companion();
    public final String TAG;
    public int taskId;

    public static final class Companion {
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UrlPermissionError.values().length];
            try {
                iArr[UrlPermissionError.INVALID_DOMAIN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.ne.CreateRequestTaskApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[UrlPermissionError.INVALID_URL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.ne.CreateRequestTaskApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[UrlPermissionError.PROTOCOL_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.ne.CreateRequestTaskApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final boolean isInnerRequest() {
        return TextUtils.equals(getApiName(), "createInnerRequestTask");
    }

    public final String getApiOnRequestTaskStateChange() {
        if (isInnerRequest()) {
            return "onInnerRequestTaskStateChange";
        }
        return "onRequestTaskStateChange";
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler, com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler
    public ApiInvokeResult handleApiInvoke(final ApiInvokeInfo apiInvokeInfo) {
        ApiCallbackData apiCallbackDataBuildNativeException;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        try {
            this.taskId = ((IdentifierService) getContext().getService(IdentifierService.class)).getRequestIdentifyId();
            if (apiInvokeInfo.triggerAsyncApiHandle(getApiInfoEntity(), new Runnable() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.net.CreateRequestTaskApiHandler$handleApiInvoke$apiCallbackData$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ApiCallbackData apiCallbackDataBuildNativeException2;
                    try {
                        apiCallbackDataBuildNativeException2 = this.this$0.handleApi(apiInvokeInfo);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.mi.me.cp.im.ha.ne.CreateRequestTaskApiHandler$handleApiInvoke$apiCallbackData$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        CreateRequestTaskApiHandler createRequestTaskApiHandler = this.this$0;
                        createRequestTaskApiHandler.reportApiException(createRequestTaskApiHandler.getContext(), apiInvokeInfo.getApiName(), th);
                        CreateRequestTaskApiHandler createRequestTaskApiHandler2 = this.this$0;
                        BdpLogger.logOrThrow(createRequestTaskApiHandler2.TAG, "handleApi exception api:", createRequestTaskApiHandler2.getApiName(), th);
                        apiCallbackDataBuildNativeException2 = this.this$0.buildNativeException(th);
                    }
                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNativeException2, "try {\n                  …le)\n                    }");
                    if (apiCallbackDataBuildNativeException2.isFail()) {
                        CreateRequestTaskApiHandler createRequestTaskApiHandler3 = this.this$0;
                        createRequestTaskApiHandler3.onRequestTaskStateFail(apiInvokeInfo, createRequestTaskApiHandler3.taskId, apiCallbackDataBuildNativeException2);
                    }
                }
            })) {
                AbsCreateRequestTaskApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCreateRequestTaskApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.requestTaskId(Integer.valueOf(this.taskId));
                apiCallbackDataBuildNativeException = buildOkResult(callbackParamBuilderCreate.build());
            } else {
                apiCallbackDataBuildNativeException = buildInternalError("trigger async fail");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.cp.im.ha.ne.cre54", "hapiinv1", "java/lang/Throwable", ProfileManager.VERSION);
            reportApiException(getContext(), apiInvokeInfo.getApiName(), th);
            BdpLogger.logOrThrow(this.TAG, "handleApi exception api:", getApiName(), th);
            apiCallbackDataBuildNativeException = buildNativeException(th);
        }
        return new ApiInvokeResult(true, apiCallbackDataBuildNativeException);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateRequestTaskApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "CreateRequestTaskApiHandler";
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x03c3  */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateRequestTaskApiHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData handleApi(com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateRequestTaskApiHandler.ParamParser r23, final com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r24) {
        /*
            Method dump skipped, instructions count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.cpapi.impl.handler.net.CreateRequestTaskApiHandler.handleApi(com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateRequestTaskApiHandler$ParamParser, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData");
    }

    public final void reportApiException(BdpAppContext bdpAppContext, String str, Throwable th) {
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS140S1200000_11(bdpAppContext, th, str, 11));
    }

    public final void onRequestTaskStateFail(ApiInvokeInfo apiInvokeInfo, int i, ApiCallbackData apiCallbackData) {
        IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        String apiOnRequestTaskStateChange = getApiOnRequestTaskStateChange();
        OnRequestTaskStateChangeApiInvokeParamBuilder onRequestTaskStateChangeApiInvokeParamBuilderCreate = OnRequestTaskStateChangeApiInvokeParamBuilder.create();
        onRequestTaskStateChangeApiInvokeParamBuilderCreate.requestTaskId(Integer.valueOf(i));
        onRequestTaskStateChangeApiInvokeParamBuilderCreate.state("fail");
        onRequestTaskStateChangeApiInvokeParamBuilderCreate.statusCode(Integer.valueOf(apiCallbackData.getCallbackDataJson().optInt("errNo")));
        onRequestTaskStateChangeApiInvokeParamBuilderCreate.errMsg(apiCallbackData.getCallbackDataJson().optString(BgAudioManagerClient.API_CALLBACK_ERRMSG));
        onRequestTaskStateChangeApiInvokeParamBuilderCreate.errNo(Integer.valueOf(apiCallbackData.getCallbackDataJson().optInt("errNo")));
        onRequestTaskStateChangeApiInvokeParamBuilderCreate.errorCode(Integer.valueOf(apiCallbackData.getCallbackDataJson().optInt("errorCode")));
        onRequestTaskStateChangeApiInvokeParamBuilderCreate.errorType(apiCallbackData.getCallbackDataJson().optString("errorType"));
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onRequestTaskStateChangeApiInvokeParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "create()\n               …\n                .build()");
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, apiOnRequestTaskStateChange, bdpCpApiInvokeParamBuild).build());
    }
}
