package com.ss.android.ugc.aweme.commercialize.anchors.feed;

import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.BaseAdFeedAnchor;

/* loaded from: classes12.dex */
public final class AdFeedAnchorInvestmentPromotionImpl extends BaseAdFeedAnchor {
    public static volatile AdFeedAnchorInvestmentPromotionImpl c;

    public static AdFeedAnchorInvestmentPromotionImpl LJIIIIZZ() {
        if (c == null) {
            synchronized (AdFeedAnchorInvestmentPromotionImpl.class) {
                if (c == null) {
                    c = new AdFeedAnchorInvestmentPromotionImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 10016;
    }
}
