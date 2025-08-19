package com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapphost.AppbrandHostConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class AbsCallContainerApiHandler extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder data(String str) {
            this.params.put("data", str);
            return this;
        }

        public CallbackParamBuilder header(JSONObject jSONObject) {
            this.params.put("header", jSONObject);
            return this;
        }

        public CallbackParamBuilder statusCode(Integer num) {
            this.params.put("statusCode", num);
            return this;
        }
    }

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackRequestTimeout() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "request time out", 21101, 2, "D").build());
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

    public AbsCallContainerApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }

    public final void callbackNetworkError(String str, String str2) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("network error:%s, code=%s", str, str2), 21100, 1, "U").build());
    }

    public final void callbackRequestFail(String str, String str2) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("request fail:%s, code=%s", str, str2), 21102, 3, "F").build());
    }

    public final class ParamParser {
        public final JSONArray __nativeBuffers__;
        public final String body;
        public final String envID;
        public ApiCallbackData errorCallbackData;
        public final JSONObject header;
        public final String method;
        public final String path;
        public final String serviceID;
        public final Long timeout;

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
            Object param5 = apiInvokeInfo.getParam("method", String.class);
            if (param5 instanceof String) {
                this.method = (String) param5;
            } else {
                this.method = "GET";
            }
            String str = this.method;
            if (str != null && !str.equals("OPTIONS") && !this.method.equals("GET") && !this.method.equals("POST") && !this.method.equals("PUT") && !this.method.equals("DELETE") && !this.method.equals("TRACE") && !this.method.equals("PATCH")) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "method");
            }
            Object param6 = apiInvokeInfo.getParam("body", String.class);
            if (param6 instanceof String) {
                this.body = (String) param6;
            } else {
                this.body = null;
            }
            Object param7 = apiInvokeInfo.getParam("timeout", Long.class);
            if (param7 instanceof Long) {
                this.timeout = (Long) param7;
            } else {
                this.timeout = 60000L;
            }
            Object param8 = apiInvokeInfo.getParam("__nativeBuffers__", JSONArray.class);
            if (param8 instanceof JSONArray) {
                this.__nativeBuffers__ = (JSONArray) param8;
            } else {
                this.__nativeBuffers__ = null;
            }
        }
    }
}
