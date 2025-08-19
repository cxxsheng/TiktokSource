package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes30.dex */
public abstract class AbsChooseLocationApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder address(String str) {
            this.params.put("address", str);
            return this;
        }

        public CallbackParamBuilder latitude(Number number) {
            this.params.put("latitude", number);
            return this;
        }

        public CallbackParamBuilder longitude(Number number) {
            this.params.put("longitude", number);
            return this;
        }

        public CallbackParamBuilder name(String str) {
            this.params.put("name", str);
            return this;
        }
    }

    public final void callbackInvalidLatitude() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "invalid latitude", 20000).build());
    }

    public final void callbackInvalidLongitude() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "invalid longitude", 20000).build());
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

    public AbsChooseLocationApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final Double latitude;
        public final Double longitude;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("latitude", Double.class);
            if (param instanceof Double) {
                this.latitude = (Double) param;
            } else {
                this.latitude = null;
            }
            Object param2 = apiInvokeInfo.getParam("longitude", Double.class);
            if (param2 instanceof Double) {
                this.longitude = (Double) param2;
            } else {
                this.longitude = null;
            }
        }
    }
}
