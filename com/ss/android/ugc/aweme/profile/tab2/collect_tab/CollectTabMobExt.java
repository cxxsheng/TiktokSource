package com.ss.android.ugc.aweme.profile.tab2.collect_tab;

import X.C03B7;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CollectTabMobExt extends DetailFeedMobExtension<DetailFeedParam> {
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.provideViewHolderParams(trackParams, aweme, viewHolder);
        trackParams.LIZJ(getFeedParam().getExtra().get("second_tab_name"), "second_tab_name", false, "default");
    }
}
