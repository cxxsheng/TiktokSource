package com.ss.android.ugc.aweme.replay.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

@ABKey("replay_sdk_exp")
/* loaded from: classes12.dex */
public final class ReplaySdkExp {
    public static Boolean LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(797));

    public static boolean LIZ() {
        boolean z = true;
        if (((Number) LIZIZ.getValue()).intValue() != 1 || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || !AccountProxyService.userService().isLogin() || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            z = false;
        }
        if (!Intrinsics.areEqual(LIZ, Boolean.valueOf(z))) {
            LIZ = Boolean.valueOf(z);
        }
        Boolean bool = LIZ;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }
}
