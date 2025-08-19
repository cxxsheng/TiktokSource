package com.ss.android.ugc.aweme.login;

import X.C10W6;
import X.C1108620eqX;
import X.C19512111Fk;
import X.C463930I1c;
import X.C809930VjA;
import android.os.Bundle;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginSuccessThreadPart2Experiment;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.login.depenimpl.LoginUtilsKt;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.setting.SettingManager;
import com.ss.android.ugc.aweme.setting.model.AwemeSettings;
import com.ss.android.ugc.aweme.specact.legacy.FestivalRequestImpl;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;

/* loaded from: classes13.dex */
public class LoginUtilsServiceImpl implements ILoginUtilsService {
    public static volatile LoginUtilsServiceImpl LIZ;

    public static LoginUtilsServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (LoginUtilsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LoginUtilsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static ILoginUtilsService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILoginUtilsService.class, false);
        if (serviceFromMap != null) {
            return (ILoginUtilsService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.login.ILoginUtilsService
    public final void LIZJ(Bundle bundle) {
        C809930VjA.LIZJ(bundle);
    }

    @Override // com.ss.android.ugc.aweme.login.ILoginUtilsService
    public final void LIZLLL(Bundle bundle) {
        LoginUtilsKt.LIZ(bundle);
    }

    @Override // com.ss.android.ugc.aweme.login.ILoginUtilsService
    public final void LIZ(Bundle bundle) {
        if (AccountLoginSuccessThreadPart2Experiment.LIZIZ()) {
            LoginUtilsKt.LIZIZ(bundle);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        NoticeManager.LIZJ().clearNoticeCountMessage();
        C809930VjA.LJIIIIZZ();
        SettingManager.inst().addListener(new SettingManager.SetSettingCallback() { // from class: X.0Vms
            @Override // com.ss.android.ugc.aweme.setting.SettingManager.SetSettingCallback
            public final void setServerSetting(AwemeSettings awemeSettings) {
                C2270671DnS.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                if (LiveOuterService.LLLLLLIL().LLJJJJ() != null) {
                    awemeSettings.getClass();
                    if (SettingsManager.getInstance().getBooleanValue("can_be_live_podcast", false)) {
                        C2322291FoW.LIZ.getClass();
                        C2322291FoW.LIZIZ = true;
                    }
                }
            }
        });
        C809930VjA.LIZ("after_login");
        AccountProxyService.userService().checkIn();
        FestivalRequestImpl.LIZJ().LIZIZ("", "", "", "", "", "", true, bundle.getBoolean("is_from_coin_pendant", false), true);
        IMProxy.get().refreshLoginState();
        SharePrefCache.inst().getTodayVideoPlayTime().LIZLLL(0L, false);
        if (SharePrefCache.inst().getIsFirstLaunch().getCache().booleanValue()) {
            SharePrefCache.inst().getIsFirstLaunch().LIZLLL(Boolean.FALSE, false);
        }
        LiveOuterService.LLLLLLIL().getLive().refreshLoginState();
        AnchorListService.LJIIIIZZ().LJI(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.login.LoginUtils$2
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        });
        C809930VjA.LJII();
        C809930VjA.LJI();
        C10W6.LIZ = null;
        C463930I1c.LIZIZ();
        C19512111Fk.LIZIZ.getAccountService().LIZ(bundle);
        C1108620eqX c1108620eqX = C1108620eqX.LIZ;
        C1108620eqX.LIZIZ(bundle);
        C809930VjA.LIZIZ();
        if (!AccountLoginConsumeSettings.LJFF()) {
            return;
        }
        AccountLoginConsumeSettings.LIZ.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, "login_utils_login");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0088  */
    @Override // com.ss.android.ugc.aweme.login.ILoginUtilsService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final bolts.Task<android.os.Bundle> LIZIZ(android.os.Bundle r8) {
        /*
            r7 = this;
            if (r8 != 0) goto L7
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
        L7:
            java.lang.String r0 = "previous_uid"
            java.lang.String r2 = r8.getString(r0)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r1 = r0.getCurUserId()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r6 = r0.isNullUid(r2)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r5 = r0.isNullUid(r1)
            java.lang.String r4 = "auth_transition_state"
            r3 = -1
            int r2 = r8.getInt(r4, r3)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "auth_transition_state: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LoginUtils"
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r0, r1)
            r1 = 1
            if (r2 == r3) goto L7e
            int r0 = r8.getInt(r4)
        L48:
            if (r0 != 0) goto L62
            Y.ACallableS406S0100000_19 r1 = new Y.ACallableS406S0100000_19
            r0 = 42
            r1.<init>(r8, r0)
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            bolts.Task r2 = bolts.Task.call(r1, r0)
        L57:
            Y.AContinuationS267S0000000_19 r1 = new Y.AContinuationS267S0000000_19
            r0 = 2
            r1.<init>(r0)
            bolts.Task r0 = r2.onSuccess(r1)
            return r0
        L62:
            if (r0 != r1) goto L72
            Y.ACallableS406S0100000_19 r1 = new Y.ACallableS406S0100000_19
            r0 = 43
            r1.<init>(r8, r0)
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            bolts.Task r2 = bolts.Task.call(r1, r0)
            goto L57
        L72:
            Y.ACallableS406S0100000_19 r1 = new Y.ACallableS406S0100000_19
            r0 = 44
            r1.<init>(r8, r0)
            bolts.Task r2 = bolts.Task.call(r1)
            goto L57
        L7e:
            if (r6 == 0) goto L84
            if (r5 != 0) goto L88
            r0 = 0
            goto L48
        L84:
            if (r5 != 0) goto L88
            r0 = 1
            goto L48
        L88:
            r0 = 2
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.login.LoginUtilsServiceImpl.LIZIZ(android.os.Bundle):bolts.Task");
    }
}
