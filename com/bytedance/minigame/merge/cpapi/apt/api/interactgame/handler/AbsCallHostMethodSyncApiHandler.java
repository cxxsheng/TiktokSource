package com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class AbsCallHostMethodSyncApiHandler extends AbsSyncApiHandler {
    public BdpAppContext mContext;

    public abstract ApiCallbackData handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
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

    public AbsCallHostMethodSyncApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }

    public final ApiCallbackData buildMethodError(String str, SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", str), 21100, 1, "F");
        builderCreateFail.responseData(sandboxJsonObject);
        return builderCreateFail.build();
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final JSONObject extra;
        public final String method;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("method", String.class);
            if (param instanceof String) {
                this.method = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "method");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "method", "String");
                }
                this.method = null;
            }
            Object param2 = apiInvokeInfo.getParam(MiPushMessage.KEY_EXTRA, JSONObject.class);
            if (param2 instanceof JSONObject) {
                this.extra = (JSONObject) param2;
            } else {
                this.extra = null;
            }
        }
    }
}
