package com.ss.android.ugc.aweme.commercialize.anchors.comment.service;

import X.AbstractC1076340e0T;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;

/* loaded from: classes12.dex */
public final class AdCommentAnchorPrivateMessageImpl extends AbstractC1076340e0T {
    public static volatile AdCommentAnchorPrivateMessageImpl LIZIZ;

    public static AdCommentAnchorPrivateMessageImpl LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (AdCommentAnchorPrivateMessageImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdCommentAnchorPrivateMessageImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.AD_PRIVATE_MESSAGE_ANCHOR_TYPE;
    }
}
