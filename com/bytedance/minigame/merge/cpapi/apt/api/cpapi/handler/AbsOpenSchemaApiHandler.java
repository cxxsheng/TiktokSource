package com.bytedance.minigame.merge.cpapi.apt.api.cpapi.handler;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* loaded from: classes4.dex */
public abstract class AbsOpenSchemaApiHandler extends AbsGameAsyncApiHandler {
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

    public final void callbackInvalidDomain(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("not in valid domains, schema == %s", str), 21100, 20, "D").build());
    }

    public final void callbackInvalidMiniProgramAppId(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("not in valid appIds, schema == %s", str), 21101, 21, "D").build());
    }

    public AbsOpenSchemaApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final void callbackHostCannotOpenSchema(String str, String str2) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("host cannot open schema failInfo: %s, schema == %s", str, str2), 21102, 22, "F").build());
    }

    public final class ParamParser {
        public final Integer delayTime;
        public ApiCallbackData errorCallbackData;
        public final Boolean forceColdBoot;
        public final Boolean ignoreMultiJump;
        public final Boolean inCurrentTask;
        public final Boolean killCurrentProcess;
        public final Boolean needTurnToPortrait;
        public final String schema;
        public final Integer toolbarStyle;
        public final Boolean withoutMiddleActivity;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("schema", String.class);
            if (param instanceof String) {
                this.schema = (String) param;
            } else {
                if (param == null) {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "schema");
                } else {
                    this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "schema", "String");
                }
                this.schema = null;
            }
            Object param2 = apiInvokeInfo.getParam("killCurrentProcess", Boolean.class);
            if (param2 instanceof Boolean) {
                this.killCurrentProcess = (Boolean) param2;
            } else {
                this.killCurrentProcess = Boolean.FALSE;
            }
            Object param3 = apiInvokeInfo.getParam("forceColdBoot", Boolean.class);
            if (param3 instanceof Boolean) {
                this.forceColdBoot = (Boolean) param3;
            } else {
                this.forceColdBoot = Boolean.FALSE;
            }
            Object param4 = apiInvokeInfo.getParam("toolbarStyle", Integer.class);
            if (param4 instanceof Integer) {
                this.toolbarStyle = (Integer) param4;
            } else {
                this.toolbarStyle = 0;
            }
            Object param5 = apiInvokeInfo.getParam("inCurrentTask", Boolean.class);
            if (param5 instanceof Boolean) {
                this.inCurrentTask = (Boolean) param5;
            } else {
                this.inCurrentTask = Boolean.FALSE;
            }
            Object param6 = apiInvokeInfo.getParam("ignoreMultiJump", Boolean.class);
            if (param6 instanceof Boolean) {
                this.ignoreMultiJump = (Boolean) param6;
            } else {
                this.ignoreMultiJump = Boolean.FALSE;
            }
            Object param7 = apiInvokeInfo.getParam("needTurnToPortrait", Boolean.class);
            if (param7 instanceof Boolean) {
                this.needTurnToPortrait = (Boolean) param7;
            } else {
                this.needTurnToPortrait = Boolean.FALSE;
            }
            Object param8 = apiInvokeInfo.getParam("withoutMiddleActivity", Boolean.class);
            if (param8 instanceof Boolean) {
                this.withoutMiddleActivity = (Boolean) param8;
            } else {
                this.withoutMiddleActivity = Boolean.FALSE;
            }
            Object param9 = apiInvokeInfo.getParam("delayTime", Boolean.class);
            if (param9 instanceof Integer) {
                this.delayTime = (Integer) param9;
            } else {
                this.delayTime = Integer.valueOf(LivePhotoEditExperiments.DEFAULT);
            }
        }
    }
}
