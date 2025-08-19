package com.minigame.merge.interactgame.business.account;

import X.C0JJ3;
import X.C473260IaP;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.service.protocol.account.AccountService;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService;
import com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.account.GetUserInfoHelper;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.tt.miniapphost.util.TimeMeter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AccountServiceImpl extends AccountService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.account.AccountService
    public HostAppUserInfo getHostAppUserInfoFromMainProcess() {
        C0JJ3 hostClientUserInfo = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo();
        return new HostAppUserInfo(hostClientUserInfo.LJI, hostClientUserInfo.LJII, hostClientUserInfo.LJIIIIZZ, hostClientUserInfo.LJFF);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.account.AccountService
    public void authorizeUserInfoPermission(final SimpleDataFetchListener<String> authorizeListener) {
        String str;
        Intrinsics.checkNotNullParameter(authorizeListener, "authorizeListener");
        if (!((HostInfoService) getAppContext().getService(HostInfoService.class)).getHostAppUserInfo().isLogin()) {
            authorizeListener.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_HOST_NOT_LOGIN, null, null));
            return;
        }
        String platformSession = ((SandboxAppService) getAppContext().getService(SandboxAppService.class)).getPlatformSession();
        if (platformSession != null && platformSession.length() != 0) {
            final long jCurrentMillis = TimeMeter.currentMillis();
            BdpPermission bdpPermission = MiniAppPermissions.USER_INFO;
            boolean zIsGetUserInfoNewLogic = GetUserInfoHelper.INSTANCE.isGetUserInfoNewLogic(getAppContext());
            if (zIsGetUserInfoNewLogic) {
                str = "anonymous";
            } else {
                str = "real";
            }
            C473260IaP c473260IaP = new C473260IaP("mp_get_user_info", getAppContext(), null, null);
            c473260IaP.LIZIZ(str, "user_info_type");
            c473260IaP.LIZIZ(Boolean.FALSE, "with_credentials");
            c473260IaP.LIZ();
            ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getServerUserInfo(bdpPermission, false, false, zIsGetUserInfoNewLogic, true, new SimpleDataFetchListener<AccountService.ServerUserInfo>() { // from class: X.0J6Q
                @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
                public final void onCommonError(DataFetchResult<AccountService.ServerUserInfo> operateResult) {
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    authorizeListener.onCompleted(DataFetchResult.Companion.cloneErrorResult(operateResult));
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
                public final void onSuccess(AccountService.ServerUserInfo data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    authorizeListener.onCompleted(DataFetchResult.Companion.createOK(""));
                    C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_get_user_info_result", this.getAppContext(), null, null);
                    c473260IaPLIZ.LIZ.kv("duration", Long.valueOf(TimeMeter.currentMillis() - jCurrentMillis));
                    c473260IaPLIZ.LIZ();
                }
            });
            return;
        }
        authorizeListener.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_PLATFORM_NOT_LOGIN, null, null));
    }
}
