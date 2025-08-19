package com.ss.android.ugc.aweme.dislike.filter.auto;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedRestoreService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class UnreadCacheFeedAutoFilter implements IFeedAutoFilter {
    public static UnreadCacheFeedAutoFilter LIZJ() {
        return new UnreadCacheFeedAutoFilter();
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.auto.IFeedAutoFilter
    public final String scene() {
        return "unread_cache";
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.auto.IFeedAutoFilter
    public final List<Aweme> LIZ() {
        FeedItemList feedItemListLJ = RecommendFeedRestoreService.LJII().LJ();
        if (feedItemListLJ != null) {
            return feedItemListLJ.getItems();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.dislike.filter.auto.IFeedAutoFilter
    public final void LIZIZ(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        RecommendFeedRestoreService.LJII().LIZ();
    }
}
