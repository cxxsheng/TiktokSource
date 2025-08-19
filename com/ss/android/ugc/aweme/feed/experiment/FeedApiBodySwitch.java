package com.ss.android.ugc.aweme.feed.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_api_body_switch")
/* loaded from: classes.dex */
public final class FeedApiBodySwitch {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedApiBodySwitch$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedApiBodySwitch$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FeedApiBodySwitch.LIZ;
            boolean z = true;
            if (c385001UvLJ.LIZJ(1, "feed_api_body_switch", "com/ss/android/ugc/aweme/feed/experiment/FeedApiBodySwitch", "default") != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
