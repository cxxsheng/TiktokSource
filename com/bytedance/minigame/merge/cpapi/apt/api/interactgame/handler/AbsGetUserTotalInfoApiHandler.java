package com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbsGetUserTotalInfoApiHandler extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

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

        public CallbackParamBuilder did(String str) {
            this.params.put("did", str);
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

        public CallbackParamBuilder phoneNumber(String str) {
            this.params.put("phoneNumber", str);
            return this;
        }

        public CallbackParamBuilder rawData(String str) {
            this.params.put("rawData", str);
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

    public BdpAppContext getContext() {
        return this.mContext;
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

    public AbsGetUserTotalInfoApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }

    public final class ParamParser {
        public final JSONArray agreement;
        public final String desc;
        public ApiCallbackData errorCallbackData;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("agreement", JSONArray.class);
            if (param instanceof JSONArray) {
                this.agreement = (JSONArray) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "agreement");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "agreement", "JSONArray");
                }
                this.agreement = null;
            }
            Object param2 = apiInvokeInfo.getParam("desc", String.class);
            if (param2 instanceof String) {
                this.desc = (String) param2;
            } else {
                this.desc = "";
            }
        }
    }
}
