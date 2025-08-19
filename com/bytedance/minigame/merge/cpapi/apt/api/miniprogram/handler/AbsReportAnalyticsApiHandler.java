package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AbsReportAnalyticsApiHandler extends AbsGameSyncApiHandler {
    public abstract ApiCallbackData handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        ParamParser paramParser = new ParamParser(apiInvokeInfo);
        ApiCallbackData apiCallbackData = paramParser.errorCallbackData;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        return handleApi(paramParser, apiInvokeInfo);
    }

    public AbsReportAnalyticsApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public Integer appId;
        public String appName;
        public String appVersion;
        public ApiCallbackData errorCallbackData;
        public final String event;
        public final Integer type;
        public final JSONObject value;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("event", String.class);
            if (param instanceof String) {
                this.event = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "event");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "event", "String");
                }
                this.event = null;
            }
            Object param2 = apiInvokeInfo.getParam("value", JSONObject.class);
            if (param2 instanceof JSONObject) {
                this.value = (JSONObject) param2;
            } else {
                if (param2 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "value");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "value", "JSONObject");
                }
                this.value = null;
            }
            Object param3 = apiInvokeInfo.getParam("type", Integer.class);
            if (param3 instanceof Integer) {
                this.type = (Integer) param3;
            } else {
                this.type = 0;
            }
            Integer num = this.type;
            if (num != null && !num.equals(0) && !this.type.equals(1)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "type");
            }
            Object param4 = apiInvokeInfo.getParam("aid", Integer.class);
            if (param4 instanceof Integer) {
                this.appId = (Integer) param4;
            }
            Object param5 = apiInvokeInfo.getParam("appName", String.class);
            if (param5 instanceof String) {
                this.appName = (String) param5;
            }
            Object param6 = apiInvokeInfo.getParam("appVersion", String.class);
            if (param6 instanceof String) {
                this.appVersion = (String) param6;
            }
        }
    }
}
