package com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes47.dex */
public abstract class AbsChooseAddressApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder cityName(String str) {
            this.params.put("cityName", str);
            return this;
        }

        public CallbackParamBuilder countyName(String str) {
            this.params.put("countyName", str);
            return this;
        }

        public CallbackParamBuilder detailInfo(String str) {
            this.params.put("detailInfo", str);
            return this;
        }

        public CallbackParamBuilder nationalCode(String str) {
            this.params.put("nationalCode", str);
            return this;
        }

        public CallbackParamBuilder postalCode(String str) {
            this.params.put("postalCode", str);
            return this;
        }

        public CallbackParamBuilder provinceName(String str) {
            this.params.put("provinceName", str);
            return this;
        }

        public CallbackParamBuilder telNumber(String str) {
            this.params.put("telNumber", str);
            return this;
        }

        public CallbackParamBuilder userName(String str) {
            this.params.put("userName", str);
            return this;
        }
    }

    public final void callbackEmptyAddressInfo() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "empty address info", 21101).build());
    }

    public final void callbackHostNotLogin() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "host not login", 21102).build());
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

    public AbsChooseAddressApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final String addressId;
        public ApiCallbackData errorCallbackData;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("addressId", String.class);
            if (param instanceof String) {
                this.addressId = (String) param;
            } else {
                this.addressId = null;
            }
        }
    }
}
