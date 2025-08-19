package com.ss.android.ugc.aweme.commercialize.anchors.comment.service;

import X.AbstractC1076340e0T;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;

/* loaded from: classes12.dex */
public final class AdCommentAnchorStarAtlasImpl extends AbstractC1076340e0T {
    public static volatile AdCommentAnchorStarAtlasImpl LIZIZ;

    public static AdCommentAnchorStarAtlasImpl LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (AdCommentAnchorStarAtlasImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdCommentAnchorStarAtlasImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.AD_STAR_ATLAS_GAME_ANCHOR_TYPE;
    }
}
