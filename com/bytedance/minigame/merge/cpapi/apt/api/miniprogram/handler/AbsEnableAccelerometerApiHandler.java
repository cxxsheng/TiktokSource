package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;

/* loaded from: classes30.dex */
public abstract class AbsEnableAccelerometerApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackSensorDisable() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "sensor disable", 21100, 91, "F").build());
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

    public AbsEnableAccelerometerApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final Boolean enable;
        public ApiCallbackData errorCallbackData;
        public final String interval;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("interval", String.class);
            if (param instanceof String) {
                this.interval = (String) param;
            } else {
                this.interval = LiveAudienceAvatarConfig.DEFAULT;
            }
            String str = this.interval;
            if (str != null && !"game".equals(str) && !"ui".equals(this.interval) && !LiveAudienceAvatarConfig.DEFAULT.equals(this.interval)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "interval");
            }
            Object param2 = apiInvokeInfo.getParam("enable", Boolean.class);
            if (param2 instanceof Boolean) {
                this.enable = (Boolean) param2;
            } else {
                this.enable = Boolean.FALSE;
            }
        }
    }
}
