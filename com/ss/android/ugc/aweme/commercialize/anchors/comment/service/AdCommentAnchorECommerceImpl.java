package com.ss.android.ugc.aweme.commercialize.anchors.comment.service;

import X.AbstractC1076340e0T;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;

/* loaded from: classes12.dex */
public final class AdCommentAnchorECommerceImpl extends AbstractC1076340e0T {
    public static volatile AdCommentAnchorECommerceImpl LIZIZ;

    public static AdCommentAnchorECommerceImpl LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (AdCommentAnchorECommerceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdCommentAnchorECommerceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.ENTERPRISE_E_COMMERCE_ANCHOR_TYPE;
    }
}
