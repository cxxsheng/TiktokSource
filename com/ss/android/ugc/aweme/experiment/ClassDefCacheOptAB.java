package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("class_def_cache_opt_ab")
/* loaded from: classes.dex */
public final class ClassDefCacheOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ClassDefCacheOptAB$config$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.ClassDefCacheOptAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zLIZ = false;
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = ClassDefCacheOptAB.LIZ;
                zLIZ = c385001UvLJ.LIZ("class_def_cache_opt_ab", "com/ss/android/ugc/aweme/experiment/ClassDefCacheOptAB", "ExpMira", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ClassDefCacheOptAB$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(zLIZ);
        }
    });
}
