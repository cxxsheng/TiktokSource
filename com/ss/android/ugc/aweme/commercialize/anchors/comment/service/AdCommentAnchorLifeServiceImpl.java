package com.ss.android.ugc.aweme.commercialize.anchors.comment.service;

import X.AbstractC1076340e0T;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;

/* loaded from: classes12.dex */
public final class AdCommentAnchorLifeServiceImpl extends AbstractC1076340e0T {
    public static volatile AdCommentAnchorLifeServiceImpl LIZIZ;

    public static AdCommentAnchorLifeServiceImpl LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (AdCommentAnchorLifeServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdCommentAnchorLifeServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.AD_LIFE_SERVICE_ANCHOR_TYPE;
    }
}
