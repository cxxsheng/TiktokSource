package com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.account;

import X.C473260IaP;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.SimpleDataFetchListenerWrapper;
import com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService;
import com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsGetUserInfoApiHandler;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.tt.miniapphost.util.TimeMeter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetUserInfoApiHandler extends AbsGetUserInfoApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetUserInfoApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsGetUserInfoApiHandler
    public void handleApi(AbsGetUserInfoApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        final String str;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final long jCurrentMillis = TimeMeter.currentMillis();
        BdpPermission bdpPermission = MiniAppPermissions.USER_INFO;
        final String str2 = "mp_get_user_info_result";
        GetUserInfoHelper getUserInfoHelper = GetUserInfoHelper.INSTANCE;
        BdpAppContext context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        boolean zIsGetUserInfoNewLogic = getUserInfoHelper.isGetUserInfoNewLogic(context);
        if (zIsGetUserInfoNewLogic) {
            str = "anonymous";
        } else {
            str = "real";
        }
        Boolean bool = paramParser.withCredentials;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.withCredentials");
        final boolean zBooleanValue = bool.booleanValue();
        C473260IaP c473260IaP = new C473260IaP("mp_get_user_info", getContext(), null, null);
        c473260IaP.LIZIZ(str, "user_info_type");
        c473260IaP.LIZIZ(Boolean.valueOf(zBooleanValue), "with_credentials");
        c473260IaP.LIZ();
        ((UserInfoManager) getContext().getService(UserInfoManager.class)).getServerUserInfo(bdpPermission, zBooleanValue, ((PermissionService) getContext().getService(PermissionService.class)).hasWhiteListApiPermission(getApiName()), zIsGetUserInfoNewLogic, true, new SimpleDataFetchListenerWrapper<AccountService.ServerUserInfo>() { // from class: com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.account.GetUserInfoApiHandler.handleApi.1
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
                C473260IaP c473260IaP2 = new C473260IaP(str2, GetUserInfoApiHandler.this.getContext(), null, null);
                c473260IaP2.LIZ.kv("duration", Long.valueOf(TimeMeter.currentMillis() - jCurrentMillis));
                c473260IaP2.LIZIZ(str, "user_info_type");
                c473260IaP2.LIZIZ(Boolean.valueOf(zBooleanValue), "with_credentials");
                c473260IaP2.LIZ();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(GetUserInfoApiHandler.this);
            }
        });
    }
}
