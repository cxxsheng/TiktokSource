package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes47.dex */
public abstract class AbsShowKeyboardApiHandler extends AbsGameAsyncApiHandler {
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

    public AbsShowKeyboardApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final Boolean confirmHold;
        public final String confirmType;
        public final String defaultValue;
        public ApiCallbackData errorCallbackData;
        public final Integer maxLength;
        public final Boolean multiple;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("defaultValue", String.class);
            if (param instanceof String) {
                this.defaultValue = (String) param;
            } else {
                this.defaultValue = "";
            }
            Object param2 = apiInvokeInfo.getParam("maxLength", Integer.class);
            if (param2 instanceof Integer) {
                this.maxLength = (Integer) param2;
            } else {
                this.maxLength = Integer.valueOf(UserPublishActiveness.INVALID_VALUE);
            }
            Object param3 = apiInvokeInfo.getParam("multiple", Boolean.class);
            if (param3 instanceof Boolean) {
                this.multiple = (Boolean) param3;
            } else {
                this.multiple = Boolean.FALSE;
            }
            Object param4 = apiInvokeInfo.getParam("confirmHold", Boolean.class);
            if (param4 instanceof Boolean) {
                this.confirmHold = (Boolean) param4;
            } else {
                this.confirmHold = Boolean.FALSE;
            }
            Object param5 = apiInvokeInfo.getParam("confirmType", String.class);
            if (param5 instanceof String) {
                this.confirmType = (String) param5;
            } else {
                this.confirmType = "done";
            }
        }
    }
}
