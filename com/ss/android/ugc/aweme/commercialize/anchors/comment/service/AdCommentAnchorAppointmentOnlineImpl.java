package com.ss.android.ugc.aweme.commercialize.anchors.comment.service;

import X.AbstractC1076340e0T;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;

/* loaded from: classes12.dex */
public final class AdCommentAnchorAppointmentOnlineImpl extends AbstractC1076340e0T {
    public static volatile AdCommentAnchorAppointmentOnlineImpl LIZIZ;

    public static AdCommentAnchorAppointmentOnlineImpl LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (AdCommentAnchorAppointmentOnlineImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdCommentAnchorAppointmentOnlineImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.AD_APPOINTMENT_ONLINE_ANCHOR_TYPE;
    }
}
