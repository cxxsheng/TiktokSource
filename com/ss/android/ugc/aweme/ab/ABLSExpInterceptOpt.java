package com.ss.android.ugc.aweme.ab;

import X.C709802j7;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("ab_launch_snapshot_intercept_opt")
/* loaded from: classes.dex */
public final class ABLSExpInterceptOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ABLSExpInterceptOpt$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ab.ABLSExpInterceptOpt$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            if (!C709802j7.LIZIZ()) {
                Lazy lazy = ABLSExpInterceptOpt.LIZ;
                return Boolean.FALSE;
            }
            Keva repo = Keva.getRepo("ab_repo_cold_boot");
            Lazy lazy2 = ABLSExpInterceptOpt.LIZ;
            return Boolean.valueOf(repo.getBoolean("ab_launch_snapshot_intercept_opt", false));
        }
    });

    @JvmStatic
    public static final void LIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("ab_launch_snapshot_intercept_opt", ABManager.getInstance().getBooleanValue(true, "ab_launch_snapshot_intercept_opt", 31744, false));
    }
}
