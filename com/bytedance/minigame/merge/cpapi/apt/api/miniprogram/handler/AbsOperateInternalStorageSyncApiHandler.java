package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public abstract class AbsOperateInternalStorageSyncApiHandler extends AbsGameSyncApiHandler {
    public abstract ApiCallbackData handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder currentSize(Long l) {
            this.params.put("currentSize", l);
            return this;
        }

        public CallbackParamBuilder data(String str) {
            this.params.put("data", str);
            return this;
        }

        public CallbackParamBuilder dataType(String str) {
            this.params.put("dataType", str);
            return this;
        }

        public CallbackParamBuilder keys(JSONArray jSONArray) {
            this.params.put("keys", jSONArray);
            return this;
        }

        public CallbackParamBuilder limitSize(Long l) {
            this.params.put("limitSize", l);
            return this;
        }
    }

    public final ApiCallbackData buildClearFail() {
        return ApiCallbackData.Builder.createFail(getApiName(), "clear storage fail", 21106).build();
    }

    public final ApiCallbackData buildSetStorageFail() {
        return ApiCallbackData.Builder.createFail(getApiName(), "set storage fail", 21105).build();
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

    public final ApiCallbackData buildExceedItemLimit(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("exceed internal storage item max size %sMB", str), 21103).build();
    }

    public final ApiCallbackData buildExceedWholeLimit(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("exceed internal storage max size %sMb", str), 21104).build();
    }

    public final ApiCallbackData buildRemoveFail(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("remove storage fail,key == %s", str), 21102).build();
    }

    public AbsOperateInternalStorageSyncApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final ApiCallbackData buildDataNotFound(String str, SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), String.format("data not found, key == %s", str), 21101);
        builderCreateFail.responseData(sandboxJsonObject);
        return builderCreateFail.build();
    }

    public final class ParamParser {
        public final String data;
        public final String dataType;
        public ApiCallbackData errorCallbackData;
        public final String key;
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
            if (str != null && !FetchV3Method.METHOD_GET.equals(str) && !"set".equals(this.type) && !"clear".equals(this.type) && !"remove".equals(this.type) && !"getInfo".equals(this.type)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "type");
            }
            Object param2 = apiInvokeInfo.getParam("key", String.class);
            if (param2 instanceof String) {
                this.key = (String) param2;
            } else {
                this.key = null;
            }
            Object param3 = apiInvokeInfo.getParam("data", String.class);
            if (param3 instanceof String) {
                this.data = (String) param3;
            } else {
                this.data = null;
            }
            Object param4 = apiInvokeInfo.getParam("dataType", String.class);
            if (param4 instanceof String) {
                this.dataType = (String) param4;
            } else {
                this.dataType = null;
            }
        }
    }
}
