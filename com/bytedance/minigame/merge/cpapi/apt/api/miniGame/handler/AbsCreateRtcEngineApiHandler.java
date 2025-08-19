package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class AbsCreateRtcEngineApiHandler extends AbsGameSyncApiHandler {
    public abstract ApiCallbackData handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class ParamParser {
        public final String appId;
        public ApiCallbackData errorCallbackData;

        public final String getAppId() {
            return this.appId;
        }

        public final ApiCallbackData getErrorCallbackData() {
            return this.errorCallbackData;
        }

        public final void setErrorCallbackData(ApiCallbackData apiCallbackData) {
            this.errorCallbackData = apiCallbackData;
        }

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            ApiCallbackData apiCallbackDataBuildParamTypeInvalid;
            Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("appId", String.class);
            if (param instanceof String) {
                this.appId = (String) param;
                return;
            }
            if (param == null) {
                apiCallbackDataBuildParamTypeInvalid = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "appId");
            } else {
                apiCallbackDataBuildParamTypeInvalid = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "appId", "String");
            }
            this.errorCallbackData = apiCallbackDataBuildParamTypeInvalid;
            this.appId = "";
        }
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ParamParser paramParser = new ParamParser(apiInvokeInfo);
        if (paramParser.getErrorCallbackData() != null) {
            ApiCallbackData errorCallbackData = paramParser.getErrorCallbackData();
            Intrinsics.checkNotNull(errorCallbackData);
            return errorCallbackData;
        }
        return handleApi(paramParser, apiInvokeInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsCreateRtcEngineApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
