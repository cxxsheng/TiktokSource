package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("search_dislike_opt_v2")
/* loaded from: classes22.dex */
public final class SearchFeedbackDislikeV2 {
    public static final SearchFeedbackDislikeV2 INSTANCE = new SearchFeedbackDislikeV2();

    @Group(isDefault = true, value = "对照组")
    public static final SearchFeedbackDislikeData LIZ = new SearchFeedbackDislikeData(false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(489));

    public final SearchFeedbackDislikeData get() {
        return (SearchFeedbackDislikeData) LIZIZ.getValue();
    }
}
