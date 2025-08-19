package com.bytedance.minigame.merge.cpapi.impl.handler.account;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper;
import com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService;
import com.bytedance.minigame.merge.appbase.service.protocol.account.constant.PhoneNumberConstant;
import com.bytedance.minigame.merge.appbase.service.protocol.account.manager.IPhoneNumberManager;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.Abs_webviewGetPhoneNumberApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetPhoneNumberApiHandler extends Abs_webviewGetPhoneNumberApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetPhoneNumberApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.Abs_webviewGetPhoneNumberApiHandler
    public void handleApi(Abs_webviewGetPhoneNumberApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        IPhoneNumberManager phoneNumberManager = ((AccountService) getContext().getService(AccountService.class)).getPhoneNumberManager();
        Boolean bool = paramParser.disableBindPhoneNumber;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.disableBindPhoneNumber");
        phoneNumberManager.getBindPhoneNumber(bool.booleanValue(), new ExtendDataFetchListenerWrapper<IPhoneNumberManager.EncryptedPhoneNumberInfo, PhoneNumberConstant.GetBindPhoneNumberFailType>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.account.GetPhoneNumberApiHandler.handleApi.1

            /* renamed from: com.bytedance.minigame.merge.cpapi.impl.handler.account.GetPhoneNumberApiHandler$handleApi$1$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[PhoneNumberConstant.GetBindPhoneNumberFailType.values().length];
                    try {
                        iArr[PhoneNumberConstant.GetBindPhoneNumberFailType.AUTH_DENY.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.ac.GetPhoneNumberApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[PhoneNumberConstant.GetBindPhoneNumberFailType.UN_SUPPORT.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.ac.GetPhoneNumberApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[PhoneNumberConstant.GetBindPhoneNumberFailType.PLATFORM_AUTH_DENY.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.ac.GetPhoneNumberApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[PhoneNumberConstant.GetBindPhoneNumberFailType.INTERNAL_ERROR.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.ac.GetPhoneNumberApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[PhoneNumberConstant.GetBindPhoneNumberFailType.NOT_LOGIN.ordinal()] = 5;
                    } catch (NoSuchFieldError e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.ac.GetPhoneNumberApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[PhoneNumberConstant.GetBindPhoneNumberFailType.NOT_BIND_PHONE_NUMBER.ordinal()] = 6;
                    } catch (NoSuchFieldError e6) {
                        CatcherTrace.reportThrowable(e6, "c.b.mi.me.cp.im.ha.ac.GetPhoneNumberApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                super(GetPhoneNumberApiHandler.this);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public void onSuccess(IPhoneNumberManager.EncryptedPhoneNumberInfo data) {
                Intrinsics.checkNotNullParameter(data, "data");
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                sandboxJsonObject.put("iv", data.getIv());
                sandboxJsonObject.put("encryptedData", data.getEncryptedData());
                String cloudId = data.getCloudId();
                if (cloudId != null) {
                    sandboxJsonObject.put("cloudId", cloudId);
                }
                GetPhoneNumberApiHandler getPhoneNumberApiHandler = GetPhoneNumberApiHandler.this;
                Abs_webviewGetPhoneNumberApiHandler.CallbackParamBuilder callbackParamBuilderCreate = Abs_webviewGetPhoneNumberApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.detail(sandboxJsonObject.toJson());
                getPhoneNumberApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendDataFetchResult extendDataFetchResult) {
                onBusinessError((PhoneNumberConstant.GetBindPhoneNumberFailType) r1, (ExtendDataFetchResult<IPhoneNumberManager.EncryptedPhoneNumberInfo, PhoneNumberConstant.GetBindPhoneNumberFailType>) extendDataFetchResult);
            }

            public void onBusinessError(PhoneNumberConstant.GetBindPhoneNumberFailType failType, ExtendDataFetchResult<IPhoneNumberManager.EncryptedPhoneNumberInfo, PhoneNumberConstant.GetBindPhoneNumberFailType> operateResult) {
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                switch (WhenMappings.$EnumSwitchMapping$0[failType.ordinal()]) {
                    case 1:
                        GetPhoneNumberApiHandler.this.callbackAuthDeny();
                        break;
                    case 2:
                        GetPhoneNumberApiHandler.this.callbackFeatureNotSupport();
                        break;
                    case 3:
                        GetPhoneNumberApiHandler.this.callbackPlatformAuthDeny();
                        break;
                    case 4:
                        GetPhoneNumberApiHandler.this.callbackInternalError();
                        break;
                    case 5:
                        GetPhoneNumberApiHandler.this.callbackNotLogin();
                        break;
                    case 6:
                        GetPhoneNumberApiHandler.this.callbackNotBindPhoneNumber();
                        break;
                    default:
                        GetPhoneNumberApiHandler.this.callbackUnknownError("onGetBindPhoneNumberFail");
                        break;
                }
            }
        });
    }
}
