package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* loaded from: classes47.dex */
public abstract class AbsAwemeCreateGroupInfoApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackUserNotAuthorized() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "user not authorized to app", 21000).build());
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

    public AbsAwemeCreateGroupInfoApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final void callbackError(int i, String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), str, i).build());
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final String groupDesc;
        public final String groupName;
        public final String sessionFrom;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("sessionFrom", String.class);
            if (param instanceof String) {
                this.sessionFrom = (String) param;
            } else {
                this.sessionFrom = "";
            }
            Object param2 = apiInvokeInfo.getParam("groupName", String.class);
            if (param2 instanceof String) {
                this.groupName = (String) param2;
            } else {
                this.groupName = null;
            }
            Object param3 = apiInvokeInfo.getParam("groupDesc", String.class);
            if (param3 instanceof String) {
                this.groupDesc = (String) param3;
            } else {
                this.groupDesc = "";
            }
            if (TextUtils.isEmpty(this.groupName)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "groupName");
            }
        }
    }
}
