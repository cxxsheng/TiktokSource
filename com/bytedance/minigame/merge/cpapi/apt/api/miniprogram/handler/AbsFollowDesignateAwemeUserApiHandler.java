package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes43.dex */
public abstract class AbsFollowDesignateAwemeUserApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackFollowfail() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "following request failed", 21300).build());
    }

    public final void callbackInvailduid() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "invaild uid", 21100).build());
    }

    public final void callbackUserqueryfail() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "user query fail", 21200).build());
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

    public AbsFollowDesignateAwemeUserApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final String secUid;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("secUid", String.class);
            if (param instanceof String) {
                this.secUid = (String) param;
            } else {
                this.secUid = null;
            }
        }
    }
}
