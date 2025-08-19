package com.ss.android.ugc.aweme.commercialize.anchors.comment.service;

import X.AbstractC1076340e0T;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;

/* loaded from: classes12.dex */
public final class AdCommentAnchorHouseImpl extends AbstractC1076340e0T {
    public static volatile AdCommentAnchorHouseImpl LIZIZ;

    public static AdCommentAnchorHouseImpl LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (AdCommentAnchorHouseImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdCommentAnchorHouseImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.ENTERPRISE_HOUSE_ANCHOR_TYPE;
    }
}
