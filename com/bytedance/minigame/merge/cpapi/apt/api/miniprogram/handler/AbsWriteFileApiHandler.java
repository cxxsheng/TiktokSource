package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* loaded from: classes43.dex */
public abstract class AbsWriteFileApiHandler extends AbsGameTwinApiHandler {
    public abstract ApiCallbackData handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final ApiCallbackData buildOverSize() {
        return ApiCallbackData.Builder.createFail(getApiName(), "user dir saved file size limit exceeded", 21103, 4, "D").build();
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

    public final ApiCallbackData buildParamError(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("%s is invalid", str), 20000, 99, "D").build();
    }

    public AbsWriteFileApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final ApiCallbackData buildNoSuchFile(String str, String str2) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", str, str2), 21102, 2, "D").build();
    }

    public final ApiCallbackData buildWritePermissionDenied(String str, String str2) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", str, str2), 21101, 1, "D").build();
    }

    public final class ParamParser {
        public final JSONArray __nativeBuffers__;
        public final String data;
        public final String encoding;
        public ApiCallbackData errorCallbackData;
        public final String filePath;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("filePath", String.class);
            if (param instanceof String) {
                this.filePath = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "filePath");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "filePath", "String");
                }
                this.filePath = null;
            }
            String str = this.filePath;
            if (str != null && "".equals(str)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "filePath");
            }
            Object param2 = apiInvokeInfo.getParam("encoding", String.class);
            if (param2 instanceof String) {
                this.encoding = (String) param2;
            } else {
                this.encoding = "utf-8";
            }
            Object param3 = apiInvokeInfo.getParam("data", String.class);
            if (param3 instanceof String) {
                this.data = (String) param3;
            } else {
                this.data = null;
            }
            Object param4 = apiInvokeInfo.getParam("__nativeBuffers__", JSONArray.class);
            if (param4 instanceof JSONArray) {
                this.__nativeBuffers__ = (JSONArray) param4;
            } else {
                this.__nativeBuffers__ = null;
            }
        }
    }
}
