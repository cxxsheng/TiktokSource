package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes47.dex */
public abstract class AbsStartFacialRecognitionVerifyApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder errCode(Number number) {
            this.params.put("errCode", number);
            return this;
        }

        public CallbackParamBuilder verifyResult(String str) {
            this.params.put("verifyResult", str);
            return this;
        }
    }

    public final void callbackActionError(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "user action error", 21105);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackCancelLogin(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "user cancel login", 21104);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackFeatureNotSupported(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "feature is not supported in app", 10301);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackInfoError(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "user name or id card error", 21106);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackNetworkError(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "network error", 21103);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackNoMoney(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "run out of credit", 21101);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackNoPermission(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "no permission", 10101);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackParamsError(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "invalid params", 20000);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackRecognitionFailed(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "facial recognition failed", 21107);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackServiceError(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "service error", 21102);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackSysDenyCamera(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "system denied camera permission", 10208);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackUserDenyCamera(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "user denied camera permission", 10208);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackUserDenyVerify(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "user deny", 10200);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        ParamParser paramParser = new ParamParser(apiInvokeInfo);
        ApiCallbackData apiCallbackData = paramParser.errorCallbackData;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            handleApi(paramParser, apiInvokeInfo);
        }
    }

    public AbsStartFacialRecognitionVerifyApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final String idCardNumber;
        public final String name;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("name", String.class);
            if (param instanceof String) {
                this.name = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "name");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "name", "String");
                }
                this.name = null;
            }
            Object param2 = apiInvokeInfo.getParam("idCardNumber", String.class);
            if (param2 instanceof String) {
                this.idCardNumber = (String) param2;
                return;
            }
            if (param2 == null) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "idCardNumber");
            } else {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "idCardNumber", "String");
            }
            this.idCardNumber = null;
        }
    }
}
