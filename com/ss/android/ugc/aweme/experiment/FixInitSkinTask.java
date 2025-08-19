package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("fix_init_skin_task")
/* loaded from: classes.dex */
public final class FixInitSkinTask {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FixInitSkinTask$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.FixInitSkinTask$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FixInitSkinTask.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("fix_init_skin_task", "com/ss/android/ugc/aweme/experiment/FixInitSkinTask", "default", false));
        }
    });
}
