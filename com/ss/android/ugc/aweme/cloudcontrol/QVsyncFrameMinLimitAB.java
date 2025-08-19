package com.ss.android.ugc.aweme.cloudcontrol;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_vsync_min_limit_opt")
/* loaded from: classes.dex */
public final class QVsyncFrameMinLimitAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((QVsyncFrameMinLimitAB$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.cloudcontrol.QVsyncFrameMinLimitAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = QVsyncFrameMinLimitAB.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(-1, "feed_vsync_min_limit_opt", "com/ss/android/ugc/aweme/cloudcontrol/QVsyncFrameMinLimitAB", "ExpGroup1"));
        }
    });
}
