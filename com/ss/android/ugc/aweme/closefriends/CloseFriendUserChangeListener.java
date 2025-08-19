package com.ss.android.ugc.aweme.closefriends;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes17.dex */
public final class CloseFriendUserChangeListener implements IAccountUserService.IAccountUserChangeListener {
    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final String getListenerTag() {
        return "CloseFriendUserChangeListener";
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    public static void LIZ() {
        if (OnboardingStatusManager.LIZ() > 0) {
            return;
        }
        OnboardingStatusManager.LIZIZ = 0;
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CloseFriendUserChangeListener$fetchFamiliarSetting$1(null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogin(User user) {
        LIZ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Long l = OnboardingStatusManager.LIZ;
        OnboardingStatusManager.LIZ = null;
        MomentService momentService = MomentService.INSTANCE;
        momentService.LJJJI().LJ();
        momentService.LJJJI().LJFF();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        OnboardingStatusManager.LIZ = null;
        MomentService momentService = MomentService.INSTANCE;
        momentService.LJJJI().LJ();
        momentService.LJJJI().LJFF();
        LIZ();
    }
}
