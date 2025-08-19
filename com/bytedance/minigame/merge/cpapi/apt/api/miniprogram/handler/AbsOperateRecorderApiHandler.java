package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes30.dex */
public abstract class AbsOperateRecorderApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackUnknownCommand() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "Unknown command", 20000).build());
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

    public AbsOperateRecorderApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final Integer duration;
        public final Integer encodeBitRate;
        public ApiCallbackData errorCallbackData;
        public final String format;
        public final Integer frameSize;
        public final Integer numberOfChannels;
        public final String operationType;
        public final Integer sampleRate;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("operationType", String.class);
            if (param instanceof String) {
                this.operationType = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "operationType");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "operationType", "String");
                }
                this.operationType = null;
            }
            String str = this.operationType;
            if (str != null && !"start".equals(str) && !"pause".equals(this.operationType) && !"resume".equals(this.operationType) && !"stop".equals(this.operationType)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "operationType");
            }
            Object param2 = apiInvokeInfo.getParam("duration", Integer.class);
            if (param2 instanceof Integer) {
                this.duration = (Integer) param2;
            } else {
                this.duration = 60000;
            }
            Object param3 = apiInvokeInfo.getParam("sampleRate", Integer.class);
            if (param3 instanceof Integer) {
                this.sampleRate = (Integer) param3;
            } else {
                this.sampleRate = 8000;
            }
            Object param4 = apiInvokeInfo.getParam("encodeBitRate", Integer.class);
            if (param4 instanceof Integer) {
                this.encodeBitRate = (Integer) param4;
            } else {
                this.encodeBitRate = 48000;
            }
            Object param5 = apiInvokeInfo.getParam("numberOfChannels", Integer.class);
            if (param5 instanceof Integer) {
                this.numberOfChannels = (Integer) param5;
            } else {
                this.numberOfChannels = 2;
            }
            Object param6 = apiInvokeInfo.getParam("format", String.class);
            if (param6 instanceof String) {
                this.format = (String) param6;
            } else {
                this.format = null;
            }
            Object param7 = apiInvokeInfo.getParam("frameSize", Integer.class);
            if (param7 instanceof Integer) {
                this.frameSize = (Integer) param7;
            } else {
                this.frameSize = 8000;
            }
        }
    }
}
