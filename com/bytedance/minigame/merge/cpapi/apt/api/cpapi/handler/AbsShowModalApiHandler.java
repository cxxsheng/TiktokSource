package com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes30.dex */
public abstract class AbsShowModalApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder cancel(Boolean bool) {
            this.params.put("cancel", bool);
            return this;
        }

        public CallbackParamBuilder confirm(Boolean bool) {
            this.params.put("confirm", bool);
            return this;
        }

        public CallbackParamBuilder content(String str) {
            this.params.put(MiPushMessage.KEY_CONTENT, str);
            return this;
        }
    }

    public final void callbackIamgeSizeInvalid() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "The image aspect ratio must be 2:1", 21101, 1, "D").build());
    }

    public final void callbackNoValidContent() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "Title and content can't be both empty.", 20000).build());
    }

    public final void callbackNoValidImageSrc() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "imageSrc is invalid", 21102, 2, "D").build());
    }

    public final void callbackUnsupportedImageType() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "unsupported image type", 21103, 3, "D").build());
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

    public AbsShowModalApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final String cancelColor;
        public final String cancelText;
        public final String confirmColor;
        public final String confirmText;
        public final String content;
        public final Boolean editable;
        public ApiCallbackData errorCallbackData;
        public final String imageSrc;
        public final String placeholderText;
        public final Boolean showCancel;
        public final String title;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam(MiPushMessage.KEY_TITLE, String.class);
            if (param instanceof String) {
                this.title = (String) param;
            } else {
                this.title = null;
            }
            Object param2 = apiInvokeInfo.getParam(MiPushMessage.KEY_CONTENT, String.class);
            if (param2 instanceof String) {
                this.content = (String) param2;
            } else {
                this.content = null;
            }
            Object param3 = apiInvokeInfo.getParam("confirmText", String.class);
            if (param3 instanceof String) {
                this.confirmText = (String) param3;
            } else {
                this.confirmText = null;
            }
            Object param4 = apiInvokeInfo.getParam("cancelText", String.class);
            if (param4 instanceof String) {
                this.cancelText = (String) param4;
            } else {
                this.cancelText = null;
            }
            Object param5 = apiInvokeInfo.getParam("showCancel", Boolean.class);
            if (param5 instanceof Boolean) {
                this.showCancel = (Boolean) param5;
            } else {
                this.showCancel = Boolean.TRUE;
            }
            Object param6 = apiInvokeInfo.getParam("confirmColor", String.class);
            if (param6 instanceof String) {
                this.confirmColor = (String) param6;
            } else {
                this.confirmColor = null;
            }
            Object param7 = apiInvokeInfo.getParam("cancelColor", String.class);
            if (param7 instanceof String) {
                this.cancelColor = (String) param7;
            } else {
                this.cancelColor = null;
            }
            Object param8 = apiInvokeInfo.getParam("editable", Boolean.class);
            if (param8 instanceof Boolean) {
                this.editable = (Boolean) param8;
            } else {
                this.editable = Boolean.FALSE;
            }
            Object param9 = apiInvokeInfo.getParam("placeholderText", String.class);
            if (param9 instanceof String) {
                this.placeholderText = (String) param9;
            } else {
                this.placeholderText = null;
            }
            Object param10 = apiInvokeInfo.getParam("imageSrc", String.class);
            if (param10 instanceof String) {
                this.imageSrc = (String) param10;
            } else {
                this.imageSrc = null;
            }
        }
    }
}
