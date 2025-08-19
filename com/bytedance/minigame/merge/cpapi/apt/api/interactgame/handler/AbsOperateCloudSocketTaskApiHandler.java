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
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class AbsOperateCloudSocketTaskApiHandler extends AbsAsyncApiHandler {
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

        public CallbackParamBuilder extensionResult(JSONObject jSONObject) {
            this.params.put("extensionResult", jSONObject);
            return this;
        }
    }

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackParamsValid() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "params data is required", 20000, 99, "D").build());
    }

    public final void callbackSocketNotExist() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "socket does not exist", 21102, 3, "D").build());
    }

    public final void callbackSocketNotOpen() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "socket is not open", 21103, 4, "D").build());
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

    public AbsOperateCloudSocketTaskApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }

    public final void callbackNetworkError(String str, String str2) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("network error:%s, code=%s", str, str2), 21100, 1, "U").build());
    }

    public final void callbackRequestFail(String str, String str2) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("request fail:%s, code=%s", str, str2), 21101, 2, "F").build());
    }

    public final class ParamParser {
        public final JSONArray __nativeBuffers__;
        public final Integer code;
        public final String data;
        public final String envID;
        public ApiCallbackData errorCallbackData;
        public final JSONObject extensionInfo;
        public final String operationType;
        public final String path;
        public final String reason;
        public final String serviceID;
        public final Integer socketTaskId;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("socketTaskId", Integer.class);
            if (param instanceof Integer) {
                this.socketTaskId = (Integer) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "socketTaskId");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "socketTaskId", "Integer");
                }
                this.socketTaskId = null;
            }
            Object param2 = apiInvokeInfo.getParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, String.class);
            if (param2 instanceof String) {
                this.path = (String) param2;
            } else {
                if (param2 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "String");
                }
                this.path = null;
            }
            Object param3 = apiInvokeInfo.getParam("envID", String.class);
            if (param3 instanceof String) {
                this.envID = (String) param3;
            } else {
                if (param3 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "envID");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "envID", "String");
                }
                this.envID = null;
            }
            Object param4 = apiInvokeInfo.getParam("serviceID", String.class);
            if (param4 instanceof String) {
                this.serviceID = (String) param4;
            } else {
                if (param4 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "serviceID");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "serviceID", "String");
                }
                this.serviceID = null;
            }
            Object param5 = apiInvokeInfo.getParam("operationType", String.class);
            if (param5 instanceof String) {
                this.operationType = (String) param5;
            } else {
                if (param5 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "operationType");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "operationType", "String");
                }
                this.operationType = null;
            }
            String str = this.operationType;
            if (str != null && !str.equals("send") && !this.operationType.equals("close") && !this.operationType.equals("join_group") && !this.operationType.equals("exit_group")) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "operationType");
            }
            Object param6 = apiInvokeInfo.getParam("data", String.class);
            if (param6 instanceof String) {
                this.data = (String) param6;
            } else {
                this.data = null;
            }
            Object param7 = apiInvokeInfo.getParam("__nativeBuffers__", JSONArray.class);
            if (param7 instanceof JSONArray) {
                this.__nativeBuffers__ = (JSONArray) param7;
            } else {
                this.__nativeBuffers__ = null;
            }
            Object param8 = apiInvokeInfo.getParam("code", Integer.class);
            if (param8 instanceof Integer) {
                this.code = (Integer) param8;
            } else {
                this.code = 1000;
            }
            Object param9 = apiInvokeInfo.getParam(MiPushCommandMessage.KEY_REASON, String.class);
            if (param9 instanceof String) {
                this.reason = (String) param9;
            } else {
                this.reason = "normal close";
            }
            Object param10 = apiInvokeInfo.getParam("extensionInfo", JSONObject.class);
            if (param10 instanceof JSONObject) {
                this.extensionInfo = (JSONObject) param10;
            } else {
                this.extensionInfo = null;
            }
        }
    }
}
