package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AbsGetGeneralInfoApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder info(JSONObject jSONObject) {
            this.params.put("info", jSONObject);
            return this;
        }
    }

    public final void callbackFail() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "get net common params fail", 21100).build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        handleApi(new ParamParser(apiInvokeInfo), apiInvokeInfo);
    }

    public static final class ParamParser {
        public Boolean needPrivateData;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            this.needPrivateData = Boolean.TRUE;
            Object param = apiInvokeInfo.getParam("needPrivateData", Boolean.class);
            if (param instanceof Boolean) {
                this.needPrivateData = (Boolean) param;
            }
        }
    }

    public AbsGetGeneralInfoApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
