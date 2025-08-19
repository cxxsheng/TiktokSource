package com.ss.android.ugc.aweme.aggregation.story.detailfeed.extension;

import com.ss.android.ugc.aweme.aggregation.story.detailfeed.component.StoryPublishComponent;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.component.StoryRelationFilterComponent;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.model.StoryFeedDetailPageParam;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentGroup;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class StoryFeedComponentExtension extends DetailFeedComponentExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public DetailFeedComponentGroup<FeedParam> createDetailFeedComponent() {
        DetailFeedComponentGroup<FeedParam> detailFeedComponentGroup = new DetailFeedComponentGroup<>(getDetailFeedContext());
        final IDetailFeedContext<PARAM> detailFeedContext = detailFeedComponentGroup.getDetailFeedContext();
        detailFeedComponentGroup.addComponent(new AbsDetailFeedComponent<FeedParam>(detailFeedContext) { // from class: X.0mYu
            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final boolean shouldInterceptPull2Leave() {
                FeedParam feedParamLJJIL = getDetailFeedContext().LJJIL();
                if (feedParamLJJIL instanceof StoryFeedDetailPageParam) {
                    return ((StoryFeedDetailPageParam) feedParamLJJIL).getInterceptPull2Leave();
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(detailFeedContext);
                Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
            }
        });
        return detailFeedComponentGroup;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public FeedComponentGroup createFeedComponent() {
        FeedComponentGroup feedComponentGroup = new FeedComponentGroup(getFeedContext());
        feedComponentGroup.LJJZ(new StoryPublishComponent(getFeedContext()));
        feedComponentGroup.LJJZ(new StoryRelationFilterComponent(getFeedContext()));
        return feedComponentGroup;
    }
}
