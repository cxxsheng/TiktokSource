package com.ss.android.ugc.aweme.feed.experiment;

import X.C0UY4;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.ugc.aweme.LabelCandidate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

@ABKey("daily_weekly_and_recommend_guide_tag_show_config")
/* loaded from: classes36.dex */
public final class DailyWeeklyAndRecommendGuideTagShowConfig {

    @Group(isDefault = true, value = "对照组不修改")
    public static final C0UY4 LIZ = new C0UY4(0, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(388));

    public static boolean LIZ(VideoItemParams videoItemParams) {
        String str;
        Aweme aweme;
        LabelCandidate feedLabelCandidate;
        if (((C0UY4) LIZIZ.getValue()).LIZJ() != 2) {
            return false;
        }
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (feedLabelCandidate = aweme.getFeedLabelCandidate()) != null) {
            str = feedLabelCandidate.businessId;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual("daily_recommend", str) && !Intrinsics.areEqual("weekly_recommend", str)) {
            return false;
        }
        return true;
    }
}
