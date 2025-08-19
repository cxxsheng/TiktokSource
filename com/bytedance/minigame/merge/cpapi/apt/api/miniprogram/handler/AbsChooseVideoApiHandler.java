package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public abstract class AbsChooseVideoApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder duration(Integer num) {
            this.params.put("duration", num);
            return this;
        }

        public CallbackParamBuilder height(Integer num) {
            this.params.put("height", num);
            return this;
        }

        public CallbackParamBuilder size(Long l) {
            this.params.put("size", l);
            return this;
        }

        public CallbackParamBuilder tempFilePath(String str) {
            this.params.put("tempFilePath", str);
            return this;
        }

        public CallbackParamBuilder width(Integer num) {
            this.params.put("width", num);
            return this;
        }
    }

    public final void callbackExceedMaxDuration() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "over the maxDuration", 21101).build());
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

    public AbsChooseVideoApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final Long maxDuration;
        public final JSONArray sourceType;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("maxDuration", Long.class);
            if (param instanceof Long) {
                this.maxDuration = (Long) param;
            } else {
                this.maxDuration = null;
            }
            Object param2 = apiInvokeInfo.getParam("sourceType", JSONArray.class);
            if (param2 instanceof JSONArray) {
                this.sourceType = (JSONArray) param2;
            } else {
                this.sourceType = null;
            }
        }
    }
}
