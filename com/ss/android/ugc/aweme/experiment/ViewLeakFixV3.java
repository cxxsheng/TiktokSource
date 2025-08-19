package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("view_leak_fix_v3")
/* loaded from: classes.dex */
public final class ViewLeakFixV3 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ViewLeakFixV3$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.ViewLeakFixV3$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ViewLeakFixV3.LIZ;
            boolean z = false;
            if (c385001UvLJ.LIZJ(0, "view_leak_fix_v3", "com/ss/android/ugc/aweme/experiment/ViewLeakFixV3", "default") == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
