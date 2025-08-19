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
public abstract class AbsCreateRequestTaskApiHandler extends AbsGameSyncApiHandler {
    public abstract ApiCallbackData handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder requestTaskId(Integer num) {
            this.params.put("requestTaskId", num);
            return this;
        }
    }

    public final ApiCallbackData buildRequestTaskAborted() {
        return ApiCallbackData.Builder.createFail(getApiName(), "abort", 21101, 22, "U").build();
    }

    public final ApiCallbackData buildRequestTaskDenied() {
        return ApiCallbackData.Builder.createFail(getApiName(), "invoke permission denied", 21102, 2, "D").build();
    }

    public final ApiCallbackData buildRequestTaskTimeout() {
        return ApiCallbackData.Builder.createFail(getApiName(), "request time out", 21103, 20, "D").build();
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
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("url not in domain list, url == %s", str), 21100, 1, "D").build();
    }

    public final ApiCallbackData buildInvalidUrl(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("url is invalid, url == %s", str), 21100, 99, "D").build();
    }

    public AbsCreateRequestTaskApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final ApiCallbackData buildInvalidProtocol(String str, String str2) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("url use invalid protocol, url == %s, url support protocol is %s", str, str2), 21100, 99, "D").build();
    }

    public final class ParamParser {
        public final JSONArray __nativeBuffers__;
        public final Boolean appendHostCookie;
        public final String data;
        public final Boolean enableCache;
        public ApiCallbackData errorCallbackData;
        public final JSONObject header;
        public final String method;
        public final String responseType;
        public final Boolean skipAddHostDomainCookie;
        public final Boolean skipAddHostLoginCookie;
        public final Long timeout;
        public final String url;
        public final Boolean useCloud;
        public final Boolean useDouyinCloud;
        public final Boolean usePrefetchCache;
        public Boolean useTTNetWithHostParams;
        public final Boolean withCommonParams;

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
            Object param2 = apiInvokeInfo.getParam("method", String.class);
            if (param2 instanceof String) {
                this.method = (String) param2;
            } else {
                this.method = "GET";
            }
            String str2 = this.method;
            if (str2 != null && !"OPTIONS".equals(str2) && !"GET".equals(this.method) && !"HEAD".equals(this.method) && !"POST".equals(this.method) && !"PUT".equals(this.method) && !"DELETE".equals(this.method) && !"TRACE".equals(this.method) && !"CONNECT".equals(this.method) && !"PATCH".equals(this.method)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "method");
            }
            Object param3 = apiInvokeInfo.getParam("data", String.class);
            if (param3 instanceof String) {
                this.data = (String) param3;
            } else {
                this.data = null;
            }
            Object param4 = apiInvokeInfo.getParam("header", JSONObject.class);
            if (param4 instanceof JSONObject) {
                this.header = (JSONObject) param4;
            } else {
                this.header = null;
            }
            Object param5 = apiInvokeInfo.getParam("responseType", String.class);
            if (param5 instanceof String) {
                this.responseType = (String) param5;
            } else {
                this.responseType = "text";
            }
            Object param6 = apiInvokeInfo.getParam("__nativeBuffers__", JSONArray.class);
            if (param6 instanceof JSONArray) {
                this.__nativeBuffers__ = (JSONArray) param6;
            } else {
                this.__nativeBuffers__ = null;
            }
            Object param7 = apiInvokeInfo.getParam("usePrefetchCache", Boolean.class);
            if (param7 instanceof Boolean) {
                this.usePrefetchCache = (Boolean) param7;
            } else {
                this.usePrefetchCache = Boolean.FALSE;
            }
            Object param8 = apiInvokeInfo.getParam("useCloud", Boolean.class);
            if (param8 instanceof Boolean) {
                this.useCloud = (Boolean) param8;
            } else {
                this.useCloud = Boolean.FALSE;
            }
            Object param9 = apiInvokeInfo.getParam("withCommonParams", Boolean.class);
            if (param9 instanceof Boolean) {
                this.withCommonParams = (Boolean) param9;
            } else {
                this.withCommonParams = Boolean.FALSE;
            }
            Object param10 = apiInvokeInfo.getParam("appendHostCookie", Boolean.class);
            if (param10 instanceof Boolean) {
                this.appendHostCookie = (Boolean) param10;
            } else {
                this.appendHostCookie = Boolean.TRUE;
            }
            Object param11 = apiInvokeInfo.getParam("useTTNetWithHostParams", Boolean.class);
            if (param11 instanceof Boolean) {
                this.useTTNetWithHostParams = (Boolean) param11;
            } else {
                this.useTTNetWithHostParams = Boolean.FALSE;
            }
            Object param12 = apiInvokeInfo.getParam("useTTNet", Boolean.class);
            if (param12 instanceof Boolean) {
                this.useTTNetWithHostParams = (Boolean) param12;
            }
            Object param13 = apiInvokeInfo.getParam("timeout", Long.class);
            if (param13 instanceof Long) {
                this.timeout = (Long) param13;
            } else {
                this.timeout = 0L;
            }
            Object param14 = apiInvokeInfo.getParam("enableCache", Boolean.class);
            if (param14 instanceof Boolean) {
                this.enableCache = (Boolean) param14;
            } else {
                this.enableCache = Boolean.FALSE;
            }
            Object param15 = apiInvokeInfo.getParam("useDouyinCloud", Boolean.class);
            if (param15 instanceof Boolean) {
                this.useDouyinCloud = (Boolean) param15;
            } else {
                this.useDouyinCloud = Boolean.FALSE;
            }
            Object param16 = apiInvokeInfo.getParam("skipAddHostDomainCookie", Boolean.class);
            if (param16 instanceof Boolean) {
                this.skipAddHostDomainCookie = (Boolean) param16;
            } else {
                this.skipAddHostDomainCookie = Boolean.FALSE;
            }
            Object param17 = apiInvokeInfo.getParam("skipAddHostLoginCookie", Boolean.class);
            if (param17 instanceof Boolean) {
                this.skipAddHostLoginCookie = (Boolean) param17;
            } else {
                this.skipAddHostLoginCookie = Boolean.FALSE;
            }
        }
    }
}
