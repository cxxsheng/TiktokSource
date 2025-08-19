package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public abstract class AbsGetAppInfoSyncApiHandler extends AbsGameSyncApiHandler {
    public abstract ApiCallbackData handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder appId(String str) {
            this.params.put("appId", str);
            return this;
        }

        public CallbackParamBuilder blackList(JSONArray jSONArray) {
            this.params.put("blackList", jSONArray);
            return this;
        }

        public CallbackParamBuilder defaultStartPage(String str) {
            this.params.put("defaultStartPage", str);
            return this;
        }

        public CallbackParamBuilder icon(String str) {
            this.params.put("icon", str);
            return this;
        }

        public CallbackParamBuilder isInner(Boolean bool) {
            this.params.put("isInner", bool);
            return this;
        }

        public CallbackParamBuilder isTeenMode(Boolean bool) {
            this.params.put("isTeenMode", bool);
            return this;
        }

        public CallbackParamBuilder isTrial(Boolean bool) {
            this.params.put("isTrial", bool);
            return this;
        }

        public CallbackParamBuilder isTrialAvailable(Boolean bool) {
            this.params.put("isTrialAvailable", bool);
            return this;
        }

        public CallbackParamBuilder mpName(String str) {
            this.params.put("mpName", str);
            return this;
        }

        public CallbackParamBuilder mpVersion(String str) {
            this.params.put("mpVersion", str);
            return this;
        }

        public CallbackParamBuilder pkgType(Integer num) {
            this.params.put("pkgType", num);
            return this;
        }

        public CallbackParamBuilder schema(String str) {
            this.params.put("schema", str);
            return this;
        }

        public CallbackParamBuilder session(String str) {
            this.params.put("session", str);
            return this;
        }

        public CallbackParamBuilder techType(Integer num) {
            this.params.put("techType", num);
            return this;
        }

        public CallbackParamBuilder trialBlockList(JSONArray jSONArray) {
            this.params.put("trialBlockList", jSONArray);
            return this;
        }

        public CallbackParamBuilder whiteList(JSONArray jSONArray) {
            this.params.put("whiteList", jSONArray);
            return this;
        }
    }

    public final ApiCallbackData buildNoValidAppInfo() {
        return ApiCallbackData.Builder.createFail(getApiName(), "no valid appInfo", 21100).build();
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        ParamParser paramParser = new ParamParser(apiInvokeInfo);
        ApiCallbackData apiCallbackData = paramParser.errorCallbackData;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        return handleApi(paramParser, apiInvokeInfo);
    }

    public AbsGetAppInfoSyncApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public ApiCallbackData errorCallbackData;
        public final Boolean needSession;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("needSession", Boolean.class);
            if (param instanceof Boolean) {
                this.needSession = (Boolean) param;
            } else {
                this.needSession = Boolean.FALSE;
            }
        }
    }
}
