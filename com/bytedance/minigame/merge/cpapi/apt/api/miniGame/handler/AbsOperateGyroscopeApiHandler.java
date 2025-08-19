package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class AbsOperateGyroscopeApiHandler extends AbsGameAsyncApiHandler {

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final int interval;
        public final /* synthetic */ AbsOperateGyroscopeApiHandler this$0;

        public final ApiCallbackData getErrorCallbackData() {
            return this.errorCallbackData;
        }

        public final int getInterval() {
            return this.interval;
        }

        public final void setErrorCallbackData(ApiCallbackData apiCallbackData) {
            this.errorCallbackData = apiCallbackData;
        }

        public ParamParser(AbsOperateGyroscopeApiHandler absOperateGyroscopeApiHandler, ApiInvokeInfo apiInvokeInfo) {
            ApiCallbackData apiCallbackDataBuildParamTypeInvalid;
            Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
            this.this$0 = absOperateGyroscopeApiHandler;
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("interval", Integer.TYPE);
            if (param instanceof Integer) {
                this.interval = ((Number) param).intValue();
                return;
            }
            if (param == null) {
                apiCallbackDataBuildParamTypeInvalid = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "interval");
            } else {
                apiCallbackDataBuildParamTypeInvalid = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "interval", "int");
            }
            this.errorCallbackData = apiCallbackDataBuildParamTypeInvalid;
            this.interval = CameraPositionSearchWaitTime.DEFAULT;
        }
    }

    public final void callbackSensorDisable() {
        callbackData(ApiCallbackData.Builder.Companion.createFail(getApiName(), "sensor disable", 21100).build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsOperateGyroscopeApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
