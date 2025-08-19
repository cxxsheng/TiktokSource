package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class AbsSendUmengEventV1ApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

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

    public AbsSendUmengEventV1ApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final JSONObject ext_json;
        public final Long ext_value;
        public final String label;
        public final String tag;
        public final Long value;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("tag", String.class);
            if (param instanceof String) {
                this.tag = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "tag");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "tag", "String");
                }
                this.tag = null;
            }
            Object param2 = apiInvokeInfo.getParam("label", String.class);
            if (param2 instanceof String) {
                this.label = (String) param2;
            } else {
                this.label = "";
            }
            Object param3 = apiInvokeInfo.getParam("value", Long.class);
            if (param3 instanceof Long) {
                this.value = (Long) param3;
            } else {
                this.value = 0L;
            }
            Object param4 = apiInvokeInfo.getParam("ext_value", Long.class);
            if (param4 instanceof Long) {
                this.ext_value = (Long) param4;
            } else {
                this.ext_value = 0L;
            }
            Object param5 = apiInvokeInfo.getParam("ext_json", JSONObject.class);
            if (param5 instanceof JSONObject) {
                this.ext_json = (JSONObject) param5;
            } else {
                this.ext_json = null;
            }
        }
    }
}
