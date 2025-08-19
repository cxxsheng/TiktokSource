package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_check_uid_opt")
/* loaded from: classes.dex */
public final class FeedCheckUidOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedCheckUidOpt$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedCheckUidOpt$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FeedCheckUidOpt.LIZ;
            boolean z = false;
            int iLIZJ = c385001UvLJ.LIZJ(0, "feed_check_uid_opt", "com/ss/android/ugc/aweme/feed/plato/business/experience/ab/FeedCheckUidOpt", "default");
            Lazy lazy2 = FeedCheckUidOpt.LIZ;
            if (iLIZJ > 0) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
