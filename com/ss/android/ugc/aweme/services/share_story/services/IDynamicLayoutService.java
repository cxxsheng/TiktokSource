package com.ss.android.ugc.aweme.services.share_story.services;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.models.LiveShareLayoutInfo;
import com.ss.ugc.aweme.sharetostory.StoryContentModel;
import kotlin.Pair;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes5.dex */
public interface IDynamicLayoutService {
    Flow<DynamicLayout> getFeedShareLayout(Context context, Aweme aweme, Pair<Float, Float> pair, String str);

    Flow<DynamicLayout> getLiveShareLayout(Context context, LiveShareLayoutInfo liveShareLayoutInfo, Pair<Float, Float> pair, String str);

    Flow<DynamicLayout> getThirdShareLayout(Context context, StoryContentModel storyContentModel, String str, Pair<Float, Float> pair, String str2);
}
