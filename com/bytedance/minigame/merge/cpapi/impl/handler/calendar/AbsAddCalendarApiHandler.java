package com.bytedance.minigame.merge.cpapi.impl.handler.calendar;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes30.dex */
public abstract class AbsAddCalendarApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackFail() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "add calendar fail", 21303).build());
    }

    public final void callbackGetAccount() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "add callbackGetAccount fail", 21305).build());
    }

    public final void callbackPermissionDenied() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "system auth deny", 21301).build());
    }

    public final void callbackTimeout() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "get results timed out", 21302).build());
    }

    public final void callbackUpdateDenied() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "update deny", 21304).build());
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

    public AbsAddCalendarApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public Boolean alarm;
        public Long alarmOffset;
        public Boolean allDay;
        public String description;
        public Long endTime;
        public ApiCallbackData errorCallbackData;
        public String location;
        public Long repeatEndTime;
        public String repeatInterval;
        public final Integer repeatStep;
        public Long startTime;
        public String title;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            this.allDay = Boolean.FALSE;
            this.description = null;
            this.location = null;
            this.endTime = null;
            this.alarm = Boolean.TRUE;
            this.alarmOffset = 0L;
            this.repeatInterval = null;
            this.repeatEndTime = 0L;
            String apiName = apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam(MiPushMessage.KEY_TITLE, String.class);
            if (param instanceof String) {
                this.title = (String) param;
            } else if (param == null) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, MiPushMessage.KEY_TITLE);
            } else {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, MiPushMessage.KEY_TITLE, "String");
            }
            Object param2 = apiInvokeInfo.getParam("startTime", Double.class);
            if (param2 instanceof Double) {
                this.startTime = Long.valueOf(Math.round(((Double) param2).doubleValue() * 1000.0d));
            } else if (param2 == null) {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "startTime");
            } else {
                this.errorCallbackData = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "startTime", "Long");
            }
            Object param3 = apiInvokeInfo.getParam("allDay", Boolean.class);
            if (param3 instanceof Boolean) {
                this.allDay = (Boolean) param3;
            }
            Object param4 = apiInvokeInfo.getParam(MiPushMessage.KEY_DESC, String.class);
            if (param4 instanceof String) {
                this.description = (String) param4;
            }
            Object param5 = apiInvokeInfo.getParam("location", String.class);
            if (param5 instanceof String) {
                this.location = (String) param5;
            }
            Object param6 = apiInvokeInfo.getParam("endTime", Double.class);
            if (param6 instanceof Double) {
                this.endTime = Long.valueOf(Math.round(((Double) param6).doubleValue() * 1000.0d));
            } else {
                this.endTime = this.startTime;
            }
            Object param7 = apiInvokeInfo.getParam("alarm", Boolean.class);
            if (param7 instanceof Boolean) {
                this.alarm = (Boolean) param7;
            }
            Object param8 = apiInvokeInfo.getParam("alarmOffset", Long.class);
            if (param8 instanceof Long) {
                this.alarmOffset = (Long) param8;
            }
            Object param9 = apiInvokeInfo.getParam("repeatInterval", String.class);
            if (param9 instanceof String) {
                this.repeatInterval = (String) param9;
            } else {
                this.repeatInterval = "never";
            }
            Object param10 = apiInvokeInfo.getParam("repeatStep", Integer.class);
            if (param10 instanceof Integer) {
                this.repeatStep = (Integer) param10;
            } else {
                this.repeatStep = 1;
            }
            Object param11 = apiInvokeInfo.getParam("repeatEndTime", Long.class);
            if (param11 instanceof Long) {
                this.repeatEndTime = Long.valueOf(((Long) param11).longValue() * 1000);
            } else {
                this.repeatEndTime = 0L;
            }
        }
    }
}
