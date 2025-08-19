package com.ss.android.ugc.aweme.commercialize.anchors.comment.service;

import X.AbstractC1076340e0T;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;

/* loaded from: classes12.dex */
public final class AdCommentAnchorCarImpl extends AbstractC1076340e0T {
    public static volatile AdCommentAnchorCarImpl LIZIZ;

    public static AdCommentAnchorCarImpl LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (AdCommentAnchorCarImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdCommentAnchorCarImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.ENTERPRISE_CAR_ANCHOR_TYPE;
    }
}
