package com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes43.dex */
public abstract class AbsCloudDownloadFileApiHandler extends AbsAsyncApiHandler {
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

        public CallbackParamBuilder filePath(String str) {
            this.params.put("filePath", str);
            return this;
        }

        public CallbackParamBuilder tempFilePath(String str) {
            this.params.put("tempFilePath", str);
            return this;
        }
    }

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackRequestTimeout() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "request time out", 21101, 2, "D").build());
    }

    public final void callbackSaveLimitExceed() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "user dir saved file size limit exceeded", 21108, 9, "D").build());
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

    public final void callbackCloudPathNoExist(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("no file exist, cloudPath == \"%s\"", str), 21104, 5, "D").build());
    }

    public final void callbackCloudPathPermissionDenied(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("cloud path permission denied, read \"%s\"", str), 21103, 4, "D").build());
    }

    public final void callbackFileLimitExceed(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("file size exceeds %sMB", str), 21109, 10, "D").build());
    }

    public final void callbackFilePathPermissionDenied(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("file path permission denied, write \"%s\"", str), 21105, 6, "D").build());
    }

    public final void callbackNoParentDirectoryExist(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("no parent directory exist, filePath == \"%s\"", str), 21106, 7, "D").build());
    }

    public final void callbackOperationNotPermitted(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, filePath == \"%s\"", str), 21107, 8, "D").build());
    }

    public AbsCloudDownloadFileApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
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
        public final String cloudPath;
        public final Integer downloadTaskId;
        public final String envID;
        public ApiCallbackData errorCallbackData;
        public final String filePath;
        public final Long timeout;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("envID", String.class);
            if (param instanceof String) {
                this.envID = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "envID");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "envID", "String");
                }
                this.envID = null;
            }
            Object param2 = apiInvokeInfo.getParam("cloudPath", String.class);
            if (param2 instanceof String) {
                this.cloudPath = (String) param2;
            } else {
                if (param2 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "cloudPath");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "cloudPath", "String");
                }
                this.cloudPath = null;
            }
            String str = this.cloudPath;
            if (str != null && str.equals("")) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "cloudPath");
            }
            Object param3 = apiInvokeInfo.getParam("filePath", String.class);
            if (param3 instanceof String) {
                this.filePath = (String) param3;
            } else {
                this.filePath = null;
            }
            Object param4 = apiInvokeInfo.getParam("timeout", Long.class);
            if (param4 instanceof Long) {
                this.timeout = (Long) param4;
            } else {
                this.timeout = 60000L;
            }
            Object param5 = apiInvokeInfo.getParam("downloadTaskId", Integer.class);
            if (param5 instanceof Integer) {
                this.downloadTaskId = (Integer) param5;
            } else {
                this.downloadTaskId = null;
            }
        }
    }
}
