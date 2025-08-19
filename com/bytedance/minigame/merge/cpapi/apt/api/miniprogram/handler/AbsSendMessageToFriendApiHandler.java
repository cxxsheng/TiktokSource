package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AbsSendMessageToFriendApiHandler extends AbsGameAsyncApiHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public abstract void handleApi(ParamsParser paramsParser, ApiInvokeInfo apiInvokeInfo);

    public final class ParamsParser {
        public ApiCallbackData apiCallbackData;
        public String openId;
        public JSONObject query;
        public String templateId;
        public final /* synthetic */ AbsSendMessageToFriendApiHandler this$0;

        public final ApiCallbackData getApiCallbackData() {
            return this.apiCallbackData;
        }

        public final String getOpenId() {
            return this.openId;
        }

        public final JSONObject getQuery() {
            return this.query;
        }

        public final String getTemplateId() {
            return this.templateId;
        }

        public final void setApiCallbackData(ApiCallbackData apiCallbackData) {
            this.apiCallbackData = apiCallbackData;
        }

        public final void setOpenId(String str) {
            this.openId = str;
        }

        public final void setQuery(JSONObject jSONObject) {
            this.query = jSONObject;
        }

        public final void setTemplateId(String str) {
            this.templateId = str;
        }

        public ParamsParser(AbsSendMessageToFriendApiHandler absSendMessageToFriendApiHandler, ApiInvokeInfo apiInvokeInfo) {
            Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
            this.this$0 = absSendMessageToFriendApiHandler;
            String str = (String) apiInvokeInfo.getParam("openId", String.class);
            if (str != null) {
                this.openId = str;
            }
            if (this.openId == null) {
                this.apiCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(absSendMessageToFriendApiHandler.getApiName(), "openId");
            }
            String str2 = (String) apiInvokeInfo.getParam("templateId", String.class);
            if (str2 != null) {
                this.templateId = str2;
            }
            String str3 = (String) apiInvokeInfo.getParam("query", String.class);
            if (str3 != null) {
                try {
                    this.query = new JSONObject(str3);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.apt.api.min35.ha.abs84", "<i", "java/lang/Exception", ProfileManager.VERSION);
                    this.apiCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(absSendMessageToFriendApiHandler.getApiName(), "query", "javaClass");
                    this.query = null;
                    BdpLogger.e("AbsSendMessageToFriendApiHandler", "parse query error", e);
                }
            }
        }
    }

    public final void callbackNotContainsGameUserInfo() {
        callbackData(ApiCallbackData.Builder.Companion.createFail(getApiName(), "get game user info error", 0, 99, "F").build());
    }

    public final void callbackNotContainsShareInfo() {
        callbackData(ApiCallbackData.Builder.Companion.createFail(getApiName(), "get share info error", 0, 99, "F").build());
    }

    public final void callbackParamInvalid(String errMsg) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        callbackData(ApiCallbackData.Builder.Companion.createFail(getApiName(), errMsg, 20000, 99, "F").build());
    }

    public final void callbackShareFailed(String errMsg) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        callbackData(ApiCallbackData.Builder.Companion.createFail(getApiName(), errMsg, 10402, 93, "F").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ParamsParser paramsParser = new ParamsParser(this, apiInvokeInfo);
        if (paramsParser.getApiCallbackData() != null) {
            ApiCallbackData apiCallbackData = paramsParser.getApiCallbackData();
            Intrinsics.checkNotNull(apiCallbackData);
            callbackData(apiCallbackData);
            return;
        }
        handleApi(paramsParser, apiInvokeInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsSendMessageToFriendApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiEntityInfo) {
        super(apiRuntime, apiEntityInfo);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiEntityInfo, "apiEntityInfo");
    }
}
