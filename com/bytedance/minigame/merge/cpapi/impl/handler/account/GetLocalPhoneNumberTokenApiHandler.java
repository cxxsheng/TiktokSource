package com.bytedance.minigame.merge.cpapi.impl.handler.account;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.SimpleDataFetchListenerWrapper;
import com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService;
import com.bytedance.minigame.merge.appbase.service.protocol.account.manager.IPhoneNumberManager;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetLocalPhoneNumberTokenApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetLocalPhoneNumberTokenApiHandler extends AbsGetLocalPhoneNumberTokenApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        IPhoneNumberManager phoneNumberManager = ((AccountService) getContext().getService(AccountService.class)).getPhoneNumberManager();
        SimpleDataFetchListenerWrapper<IPhoneNumberManager.LocalPhoneNumberToken> simpleDataFetchListenerWrapper = new SimpleDataFetchListenerWrapper<IPhoneNumberManager.LocalPhoneNumberToken>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.account.GetLocalPhoneNumberTokenApiHandler.handleApi.1
            {
                super(GetLocalPhoneNumberTokenApiHandler.this);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
            public void onSuccess(IPhoneNumberManager.LocalPhoneNumberToken data) {
                Intrinsics.checkNotNullParameter(data, "data");
                GetLocalPhoneNumberTokenApiHandler getLocalPhoneNumberTokenApiHandler = GetLocalPhoneNumberTokenApiHandler.this;
                AbsGetLocalPhoneNumberTokenApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetLocalPhoneNumberTokenApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.verifyToken(data.getVerifyToken());
                callbackParamBuilderCreate.from(data.getFrom());
                callbackParamBuilderCreate.code(Integer.valueOf(data.getCode()));
                getLocalPhoneNumberTokenApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }
        };
        String appId = getContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        phoneNumberManager.getLocalPhoneNumberToken(simpleDataFetchListenerWrapper, appId);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetLocalPhoneNumberTokenApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
