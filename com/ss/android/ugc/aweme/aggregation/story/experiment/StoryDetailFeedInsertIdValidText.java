package com.ss.android.ugc.aweme.aggregation.story.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("awe_story_feed_lost_insert_id_toast")
/* loaded from: classes.dex */
public final class StoryDetailFeedInsertIdValidText {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((StoryDetailFeedInsertIdValidText$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.aggregation.story.experiment.StoryDetailFeedInsertIdValidText$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("awe_story_feed_lost_insert_id_toast", "原内容已无法查看");
        }
    });
}
