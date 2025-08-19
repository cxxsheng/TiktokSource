package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import android.os.Build;
import android.os.Process;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("disable_profile_save_exp")
/* loaded from: classes.dex */
public final class DisableProfileSaveExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DisableProfileSaveExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.DisableProfileSaveExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = DisableProfileSaveExp.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "disable_profile_save_exp", "com/ss/android/ugc/aweme/experiment/DisableProfileSaveExp", "default"));
        }
    });
    public static boolean LIZIZ;

    public static boolean LIZ(boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i > 32 || i < 29 || !Process.is64Bit()) {
            return false;
        }
        Lazy lazy = LIZ;
        if (((Number) lazy.getValue()).intValue() == 0) {
            return false;
        }
        if ((((Number) lazy.getValue()).intValue() & 2) != 2 && ((((Number) lazy.getValue()).intValue() & 1) != 1 || !z)) {
            return false;
        }
        return true;
    }
}
