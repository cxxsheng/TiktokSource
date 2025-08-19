package com.ss.android.ugc.aweme.commercialize.anchors.comment.service;

import X.AbstractC1076340e0T;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;

/* loaded from: classes12.dex */
public final class AdCommentAnchorFurnishingImpl extends AbstractC1076340e0T {
    public static volatile AdCommentAnchorFurnishingImpl LIZIZ;

    public static AdCommentAnchorFurnishingImpl LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (AdCommentAnchorFurnishingImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdCommentAnchorFurnishingImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.ENTERPRISE_FURNISHING_ANCHOR_TYPE;
    }
}
