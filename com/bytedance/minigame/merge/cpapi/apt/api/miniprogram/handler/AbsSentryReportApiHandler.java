package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class AbsSentryReportApiHandler extends AbsGameAsyncApiHandler {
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

    public AbsSentryReportApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final JSONObject data;
        public ApiCallbackData errorCallbackData;
        public final String header;
        public final String method;
        public final String url;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("url", String.class);
            if (param instanceof String) {
                this.url = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "url");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "url", "String");
                }
                this.url = null;
            }
            Object param2 = apiInvokeInfo.getParam("method", String.class);
            if (param2 instanceof String) {
                this.method = (String) param2;
            } else {
                this.method = "GET";
            }
            String str = this.method;
            if (str != null && !"OPTIONS".equals(str) && !"GET".equals(this.method) && !"HEAD".equals(this.method) && !"POST".equals(this.method) && !"PUT".equals(this.method) && !"DELETE".equals(this.method) && !"TRACE".equals(this.method) && !"CONNECT".equals(this.method)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "method");
            }
            Object param3 = apiInvokeInfo.getParam("data", JSONObject.class);
            if (param3 instanceof JSONObject) {
                this.data = (JSONObject) param3;
            } else {
                this.data = null;
            }
            Object param4 = apiInvokeInfo.getParam("header", String.class);
            if (param4 instanceof String) {
                this.header = (String) param4;
            } else {
                this.header = null;
            }
        }
    }
}
