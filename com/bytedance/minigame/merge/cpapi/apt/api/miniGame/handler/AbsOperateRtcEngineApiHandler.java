package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AbsOperateRtcEngineApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class ParamParser {
        public JSONObject dataParams;
        public ApiCallbackData errorCallbackData;
        public final String type;

        public final JSONObject getDataParams() {
            return this.dataParams;
        }

        public final ApiCallbackData getErrorCallbackData() {
            return this.errorCallbackData;
        }

        public final String getType() {
            return this.type;
        }

        public final void setDataParams(JSONObject jSONObject) {
            this.dataParams = jSONObject;
        }

        public final void setErrorCallbackData(ApiCallbackData apiCallbackData) {
            this.errorCallbackData = apiCallbackData;
        }

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            ApiCallbackData apiCallbackDataBuildParamTypeInvalid;
            JSONObject jSONObject;
            Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("type", String.class);
            if (param instanceof String) {
                this.type = (String) param;
            } else {
                if (param == null) {
                    apiCallbackDataBuildParamTypeInvalid = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "type");
                } else {
                    apiCallbackDataBuildParamTypeInvalid = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "type", "String");
                }
                this.errorCallbackData = apiCallbackDataBuildParamTypeInvalid;
                this.type = "";
            }
            Object param2 = apiInvokeInfo.getParam("data", JSONObject.class);
            if (param2 instanceof JSONObject) {
                jSONObject = (JSONObject) param2;
            } else {
                jSONObject = null;
            }
            this.dataParams = jSONObject;
        }
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ParamParser paramParser = new ParamParser(apiInvokeInfo);
        if (paramParser.getErrorCallbackData() != null) {
            Intrinsics.checkNotNull(paramParser.getErrorCallbackData());
        } else {
            handleApi(paramParser, apiInvokeInfo);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsOperateRtcEngineApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
