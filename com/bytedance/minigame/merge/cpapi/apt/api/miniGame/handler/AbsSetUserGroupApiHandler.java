package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes47.dex */
public abstract class AbsSetUserGroupApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackNullResult() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "requestResult is null", 21102, 1, "F").build());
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

    public AbsSetUserGroupApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final String groupId;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("groupId", String.class);
            if (param instanceof String) {
                this.groupId = (String) param;
            } else {
                this.groupId = null;
            }
        }
    }

    public final void callbackServerError(String str, String str2) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s errorCode = %s", str, str2), 21103, 2, "F").build());
    }

    public final void callbackParamError(String str, String str2, String str3) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("session = %s aId = %s appId = %s", str, str2, str3), 21101, 99, "D").build());
    }
}
