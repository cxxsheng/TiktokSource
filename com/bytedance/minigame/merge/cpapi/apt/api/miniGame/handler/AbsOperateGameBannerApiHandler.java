package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AbsOperateGameBannerApiHandler extends AbsGameSyncApiHandler {
    public abstract ApiCallbackData handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final ApiCallbackData buildNoRenderFound() {
        return ApiCallbackData.Builder.createFail(getApiName(), "render not ready", 21101).build();
    }

    public final ApiCallbackData buildNoTargetBannerFound() {
        return ApiCallbackData.Builder.createFail(getApiName(), "cannot find target banner", 21102).build();
    }

    public final ApiCallbackData buildUnSupportAction() {
        return ApiCallbackData.Builder.createFail(getApiName(), "unsupported action", 21103).build();
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        ParamParser paramParser = new ParamParser(apiInvokeInfo);
        ApiCallbackData apiCallbackData = paramParser.errorCallbackData;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        return handleApi(paramParser, apiInvokeInfo);
    }

    public AbsOperateGameBannerApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final JSONArray appLaunchOptions;
        public final Integer bannerId;
        public final String callFrom;
        public ApiCallbackData errorCallbackData;
        public final JSONObject style;
        public final String type;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("type", String.class);
            if (param instanceof String) {
                this.type = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "type");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "type", "String");
                }
                this.type = null;
            }
            String str = this.type;
            if (str != null && !"create".equals(str) && !"show".equals(this.type) && !"update".equals(this.type) && !"hide".equals(this.type) && !"destroy".equals(this.type)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "type");
            }
            Object param2 = apiInvokeInfo.getParam("callFrom", String.class);
            if (param2 instanceof String) {
                this.callFrom = (String) param2;
            } else {
                this.callFrom = null;
            }
            Object param3 = apiInvokeInfo.getParam("bannerId", Integer.class);
            if (param3 instanceof Integer) {
                this.bannerId = (Integer) param3;
            } else {
                this.bannerId = null;
            }
            Object param4 = apiInvokeInfo.getParam("style", JSONObject.class);
            if (param4 instanceof JSONObject) {
                this.style = (JSONObject) param4;
            } else {
                this.style = null;
            }
            Object param5 = apiInvokeInfo.getParam("appLaunchOptions", JSONArray.class);
            if (param5 instanceof JSONArray) {
                this.appLaunchOptions = (JSONArray) param5;
            } else {
                this.appLaunchOptions = null;
            }
        }
    }
}
