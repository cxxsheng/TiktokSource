package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes30.dex */
public abstract class AbsExitMiniProgramApiHandler extends AbsGameAsyncApiHandler {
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

    public AbsExitMiniProgramApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final Boolean directly;
        public ApiCallbackData errorCallbackData;
        public final Boolean isFullExit;
        public final Boolean isFullExitWithRemoveTask;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("isFullExit", Boolean.class);
            if (param instanceof Boolean) {
                this.isFullExit = (Boolean) param;
            } else {
                this.isFullExit = null;
            }
            Object param2 = apiInvokeInfo.getParam("isFullExitWithRemoveTask", Boolean.class);
            if (param2 instanceof Boolean) {
                this.isFullExitWithRemoveTask = (Boolean) param2;
            } else {
                this.isFullExitWithRemoveTask = Boolean.FALSE;
            }
            Object param3 = apiInvokeInfo.getParam("exitDirectly", Boolean.class);
            if (param3 instanceof Boolean) {
                this.directly = (Boolean) param3;
            } else {
                this.directly = Boolean.FALSE;
            }
        }
    }
}
