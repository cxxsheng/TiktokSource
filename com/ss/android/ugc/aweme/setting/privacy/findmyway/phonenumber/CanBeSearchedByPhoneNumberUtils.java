package com.ss.android.ugc.aweme.setting.privacy.findmyway.phonenumber;

import X.C0W1L;
import X.C0W1N;
import X.C820240Vzn;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CanBeSearchedByPhoneNumberUtils {
    public static boolean LIZ;

    public static int LJ() {
        int iLIZ = C0W1N.LIZIZ.LIZ(2, "mobile_search");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switch status: ");
        sb.append(iLIZ);
        LIZIZ(StringBuilderCache.release(sb));
        return iLIZ;
    }

    public static boolean LIZ() {
        IAccountUserService iAccountUserServiceUserService;
        User curUser;
        if (!LIZLLL()) {
            LIZIZ("switch visible: search disable, return false");
            return false;
        }
        IAccountService iAccountService = AccountProxyService.get();
        if (iAccountService != null && (iAccountUserServiceUserService = iAccountService.userService()) != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null && curUser.getMobileSearchVisible()) {
            LIZIZ("switch visible: true");
            return true;
        }
        LIZIZ("switch visible: server false, return false");
        return false;
    }

    public static void LIZJ() {
        if (!LIZ() || LIZ) {
            return;
        }
        int iLJ = LJ();
        if (iLJ != 2 && iLJ != 3) {
            return;
        }
        LIZ = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report switch status: ");
        sb.append(iLJ);
        LIZIZ(StringBuilderCache.release(sb));
        C820240Vzn.LJ(iLJ, AFLambdaS317S0000000_19.get$arr$(888), AFLambdaS317S0000000_19.get$arr$(889));
    }

    public static boolean LIZLLL() {
        IAccountUserService iAccountUserServiceUserService;
        String userMobileFromBDAccount;
        if (TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn()) {
            LIZIZ("enable: teen mode, return false");
            return false;
        }
        IAccountService iAccountService = AccountProxyService.get();
        if (iAccountService != null && (iAccountUserServiceUserService = iAccountService.userService()) != null && iAccountUserServiceUserService.isLogin()) {
            IAccountUserService iAccountUserServiceUserService2 = AccountProxyService.userService();
            if (iAccountUserServiceUserService2 != null) {
                userMobileFromBDAccount = iAccountUserServiceUserService2.getUserMobileFromBDAccount();
            } else {
                userMobileFromBDAccount = null;
            }
            if (!StringExtKt.isNotNullOrEmpty(userMobileFromBDAccount)) {
                LIZIZ("enable: not bind phone, return false");
                return false;
            }
            boolean z = C0W1L.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enable: ");
            sb.append(z);
            LIZIZ(StringBuilderCache.release(sb));
            return z;
        }
        LIZIZ("enable: not login, return false");
        return false;
    }

    public static void LIZIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ALog.d("search_mobile", message);
    }
}
