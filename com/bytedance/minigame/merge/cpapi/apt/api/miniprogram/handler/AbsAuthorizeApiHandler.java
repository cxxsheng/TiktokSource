package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AbsAuthorizeApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder data(JSONObject jSONObject) {
            this.params.put("data", jSONObject);
            return this;
        }
    }

    public final void callbackBatchedAuthFail() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "mutable scope fail", 21105, 1, "U").build());
    }

    public final void callbackBatchedAuthPermissionDenied() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "batched auth permission deny", 21103, 2, "D").build());
    }

    public final void callbackInvalidScope() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "invalid scope", 21101, 99, "D").build());
    }

    public final void callbackNotLogin() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "not login", 21106, 96, "D").build());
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

    public final void callbackContainIndependentPermission(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s not support batched auth", str), 21104, 3, "D").build());
    }

    public final void callbackSingleAuthDenied(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", str), 21102, 90, "U").build());
    }

    public AbsAuthorizeApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final String scope;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("scope", String.class);
            if (param instanceof String) {
                this.scope = (String) param;
                return;
            }
            if (param == null) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "scope");
            } else {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "scope", "String");
            }
            this.scope = null;
        }
    }
}
