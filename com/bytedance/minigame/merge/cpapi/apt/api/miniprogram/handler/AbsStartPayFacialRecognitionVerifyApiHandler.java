package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.scene.Scene;

/* loaded from: classes47.dex */
public abstract class AbsStartPayFacialRecognitionVerifyApiHandler extends AbsGameAsyncApiHandler {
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

    public final void callbackVerifyError(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "pay verify error", 21113);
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

    public AbsStartPayFacialRecognitionVerifyApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final Integer certAppId;
        public ApiCallbackData errorCallbackData;
        public final String payType;
        public final String scene;
        public final String ticket;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("cert_app_id", Integer.class);
            if (param instanceof Integer) {
                this.certAppId = (Integer) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "cert_app_id");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "cert_app_id", "Integer");
                }
                this.certAppId = 0;
            }
            Object param2 = apiInvokeInfo.getParam("ticket", String.class);
            boolean z = param2 instanceof String;
            if (z) {
                this.ticket = (String) param2;
            } else {
                if (param2 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "ticket");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "ticket", "String");
                }
                this.ticket = "";
            }
            Object param3 = apiInvokeInfo.getParam(Scene.SCENE_SERVICE, String.class);
            if (z) {
                this.scene = (String) param3;
            } else {
                if (param2 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, Scene.SCENE_SERVICE);
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, Scene.SCENE_SERVICE, "String");
                }
                this.scene = "";
            }
            Object param4 = apiInvokeInfo.getParam("pay_type", String.class);
            if (param4 instanceof String) {
                this.payType = (String) param4;
                return;
            }
            if (param4 == null) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "pay_type");
            } else {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "pay_type", "String");
            }
            this.payType = "";
        }
    }
}
