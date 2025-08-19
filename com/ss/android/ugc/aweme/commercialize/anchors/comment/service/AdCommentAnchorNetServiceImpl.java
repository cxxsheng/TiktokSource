package com.ss.android.ugc.aweme.commercialize.anchors.comment.service;

import X.AbstractC1076340e0T;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;

/* loaded from: classes12.dex */
public final class AdCommentAnchorNetServiceImpl extends AbstractC1076340e0T {
    public static volatile AdCommentAnchorNetServiceImpl LIZIZ;

    public static AdCommentAnchorNetServiceImpl LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (AdCommentAnchorNetServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdCommentAnchorNetServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.AD_NET_SERVICE_ANCHOR_TYPE;
    }
}
