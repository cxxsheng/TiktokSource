package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class AbsCreateInvitePanelApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackAlreadyinvitingerror() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "already inviting error", 21100).build());
    }

    public final void callbackFeaturenotsupportedinapp() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "", 10301).build());
    }

    public final void callbackNouserlogin() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "", 21101).build());
    }

    public final void callbackInvalidparameter(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s is invalid", str), 20000).build());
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

    public AbsCreateInvitePanelApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final JSONObject extra;
        public final JSONObject query;
        public final String roomId;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("roomId", String.class);
            if (param instanceof String) {
                this.roomId = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "roomId");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "roomId", "String");
                }
                this.roomId = null;
            }
            Object param2 = apiInvokeInfo.getParam("query", JSONObject.class);
            if (param2 instanceof JSONObject) {
                this.query = (JSONObject) param2;
            } else {
                this.query = null;
            }
            Object param3 = apiInvokeInfo.getParam(MiPushMessage.KEY_EXTRA, JSONObject.class);
            if (param3 instanceof JSONObject) {
                this.extra = (JSONObject) param3;
            } else {
                this.extra = null;
            }
        }
    }
}
