package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes30.dex */
public abstract class AbsOperateScreenRecorderApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder elapseTime(Long l) {
            this.params.put("elapseTime", l);
            return this;
        }

        public CallbackParamBuilder videoDuration(Integer num) {
            this.params.put("videoDuration", num);
            return this;
        }

        public CallbackParamBuilder videoPath(String str) {
            this.params.put("videoPath", str);
            return this;
        }
    }

    public final void callbackHasStartRecord() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "record is start", 21103, 1, "D").build());
    }

    public final void callbackIllegalOperationTypeParam() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "param:operationType illegal", 20000, 99, "D").build());
    }

    public final void callbackIllegalRangeParam() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "param:range illegal", 20000, 99, "D").build());
    }

    public final void callbackIllegalRecordableParam() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "param:recordable illegal", 20000, 99, "D").build());
    }

    public final void callbackIllegalTrimParam() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "param:trimParam illegal", 20000, 99, "D").build());
    }

    public final void callbackIllegalVideoPath() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "video file path illegal", 21102, 3, "D").build());
    }

    public final void callbackIllegalVideoPathParam() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "param:videoPath illegal", 20000, 99, "D").build());
    }

    public final void callbackNoRecordPermission() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "no permission to record screen", 10208, 90, "U").build());
    }

    public final void callbackNotReadyRecord() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "record not ready", 21104, 2, "F").build());
    }

    public final void callbackNotStartRecord() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "record is not start", 21101, 1, "U").build());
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

    public AbsOperateScreenRecorderApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final String operationType;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("operationType", String.class);
            if (param instanceof String) {
                this.operationType = (String) param;
            } else {
                this.operationType = null;
            }
        }
    }
}
