package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import X.C709802j7;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("push_init_task_opt_ab")
/* loaded from: classes.dex */
public final class PushInitTaskOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PushInitTaskOptAB$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.PushInitTaskOptAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = PushInitTaskOptAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("push_init_task_opt_ab", "com/ss/android/ugc/aweme/experiment/PushInitTaskOptAB", "default", false));
        }
    });

    @JvmStatic
    public static final boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue() && C709802j7.LIZIZ()) {
            return true;
        }
        return false;
    }
}
