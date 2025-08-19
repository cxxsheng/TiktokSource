package com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AbsSendAdLogApiHandler extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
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

    public AbsSendAdLogApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }

    public final class ParamParser {
        public final String creative_id;
        public ApiCallbackData errorCallbackData;
        public final JSONObject extParam;
        public final String group_id;
        public final Boolean has_ad_info;
        public final String label;
        public final String log_extra;
        public final String tag;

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
                if (param2 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "label");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "label", "String");
                }
                this.label = null;
            }
            Object param3 = apiInvokeInfo.getParam("has_ad_info", Boolean.class);
            if (param3 instanceof Boolean) {
                this.has_ad_info = (Boolean) param3;
            } else {
                this.has_ad_info = Boolean.FALSE;
            }
            Object param4 = apiInvokeInfo.getParam("creative_id", String.class);
            if (param4 instanceof String) {
                this.creative_id = (String) param4;
            } else {
                this.creative_id = null;
            }
            Object param5 = apiInvokeInfo.getParam("log_extra", String.class);
            if (param5 instanceof String) {
                this.log_extra = (String) param5;
            } else {
                this.log_extra = null;
            }
            Object param6 = apiInvokeInfo.getParam("group_id", String.class);
            if (param6 instanceof String) {
                this.group_id = (String) param6;
            } else {
                this.group_id = null;
            }
            Object param7 = apiInvokeInfo.getParam("extParam", JSONObject.class);
            if (param7 instanceof JSONObject) {
                this.extParam = (JSONObject) param7;
            } else {
                this.extParam = null;
            }
        }
    }
}
