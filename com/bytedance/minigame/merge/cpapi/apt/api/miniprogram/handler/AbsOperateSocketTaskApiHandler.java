package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONArray;

/* loaded from: classes43.dex */
public abstract class AbsOperateSocketTaskApiHandler extends AbsGameAsyncApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public abstract void handleApi(ApiInvokeInfo apiInvokeInfo);

    public final void callbackDataIsRequiredWhenSend() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "params data is required", 20000, 99, "D").build());
    }

    public final void callbackSocketNotConnect() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "webSocket no open", 21300, 6, "D").build());
    }

    public final void callbackCloseFail(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("close fail:%s", str), 21101, 4, "F").build());
    }

    public final void callbackSendFail(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("send fail:%s", str), 21100, 3, "F").build());
    }

    public AbsOperateSocketTaskApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final JSONArray __nativeBuffers__;
        public final Integer code;
        public final String data;
        public ApiCallbackData errorCallbackData;
        public final String operationType;
        public final String reason;
        public final Integer socketTaskId;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("socketTaskId", Integer.class);
            if (param instanceof Integer) {
                this.socketTaskId = (Integer) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "socketTaskId");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "socketTaskId", "Integer");
                }
                this.socketTaskId = null;
            }
            Object param2 = apiInvokeInfo.getParam("operationType", String.class);
            if (param2 instanceof String) {
                this.operationType = (String) param2;
            } else {
                if (param2 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "operationType");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "operationType", "String");
                }
                this.operationType = null;
            }
            String str = this.operationType;
            if (str != null && !"send".equals(str) && !"close".equals(this.operationType)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "operationType");
            }
            Object param3 = apiInvokeInfo.getParam("data", String.class);
            if (param3 instanceof String) {
                this.data = (String) param3;
            } else {
                this.data = null;
            }
            Object param4 = apiInvokeInfo.getParam("__nativeBuffers__", JSONArray.class);
            if (param4 instanceof JSONArray) {
                this.__nativeBuffers__ = (JSONArray) param4;
            } else {
                this.__nativeBuffers__ = null;
            }
            Object param5 = apiInvokeInfo.getParam("code", Integer.class);
            if (param5 instanceof Integer) {
                this.code = (Integer) param5;
            } else {
                this.code = null;
            }
            Object param6 = apiInvokeInfo.getParam(MiPushCommandMessage.KEY_REASON, String.class);
            if (param6 instanceof String) {
                this.reason = (String) param6;
            } else {
                this.reason = null;
            }
        }
    }
}
