package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public abstract class AbsRequestSubscribeMessageApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackAuthCountOverflowed(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "request count out of limit", 21107);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackAuthDenied(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "auth deny", 21105);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackFrequencyControl(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "frequency control", 21111);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackInvalidParams(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "invalid params", 20000);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackLoginDenied(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "login deny", 21106);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackMainSwitchOff(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "main switch off", 21108);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackNetworkError(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "network error", 21103);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackServerError(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "service error", 21104);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackTemplateCountOverflowed(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "template counts out of max bounds", 20000);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackTemplateForbidden(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "forbidden", 21110);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackTemplateInvalid(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "template not exist or invalid", 21101);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackTemplateSwitchOff(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "templates switches all off", 21109);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackTemplateTypeMixed(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "template type not the same", 21102);
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    public final void callbackUserCancel(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "user cancel", 21112);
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

    public AbsRequestSubscribeMessageApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final JSONArray tmplIds;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("tmplIds", JSONArray.class);
            if (param instanceof JSONArray) {
                this.tmplIds = (JSONArray) param;
            } else {
                this.tmplIds = null;
            }
        }
    }
}
