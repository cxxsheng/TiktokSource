package com.ss.android.ugc.aweme.account.business.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("account_phone_related_request_use_saas")
/* loaded from: classes.dex */
public final class PhoneRelatedRequestUseSaaSOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.account.business.experiment.PhoneRelatedRequestUseSaaSOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = PhoneRelatedRequestUseSaaSOpt.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "account_phone_related_request_use_saas", "com/ss/android/ugc/aweme/account/business/experiment/PhoneRelatedRequestUseSaaSOpt", "ExpGroup1"));
        }
    });

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
