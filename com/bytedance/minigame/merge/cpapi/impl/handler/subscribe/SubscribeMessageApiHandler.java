package com.bytedance.minigame.merge.cpapi.impl.handler.subscribe;

import android.util.ArrayMap;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.MiniAppSubscribeMessageService;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.entity.SubscribeMsgError;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRequestSubscribeMessageApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public class SubscribeMessageApiHandler extends AbsRequestSubscribeMessageApiHandler {

    /* renamed from: com.bytedance.minigame.merge.cpapi.impl.handler.subscribe.SubscribeMessageApiHandler$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$minigame$merge$appbase$service$protocol$subscribe$entity$SubscribeMsgError;

        static {
            int[] iArr = new int[SubscribeMsgError.values().length];
            $SwitchMap$com$bytedance$minigame$merge$appbase$service$protocol$subscribe$entity$SubscribeMsgError = iArr;
            try {
                iArr[SubscribeMsgError.TEMPLATE_INVALID.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.sub.SubscribeMessageApiHandler$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$merge$appbase$service$protocol$subscribe$entity$SubscribeMsgError[SubscribeMsgError.TEMPLATE_TYPE_MIXED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.sub.SubscribeMessageApiHandler$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$merge$appbase$service$protocol$subscribe$entity$SubscribeMsgError[SubscribeMsgError.NETWORK_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.sub.SubscribeMessageApiHandler$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$merge$appbase$service$protocol$subscribe$entity$SubscribeMsgError[SubscribeMsgError.SERVER_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.sub.SubscribeMessageApiHandler$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$merge$appbase$service$protocol$subscribe$entity$SubscribeMsgError[SubscribeMsgError.AUTH_DENY.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.sub.SubscribeMessageApiHandler$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$merge$appbase$service$protocol$subscribe$entity$SubscribeMsgError[SubscribeMsgError.LOGIN_DENY.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.mi.me.cp.im.ha.sub.SubscribeMessageApiHandler$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$merge$appbase$service$protocol$subscribe$entity$SubscribeMsgError[SubscribeMsgError.COUNT_OUT_OF_LIMIT.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.b.mi.me.cp.im.ha.sub.SubscribeMessageApiHandler$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$merge$appbase$service$protocol$subscribe$entity$SubscribeMsgError[SubscribeMsgError.MAIN_SWITCH_OFF.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.b.mi.me.cp.im.ha.sub.SubscribeMessageApiHandler$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$merge$appbase$service$protocol$subscribe$entity$SubscribeMsgError[SubscribeMsgError.TEMPLATES_SWITCHES_ALL_OFF.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
                CatcherTrace.reportThrowable(e9, "c.b.mi.me.cp.im.ha.sub.SubscribeMessageApiHandler$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$merge$appbase$service$protocol$subscribe$entity$SubscribeMsgError[SubscribeMsgError.UNSUPPORTED.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
                CatcherTrace.reportThrowable(e10, "c.b.mi.me.cp.im.ha.sub.SubscribeMessageApiHandler$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$merge$appbase$service$protocol$subscribe$entity$SubscribeMsgError[SubscribeMsgError.FORBIDDEN.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
                CatcherTrace.reportThrowable(e11, "c.b.mi.me.cp.im.ha.sub.SubscribeMessageApiHandler$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$merge$appbase$service$protocol$subscribe$entity$SubscribeMsgError[SubscribeMsgError.FREQUENCY_CONTROL.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
                CatcherTrace.reportThrowable(e12, "c.b.mi.me.cp.im.ha.sub.SubscribeMessageApiHandler$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$merge$appbase$service$protocol$subscribe$entity$SubscribeMsgError[SubscribeMsgError.USER_CANCEL.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
                CatcherTrace.reportThrowable(e13, "c.b.mi.me.cp.im.ha.sub.SubscribeMessageApiHandler$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static class ErrCodeCompat {
        public static SandboxJsonObject createCallbackData(int i) {
            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
            sandboxJsonObject.put("errCode", Integer.valueOf(i));
            return sandboxJsonObject;
        }

        public static SandboxJsonObject createCallbackData(SubscribeMsgError subscribeMsgError) {
            int i;
            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
            switch (AnonymousClass2.$SwitchMap$com$bytedance$minigame$merge$appbase$service$protocol$subscribe$entity$SubscribeMsgError[subscribeMsgError.ordinal()]) {
                case 1:
                    i = 1004;
                    break;
                case 2:
                    i = 1005;
                    break;
                case 3:
                    i = 2001;
                    break;
                case 4:
                    i = 2002;
                    break;
                case 5:
                    i = 3001;
                    break;
                case 6:
                    i = 3002;
                    break;
                case 7:
                    i = 4001;
                    break;
                case 8:
                    i = 4002;
                    break;
                case 9:
                    i = 4003;
                    break;
                case 10:
                default:
                    i = -1;
                    break;
                case 11:
                    i = 4004;
                    break;
            }
            sandboxJsonObject.put("errCode", Integer.valueOf(i));
            return sandboxJsonObject;
        }

        public static ApiCallbackData createCallbackData(ResultType resultType, String str, String str2) {
            if (resultType == ResultType.ERROR_INTERNAL_ERROR) {
                ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(str, CallbackDataHelper.internalErrorExtraInfo(str2), 10401);
                builderCreateFail.appendResponseData("errCode", 5001);
                return builderCreateFail.build();
            }
            if (resultType == ResultType.ERROR_FEATURE_NOT_SUPPORTED) {
                ApiCallbackData.Builder builderCreateFail2 = ApiCallbackData.Builder.createFail(str, "feature is not supported in app", 10301);
                builderCreateFail2.appendResponseData("errCode", 4005);
                return builderCreateFail2.build();
            }
            return null;
        }
    }

    public SubscribeMessageApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRequestSubscribeMessageApiHandler
    public void handleApi(AbsRequestSubscribeMessageApiHandler.ParamParser paramParser, final ApiInvokeInfo apiInvokeInfo) {
        JSONArray jSONArray = paramParser.tmplIds;
        if (jSONArray != null && jSONArray.length() > 0 && (jSONArray.opt(0) instanceof String)) {
            if (jSONArray.length() > 3) {
                callbackTemplateCountOverflowed(ErrCodeCompat.createCallbackData(1003));
                return;
            } else {
                ((MiniAppSubscribeMessageService) getContext().getService(MiniAppSubscribeMessageService.class)).requestSubScribeMessage(jSONArray, new ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.subscribe.SubscribeMessageApiHandler.1
                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                    public void onCommonError(ExtendDataFetchResult<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchResult) {
                        String errMsg = extendDataFetchResult.getErrMsg();
                        if (errMsg == null) {
                            errMsg = "";
                        }
                        ApiCallbackData apiCallbackDataCreateCallbackData = ErrCodeCompat.createCallbackData(extendDataFetchResult.getResultType(), SubscribeMessageApiHandler.this.getApiName(), errMsg);
                        if (apiCallbackDataCreateCallbackData != null) {
                            apiInvokeInfo.triggerAsyncApiCallback(apiCallbackDataCreateCallbackData);
                        } else {
                            apiInvokeInfo.triggerAsyncApiCallback(SubscribeMessageApiHandler.this.buildCommonError(extendDataFetchResult));
                        }
                    }

                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                    public void onSuccess(ArrayMap<String, String> arrayMap) {
                        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                        if (arrayMap != null && !arrayMap.isEmpty()) {
                            for (Map.Entry<String, String> entry : arrayMap.entrySet()) {
                                sandboxJsonObject.put(entry.getKey(), entry.getValue());
                            }
                        }
                        SubscribeMessageApiHandler.this.callbackOk(sandboxJsonObject);
                    }

                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                    public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendDataFetchResult extendDataFetchResult) {
                        onBusinessError((SubscribeMsgError) r1, (ExtendDataFetchResult<ArrayMap<String, String>, SubscribeMsgError>) extendDataFetchResult);
                    }

                    public void onBusinessError(SubscribeMsgError subscribeMsgError, ExtendDataFetchResult<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchResult) {
                        SandboxJsonObject sandboxJsonObjectCreateCallbackData = ErrCodeCompat.createCallbackData(subscribeMsgError);
                        switch (AnonymousClass2.$SwitchMap$com$bytedance$minigame$merge$appbase$service$protocol$subscribe$entity$SubscribeMsgError[subscribeMsgError.ordinal()]) {
                            case 1:
                                SubscribeMessageApiHandler.this.callbackTemplateInvalid(sandboxJsonObjectCreateCallbackData);
                                break;
                            case 2:
                                SubscribeMessageApiHandler.this.callbackTemplateTypeMixed(sandboxJsonObjectCreateCallbackData);
                                break;
                            case 3:
                                SubscribeMessageApiHandler.this.callbackNetworkError(sandboxJsonObjectCreateCallbackData);
                                break;
                            case 4:
                                SubscribeMessageApiHandler.this.callbackServerError(sandboxJsonObjectCreateCallbackData);
                                break;
                            case 5:
                                SubscribeMessageApiHandler.this.callbackAuthDenied(sandboxJsonObjectCreateCallbackData);
                                break;
                            case 6:
                                SubscribeMessageApiHandler.this.callbackLoginDenied(sandboxJsonObjectCreateCallbackData);
                                break;
                            case 7:
                                SubscribeMessageApiHandler.this.callbackAuthCountOverflowed(sandboxJsonObjectCreateCallbackData);
                                break;
                            case 8:
                                SubscribeMessageApiHandler.this.callbackMainSwitchOff(sandboxJsonObjectCreateCallbackData);
                                break;
                            case 9:
                                SubscribeMessageApiHandler.this.callbackTemplateSwitchOff(sandboxJsonObjectCreateCallbackData);
                                break;
                            case 10:
                                ApiCallbackData apiCallbackDataCreateCallbackData = ErrCodeCompat.createCallbackData(ResultType.ERROR_FEATURE_NOT_SUPPORTED, SubscribeMessageApiHandler.this.getApiName(), "");
                                if (apiCallbackDataCreateCallbackData != null) {
                                    apiInvokeInfo.triggerAsyncApiCallback(apiCallbackDataCreateCallbackData);
                                    break;
                                } else {
                                    SubscribeMessageApiHandler.this.callbackUnknownError("onBusinessError");
                                    break;
                                }
                            case 11:
                                SubscribeMessageApiHandler.this.callbackTemplateForbidden(sandboxJsonObjectCreateCallbackData);
                                break;
                            case 12:
                                SubscribeMessageApiHandler.this.callbackFrequencyControl(sandboxJsonObjectCreateCallbackData);
                                break;
                            case 13:
                                SubscribeMessageApiHandler.this.callbackUserCancel(sandboxJsonObjectCreateCallbackData);
                                break;
                        }
                    }
                });
                return;
            }
        }
        callbackInvalidParams(ErrCodeCompat.createCallbackData(1002));
    }
}
