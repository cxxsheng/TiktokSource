package com.ss.android.ugc.aweme.feed.experiments;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("live_init_lego_task_opt")
/* loaded from: classes.dex */
public final class LiveInitLegoTaskOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LiveInitLegoTaskOpt$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experiments.LiveInitLegoTaskOpt$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = LiveInitLegoTaskOpt.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("live_init_lego_task_opt", "com/ss/android/ugc/aweme/feed/experiments/LiveInitLegoTaskOpt", "ExpGroup1", false));
        }
    });

    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
