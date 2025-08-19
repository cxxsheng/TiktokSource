package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AbsOperateDxppTaskApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public static final class CallbackParamBuilder {
        public final SandboxJsonObject params = new SandboxJsonObject();

        public SandboxJsonObject build() {
            return this.params;
        }

        public static CallbackParamBuilder create() {
            return new CallbackParamBuilder();
        }

        public CallbackParamBuilder data(JSONObject jSONObject) {
            this.params.put("data", jSONObject);
            return this;
        }
    }

    public final void callbackGetTaskFailure() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "get task failure", 21300).build());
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

    public AbsOperateDxppTaskApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final String app_name;
        public final JSONArray backup_urls;
        public final String download_url;
        public ApiCallbackData errorCallbackData;
        public final JSONObject extra;
        public final String guid;
        public final String icon;
        public final Long id;
        public final String operation;
        public final String pkg_name;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("id", Long.class);
            if (param instanceof Long) {
                this.id = (Long) param;
            } else {
                this.id = null;
            }
            Object param2 = apiInvokeInfo.getParam("guid", String.class);
            if (param2 instanceof String) {
                this.guid = (String) param2;
            } else {
                if (param2 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "guid");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "guid", "String");
                }
                this.guid = null;
            }
            Object param3 = apiInvokeInfo.getParam("app_name", String.class);
            if (param3 instanceof String) {
                this.app_name = (String) param3;
            } else {
                if (param3 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "app_name");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "app_name", "String");
                }
                this.app_name = null;
            }
            Object param4 = apiInvokeInfo.getParam("pkg_name", String.class);
            if (param4 instanceof String) {
                this.pkg_name = (String) param4;
            } else {
                if (param4 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "pkg_name");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "pkg_name", "String");
                }
                this.pkg_name = null;
            }
            Object param5 = apiInvokeInfo.getParam("icon", String.class);
            if (param5 instanceof String) {
                this.icon = (String) param5;
            } else {
                this.icon = null;
            }
            Object param6 = apiInvokeInfo.getParam("download_url", String.class);
            if (param6 instanceof String) {
                this.download_url = (String) param6;
            } else {
                if (param6 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "download_url");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "download_url", "String");
                }
                this.download_url = null;
            }
            Object param7 = apiInvokeInfo.getParam("backup_urls", JSONArray.class);
            if (param7 instanceof JSONArray) {
                this.backup_urls = (JSONArray) param7;
            } else {
                this.backup_urls = null;
            }
            Object param8 = apiInvokeInfo.getParam(MiPushMessage.KEY_EXTRA, JSONObject.class);
            if (param8 instanceof JSONObject) {
                this.extra = (JSONObject) param8;
            } else {
                this.extra = null;
            }
            Object param9 = apiInvokeInfo.getParam("operation", String.class);
            if (param9 instanceof String) {
                this.operation = (String) param9;
            } else {
                if (param9 == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "operation");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "operation", "String");
                }
                this.operation = null;
            }
            String str = this.operation;
            if (str != null && !"resume".equals(str) && !"pause".equals(this.operation) && !"cancel".equals(this.operation)) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamInvalid(apiName, "operation");
            }
        }
    }
}
