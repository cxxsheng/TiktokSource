package com.ss.android.ugc.aweme.feed.search_article.tracker;

import X.C1972707hK;
import com.ss.android.ugc.aweme.metrics.CommonMetricsEvent;

/* loaded from: classes18.dex */
public final class EnterLongArticleDetailEvent extends CommonMetricsEvent<EnterLongArticleDetailEvent> {
    public String LJJJJZ;
    public String LJJJJZI;

    public EnterLongArticleDetailEvent() {
        super("enter_long_graphic_detail");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        LIZLLL("author_id", this.LJJJJZ);
        LIZLLL("log_pb", C1972707hK.LIZ.LIZIZ(this.LJJIIZ.getRequestId()));
        LIZLLL("enter_method", this.LJJJJZI);
    }
}
