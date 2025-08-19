package com.ss.android.ugc.aweme.profile.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("easy_switch_account")
/* loaded from: classes14.dex */
public final class EasySwitchAccountExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(533));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZ() != 3 && LIZ() != 1 && ((LIZ() != 4 && LIZ() != 2) || AccountProxyService.userService().allUidList().size() < EnableShowSwitchAccountEntranceMinCount.LIZ())) {
            return false;
        }
        AccountProxyService.loginService().LJIILIIL();
        return true;
    }
}
