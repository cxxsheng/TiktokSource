package com.ss.android.ugc.aweme.commercialize.anchors.comment.service;

import X.AbstractC1076340e0T;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;

/* loaded from: classes12.dex */
public final class AdCommentAnchorShopImpl extends AbstractC1076340e0T {
    public static volatile AdCommentAnchorShopImpl LIZIZ;

    public static AdCommentAnchorShopImpl LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (AdCommentAnchorShopImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdCommentAnchorShopImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.ENTERPRISE_SHOP_ANCHOR_TYPE;
    }
}
