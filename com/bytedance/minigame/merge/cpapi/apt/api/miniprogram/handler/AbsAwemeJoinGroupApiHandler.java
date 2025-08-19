package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes4.dex */
public abstract class AbsAwemeJoinGroupApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackGroupNotAuthorized() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "the group is not authorized to the app", 21000, 1, "D").build());
    }

    public final void callbackError(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), str, 21001, 91, "F").build());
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

    public AbsAwemeJoinGroupApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final String groupid;
        public final String sessionFrom;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("sessionFrom", String.class);
            if (param instanceof String) {
                this.sessionFrom = (String) param;
            } else {
                this.sessionFrom = "";
            }
            Object param2 = apiInvokeInfo.getParam("groupid", String.class);
            if (param2 instanceof String) {
                this.groupid = (String) param2;
            } else {
                this.groupid = "";
            }
            if (TextUtils.isEmpty(this.groupid)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "groupid");
            }
        }
    }
}
