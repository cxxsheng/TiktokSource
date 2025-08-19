package com.ss.android.ugc.aweme.commercialize.anchors.comment.service;

import X.AbstractC1076340e0T;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;

/* loaded from: classes12.dex */
public final class AdCommentAnchorPhotographyImpl extends AbstractC1076340e0T {
    public static volatile AdCommentAnchorPhotographyImpl LIZIZ;

    public static AdCommentAnchorPhotographyImpl LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (AdCommentAnchorPhotographyImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdCommentAnchorPhotographyImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.ENTERPRISE_PHOTOGRAPHY_ANCHOR_TYPE;
    }
}
