package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes43.dex */
public abstract class AbsUnzipApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackOverSize() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "user dir saved file size limit exceeded", 21104, 4, "D").build());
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

    public AbsUnzipApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final void callbackInvalidPathType(String str, String str2) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", str, str2), 21102, 3, "D").build());
    }

    public final void callbackPermissionDenied(String str, String str2) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", str, str2), 21101, 1, "D").build());
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final String targetPath;
        public final String zipFilePath;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("zipFilePath", String.class);
            if (param instanceof String) {
                this.zipFilePath = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "zipFilePath");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "zipFilePath", "String");
                }
                this.zipFilePath = null;
            }
            String str = this.zipFilePath;
            if (str != null && "".equals(str)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "zipFilePath");
            }
            Object param2 = apiInvokeInfo.getParam("targetPath", String.class);
            if (param2 instanceof String) {
                this.targetPath = (String) param2;
            } else {
                if (param2 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "targetPath");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "targetPath", "String");
                }
                this.targetPath = null;
            }
            String str2 = this.targetPath;
            if (str2 != null && "".equals(str2)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "targetPath");
            }
        }
    }

    public final void callbackNoSuchFile(String str, String str2, String str3) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s %s ->%s", str, str2, str3), 21103, 2, "D").build());
    }
}
