package com.ss.android.ugc.aweme.commercialize.anchors.comment.service;

import X.AbstractC1076340e0T;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;

/* loaded from: classes12.dex */
public final class AdCommentAnchorInvestmentPromotionImpl extends AbstractC1076340e0T {
    public static volatile AdCommentAnchorInvestmentPromotionImpl LIZIZ;

    public static AdCommentAnchorInvestmentPromotionImpl LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (AdCommentAnchorInvestmentPromotionImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdCommentAnchorInvestmentPromotionImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.ENTERPRISE_INVESTMENT_PROMOTION_ANCHOR_TYPE;
    }
}
