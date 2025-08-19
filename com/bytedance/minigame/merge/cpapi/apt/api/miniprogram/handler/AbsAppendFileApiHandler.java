package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* loaded from: classes43.dex */
public abstract class AbsAppendFileApiHandler extends AbsTwinApiHandler {
    public BdpAppContext mContext;

    public abstract ApiCallbackData handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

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

    public AbsAppendFileApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }

    public final ApiCallbackData buildNoSuchFile(String str, String str2) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, %s%s", str, str2), 21102, 2, "D").build();
    }

    public final ApiCallbackData buildWritePermissionDenied(String str, String str2) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s%s", str, str2), 21101, 1, "D").build();
    }

    public final ApiCallbackData buildInvalidPathType(String str, String str2) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("operation not permitted, %s%s", str, str2), 21104, 3, "D").build();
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
            if (str != null && str.equals("")) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "filePath");
            }
            Object param2 = apiInvokeInfo.getParam("encoding", String.class);
            if (param2 instanceof String) {
                this.encoding = (String) param2;
            } else {
                this.encoding = "utf-8";
            }
            String str2 = this.encoding;
            if (str2 != null && !str2.equals("ascii") && !this.encoding.equals("base64") && !this.encoding.equals("binary") && !this.encoding.equals("hex") && !this.encoding.equals("ucs2") && !this.encoding.equals("ucs-2") && !this.encoding.equals("utf16le") && !this.encoding.equals("utf-16le") && !this.encoding.equals("utf-8") && !this.encoding.equals("utf8") && !this.encoding.equals("latin1")) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "encoding");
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
