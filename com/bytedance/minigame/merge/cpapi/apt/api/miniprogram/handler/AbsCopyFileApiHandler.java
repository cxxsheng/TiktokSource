package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes43.dex */
public abstract class AbsCopyFileApiHandler extends AbsGameTwinApiHandler {
    public abstract ApiCallbackData handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final ApiCallbackData buildOverSizeLimit() {
        return ApiCallbackData.Builder.createFail(getApiName(), "user dir saved file size limit exceeded", 21104, 4, "D").build();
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

    public AbsCopyFileApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final ApiCallbackData buildInvalidPathType(String str, String str2) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", str, str2), 21102, 3, "D").build();
    }

    public final class ParamParser {
        public final String destPath;
        public ApiCallbackData errorCallbackData;
        public final String srcPath;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("srcPath", String.class);
            if (param instanceof String) {
                this.srcPath = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "srcPath");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "srcPath", "String");
                }
                this.srcPath = null;
            }
            String str = this.srcPath;
            if (str != null && "".equals(str)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "srcPath");
            }
            Object param2 = apiInvokeInfo.getParam("destPath", String.class);
            if (param2 instanceof String) {
                this.destPath = (String) param2;
            } else {
                if (param2 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "destPath");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "destPath", "String");
                }
                this.destPath = null;
            }
            String str2 = this.destPath;
            if (str2 != null && "".equals(str2)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "destPath");
            }
        }
    }

    public final ApiCallbackData buildNoSuchFile(String str, String str2, String str3) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s %s ->%s", str, str2, str3), 21103, 2, "D").build();
    }

    public final ApiCallbackData buildPermissionDenied(String str, String str2, String str3) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s %s ->%s", str, str2, str3), 21101, 1, "D").build();
    }
}
