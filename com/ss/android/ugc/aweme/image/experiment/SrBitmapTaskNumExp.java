package com.ss.android.ugc.aweme.image.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("sr_bitmap_task_opt_nums")
/* loaded from: classes.dex */
public final class SrBitmapTaskNumExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SrBitmapTaskNumExp$nums$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.image.experiment.SrBitmapTaskNumExp$nums$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = SrBitmapTaskNumExp.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(4, "sr_bitmap_task_opt_nums", "com/ss/android/ugc/aweme/image/experiment/SrBitmapTaskNumExp", "default"));
        }
    });
}
