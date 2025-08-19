package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes43.dex */
public abstract class AbsSetRankDataApiApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackInternalError() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "internal error", 21103, 2, "F").build());
    }

    public final void callbackUserNotLogin() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "user not login", 21101, 96, "D").build());
    }

    public final void callbackZoneExceedLimit() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "zone num exceeds limit", 21104, 3, "D").build());
    }

    public final void callbackRequestDataFail(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), str, 21102, 1, "D").build());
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

    public AbsSetRankDataApiApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public Integer dataType;
        public ApiCallbackData errorCallbackData;
        public String extra;
        public Integer priority;
        public String value;
        public String zoneId;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            Object param = apiInvokeInfo.getParam("value", String.class);
            if (param instanceof String) {
                this.value = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(AbsSetRankDataApiApiHandler.this.getApiName(), "value");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(AbsSetRankDataApiApiHandler.this.getApiName(), "value", "String");
                }
                this.value = null;
            }
            Object param2 = apiInvokeInfo.getParam("priority", Integer.class);
            if (param2 instanceof Integer) {
                this.priority = (Integer) param2;
            } else if (param2 != null) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(AbsSetRankDataApiApiHandler.this.getApiName(), "priority", "Integer");
            }
            Object param3 = apiInvokeInfo.getParam(MiPushMessage.KEY_EXTRA, String.class);
            if (param3 instanceof String) {
                this.extra = (String) param3;
            } else if (param3 != null) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(AbsSetRankDataApiApiHandler.this.getApiName(), MiPushMessage.KEY_EXTRA, "String");
            }
            Object param4 = apiInvokeInfo.getParam("dataType", Integer.class);
            if (param4 instanceof Integer) {
                this.dataType = (Integer) param4;
            } else {
                if (param4 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(AbsSetRankDataApiApiHandler.this.getApiName(), "dataType");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(AbsSetRankDataApiApiHandler.this.getApiName(), "dataType", "Integer");
                }
                this.dataType = null;
            }
            Object param5 = apiInvokeInfo.getParam("zoneId", String.class);
            if (param5 instanceof String) {
                this.zoneId = (String) param5;
            } else {
                if (param5 == null) {
                    return;
                }
                this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(AbsSetRankDataApiApiHandler.this.getApiName(), "zoneId", "String");
            }
        }
    }
}
