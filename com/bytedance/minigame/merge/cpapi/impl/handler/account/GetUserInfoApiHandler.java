package com.bytedance.minigame.merge.cpapi.impl.handler.account;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.helper.callback.SimpleDataFetchListenerWrapper;
import com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService;
import com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetUserInfoApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetUserInfoApiHandler extends AbsGetUserInfoApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetUserInfoApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetUserInfoApiHandler
    public void handleApi(AbsGetUserInfoApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        boolean zHasWhiteListApiPermission = ((PermissionService) getContext().getService(PermissionService.class)).hasWhiteListApiPermission(getApiName());
        AccountService accountService = (AccountService) getContext().getService(AccountService.class);
        Boolean bool = paramParser.withCredentials;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.withCredentials");
        boolean zBooleanValue = bool.booleanValue();
        Boolean bool2 = paramParser.withRealNameAuthenticationInfo;
        Intrinsics.checkNotNullExpressionValue(bool2, "paramParser.withRealNameAuthenticationInfo");
        accountService.getServerUserInfo(zBooleanValue, bool2.booleanValue(), zHasWhiteListApiPermission, new SimpleDataFetchListenerWrapper<AccountService.ServerUserInfo>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.account.GetUserInfoApiHandler.handleApi.1
            {
                super(GetUserInfoApiHandler.this);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
            public void onSuccess(AccountService.ServerUserInfo data) {
                Intrinsics.checkNotNullParameter(data, "data");
                GetUserInfoApiHandler getUserInfoApiHandler = GetUserInfoApiHandler.this;
                AbsGetUserInfoApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetUserInfoApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.userInfo(data.getUserInfo());
                callbackParamBuilderCreate.rawData(data.getRawData());
                callbackParamBuilderCreate.encryptedData(data.getEncryptedData());
                callbackParamBuilderCreate.iv(data.getIv());
                callbackParamBuilderCreate.signature(data.getSignature());
                callbackParamBuilderCreate.cloudId(data.getCloudId());
                callbackParamBuilderCreate.realNameAuthenticationStatus(data.getRealNameAuthenticationStatus());
                getUserInfoApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }
        });
    }
}
