package com.ss.android.ugc.aweme.setting.performance;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_init_av_lazy_outer")
/* loaded from: classes.dex */
public final class EnableInitAVLazyOuter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((EnableInitAVLazyOuter$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.setting.performance.EnableInitAVLazyOuter$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = EnableInitAVLazyOuter.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("enable_init_av_lazy_outer", "com/ss/android/ugc/aweme/setting/performance/EnableInitAVLazyOuter", "ExpGroup2", false));
        }
    });

    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
