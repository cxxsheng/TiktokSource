package com.ss.android.ugc.aweme.feed.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.experiment.FeedApiGetNoClientExtra;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class FeedApiGetNoClientExtra {
    public static final /* synthetic */ int LIZ = 0;

    @ABKey("feed_use_get_no_client_extra")
    public static final class FeedApiGetNoClientExtraAweme {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedApiGetNoClientExtra$FeedApiGetNoClientExtraAweme$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedApiGetNoClientExtra$FeedApiGetNoClientExtraAweme$enable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = FeedApiGetNoClientExtra.FeedApiGetNoClientExtraAweme.LIZ;
                boolean z = true;
                if (c385001UvLJ.LIZJ(1, "feed_use_get_no_client_extra", "com/ss/android/ugc/aweme/feed/experiment/FeedApiGetNoClientExtra$FeedApiGetNoClientExtraAweme", "default") != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
    }
}
