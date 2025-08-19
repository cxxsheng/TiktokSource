package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AbsShareAppMessageDirectlyApiHandler extends AbsGameAsyncApiHandler {
    public abstract void handleApi(ParamParser paramParser, ApiInvokeInfo apiInvokeInfo);

    public final void callbackCannotAutoShare() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "can not be shared without clicking by user", 21102, 79, "D").build());
    }

    public final void callbackNoPermissionToShareRecordScreenVideo() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "no permission to share video from record screen", 21106, 90, "D").build());
    }

    public final void callbackShareCancel() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "cancel", 10502, 95, "U").build());
    }

    public final void callbackShareImgNotSupport() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "share image feature not support", 21112, 81, "D").build());
    }

    public final void callbackSharePermissionDenied() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "share permission denied", 21111, 7, "D").build());
    }

    public final void callbackStickerIdAndCutTemplateIdBothExist() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "stickerId and cutTemplateId are mutually exclusive", 21107, 8, "D").build());
    }

    public final void callbackUseCutTemplateFail() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "use cut template fail", 21110, 6, "D").build());
    }

    public final void callbackChannelBlock(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("permission denied,channel: %s", str), 21101, 1, "D").build());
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

    public final void callbackCutTemplateIdUnavailable(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("cutTemplateId unavailable %s", str), 21109, 10, "D").build());
    }

    public final void callbackFileNotExist(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "file not exist path";
        } else {
            str2 = String.format("file not exist path:%s", str);
        }
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), str2, 21103, 2, "D").build());
    }

    public final void callbackFileNotReadable(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "file not readable path";
        } else {
            str2 = String.format("file not readable path:%s", str);
        }
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), str2, 21104, 3, "D").build());
    }

    public final void callbackStickerIdUnavailable(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("stickerId unavailable %s", str), 21108, 9, "D").build());
    }

    public final void callbackVideoFileTooShort(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("video file is too short path:%s", str), 21105, 4, "D").build());
    }

    public AbsShareAppMessageDirectlyApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    public final class ParamParser {
        public final String channel;
        public final String desc;
        public final String entryPath;
        public ApiCallbackData errorCallbackData;
        public final JSONObject extra;
        public final String imageUrl;
        public final String linkTitle;
        public final String path;
        public final String query;
        public final String templateId;
        public final String title;
        public final Boolean withShareTicket;

        public ParamParser(ApiInvokeInfo apiInvokeInfo) {
            apiInvokeInfo.getApiName();
            Object param = apiInvokeInfo.getParam("channel", String.class);
            if (param instanceof String) {
                this.channel = (String) param;
            } else {
                this.channel = null;
            }
            Object param2 = apiInvokeInfo.getParam(MiPushMessage.KEY_TITLE, String.class);
            if (param2 instanceof String) {
                this.title = (String) param2;
            } else {
                this.title = null;
            }
            Object param3 = apiInvokeInfo.getParam("desc", String.class);
            if (param3 instanceof String) {
                this.desc = (String) param3;
            } else {
                this.desc = null;
            }
            Object param4 = apiInvokeInfo.getParam("imageUrl", String.class);
            if (param4 instanceof String) {
                this.imageUrl = (String) param4;
            } else {
                this.imageUrl = null;
            }
            Object param5 = apiInvokeInfo.getParam("templateId", String.class);
            if (param5 instanceof String) {
                this.templateId = (String) param5;
            } else {
                this.templateId = null;
            }
            Object param6 = apiInvokeInfo.getParam("query", String.class);
            if (param6 instanceof String) {
                this.query = (String) param6;
            } else {
                this.query = null;
            }
            Object param7 = apiInvokeInfo.getParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, String.class);
            if (param7 instanceof String) {
                this.path = (String) param7;
            } else {
                this.path = null;
            }
            Object param8 = apiInvokeInfo.getParam("entryPath", String.class);
            if (param8 instanceof String) {
                this.entryPath = (String) param8;
            } else {
                this.entryPath = null;
            }
            Object param9 = apiInvokeInfo.getParam("linkTitle", String.class);
            if (param9 instanceof String) {
                this.linkTitle = (String) param9;
            } else {
                this.linkTitle = null;
            }
            Object param10 = apiInvokeInfo.getParam("withShareTicket", Boolean.class);
            if (param10 instanceof Boolean) {
                this.withShareTicket = (Boolean) param10;
            } else {
                this.withShareTicket = Boolean.FALSE;
            }
            Object param11 = apiInvokeInfo.getParam(MiPushMessage.KEY_EXTRA, JSONObject.class);
            if (param11 instanceof JSONObject) {
                this.extra = (JSONObject) param11;
            } else {
                this.extra = null;
            }
        }
    }
}
