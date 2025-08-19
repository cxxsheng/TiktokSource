package com.ss.android.ugc.aweme.search.history;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class SearchFrequentHistoryHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(763));

    public static Keva LIZIZ() {
        return (Keva) LIZ.getValue();
    }

    public static String LIZ() {
        IAccountUserService iAccountUserServiceUserService = AccountService.LIZLLL().userService();
        if (iAccountUserServiceUserService != null && iAccountUserServiceUserService.isLogin()) {
            return iAccountUserServiceUserService.getCurUserId();
        }
        return null;
    }

    public static boolean LIZJ(String str) {
        String strLIZ;
        if (str == null || ComplianceServiceProvider.businessService().isGuestMode() || !ComplianceServiceProvider.businessService().isPersonalRecommendOn() || (strLIZ = LIZ()) == null) {
            return false;
        }
        return LIZIZ().getStringSet(strLIZ, new LinkedHashSet()).contains(str);
    }
}
