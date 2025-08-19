package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes4.dex */
public abstract class AbsOperateGameLiveApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder isLiving(Boolean bool) {
            this.params.put("isLiving", bool);
            return this;
        }
    }

    public final void callbackFeatureBanned() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "The feature is not available now", 10200, 81, "F").build());
    }

    public final void callbackInvalidParam() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "invalid param", 20001, 99, "D").build());
    }

    public final void callbackInvalidScene() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "The feature is not available in current scene", 21102, 75, "F").build());
    }

    public final void callbackIsShowing() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "live panel is showing", 21101, 1, "D").build());
    }

    public final void callbackNonManual() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "not trigger by gesture", 21102).build());
    }

    public final void callbackServerError() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "service error", 10103, 3, "F").build());
    }

    public final void callbackUnsuitableUserConditions() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "unsuitable user conditions", 21103, 2, "F").build());
    }

    public final void callbackUnsupported() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "current app not support this feature", 21101).build());
    }

    public final void callbackDenied(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("user refused to %s live", str), 21104).build());
    }

    public final void callbackUseless(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("live is already %s now", str), 21103).build());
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

    public AbsOperateGameLiveApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final void callbackFailed(String str, String str2) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s live failed(code:%s)", str, str2), 21105).build());
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final String type;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("type", String.class);
            if (param instanceof String) {
                this.type = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "type");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "type", "String");
                }
                this.type = null;
            }
            String str = this.type;
            if (str != null && !"start".equals(str) && !"stop".equals(this.type) && !"query".equals(this.type)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "type");
            }
        }
    }
}
