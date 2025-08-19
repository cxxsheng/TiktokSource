package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AbsCreateFollowButtonApiHandler extends AbsGameSyncApiHandler {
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

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        ParamParser paramParser = new ParamParser(apiInvokeInfo);
        ApiCallbackData apiCallbackData = paramParser.errorCallbackData;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        return handleApi(paramParser, apiInvokeInfo);
    }

    public final ApiCallbackData buildImageError(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", str), 21101, 1, "F").build();
    }

    public AbsCreateFollowButtonApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final String image;
        public final JSONObject style;
        public final String text;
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
            if (str != null && !"image".equals(str) && !"text".equals(this.type)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "type");
            }
            Object param2 = apiInvokeInfo.getParam("image", String.class);
            if (param2 instanceof String) {
                this.image = (String) param2;
            } else {
                this.image = null;
            }
            Object param3 = apiInvokeInfo.getParam("text", String.class);
            if (param3 instanceof String) {
                this.text = (String) param3;
            } else {
                this.text = null;
            }
            Object param4 = apiInvokeInfo.getParam("style", JSONObject.class);
            if (param4 instanceof JSONObject) {
                this.style = (JSONObject) param4;
                return;
            }
            if (param4 == null) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "style");
            } else {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "style", "JSONObject");
            }
            this.style = null;
        }
    }
}
