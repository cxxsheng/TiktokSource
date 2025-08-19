package com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AbsGetAppbrandSettingsSyncApiHandler extends AbsSyncApiHandler {
    public abstract ApiCallbackData handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder data(Object obj) {
            this.params.put("data", obj);
            return this;
        }
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        ParamParser paramParser = new ParamParser(apiInvokeInfo);
        ApiCallbackData apiCallbackData = paramParser.errorCallbackData;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        return handleApi(paramParser, apiInvokeInfo);
    }

    public final ApiCallbackData buildNoTargetFieldSettingData(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("no settings data in %s", str), 21101, 2, "F").build();
    }

    public AbsGetAppbrandSettingsSyncApiHandler(IApiRuntimeBase iApiRuntimeBase, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntimeBase, apiInfoEntity);
    }

    public final ApiCallbackData buildInvalidSettingsParams(String str, String str2) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("invalid param %s %s", str, str2), 21100, 1, "F").build();
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final JSONObject fields;
        public final String from;
        public final JSONArray names;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("names", JSONArray.class);
            if (param instanceof JSONArray) {
                this.names = (JSONArray) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "names");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "names", "JSONArray");
                }
                this.names = null;
            }
            Object param2 = apiInvokeInfo.getParam("fields", JSONObject.class);
            if (param2 instanceof JSONObject) {
                this.fields = (JSONObject) param2;
            } else {
                this.fields = null;
            }
            Object param3 = apiInvokeInfo.getParam("from", String.class);
            if (param3 instanceof String) {
                this.from = (String) param3;
            } else {
                this.from = "sdk";
            }
            String str = this.from;
            if (str != null && !str.equals("sdk") && !this.from.equals("host")) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "from");
            }
        }
    }
}
