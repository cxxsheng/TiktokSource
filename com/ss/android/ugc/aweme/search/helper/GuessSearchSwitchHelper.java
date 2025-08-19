package com.ss.android.ugc.aweme.search.helper;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.search.abtest.experiment.GuessSearchEntrySwitchExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class GuessSearchSwitchHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(758));

    public static boolean LIZ() {
        if (((Boolean) GuessSearchEntrySwitchExperiment.LIZ.getValue()).booleanValue()) {
            String uid = AccountProxyService.userService().getCurUser().getUid();
            if (uid == null) {
                uid = "";
            }
            if (!((Keva) LIZ.getValue()).getBoolean(uid, true)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
