package com.ss.android.ugc.aweme.interaction.mention.feed.ui;

import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup;
import com.ss.android.ugc.aweme.interaction.mention.experiment.MentionFeedBottomBarTypeExp;

/* loaded from: classes6.dex */
public final class MentionFeedComponentExtension extends DetailFeedComponentExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public FeedComponentGroup createFeedComponent() {
        FeedComponentGroup feedComponentGroup = new FeedComponentGroup(getFeedContext());
        feedComponentGroup.LJJZ(new MentionFeedComponent(getFeedContext(), getDetailFeedContext()));
        if (MentionFeedBottomBarTypeExp.LIZ() == 2) {
            feedComponentGroup.LJJZ(new MentionFeedEmojiComponent(getFeedContext(), getDetailFeedContext()));
        }
        return feedComponentGroup;
    }
}
