package com.ss.android.ugc.aweme.feed.search_article.tracker;

import X.AbstractC20793016Ib;
import com.xiaomi.mipush.sdk.PushMessageHelper;

/* loaded from: classes20.dex */
public final class ArticleFeedLoadStatusEvent extends AbstractC20793016Ib<ArticleFeedLoadStatusEvent> {
    public String LJIJJ;
    public boolean LJIJJLI;
    public String LJIL;
    public String LJJ;

    public ArticleFeedLoadStatusEvent() {
        super("article_feed_load_status");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        LIZLLL("group_id", this.LJIJJ);
        LIZLLL("enter_from", this.LIZJ);
        LIZLLL("is_success", String.valueOf(this.LJIJJLI));
        LIZLLL("error_code", this.LJIL);
        LIZLLL(PushMessageHelper.ERROR_MESSAGE, this.LJJ);
    }
}
