package com.minigame.merge.miniapp.business.account;

import X.C487310Ix4;
import X.SharedPreferencesC490270J4k;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService;
import com.bytedance.minigame.merge.appbase.service.protocol.account.manager.IPhoneNumberManager;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.UserInfoParams;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.manager.UserInfoRequester;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AccountServiceImpl extends AccountService {
    public static final C487310Ix4 Companion = new Object() { // from class: X.0Ix4
    };
    public final String TAG;
    public final AccountServiceImpl$mPhoneManager$1 a;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService
    public IPhoneNumberManager getPhoneNumberManager() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.TAG = "AccountServiceImpl";
        this.a = new AccountServiceImpl$mPhoneManager$1(appContext, this);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService
    public void getServerUserInfo(boolean z, boolean z2, boolean z3, SimpleDataFetchListener<AccountService.ServerUserInfo> userInfoListener) {
        Intrinsics.checkNotNullParameter(userInfoListener, "userInfoListener");
        SharedPreferencesC490270J4k sharedPreferencesC490270J4kLIZJ = SharedPreferencesC490270J4k.LIZJ(getAppContext().getApplicationContext(), "sp_user_info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(HostAppInfoUtil.getInstance().getAppId());
        sb.append('_');
        sb.append(getAppContext().getAppInfo().getAppId());
        sb.append('_');
        sb.append(((HostInfoService) getAppContext().getService(HostInfoService.class)).getHostAppUserInfo().getUserId());
        String strRelease = StringBuilderCache.release(sb);
        UserInfoRequester userInfoRequester = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getUserInfoRequester();
        UserInfoParams userInfoParams = new UserInfoParams();
        if (z) {
            userInfoParams.queryWithCredentials = "true";
        }
        userInfoRequester.LJFF(z2, z3, userInfoParams).map(new ALambdaS180S1200000_11(sharedPreferencesC490270J4kLIZJ, (SharedPreferencesC490270J4k) userInfoListener, (SimpleDataFetchListener<AccountService.ServerUserInfo>) strRelease, (String) 28)).start();
    }
}
