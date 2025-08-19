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
public abstract class AbsCreateDownloadTaskApiHandler extends AbsGameSyncApiHandler {
    public abstract ApiCallbackData handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder downloadTaskId(Integer num) {
            this.params.put("downloadTaskId", num);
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
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("url not in domain list, url == %s", str), 21100, 1, "D").build();
    }

    public final ApiCallbackData buildInvalidUrl(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("url is invalid, url == %s", str), 21100, 99, "D").build();
    }

    public final ApiCallbackData buildNoDirectory(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, \"%s\"", str), 21100, 2, "D").build();
    }

    public final ApiCallbackData buildPermissionDenied(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("file path permission denied, open \"%s\"", str), 21104, 3, "D").build();
    }

    public AbsCreateDownloadTaskApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final ApiCallbackData buildInvalidProtocol(String str, String str2) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("url use invalid protocol, url == %s, url support protocol is %s", str, str2), 21100, 7, "D").build();
    }

    public final class ParamParser {
        public final Boolean appendHostCookie;
        public ApiCallbackData errorCallbackData;
        public final String filePath;
        public final JSONObject header;
        public final Long timeout;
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
            Object param2 = apiInvokeInfo.getParam("header", JSONObject.class);
            if (param2 instanceof JSONObject) {
                this.header = (JSONObject) param2;
            } else {
                this.header = null;
            }
            Object param3 = apiInvokeInfo.getParam("filePath", String.class);
            if (param3 instanceof String) {
                this.filePath = (String) param3;
            } else {
                this.filePath = null;
            }
            Object param4 = apiInvokeInfo.getParam("useCloud", Boolean.class);
            if (param4 instanceof Boolean) {
                this.useCloud = (Boolean) param4;
            } else {
                this.useCloud = Boolean.FALSE;
            }
            Object param5 = apiInvokeInfo.getParam("appendHostCookie", Boolean.class);
            if (param5 instanceof Boolean) {
                this.appendHostCookie = (Boolean) param5;
            } else {
                this.appendHostCookie = Boolean.TRUE;
            }
            Object param6 = apiInvokeInfo.getParam("timeout", Long.class);
            if (param6 instanceof Long) {
                this.timeout = (Long) param6;
            } else {
                this.timeout = 0L;
            }
            Object param7 = apiInvokeInfo.getParam("useDouyinCloud", Boolean.class);
            if (param7 instanceof Boolean) {
                this.useDouyinCloud = (Boolean) param7;
            } else {
                this.useDouyinCloud = Boolean.FALSE;
            }
        }
    }
}
