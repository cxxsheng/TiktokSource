package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AbsOperateInteractiveButtonApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackNoButtonFound() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "no button found", 21103).build());
    }

    public final void callbackNoRenderFound() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "no render found", 21101).build());
    }

    public final void callbackErrorImagePath(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", str), 21102).build());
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

    public AbsOperateInteractiveButtonApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final Object buttonId;
        public final String buttonType;
        public ApiCallbackData errorCallbackData;
        public final String image;
        public final String nativeType;
        public final JSONObject style;
        public final String text;
        public final String transitionType;
        public final String type;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("buttonId", Object.class);
            if (param instanceof Object) {
                this.buttonId = param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "buttonId");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "buttonId", "Object");
                }
                this.buttonId = null;
            }
            Object param2 = apiInvokeInfo.getParam("type", String.class);
            if (param2 instanceof String) {
                this.type = (String) param2;
            } else {
                if (param2 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "type");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "type", "String");
                }
                this.type = null;
            }
            String str = this.type;
            if (str != null && !"show".equals(str) && !"update".equals(this.type) && !"hide".equals(this.type) && !"destroy".equals(this.type)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "type");
            }
            Object param3 = apiInvokeInfo.getParam("nativeType", String.class);
            if (param3 instanceof String) {
                this.nativeType = (String) param3;
            } else {
                this.nativeType = "undefine";
            }
            String str2 = this.nativeType;
            if (str2 != null && !"undefine".equals(str2) && !"more_game_fixed_btn".equals(this.nativeType) && !"more_game_define_btn".equals(this.nativeType)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "nativeType");
            }
            Object param4 = apiInvokeInfo.getParam("buttonType", String.class);
            if (param4 instanceof String) {
                this.buttonType = (String) param4;
            } else {
                this.buttonType = "undefine";
            }
            String str3 = this.buttonType;
            if (str3 != null && !"undefine".equals(str3) && !"text".equals(this.buttonType) && !"image".equals(this.buttonType)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "buttonType");
            }
            Object param5 = apiInvokeInfo.getParam("style", JSONObject.class);
            if (param5 instanceof JSONObject) {
                this.style = (JSONObject) param5;
            } else {
                this.style = null;
            }
            Object param6 = apiInvokeInfo.getParam("image", String.class);
            if (param6 instanceof String) {
                this.image = (String) param6;
            } else {
                this.image = null;
            }
            Object param7 = apiInvokeInfo.getParam("text", String.class);
            if (param7 instanceof String) {
                this.text = (String) param7;
            } else {
                this.text = null;
            }
            Object param8 = apiInvokeInfo.getParam("transitionType", String.class);
            if (param8 instanceof String) {
                this.transitionType = (String) param8;
            } else {
                this.transitionType = "fade";
            }
            String str4 = this.transitionType;
            if (str4 != null && !"fade".equals(str4)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "transitionType");
            }
        }
    }
}
