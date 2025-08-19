package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes30.dex */
public abstract class AbsGetLocationApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder accuracy(Number number) {
            this.params.put("accuracy", number);
            return this;
        }

        public CallbackParamBuilder altitude(Number number) {
            this.params.put("altitude", number);
            return this;
        }

        public CallbackParamBuilder city(String str) {
            this.params.put("city", str);
            return this;
        }

        public CallbackParamBuilder horizontalAccuracy(Number number) {
            this.params.put("horizontalAccuracy", number);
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

        public CallbackParamBuilder speed(Number number) {
            this.params.put("speed", number);
            return this;
        }

        public CallbackParamBuilder verticalAccuracy(Number number) {
            this.params.put("verticalAccuracy", number);
            return this;
        }
    }

    public final void callbackLocateFail(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("locate fail, %s", str), 21301, 1, "F").build());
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

    public final void callbackInValidLatLng(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("locate fail, %s", str), 21301, 91, "F").build());
    }

    public final void callbackPermissionDenied(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("locate fail, %s", str), 21301, 89, "U").build());
    }

    public AbsGetLocationApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final String type;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("type", String.class);
            if (param instanceof String) {
                this.type = (String) param;
            } else {
                this.type = null;
            }
        }
    }
}
