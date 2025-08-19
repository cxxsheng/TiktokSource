package com.ss.android.ugc.campaign.coin.alienation.not_login_guide;

import X.C04CL;
import X.C1028103tM;
import X.C1030203th;
import X.C1030303ti;
import X.C1033403uD;
import X.InterfaceC1032503u4;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LoginGuideBusinessOwner implements InterfaceC1033303uC, InterfaceC1032503u4 {
    public CoinPendantConf LIZ;
    public C1030203th LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 508));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(928));

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "login_guide";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 13;
    }

    @Override // X.InterfaceC1033303uC
    public final CoinPendantConf LJFF() {
        return null;
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinPendantConf, boolean z) {
        Intrinsics.checkNotNullParameter(coinPendantConf, "coinPendantConf");
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 10000;
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (C1030303ti) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (LoginGuideUIHandler) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        CoinPendantConf coinPendantConf;
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() || ComplianceServiceProvider.businessService().isGuestMode() || AccountProxyService.userService().isLogin() || (coinPendantConf = this.LIZ) == null || coinPendantConf.getPendantCapsule() == null) {
            return false;
        }
        return true;
    }

    public final void LIZIZ(boolean z) {
        if (this.LIZ != null) {
            this.LIZ = null;
            C1028103tM.LIZIZ(this);
        } else {
            C1028103tM.LIZIZ(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.03th, com.ss.android.ugc.aweme.account.service.IAccountUserService$IAccountUserChangeListener] */
    @Override // X.InterfaceC1032503u4
    public final void LJIIIZ(C1033403uD coinTaskResponse) {
        String guideType;
        Intrinsics.checkNotNullParameter(coinTaskResponse, "coinTaskResponse");
        CoinPendantConf coinPendantConfLIZIZ = coinTaskResponse.LIZ().LIZIZ();
        if (coinPendantConfLIZIZ != null) {
            guideType = coinPendantConfLIZIZ.getGuideType();
        } else {
            guideType = null;
        }
        if (Intrinsics.areEqual(guideType, "f_plan_unLogin_first_meet")) {
            this.LIZ = coinTaskResponse.LIZ().LIZIZ();
            if (this.LIZIZ == null) {
                ?? r1 = new IAccountUserService.IAccountUserChangeListener() { // from class: X.03th
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final /* synthetic */ AccountListenerParam getListenerParam() {
                        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final String getListenerTag() {
                        return "LoginGuideBusinessOwner";
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final void onUserInfoUpdate(User user, User newUser) {
                        Intrinsics.checkNotNullParameter(newUser, "newUser");
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final void onUserLogout(User user) {
                        Intrinsics.checkNotNullParameter(user, "user");
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final void onUserSwitched(User oldUser, User newUser) {
                        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                        Intrinsics.checkNotNullParameter(newUser, "newUser");
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final void onUserLogin(User user) {
                        this.a.LIZIZ(true);
                    }
                };
                this.LIZIZ = r1;
                AccountProxyService.userService().addUserChangeListener(r1);
            }
        }
    }
}
