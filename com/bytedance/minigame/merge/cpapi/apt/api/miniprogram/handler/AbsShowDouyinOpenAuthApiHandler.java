package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AbsShowDouyinOpenAuthApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder grantPermissions(JSONArray jSONArray) {
            this.params.put("grantPermissions", jSONArray);
            return this;
        }

        public CallbackParamBuilder ticket(String str) {
            this.params.put("ticket", str);
            return this;
        }
    }

    public final void callbackNoUsageScope() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "no usage scope", 21104, 5, "D").build());
    }

    public final void callbackScopesIsEmpty() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "scopes is empty", 20000, 99, "D").build());
    }

    public final void callbackLoginFail(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("login fail %s", str), 21100, 1, "F").build());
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

    public final void callbackRequestAuthCodeFail(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("request auth code fail %s", str), 21103, 4, "F").build());
    }

    public final void callbackRequestAuthScopeInfoFail(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("request auth scope info fail %s", str), 21102, 3, "F").build());
    }

    public final void callbackRequestAuthTicketFail(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("request auth ticket fail %s", str), 21101, 2, "F").build());
    }

    public AbsShowDouyinOpenAuthApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final JSONObject scopes;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("scopes", JSONObject.class);
            if (param instanceof JSONObject) {
                this.scopes = (JSONObject) param;
                return;
            }
            if (param == null) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "scopes");
            } else {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "scopes", "JSONObject");
            }
            this.scopes = null;
        }
    }
}
