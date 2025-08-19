package com.ss.android.ugc.aweme.commercialize.anchors.comment.service;

import X.AbstractC1076340e0T;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;

/* loaded from: classes12.dex */
public final class AdCommentAnchorEducationIMpl extends AbstractC1076340e0T {
    public static volatile AdCommentAnchorEducationIMpl LIZIZ;

    public static AdCommentAnchorEducationIMpl LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (AdCommentAnchorEducationIMpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdCommentAnchorEducationIMpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.ENTERPRISE_EDUCATION_ANCHOR_TYPE;
    }
}
