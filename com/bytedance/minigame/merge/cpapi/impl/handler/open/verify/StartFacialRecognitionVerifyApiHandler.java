package com.bytedance.minigame.merge.cpapi.impl.handler.open.verify;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.verify.FacialVerifyService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsStartFacialRecognitionVerifyApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class StartFacialRecognitionVerifyApiHandler extends AbsStartFacialRecognitionVerifyApiHandler {
    public final void callbackCancelWithErrorCode(SandboxJsonObject errorCodeRes) {
        Intrinsics.checkNotNullParameter(errorCodeRes, "errorCodeRes");
        ApiCallbackData.Builder builderCreateCancel = ApiCallbackData.Builder.Companion.createCancel(getApiName());
        builderCreateCancel.responseData(errorCodeRes);
        callbackData(builderCreateCancel.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartFacialRecognitionVerifyApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsStartFacialRecognitionVerifyApiHandler
    public void handleApi(AbsStartFacialRecognitionVerifyApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.name;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.name");
        String str2 = paramParser.idCardNumber;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.idCardNumber");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ((FacialVerifyService) getContext().getService(FacialVerifyService.class)).startFacialRecognitionVerify(str, str2, new FacialVerifyService.ResultCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.open.verify.StartFacialRecognitionVerifyApiHandler.handleApi.1
                @Override // com.bytedance.minigame.merge.appbase.service.protocol.verify.FacialVerifyService.ResultCallback
                public void onResult(int i, String extraMsg) {
                    Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                    AbsStartFacialRecognitionVerifyApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsStartFacialRecognitionVerifyApiHandler.CallbackParamBuilder.create();
                    callbackParamBuilderCreate.errCode(Integer.valueOf(i));
                    callbackParamBuilderCreate.verifyResult(extraMsg);
                    SandboxJsonObject sandboxJsonObjectBuild = callbackParamBuilderCreate.build();
                    Intrinsics.checkNotNullExpressionValue(sandboxJsonObjectBuild, "create().errCode(errCode…yResult(extraMsg).build()");
                    switch (i) {
                        case 0:
                            StartFacialRecognitionVerifyApiHandler.this.callbackOk(sandboxJsonObjectBuild);
                            break;
                        case 1001:
                            StartFacialRecognitionVerifyApiHandler.this.callbackNoPermission(sandboxJsonObjectBuild);
                            break;
                        case 1100:
                            StartFacialRecognitionVerifyApiHandler.this.callbackNoMoney(sandboxJsonObjectBuild);
                            break;
                        case 1200:
                            StartFacialRecognitionVerifyApiHandler.this.callbackServiceError(sandboxJsonObjectBuild);
                            break;
                        case 2001:
                            StartFacialRecognitionVerifyApiHandler.this.callbackParamsError(sandboxJsonObjectBuild);
                            break;
                        case 2100:
                            StartFacialRecognitionVerifyApiHandler.this.callbackNetworkError(sandboxJsonObjectBuild);
                            break;
                        case 2200:
                            StartFacialRecognitionVerifyApiHandler.this.callbackUserDenyVerify(sandboxJsonObjectBuild);
                            break;
                        case 2201:
                            StartFacialRecognitionVerifyApiHandler.this.callbackUserDenyCamera(sandboxJsonObjectBuild);
                            break;
                        case 2203:
                            StartFacialRecognitionVerifyApiHandler.this.callbackCancelLogin(sandboxJsonObjectBuild);
                            break;
                        case 3001:
                            StartFacialRecognitionVerifyApiHandler.this.callbackActionError(sandboxJsonObjectBuild);
                            break;
                        case 3100:
                            StartFacialRecognitionVerifyApiHandler.this.callbackInfoError(sandboxJsonObjectBuild);
                            break;
                        case 3200:
                            StartFacialRecognitionVerifyApiHandler.this.callbackCancelWithErrorCode(sandboxJsonObjectBuild);
                            break;
                        case 3999:
                            StartFacialRecognitionVerifyApiHandler.this.callbackRecognitionFailed(sandboxJsonObjectBuild);
                            break;
                        case 4001:
                            StartFacialRecognitionVerifyApiHandler.this.callbackFeatureNotSupported(sandboxJsonObjectBuild);
                            break;
                        default:
                            StartFacialRecognitionVerifyApiHandler.this.callbackUnknownError("startFacialRecognitionVerify");
                            break;
                    }
                }
            });
            return;
        }
        AbsStartFacialRecognitionVerifyApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsStartFacialRecognitionVerifyApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.errCode(2001);
        callbackParamsError(callbackParamBuilderCreate.build());
    }
}
