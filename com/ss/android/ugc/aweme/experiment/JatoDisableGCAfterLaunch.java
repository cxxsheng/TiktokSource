package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("jato_disable_gc_block_after_launch")
/* loaded from: classes.dex */
public final class JatoDisableGCAfterLaunch {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((JatoDisableGCAfterLaunch$IS_DISABLE_GC_AFTER_LAUNCH$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.JatoDisableGCAfterLaunch$IS_DISABLE_GC_AFTER_LAUNCH$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = JatoDisableGCAfterLaunch.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("jato_disable_gc_block_after_launch", "com/ss/android/ugc/aweme/experiment/JatoDisableGCAfterLaunch", "default", false));
        }
    });
}
