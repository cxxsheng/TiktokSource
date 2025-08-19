package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class AbsCreateSocketTaskApiHandler extends AbsGameSyncApiHandler {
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

        public CallbackParamBuilder socketType(String str) {
            this.params.put("socketType", str);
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

    public final ApiCallbackData buildInvalidDomain(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("url is not valid domain, url == %s", str), 21100, 1, "D").build();
    }

    public final ApiCallbackData buildInvalidUrl(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("url is invalid, url == %s", str), 21100, 99, "D").build();
    }

    public AbsCreateSocketTaskApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final ApiCallbackData buildInvalidProtocol(String str, String str2) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("url use invalid protocol, url == %s. url support protocol is %s", str, str2), 21100, 7, "D").build();
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final JSONObject header;
        public final JSONArray protocols;
        public final String socketType;
        public final String url;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("url", String.class);
            if (param instanceof String) {
                this.url = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "url");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "url", "String");
                }
                this.url = null;
            }
            String str = this.url;
            if (str != null && "".equals(str)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "url");
            }
            Object param2 = apiInvokeInfo.getParam("header", JSONObject.class);
            if (param2 instanceof JSONObject) {
                this.header = (JSONObject) param2;
            } else {
                this.header = null;
            }
            Object param3 = apiInvokeInfo.getParam("protocols", JSONArray.class);
            if (param3 instanceof JSONArray) {
                this.protocols = (JSONArray) param3;
            } else {
                this.protocols = null;
            }
            Object param4 = apiInvokeInfo.getParam("socketType", String.class);
            if (param4 instanceof String) {
                this.socketType = (String) param4;
            } else {
                this.socketType = "tradition";
            }
            String str2 = this.socketType;
            if (str2 != null && !"tradition".equals(str2) && !"ttnet".equals(this.socketType)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "socketType");
            }
        }
    }
}
