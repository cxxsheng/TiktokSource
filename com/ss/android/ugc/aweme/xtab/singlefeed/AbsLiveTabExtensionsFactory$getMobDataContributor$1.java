package com.ss.android.ugc.aweme.xtab.singlefeed;

import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor;

/* loaded from: classes16.dex */
public final class AbsLiveTabExtensionsFactory$getMobDataContributor$1 implements FeedMobDataContributor {
    public final /* synthetic */ AbsLiveTabExtensionsFactory a;

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor
    public final String getEventType() {
        return this.a.getEventType();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor
    public final int getPageType() {
        return this.a.getPageType();
    }

    public AbsLiveTabExtensionsFactory$getMobDataContributor$1(AbsLiveTabExtensionsFactory absLiveTabExtensionsFactory) {
        this.a = absLiveTabExtensionsFactory;
    }
}
