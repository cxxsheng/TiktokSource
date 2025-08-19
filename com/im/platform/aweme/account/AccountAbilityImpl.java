package com.im.platform.aweme.account;

import X.C0VMG;
import X.C10W6;
import X.C1730410v1Q;
import X.C1761020von;
import X.C1843710xyA;
import X.C19388510mW;
import X.C19388610mX;
import X.C19388910ma;
import X.C393680FOx;
import X.C796430V5y;
import X.InterfaceC1745400vPb;
import X.InterfaceC19388710mY;
import X.InterfaceC19388810mZ;
import X.InterfaceC19389010mb;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.AccountVerifyInfo;
import com.ss.android.ugc.aweme.account.service.VipIconSource;
import com.ss.android.ugc.aweme.im.profileswitch.ProfileChangeDialogFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AccountAbilityImpl implements InterfaceC1745400vPb {
    public static final AccountAbilityImpl LIZ = new AccountAbilityImpl();

    @Override // X.InterfaceC1745400vPb
    public final void LJFF() {
    }

    @Override // X.InterfaceC1745400vPb
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC1745400vPb
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC1745400vPb
    public final void LJIJ() {
    }

    @Override // X.InterfaceC1745400vPb
    public final void LJIJI() {
    }

    @Override // X.InterfaceC1745400vPb
    public final boolean LJI() {
        return getCurUser().isOverseaNewUser();
    }

    @Override // X.InterfaceC1745400vPb
    public final String getCurSecUserId() {
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        Intrinsics.checkNotNullExpressionValue(curSecUserId, "getCurSecUserId(...)");
        return curSecUserId;
    }

    @Override // X.InterfaceC1745400vPb
    public final boolean hasInitialized() {
        return AccountProxyService.get().hasInitialized();
    }

    @Override // X.InterfaceC1745400vPb
    public final boolean isChildrenMode() {
        return AccountProxyService.userService().isChildrenMode();
    }

    @Override // X.InterfaceC1745400vPb
    public final boolean isLogin() {
        return AccountProxyService.get().userService().isLogin();
    }

    @Override // X.InterfaceC1745400vPb
    public final boolean isNewUser() {
        return AccountProxyService.get().userService().isNewUser();
    }

    @Override // X.InterfaceC1745400vPb
    public final String LIZ() {
        String curUserId = AccountProxyService.get().userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        return curUserId;
    }

    @Override // X.InterfaceC1745400vPb
    public final boolean LJIIL() {
        return AccountProxyService.userService().isAccountAssistRegister(AccountProxyService.userService().getCurUserId());
    }

    @Override // X.InterfaceC1745400vPb
    public final User getCurUser() {
        User curUser = AccountProxyService.get().userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        return curUser;
    }

    @Override // X.InterfaceC1745400vPb
    public final String getCurUserId() {
        String curUserId = AccountProxyService.get().userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        return curUserId;
    }

    @Override // X.InterfaceC1745400vPb
    public final User getCurrentUser() {
        User curUser = AccountProxyService.get().userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        return curUser;
    }

    @Override // X.InterfaceC1745400vPb
    public final boolean LIZIZ(String str) {
        return C10W6.LJJ(str);
    }

    @Override // X.InterfaceC1745400vPb
    public final boolean LJIIIZ(User user) {
        return C10W6.LJIL(user);
    }

    @Override // X.InterfaceC1745400vPb
    public final void LIZJ(InterfaceC19389010mb listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AccountProxyService.get().userService().removeUserChangeListener(new C19388910ma(listener));
    }

    @Override // X.InterfaceC1745400vPb
    public final void LIZLLL(InterfaceC19388710mY listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AccountService.LIZLLL().addLoginOrLogoutListener(new C19388510mW(listener));
    }

    @Override // X.InterfaceC1745400vPb
    public final void LJIILJJIL(InterfaceC19388810mZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AccountProxyService.get().addTokenInitListener(new C19388610mX(listener));
    }

    @Override // X.InterfaceC1745400vPb
    public final void LJIILL(InterfaceC19388810mZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AccountProxyService.get().removeTokenInitListener(new C19388610mX(listener));
    }

    @Override // X.InterfaceC1745400vPb
    public final void LJIJJ(InterfaceC19389010mb listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AccountProxyService.get().userService().addUserChangeListener(new C19388910ma(listener));
    }

    @Override // X.InterfaceC1745400vPb
    public final void LJII(UserCertInfo userCertInfo, String str) {
        Intrinsics.checkNotNullParameter(userCertInfo, "userCertInfo");
        AccountProxyService.accountPrivilegesService().LIZ(userCertInfo, "message", VipIconSource.IM, str);
    }

    @Override // X.InterfaceC1745400vPb
    public final C1730410v1Q getAccountVerifyInfoFromUser(User user, Function1<? super C1843710xyA, Unit> styleParam) {
        IMAccountVerifyType iMAccountVerifyType;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(styleParam, "styleParam");
        C1843710xyA c1843710xyA = new C1843710xyA();
        styleParam.invoke(c1843710xyA);
        AccountVerifyInfo accountVerifyInfoFromUser = AccountProxyService.accountPrivilegesService().getAccountVerifyInfoFromUser(user, new ALambdaS920S0100000_36(c1843710xyA, 74));
        if (accountVerifyInfoFromUser != null) {
            int i = C1761020von.LIZ[accountVerifyInfoFromUser.LIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    iMAccountVerifyType = IMAccountVerifyType.BLUE_V;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                iMAccountVerifyType = IMAccountVerifyType.YELLOW_V;
            }
            return new C1730410v1Q(iMAccountVerifyType, accountVerifyInfoFromUser.getIcon(), accountVerifyInfoFromUser.getVerifyText());
        }
        return null;
    }

    @Override // X.InterfaceC1745400vPb
    public final void LJ(Context context, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        AccountProxyService.showLogin(context, enterFrom, enterMethod);
    }

    @Override // X.InterfaceC1745400vPb
    public final void LJIIJJI(Activity activity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ((C0VMG) AccountProxyService.bindService()).LIZIZ(activity, str, bundle, null);
    }

    @Override // X.InterfaceC1745400vPb
    public final Map LJIIZILJ(int i, String response, Map postParam) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(postParam, "postParam");
        return ((C796430V5y) AccountProxyService.get().nonMainlandService()).LIZ("v1/message/send", i, response, postParam, true);
    }

    @Override // X.InterfaceC1745400vPb
    public final void LJIILIIL(FragmentActivity activity, int i, String targetUID, Function2 function2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(targetUID, "targetUID");
        ProfileChangeDialogFragment.Companion.getClass();
        ProfileChangeDialogFragment profileChangeDialogFragmentLIZ = C393680FOx.LIZ(activity, i, targetUID, function2);
        if (profileChangeDialogFragmentLIZ != null) {
            profileChangeDialogFragmentLIZ.show(activity.getSupportFragmentManager(), "ProfileChangeDialogFragment");
        }
    }

    @Override // X.InterfaceC1745400vPb
    public final void LJIIIIZZ(Context context, String enterFrom, String enterMethod, Bundle bundle, final Function0<Unit> function0, final Function1<? super Bundle, Unit> function1) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        AccountProxyService.showLogin(context, enterFrom, enterMethod, bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0JYq
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle2) {
                Function1<Bundle, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(bundle2);
                }
            }
        });
    }
}
