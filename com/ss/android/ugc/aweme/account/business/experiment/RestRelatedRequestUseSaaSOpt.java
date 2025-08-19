package com.ss.android.ugc.aweme.account.business.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

@ABKey("account_rest_related_request_use_saas")
/* loaded from: classes.dex */
public final class RestRelatedRequestUseSaaSOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.account.business.experiment.RestRelatedRequestUseSaaSOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = RestRelatedRequestUseSaaSOpt.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "account_rest_related_request_use_saas", "com/ss/android/ugc/aweme/account/business/experiment/RestRelatedRequestUseSaaSOpt", "ExpGroup1"));
        }
    });

    public static boolean LIZIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(String str) {
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/passport/mobile/login/", false, 2, (Object) null)) {
            return true;
        }
        if (LIZIZ() && str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/passport/user/login/", false, 2, (Object) null)) {
            return true;
        }
        return false;
    }
}
