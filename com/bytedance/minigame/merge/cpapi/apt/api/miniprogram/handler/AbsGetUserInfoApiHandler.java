package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbsGetUserInfoApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder cloudId(String str) {
            this.params.put("cloudId", str);
            return this;
        }

        public CallbackParamBuilder encryptedData(String str) {
            this.params.put("encryptedData", str);
            return this;
        }

        public CallbackParamBuilder iv(String str) {
            this.params.put("iv", str);
            return this;
        }

        public CallbackParamBuilder rawData(String str) {
            this.params.put("rawData", str);
            return this;
        }

        public CallbackParamBuilder realNameAuthenticationStatus(String str) {
            this.params.put("realNameAuthenticationStatus", str);
            return this;
        }

        public CallbackParamBuilder signature(String str) {
            this.params.put("signature", str);
            return this;
        }

        public CallbackParamBuilder userInfo(JSONObject jSONObject) {
            this.params.put("userInfo", jSONObject);
            return this;
        }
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

    public AbsGetUserInfoApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final Boolean withCredentials;
        public final Boolean withRealNameAuthenticationInfo;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("withCredentials", Boolean.class);
            if (param instanceof Boolean) {
                this.withCredentials = (Boolean) param;
            } else {
                this.withCredentials = Boolean.FALSE;
            }
            Object param2 = apiInvokeInfo.getParam("withRealNameAuthenticationInfo", Boolean.class);
            if (param2 instanceof Boolean) {
                this.withRealNameAuthenticationInfo = (Boolean) param2;
            } else {
                this.withRealNameAuthenticationInfo = Boolean.FALSE;
            }
        }
    }
}
