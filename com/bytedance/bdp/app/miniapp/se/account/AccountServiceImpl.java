package com.bytedance.bdp.app.miniapp.se.account;

import X.C0J6U;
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
import com.bytedance.bdp.cpapi.impl.handler.account.helper.GetUserInfoHelper;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.manager.UserInfoManagerFlavor;
import com.tt.miniapphost.util.TimeMeter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AccountServiceImpl extends AccountService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.account.AccountService
    public HostAppUserInfo getHostAppUserInfoFromMainProcess() {
        UserInfoManagerFlavor.UserInfo hostClientUserInfo = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo();
        return new HostAppUserInfo(hostClientUserInfo.userId, hostClientUserInfo.secUID, hostClientUserInfo.sessionId, hostClientUserInfo.isLogin);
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
            Event.Builder builder = Event.builder("mp_get_user_info", getAppContext(), null, null);
            builder.kv("user_info_type", str);
            builder.kv("with_credentials", Boolean.FALSE);
            builder.flush();
            ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getServerUserInfo(bdpPermission, false, false, zIsGetUserInfoNewLogic, true, new SimpleDataFetchListener<C0J6U>() { // from class: X.0J6R
                @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
                public final void onCommonError(DataFetchResult<C0J6U> operateResult) {
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    authorizeListener.onCompleted(DataFetchResult.Companion.cloneErrorResult(operateResult));
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
                public final void onSuccess(C0J6U data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    authorizeListener.onCompleted(DataFetchResult.Companion.createOK(""));
                    Event.Builder builder2 = Event.builder("mp_get_user_info_result", this.getAppContext(), null, null);
                    builder2.kv("duration", Long.valueOf(TimeMeter.currentMillis() - jCurrentMillis));
                    builder2.flush();
                }
            });
            return;
        }
        authorizeListener.onCompleted(DataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_PLATFORM_NOT_LOGIN, null, null));
    }
}
