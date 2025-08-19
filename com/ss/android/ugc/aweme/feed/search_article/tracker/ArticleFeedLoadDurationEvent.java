package com.ss.android.ugc.aweme.feed.search_article.tracker;

import X.AbstractC20793016Ib;

/* loaded from: classes20.dex */
public final class ArticleFeedLoadDurationEvent extends AbstractC20793016Ib<ArticleFeedLoadDurationEvent> {
    public String LJIJJ;
    public long LJIJJLI;

    public ArticleFeedLoadDurationEvent() {
        super("article_feed_load_duration");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        LIZLLL("group_id", this.LJIJJ);
        LIZLLL("duration", String.valueOf(this.LJIJJLI));
        LIZLLL("enter_from", this.LIZJ);
    }
}
