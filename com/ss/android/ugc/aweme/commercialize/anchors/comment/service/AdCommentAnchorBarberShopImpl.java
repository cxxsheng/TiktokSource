package com.ss.android.ugc.aweme.commercialize.anchors.comment.service;

import X.AbstractC1076340e0T;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;

/* loaded from: classes12.dex */
public final class AdCommentAnchorBarberShopImpl extends AbstractC1076340e0T {
    public static volatile AdCommentAnchorBarberShopImpl LIZIZ;

    public static AdCommentAnchorBarberShopImpl LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (AdCommentAnchorBarberShopImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdCommentAnchorBarberShopImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.ENTERPRISE_BARBER_SHOP_ANCHOR_TYPE;
    }
}
