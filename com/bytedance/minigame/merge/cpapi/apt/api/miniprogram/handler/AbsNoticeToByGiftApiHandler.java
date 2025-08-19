package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes30.dex */
public abstract class AbsNoticeToByGiftApiHandler extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        ParamParser paramParser = new ParamParser(apiInvokeInfo);
        ApiCallbackData apiCallbackData = paramParser.errorCallbackData;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            handleApi(paramParser, apiInvokeInfo);
        }
    }

    public AbsNoticeToByGiftApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public String giftId;
        public String giftName;
        public Long orderAmount;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            Object param = apiInvokeInfo.getParam("giftId", String.class);
            if (param instanceof String) {
                this.giftId = (String) param;
            } else {
                this.errorCallbackData = AbsApiHandler.buildParamTypeInvalid(apiInvokeInfo.getApiName(), "giftId", "String");
                this.giftId = null;
            }
            Object param2 = apiInvokeInfo.getParam("name", String.class);
            if (param2 instanceof String) {
                this.giftName = (String) param2;
            } else {
                this.errorCallbackData = AbsApiHandler.buildParamTypeInvalid(apiInvokeInfo.getApiName(), "name", "String");
                this.giftName = null;
            }
            Object param3 = apiInvokeInfo.getParam("orderAmount", Long.class);
            if (param3 instanceof Long) {
                this.orderAmount = (Long) param3;
            } else {
                this.errorCallbackData = AbsApiHandler.buildParamTypeInvalid(apiInvokeInfo.getApiName(), "orderAmount", "Long");
                this.orderAmount = null;
            }
        }
    }
}
