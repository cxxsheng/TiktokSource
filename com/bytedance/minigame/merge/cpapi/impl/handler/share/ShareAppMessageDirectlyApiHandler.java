package com.bytedance.minigame.merge.cpapi.impl.handler.share;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper;
import com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService;
import com.bytedance.minigame.merge.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.minigame.merge.appbase.service.protocol.share.entity.ShareAppMessageEntity;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsShareAppMessageDirectlyApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ShareAppMessageDirectlyApiHandler extends AbsShareAppMessageDirectlyApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareAppMessageDirectlyApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v5, types: [T, java.lang.Object] */
    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsShareAppMessageDirectlyApiHandler
    public void handleApi(AbsShareAppMessageDirectlyApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) throws JSONException {
        final String strOptString;
        JSONObject jsonObjectCustomField;
        String strOptString2;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = paramParser.channel;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        JSONObject jSONObject = paramParser.extra;
        if (TextUtils.equals(getApiName(), "shareVideo")) {
            objectRef.element = UGCMonitor.TYPE_VIDEO;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            ?? param = apiInvokeInfo.getParam("videoPath", String.class);
            if (param instanceof String) {
                objectRef2.element = param;
            }
            jSONObject.put("videoPath", objectRef2.element);
        } else if (jSONObject != null && jSONObject.has("videoPath")) {
            objectRef2.element = jSONObject.optString("videoPath", "");
        }
        SchemaInfo schemeInfo = getContext().getAppInfo().getSchemeInfo();
        final String strOptString3 = null;
        if (schemeInfo != null && (jsonObjectCustomField = schemeInfo.getJsonObjectCustomField(MiPushMessage.KEY_EXTRA)) != null && (strOptString2 = jsonObjectCustomField.optString("extra_game_launch_from")) != null) {
            if (jSONObject != null) {
                jSONObject.put("extra_game_launch_from", strOptString2);
                strOptString3 = jSONObject.optString("sticker_id");
                strOptString = jSONObject.optString("cutTemplateId");
            }
            strOptString = null;
        } else if (jSONObject != null) {
            strOptString3 = jSONObject.optString("sticker_id");
            strOptString = jSONObject.optString("cutTemplateId");
        } else {
            strOptString = null;
        }
        ShareService shareService = (ShareService) getContext().getService(ShareService.class);
        String str = (String) objectRef.element;
        String str2 = paramParser.title;
        String str3 = paramParser.desc;
        String str4 = paramParser.imageUrl;
        String str5 = paramParser.templateId;
        String str6 = paramParser.query;
        String str7 = paramParser.path;
        String str8 = paramParser.entryPath;
        String str9 = paramParser.linkTitle;
        Boolean bool = paramParser.withShareTicket;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.withShareTicket");
        shareService.shareAppMessage(new ShareAppMessageEntity(str, str2, str3, str4, str5, str6, str7, str8, str9, bool.booleanValue(), jSONObject), apiInvokeInfo.getJsonParams().toString(), new ExtendDataFetchListenerWrapper<SandboxJsonObject, ShareAppMsgError>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.share.ShareAppMessageDirectlyApiHandler.handleApi.1

            /* renamed from: com.bytedance.minigame.merge.cpapi.impl.handler.share.ShareAppMessageDirectlyApiHandler$handleApi$1$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[ShareAppMsgError.values().length];
                    try {
                        iArr[ShareAppMsgError.SHARE_CHANNEL_BLOCK.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ShareAppMsgError.CANNOT_AUTO_SHARE.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ShareAppMsgError.FILE_NOT_EXIST.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ShareAppMsgError.FILE_NOT_READABLE.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ShareAppMsgError.VIDEO_FILE_TOO_SHORT.ordinal()] = 5;
                    } catch (NoSuchFieldError e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ShareAppMsgError.AUTH_DENY.ordinal()] = 6;
                    } catch (NoSuchFieldError e6) {
                        CatcherTrace.reportThrowable(e6, "c.b.mi.me.cp.im.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ShareAppMsgError.NO_PERMISSION_SHARE_RECORD_SCREEN.ordinal()] = 7;
                    } catch (NoSuchFieldError e7) {
                        CatcherTrace.reportThrowable(e7, "c.b.mi.me.cp.im.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ShareAppMsgError.STICKER_ID_AND_CUT_TEMPLATE_ID_BOTH_EXIST.ordinal()] = 8;
                    } catch (NoSuchFieldError e8) {
                        CatcherTrace.reportThrowable(e8, "c.b.mi.me.cp.im.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ShareAppMsgError.STICKER_ID_UNAVAILABLE.ordinal()] = 9;
                    } catch (NoSuchFieldError e9) {
                        CatcherTrace.reportThrowable(e9, "c.b.mi.me.cp.im.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ShareAppMsgError.CUT_TEMPLATE_ID_UNAVAILABLE.ordinal()] = 10;
                    } catch (NoSuchFieldError e10) {
                        CatcherTrace.reportThrowable(e10, "c.b.mi.me.cp.im.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ShareAppMsgError.USE_CUT_TEMPLATE_FAIL.ordinal()] = 11;
                    } catch (NoSuchFieldError e11) {
                        CatcherTrace.reportThrowable(e11, "c.b.mi.me.cp.im.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ShareAppMsgError.PERMISSION_DENIED.ordinal()] = 12;
                    } catch (NoSuchFieldError e12) {
                        CatcherTrace.reportThrowable(e12, "c.b.mi.me.cp.im.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[ShareAppMsgError.SHARE_IMG_NOT_SUPPORT.ordinal()] = 13;
                    } catch (NoSuchFieldError e13) {
                        CatcherTrace.reportThrowable(e13, "c.b.mi.me.cp.im.ha.sha.ShareAppMessageDirectlyApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public void onSuccess(SandboxJsonObject data) {
                Intrinsics.checkNotNullParameter(data, "data");
                ShareAppMessageDirectlyApiHandler.this.callbackOk(data);
            }

            @Override // com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper, com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public void onCommonError(ExtendDataFetchResult<SandboxJsonObject, ShareAppMsgError> operateResult) {
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                if (operateResult.isUserCancelError()) {
                    ShareAppMessageDirectlyApiHandler.this.callbackShareCancel();
                } else {
                    super.onCommonError(operateResult);
                }
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendDataFetchResult extendDataFetchResult) {
                onBusinessError((ShareAppMsgError) r1, (ExtendDataFetchResult<SandboxJsonObject, ShareAppMsgError>) extendDataFetchResult);
            }

            public void onBusinessError(ShareAppMsgError failType, ExtendDataFetchResult<SandboxJsonObject, ShareAppMsgError> operateResult) {
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                switch (WhenMappings.$EnumSwitchMapping$0[failType.ordinal()]) {
                    case 1:
                        ShareAppMessageDirectlyApiHandler.this.callbackChannelBlock(objectRef.element);
                        break;
                    case 2:
                        ShareAppMessageDirectlyApiHandler.this.callbackCannotAutoShare();
                        break;
                    case 3:
                        ShareAppMessageDirectlyApiHandler.this.callbackFileNotExist(objectRef2.element);
                        break;
                    case 4:
                        ShareAppMessageDirectlyApiHandler.this.callbackFileNotReadable(objectRef2.element);
                        break;
                    case 5:
                        ShareAppMessageDirectlyApiHandler.this.callbackVideoFileTooShort(objectRef2.element);
                        break;
                    case 6:
                        ShareAppMessageDirectlyApiHandler.this.callbackAuthDeny();
                        break;
                    case 7:
                        ShareAppMessageDirectlyApiHandler.this.callbackNoPermissionToShareRecordScreenVideo();
                        break;
                    case 8:
                        ShareAppMessageDirectlyApiHandler.this.callbackStickerIdAndCutTemplateIdBothExist();
                        break;
                    case 9:
                        ShareAppMessageDirectlyApiHandler.this.callbackStickerIdUnavailable(strOptString3);
                        break;
                    case 10:
                        ShareAppMessageDirectlyApiHandler.this.callbackCutTemplateIdUnavailable(strOptString);
                        break;
                    case 11:
                        ShareAppMessageDirectlyApiHandler.this.callbackUseCutTemplateFail();
                        break;
                    case 12:
                        ShareAppMessageDirectlyApiHandler.this.callbackSharePermissionDenied();
                        break;
                    case 13:
                        ShareAppMessageDirectlyApiHandler.this.callbackShareImgNotSupport();
                        break;
                    default:
                        ShareAppMessageDirectlyApiHandler.this.callbackUnknownError("onBusinessError unknown biz error");
                        break;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(ShareAppMessageDirectlyApiHandler.this);
            }
        });
    }
}
