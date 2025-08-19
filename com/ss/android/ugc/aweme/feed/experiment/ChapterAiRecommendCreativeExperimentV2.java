package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("publish_ai_chapter_asyn_2")
/* loaded from: classes32.dex */
public final class ChapterAiRecommendCreativeExperimentV2 {
    public static final ChapterAiRecommendCreativeExperimentV2 INSTANCE = new ChapterAiRecommendCreativeExperimentV2();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(469));

    public final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
