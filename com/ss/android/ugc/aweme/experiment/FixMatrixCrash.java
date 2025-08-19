package com.ss.android.ugc.aweme.experiment;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class FixMatrixCrash {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FixMatrixCrash$metrixConfigType$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.FixMatrixCrash$metrixConfigType$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(Keva.getRepo("ab_repo_cold_boot").getInt("fix_get_matrix_crash", 0));
        }
    });
}
