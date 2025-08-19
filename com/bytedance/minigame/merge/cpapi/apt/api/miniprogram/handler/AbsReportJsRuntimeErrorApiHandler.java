package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes47.dex */
public abstract class AbsReportJsRuntimeErrorApiHandler extends AbsGameAsyncApiHandler {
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

    public AbsReportJsRuntimeErrorApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final String errorType;
        public final String extend;
        public final String message;
        public final Integer source;
        public final String stack;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("message", String.class);
            if (param instanceof String) {
                this.message = (String) param;
            } else {
                this.message = null;
            }
            Object param2 = apiInvokeInfo.getParam("stack", String.class);
            if (param2 instanceof String) {
                this.stack = (String) param2;
            } else {
                this.stack = null;
            }
            Object param3 = apiInvokeInfo.getParam("errorType", String.class);
            if (param3 instanceof String) {
                this.errorType = (String) param3;
            } else {
                this.errorType = null;
            }
            Object param4 = apiInvokeInfo.getParam("extend", String.class);
            if (param4 instanceof String) {
                this.extend = (String) param4;
            } else {
                this.extend = null;
            }
            Object param5 = apiInvokeInfo.getParam("source", Integer.class);
            if (param5 instanceof Integer) {
                this.source = (Integer) param5;
            } else {
                this.source = 0;
            }
            if (!this.source.equals(0) && !this.source.equals(1)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "source");
            }
        }
    }
}
