package com.ss.android.ugc.aweme.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("desc_related_video_stable_entry_strategy")
/* loaded from: classes28.dex */
public final class FeedDescStableEntryExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(60));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (ComplianceServiceProvider.businessService().isGuestMode() || aweme.isAd() || aweme.isStory() || aweme.isCopyRightLongVideo()) {
            return true;
        }
        return false;
    }
}
