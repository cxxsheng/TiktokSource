package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public abstract class AbsGetAppbrandSettingsSyncApiHandler extends AbsGameSyncApiHandler {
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

    public final ApiCallbackData buildClientNotFetchSetting() {
        return ApiCallbackData.Builder.createFail(getApiName(), "client not fetch setting", 21100).build();
    }

    public final ApiCallbackData buildNoTargetFieldSettingData() {
        return ApiCallbackData.Builder.createFail(getApiName(), "no target field setting data", 21101).build();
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

    public AbsGetAppbrandSettingsSyncApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final JSONArray fields;
        public final String priority;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("fields", JSONArray.class);
            if (param instanceof JSONArray) {
                this.fields = (JSONArray) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "fields");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "fields", "JSONArray");
                }
                this.fields = null;
            }
            Object param2 = apiInvokeInfo.getParam("priority", String.class);
            if (param2 instanceof String) {
                this.priority = (String) param2;
            } else {
                this.priority = "sdk";
            }
            String str = this.priority;
            if (str != null && !"sdk".equals(str) && !"host".equals(this.priority)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "priority");
            }
        }
    }
}
