package com.ss.android.ugc.aweme.commercialize.anchors.comment.service;

import X.AbstractC1076340e0T;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;

/* loaded from: classes12.dex */
public final class AdCommentAnchorTourismImpl extends AbstractC1076340e0T {
    public static volatile AdCommentAnchorTourismImpl LIZIZ;

    public static AdCommentAnchorTourismImpl LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (AdCommentAnchorTourismImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdCommentAnchorTourismImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.ENTERPRISE_TOURISM_ANCHOR_TYPE;
    }
}
