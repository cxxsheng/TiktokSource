package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class AbsCreateUploadTaskApiHandler extends AbsGameSyncApiHandler {
    public abstract ApiCallbackData handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder uploadTaskId(Integer num) {
            this.params.put("uploadTaskId", num);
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

    public final ApiCallbackData buildNoFileExist(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("no file exist, filePath == %s", str), 21102, 6, "D").build();
    }

    public final ApiCallbackData buildPermissionDenied(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, open \"%s\"", str), 21101, 5, "D").build();
    }

    public AbsCreateUploadTaskApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final ApiCallbackData buildInvalidProtocol(String str, String str2) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("url use invalid protocol, url == %s. url support protocol is %s", str, str2), 20000, 99, "D").build();
    }

    public final class ParamParser {
        public final Boolean appendHostCookie;
        public ApiCallbackData errorCallbackData;
        public final String filePath;
        public final JSONObject formData;
        public final JSONObject header;
        public final String method;
        public final String name;
        public final Long timeout;
        public final Long uploadVideoTimeout;
        public final String url;
        public final Boolean useCloud;
        public final Boolean useDouyinCloud;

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
            Object param2 = apiInvokeInfo.getParam("filePath", String.class);
            if (param2 instanceof String) {
                this.filePath = (String) param2;
            } else {
                if (param2 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "filePath");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "filePath", "String");
                }
                this.filePath = null;
            }
            String str2 = this.filePath;
            if (str2 != null && "".equals(str2)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "filePath");
            }
            Object param3 = apiInvokeInfo.getParam("name", String.class);
            if (param3 instanceof String) {
                this.name = (String) param3;
            } else {
                if (param3 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "name");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "name", "String");
                }
                this.name = null;
            }
            String str3 = this.name;
            if (str3 != null && "".equals(str3)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "name");
            }
            Object param4 = apiInvokeInfo.getParam("header", JSONObject.class);
            if (param4 instanceof JSONObject) {
                this.header = (JSONObject) param4;
            } else {
                this.header = null;
            }
            Object param5 = apiInvokeInfo.getParam("formData", JSONObject.class);
            if (param5 instanceof JSONObject) {
                this.formData = (JSONObject) param5;
            } else {
                this.formData = null;
            }
            Object param6 = apiInvokeInfo.getParam("useCloud", Boolean.class);
            if (param6 instanceof Boolean) {
                this.useCloud = (Boolean) param6;
            } else {
                this.useCloud = Boolean.FALSE;
            }
            Object param7 = apiInvokeInfo.getParam("useDouyinCloud", Boolean.class);
            if (param7 instanceof Boolean) {
                this.useDouyinCloud = (Boolean) param7;
            } else {
                this.useDouyinCloud = Boolean.FALSE;
            }
            Object param8 = apiInvokeInfo.getParam("method", String.class);
            if (param8 instanceof String) {
                this.method = (String) param8;
            } else {
                this.method = null;
            }
            Object param9 = apiInvokeInfo.getParam("appendHostCookie", Boolean.class);
            if (param9 instanceof Boolean) {
                this.appendHostCookie = (Boolean) param9;
            } else {
                this.appendHostCookie = Boolean.TRUE;
            }
            Object param10 = apiInvokeInfo.getParam("timeout", Long.class);
            if (param10 instanceof Long) {
                this.timeout = (Long) param10;
            } else {
                this.timeout = 0L;
            }
            Object param11 = apiInvokeInfo.getParam("uploadVideoTimeout", Long.class);
            if (param11 instanceof Long) {
                this.uploadVideoTimeout = (Long) param11;
            } else {
                this.uploadVideoTimeout = null;
            }
        }
    }
}
