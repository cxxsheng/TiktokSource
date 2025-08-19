package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes43.dex */
public abstract class AbsOpenDocumentApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackFormatNotSupport() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "Can't support this format.", 21103).build());
    }

    public final void callbackNoSuchFile(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory %s", str), 21101).build());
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

    public AbsOpenDocumentApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final void callbackNoFilePermission(String str, String str2) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s %s", str, str2), 21102).build());
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final String fileName;
        public final String filePath;
        public final String fileType;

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
            Object param2 = apiInvokeInfo.getParam("fileName", String.class);
            if (param2 instanceof String) {
                this.fileName = (String) param2;
            } else {
                this.fileName = null;
            }
            Object param3 = apiInvokeInfo.getParam("fileType", String.class);
            if (param3 instanceof String) {
                this.fileType = (String) param3;
            } else {
                this.fileType = "";
            }
            String str = this.fileType;
            if (str != null && !"".equals(str) && !"doc".equals(this.fileType) && !"docx".equals(this.fileType) && !"xls".equals(this.fileType) && !"xlsx".equals(this.fileType) && !"ppt".equals(this.fileType) && !"pptx".equals(this.fileType) && !"pdf".equals(this.fileType)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "fileType");
            }
        }
    }
}
