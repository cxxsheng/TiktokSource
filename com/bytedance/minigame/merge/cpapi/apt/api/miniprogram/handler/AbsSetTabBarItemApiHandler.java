package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes30.dex */
public abstract class AbsSetTabBarItemApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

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

    public AbsSetTabBarItemApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final String iconPath;
        public final Integer index;
        public final String selectedIconPath;
        public final String text;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("index", Integer.class);
            if (param instanceof Integer) {
                this.index = (Integer) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "index");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "index", "Integer");
                }
                this.index = null;
            }
            Object param2 = apiInvokeInfo.getParam("text", String.class);
            if (param2 instanceof String) {
                this.text = (String) param2;
            } else {
                this.text = null;
            }
            Object param3 = apiInvokeInfo.getParam("iconPath", String.class);
            if (param3 instanceof String) {
                this.iconPath = (String) param3;
            } else {
                this.iconPath = null;
            }
            Object param4 = apiInvokeInfo.getParam("selectedIconPath", String.class);
            if (param4 instanceof String) {
                this.selectedIconPath = (String) param4;
            } else {
                this.selectedIconPath = null;
            }
        }
    }
}
