package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* loaded from: classes47.dex */
public abstract class AbsGetGoldCoinConfirmResultApiHandler extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public void callbackLastOperateNotComplete() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "last operation not completed", 21102).build());
    }

    public void callbackUserCancel() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "cancel", 21101).build());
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

    public AbsGetGoldCoinConfirmResultApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public Long goldCoinNum;
        public JSONArray popBoxList;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            Object param = apiInvokeInfo.getParam("popBoxList", JSONArray.class);
            if (param instanceof JSONArray) {
                this.popBoxList = (JSONArray) param;
            } else if (param != null) {
                this.errorCallbackData = AbsApiHandler.buildParamTypeInvalid(apiInvokeInfo.getApiName(), "popBoxList", "JSONArray");
            }
            Object param2 = apiInvokeInfo.getParam("goldCoinNum", Long.class);
            if (param2 instanceof Long) {
                this.goldCoinNum = (Long) param2;
            } else if (param2 == null) {
                this.errorCallbackData = AbsApiHandler.buildParamsIsRequired(apiInvokeInfo.getApiName(), "goldCoinNum");
            } else {
                this.errorCallbackData = AbsApiHandler.buildParamTypeInvalid(apiInvokeInfo.getApiName(), "goldCoinNum", "Long");
            }
        }
    }
}
