package com.ss.android.ugc.aweme.feed.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("check_exit_app_feed_replace")
/* loaded from: classes.dex */
public final class CheckExitAppFeedReplaceOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CheckExitAppFeedReplaceOpt$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experiment.CheckExitAppFeedReplaceOpt$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = CheckExitAppFeedReplaceOpt.LIZ;
            boolean z = false;
            if (c385001UvLJ.LIZJ(0, "check_exit_app_feed_replace", "com/ss/android/ugc/aweme/feed/experiment/CheckExitAppFeedReplaceOpt", "default") > 0) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
