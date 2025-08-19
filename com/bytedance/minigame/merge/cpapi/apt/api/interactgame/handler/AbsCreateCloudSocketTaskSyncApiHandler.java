package com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapphost.AppbrandHostConstants;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class AbsCreateCloudSocketTaskSyncApiHandler extends AbsSyncApiHandler {
    public BdpAppContext mContext;

    public abstract ApiCallbackData handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder socketTaskId(Integer num) {
            this.params.put("socketTaskId", num);
            return this;
        }
    }

    public BdpAppContext getContext() {
        return this.mContext;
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

    public AbsCreateCloudSocketTaskSyncApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }

    public final ApiCallbackData buildNetworkError(String str, String str2) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("network error:%s, code=%s", str, str2), 21100, 1, "U").build();
    }

    public final ApiCallbackData buildRequestFail(String str, String str2) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("request fail:%s, code=%s", str, str2), 21101, 2, "F").build();
    }

    public final class ParamParser {
        public final String envID;
        public ApiCallbackData errorCallbackData;
        public final JSONObject header;
        public final String path;
        public final String serviceID;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, String.class);
            if (param instanceof String) {
                this.path = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "String");
                }
                this.path = null;
            }
            Object param2 = apiInvokeInfo.getParam("envID", String.class);
            if (param2 instanceof String) {
                this.envID = (String) param2;
            } else {
                if (param2 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "envID");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "envID", "String");
                }
                this.envID = null;
            }
            Object param3 = apiInvokeInfo.getParam("serviceID", String.class);
            if (param3 instanceof String) {
                this.serviceID = (String) param3;
            } else {
                if (param3 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "serviceID");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "serviceID", "String");
                }
                this.serviceID = null;
            }
            Object param4 = apiInvokeInfo.getParam("header", JSONObject.class);
            if (param4 instanceof JSONObject) {
                this.header = (JSONObject) param4;
            } else {
                this.header = null;
            }
        }
    }
}
