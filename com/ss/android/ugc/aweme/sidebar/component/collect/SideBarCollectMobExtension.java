package com.ss.android.ugc.aweme.sidebar.component.collect;

import X.C03B7;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SideBarCollectMobExtension extends DetailFeedMobExtension<FeedParam> {
    public final String paramKey = "homepage_navigationcard_id";
    public final String paramValue = "collection";

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        trackParams.LIZJ(this.paramValue, this.paramKey, false, "default");
    }
}
