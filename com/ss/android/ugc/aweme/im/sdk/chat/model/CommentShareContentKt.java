package com.ss.android.ugc.aweme.im.sdk.chat.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommentShareContentKt {
    public static final boolean isNewCommentShareType(CommentShareContent commentShareContent) {
        Intrinsics.checkNotNullParameter(commentShareContent, "<this>");
        if (commentShareContent.type == 10500) {
            return true;
        }
        return false;
    }
}
