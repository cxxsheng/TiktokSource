package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("uimanager_bind_state_check_exp")
/* loaded from: classes.dex */
public final class UIManagerBindStateCheckExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((UIManagerBindStateCheckExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.UIManagerBindStateCheckExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = UIManagerBindStateCheckExp.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "uimanager_bind_state_check_exp", "com/ss/android/ugc/aweme/experiment/UIManagerBindStateCheckExp", "default"));
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((UIManagerBindStateCheckExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.UIManagerBindStateCheckExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Lazy lazy = UIManagerBindStateCheckExp.LIZ;
            boolean z = true;
            if (((Number) UIManagerBindStateCheckExp.LIZ.getValue()).intValue() != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
