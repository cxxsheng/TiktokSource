package com.ss.android.ugc.aweme.search.mob;

import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes15.dex */
public final class FeedEnterMobEvent extends BaseSearchResultMobEvent<FeedEnterMobEvent> {
    public FeedEnterMobEvent(ItemMobParam itemMobParam) {
        super(itemMobParam, "feed_enter");
    }

    public final void LJZI(Aweme aweme) {
        if (aweme != null) {
            LJJIFFI(aweme.getAuthorUid());
            LJJIJIL(SearchCardMobHelper.LIZJ(aweme));
            LJJJI(aweme.getRequestId());
        }
    }
}
