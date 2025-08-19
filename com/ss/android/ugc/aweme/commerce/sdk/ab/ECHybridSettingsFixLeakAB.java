package com.ss.android.ugc.aweme.commerce.sdk.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ec_opt_settings_fix_leak")
/* loaded from: classes.dex */
public final class ECHybridSettingsFixLeakAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ECHybridSettingsFixLeakAB$mValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.ab.ECHybridSettingsFixLeakAB$mValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ECHybridSettingsFixLeakAB.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "ec_opt_settings_fix_leak", "com/ss/android/ugc/aweme/commerce/sdk/ab/ECHybridSettingsFixLeakAB", "default"));
        }
    });
}
