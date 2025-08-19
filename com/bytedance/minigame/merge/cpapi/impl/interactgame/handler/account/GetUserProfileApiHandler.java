package com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.account;

import X.C0IZ9;
import X.C473260IaP;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.SimpleDataFetchListenerWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService;
import com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsGetUserProfileApiHandler;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.tt.miniapphost.util.TimeMeter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetUserProfileApiHandler extends AbsGetUserProfileApiHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetUserProfileApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsGetUserProfileApiHandler
    public void handleApi(AbsGetUserProfileApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final long jCurrentMillis = TimeMeter.currentMillis();
        BdpPermission bdpPermission = MiniAppPermissions.USER_PROFILE;
        C473260IaP c473260IaP = new C473260IaP("mp_get_user_profile", getContext(), null, null);
        c473260IaP.LIZIZ(Boolean.TRUE, "with_credentials");
        c473260IaP.LIZIZ(paramParser.force, "force");
        c473260IaP.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("force = ");
        sb.append(paramParser.force.booleanValue());
        BdpLogger.d("GetUserProfileApiHandle", StringBuilderCache.release(sb));
        final String str = "mp_get_user_profile_result";
        ((UserInfoManager) getContext().getService(UserInfoManager.class)).getServerUserInfo(bdpPermission, true, ((PermissionService) getContext().getService(PermissionService.class)).hasWhiteListApiPermission(getApiName()), false, false, new SimpleDataFetchListenerWrapper<AccountService.ServerUserInfo>() { // from class: com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.account.GetUserProfileApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
            public void onSuccess(AccountService.ServerUserInfo data) {
                Intrinsics.checkNotNullParameter(data, "data");
                GetUserProfileApiHandler getUserProfileApiHandler = GetUserProfileApiHandler.this;
                AbsGetUserProfileApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetUserProfileApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.userInfo(data.getUserInfo());
                callbackParamBuilderCreate.rawData(data.getRawData());
                callbackParamBuilderCreate.encryptedData(data.getEncryptedData());
                callbackParamBuilderCreate.iv(data.getIv());
                callbackParamBuilderCreate.signature(data.getSignature());
                callbackParamBuilderCreate.cloudId(data.getCloudId());
                getUserProfileApiHandler.callbackOk(callbackParamBuilderCreate.build());
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ(str, GetUserProfileApiHandler.this.getContext(), null, null);
                c473260IaPLIZ.LIZ.kv("duration", Long.valueOf(TimeMeter.currentMillis() - jCurrentMillis));
                c473260IaPLIZ.LIZ();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(GetUserProfileApiHandler.this);
            }
        });
    }
}
