package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes4.dex */
public abstract class AbsLaunchAppApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackAppNeedUpdate() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "need update", 21300).build());
    }

    public final void callbackConfigError() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "app json config error", 21101).build());
    }

    public final void callbackInvalidScene() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "invalid scene", 21102).build());
    }

    public final void callbackLaunchFail() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "launch error", 21103).build());
    }

    public final void callbackPermissionDeny() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "have no permission", 21100).build());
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

    public AbsLaunchAppApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final String appParameter;
        public ApiCallbackData errorCallbackData;
        public final Boolean getApp;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("appParameter", String.class);
            if (param instanceof String) {
                this.appParameter = (String) param;
            } else {
                this.appParameter = null;
            }
            Object param2 = apiInvokeInfo.getParam("getApp", Boolean.class);
            if (param2 instanceof Boolean) {
                this.getApp = (Boolean) param2;
            } else {
                this.getApp = Boolean.FALSE;
            }
        }
    }
}
