package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapphost.AppbrandHostConstants;

/* loaded from: classes43.dex */
public abstract class AbsGetImageInfoApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder height(Integer num) {
            this.params.put("height", num);
            return this;
        }

        public CallbackParamBuilder path(String str) {
            this.params.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
            return this;
        }

        public CallbackParamBuilder type(String str) {
            this.params.put("type", str);
            return this;
        }

        public CallbackParamBuilder width(Integer num) {
            this.params.put("width", num);
            return this;
        }
    }

    public final void callbackDecodeFail() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "decode image fail", 21102, 2, "D").build());
    }

    public final void callbackNoSuchFile(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory %s", str), 21101).build());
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

    public AbsGetImageInfoApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final void callbackNoFilePermission(String str, String str2) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied, %s %s", str, str2), 21102).build());
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final String src;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("src", String.class);
            if (param instanceof String) {
                this.src = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "src");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "src", "String");
                }
                this.src = null;
            }
            String str = this.src;
            if (str != null && "".equals(str)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "src");
            }
        }
    }
}
