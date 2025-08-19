package com.ss.android.ugc.aweme.following.hybrid.fansLike;

import X.C03B7;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FansLikeMobExtension extends DetailFeedMobExtension<FansLikeFeedParam> {
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (Intrinsics.areEqual(getFeedParam().getEnterFrom(), "fanstong_homepage") && Intrinsics.areEqual(getFeedParam().getFrom(), "fans_like")) {
            trackParams.LIZJ(getFeedParam().getFrom(), "fanstong_page_position", false, "default");
        }
        super.provideViewHolderParams(trackParams, aweme, viewHolder);
    }
}
