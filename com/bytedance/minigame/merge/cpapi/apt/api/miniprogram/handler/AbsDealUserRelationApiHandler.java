package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes47.dex */
public abstract class AbsDealUserRelationApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackInvalidAction() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "action is invalid", 20000).build());
    }

    public final void callbackInvalidUserId() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "userId is invalid", 20000).build());
    }

    public final void callbackResultFail() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "result fail", 21100).build());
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

    public AbsDealUserRelationApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final String action;
        public ApiCallbackData errorCallbackData;
        public final String userId;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("action", String.class);
            if (param instanceof String) {
                this.action = (String) param;
            } else {
                this.action = null;
            }
            Object param2 = apiInvokeInfo.getParam("userId", String.class);
            if (param2 instanceof String) {
                this.userId = (String) param2;
            } else {
                this.userId = null;
            }
        }
    }
}
