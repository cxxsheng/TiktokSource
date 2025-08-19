package com.ss.android.ugc.aweme.image.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("fresco_heif_anim_dec_opt")
/* loaded from: classes.dex */
public final class ABFrescoHeifAnimDecOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ABFrescoHeifAnimDecOpt$opt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.image.experiment.ABFrescoHeifAnimDecOpt$opt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ABFrescoHeifAnimDecOpt.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("fresco_heif_anim_dec_opt", "com/ss/android/ugc/aweme/image/experiment/ABFrescoHeifAnimDecOpt", "default", false));
        }
    });
}
