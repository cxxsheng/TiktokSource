package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes30.dex */
public abstract class AbsGetAudioStateApiHandler extends AbsGameTwinApiHandler {
    public abstract ApiCallbackData handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder autoplay(Boolean bool) {
            this.params.put("autoplay", bool);
            return this;
        }

        public CallbackParamBuilder buffered(Integer num) {
            this.params.put("buffered", num);
            return this;
        }

        public CallbackParamBuilder currentTime(Long l) {
            this.params.put("currentTime", l);
            return this;
        }

        public CallbackParamBuilder duration(Long l) {
            this.params.put("duration", l);
            return this;
        }

        public CallbackParamBuilder loop(Boolean bool) {
            this.params.put("loop", bool);
            return this;
        }

        public CallbackParamBuilder obeyMuteSwitch(Boolean bool) {
            this.params.put("obeyMuteSwitch", bool);
            return this;
        }

        public CallbackParamBuilder paused(Boolean bool) {
            this.params.put("paused", bool);
            return this;
        }

        public CallbackParamBuilder src(String str) {
            this.params.put("src", str);
            return this;
        }

        public CallbackParamBuilder startTime(Long l) {
            this.params.put("startTime", l);
            return this;
        }

        public CallbackParamBuilder volume(Double d) {
            this.params.put("volume", d);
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

    public AbsGetAudioStateApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final Integer audioId;
        public ApiCallbackData errorCallbackData;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("audioId", Integer.class);
            if (param instanceof Integer) {
                this.audioId = (Integer) param;
                return;
            }
            if (param == null) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "audioId");
            } else {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "audioId", "Integer");
            }
            this.audioId = null;
        }
    }
}
