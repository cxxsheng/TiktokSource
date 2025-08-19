package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes47.dex */
public abstract class AbsAwemeCheckGroupInfoApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackInternalError() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "internal error", 21003, 91, "F").build());
    }

    public final void callbackServiceError() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "service unavailable", 21002, 2, "F").build());
    }

    public final void callbackUserNotAuthorized() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "user not authorized to app", 21000, 1, "U").build());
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

    public AbsAwemeCheckGroupInfoApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final String openId;
        public final String sessionFrom;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("sessionFrom", String.class);
            if (param instanceof String) {
                this.sessionFrom = (String) param;
            } else {
                this.sessionFrom = "";
            }
            Object param2 = apiInvokeInfo.getParam("openid", String.class);
            if (param2 instanceof String) {
                this.openId = (String) param2;
            } else {
                this.openId = "";
            }
        }
    }
}
