package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes4.dex */
public abstract class AbsShowFavoriteGuideApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackBoxAppNotSupport() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "box app not support", 21002).build());
    }

    public final void callbackCommonEnvError() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "common env error", 21000).build());
    }

    public final void callbackFavoritesFunctionOffline() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "favorites function offline", 21003).build());
    }

    public final void callbackFeedSceneNotSupportFavoritesTip() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "launch from feed not support favorites tip", 21005).build());
    }

    public final void callbackGetAppIdError() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "get appId error", 21001).build());
    }

    public final void callbackHadAddedToFavoritesList() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "had added to favorites list", 21004).build());
    }

    public final void callbackJsonParamsError() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "json params error", 21006).build());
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

    public AbsShowFavoriteGuideApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final String content;
        public ApiCallbackData errorCallbackData;
        public final String position;
        public final String type;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("type", String.class);
            if (param instanceof String) {
                this.type = (String) param;
            } else {
                this.type = "bar";
            }
            String str = this.type;
            if (str != null && !"bar".equals(str) && !"tip".equals(this.type) && !"customize".equals(this.type)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "type");
            }
            Object param2 = apiInvokeInfo.getParam(MiPushMessage.KEY_CONTENT, String.class);
            if ((param2 instanceof String) && !"bar".equals(this.type)) {
                this.content = (String) param2;
            } else {
                this.content = null;
            }
            Object param3 = apiInvokeInfo.getParam("position", String.class);
            if (param3 instanceof String) {
                this.position = (String) param3;
            } else {
                this.position = "bottom";
            }
            String str2 = this.position;
            if (str2 != null && !"bottom".equals(str2) && !"overtab".equals(this.position)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "position");
            }
        }
    }
}
