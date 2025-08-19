package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AbsCreateInteractiveButtonApiHandler extends AbsGameSyncApiHandler {
    public abstract ApiCallbackData handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder buttonId(String str) {
            this.params.put("buttonId", str);
            return this;
        }
    }

    public final ApiCallbackData buildNoRenderFound() {
        return ApiCallbackData.Builder.createFail(getApiName(), "render activity not found", 21101).build();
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

    public final ApiCallbackData buildErrorImagePath(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", str), 21102).build();
    }

    public AbsCreateInteractiveButtonApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final JSONArray appLaunchOptions;
        public final JSONObject data;
        public ApiCallbackData errorCallbackData;
        public final String image;
        public final String nativeType;
        public final JSONObject style;
        public final String text;
        public final String type;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("nativeType", String.class);
            if (param instanceof String) {
                this.nativeType = (String) param;
            } else {
                this.nativeType = null;
            }
            Object param2 = apiInvokeInfo.getParam("appLaunchOptions", JSONArray.class);
            if (param2 instanceof JSONArray) {
                this.appLaunchOptions = (JSONArray) param2;
            } else {
                this.appLaunchOptions = null;
            }
            Object param3 = apiInvokeInfo.getParam("type", String.class);
            if (param3 instanceof String) {
                this.type = (String) param3;
            } else {
                this.type = "undefine";
            }
            String str = this.type;
            if (str != null && !"undefine".equals(str) && !"text".equals(this.type) && !"image".equals(this.type)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "type");
            }
            Object param4 = apiInvokeInfo.getParam("text", String.class);
            if (param4 instanceof String) {
                this.text = (String) param4;
            } else {
                this.text = null;
            }
            Object param5 = apiInvokeInfo.getParam("image", String.class);
            if (param5 instanceof String) {
                this.image = (String) param5;
            } else {
                this.image = null;
            }
            Object param6 = apiInvokeInfo.getParam("style", JSONObject.class);
            if (param6 instanceof JSONObject) {
                this.style = (JSONObject) param6;
            } else {
                this.style = null;
            }
            Object param7 = apiInvokeInfo.getParam("data", JSONObject.class);
            if (param7 instanceof JSONObject) {
                this.data = (JSONObject) param7;
            } else {
                this.data = null;
            }
        }
    }
}
