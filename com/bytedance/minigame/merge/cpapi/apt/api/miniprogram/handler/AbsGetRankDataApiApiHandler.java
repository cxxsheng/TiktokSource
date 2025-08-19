package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes43.dex */
public abstract class AbsGetRankDataApiApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackInternalError() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "internal error", 21103, 2, "F").build());
    }

    public final void callbackUserNotLogin() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "user not login", 21101, 96, "D").build());
    }

    public final void callbackRequestDataFail(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), str, 21102, 1, "F").build());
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

    public AbsGetRankDataApiApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public Integer dataType;
        public ApiCallbackData errorCallbackData;
        public Integer pageNum;
        public Integer pageSize;
        public String rankType;
        public String relationType;
        public String zoneId;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            Object param = apiInvokeInfo.getParam("pageNum", Integer.class);
            if (param instanceof Integer) {
                this.pageNum = (Integer) param;
            } else if (param == null) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(AbsGetRankDataApiApiHandler.this.getApiName(), "pageNum");
            } else {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(AbsGetRankDataApiApiHandler.this.getApiName(), "pageNum", "Integer");
            }
            Object param2 = apiInvokeInfo.getParam("pageSize", Integer.class);
            if (param2 instanceof Integer) {
                this.pageSize = (Integer) param2;
            } else if (param2 == null) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(AbsGetRankDataApiApiHandler.this.getApiName(), "pageSize");
            } else {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(AbsGetRankDataApiApiHandler.this.getApiName(), "pageSize", "Integer");
            }
            Object param3 = apiInvokeInfo.getParam("dataType", Integer.class);
            if (param3 instanceof Integer) {
                this.dataType = (Integer) param3;
            } else if (param3 == null) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(AbsGetRankDataApiApiHandler.this.getApiName(), "dataType");
            } else {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(AbsGetRankDataApiApiHandler.this.getApiName(), "dataType", "Integer");
            }
            Object param4 = apiInvokeInfo.getParam("rankType", String.class);
            if (param4 instanceof String) {
                this.rankType = (String) param4;
            } else if (param4 == null) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(AbsGetRankDataApiApiHandler.this.getApiName(), "rankType");
            } else {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(AbsGetRankDataApiApiHandler.this.getApiName(), "rankType", "String");
            }
            Object param5 = apiInvokeInfo.getParam("relationType", String.class);
            if (param5 instanceof String) {
                this.relationType = (String) param5;
            } else if (param5 == null) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(AbsGetRankDataApiApiHandler.this.getApiName(), "relationType");
            } else {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(AbsGetRankDataApiApiHandler.this.getApiName(), "relationType", "String");
            }
            Object param6 = apiInvokeInfo.getParam("zoneId", String.class);
            if (param6 instanceof String) {
                this.zoneId = (String) param6;
            } else {
                if (param6 == null) {
                    return;
                }
                this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(AbsGetRankDataApiApiHandler.this.getApiName(), "zoneId", "String");
            }
        }
    }
}
