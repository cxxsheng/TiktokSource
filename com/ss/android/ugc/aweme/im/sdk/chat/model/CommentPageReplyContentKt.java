package com.ss.android.ugc.aweme.im.sdk.chat.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommentPageReplyContentKt {
    public static final boolean isNewCommentShareType(CommentPageReplyContent commentPageReplyContent) {
        Intrinsics.checkNotNullParameter(commentPageReplyContent, "<this>");
        if (commentPageReplyContent.type == 10500) {
            return true;
        }
        return false;
    }
}
