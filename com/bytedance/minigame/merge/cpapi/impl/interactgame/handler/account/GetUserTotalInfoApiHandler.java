package com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.account;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.SimpleDataFetchListenerWrapper;
import com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsGetUserTotalInfoApiHandler;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class GetUserTotalInfoApiHandler extends AbsGetUserTotalInfoApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetUserTotalInfoApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsGetUserTotalInfoApiHandler
    public void handleApi(AbsGetUserTotalInfoApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        UserInfoManager userInfoManager = (UserInfoManager) getContext().getService(UserInfoManager.class);
        JSONArray jSONArray = paramParser.agreement;
        Intrinsics.checkNotNullExpressionValue(jSONArray, "paramParser.agreement");
        String str = paramParser.desc;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.desc");
        userInfoManager.getUserTotalInfo(jSONArray, str, new SimpleDataFetchListenerWrapper<AccountService.ServerUserInfo>() { // from class: com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.account.GetUserTotalInfoApiHandler.handleApi.1
            {
                super(GetUserTotalInfoApiHandler.this);
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
            public void onSuccess(AccountService.ServerUserInfo data) {
                Intrinsics.checkNotNullParameter(data, "data");
                GetUserTotalInfoApiHandler getUserTotalInfoApiHandler = GetUserTotalInfoApiHandler.this;
                AbsGetUserTotalInfoApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetUserTotalInfoApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.userInfo(data.getUserInfo());
                callbackParamBuilderCreate.rawData(data.getRawData());
                callbackParamBuilderCreate.encryptedData(data.getEncryptedData());
                callbackParamBuilderCreate.iv(data.getIv());
                callbackParamBuilderCreate.signature(data.getSignature());
                callbackParamBuilderCreate.cloudId(data.getCloudId());
                callbackParamBuilderCreate.phoneNumber(data.getPhoneNumber());
                callbackParamBuilderCreate.did(data.getDid());
                getUserTotalInfoApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }
        });
    }
}
