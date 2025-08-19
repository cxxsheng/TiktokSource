package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes43.dex */
public abstract class AbsBase64ToTempFilePathApiHandler extends AbsGameTwinApiHandler {
    public abstract ApiCallbackData handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder tempFilePath(String str) {
            this.params.put("tempFilePath", str);
            return this;
        }
    }

    public final ApiCallbackData buildBase64Error() {
        return ApiCallbackData.Builder.createFail(getApiName(), "base64 data error", 21103, 3, "F").build();
    }

    public final ApiCallbackData buildDecodeFail() {
        return ApiCallbackData.Builder.createFail(getApiName(), "decode image fail", 21102, 2, "F").build();
    }

    public final ApiCallbackData buildSaveFileFail() {
        return ApiCallbackData.Builder.createFail(getApiName(), "save temp file fail", 21101, 1, "F").build();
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

    public AbsBase64ToTempFilePathApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final String base64Data;
        public ApiCallbackData errorCallbackData;
        public final String fileType;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("base64Data", String.class);
            if (param instanceof String) {
                this.base64Data = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "base64Data");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "base64Data", "String");
                }
                this.base64Data = null;
            }
            Object param2 = apiInvokeInfo.getParam("fileType", String.class);
            if (param2 instanceof String) {
                this.fileType = (String) param2;
            } else {
                this.fileType = "png";
            }
        }
    }
}
