package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.experiment.ChapterAiRecommendCreativeExperimentV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("publish_ai_chapter_asyn_v2")
/* loaded from: classes32.dex */
public final class SmartChapterAsyncV2Experiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(658));

    public static boolean LIZ() {
        return ChapterAiRecommendCreativeExperimentV2.INSTANCE.getEnable();
    }
}
