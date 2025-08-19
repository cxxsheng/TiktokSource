package com.ss.android.ugc.aweme.feed.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CommentFriendLikeListParams {
    public final Aweme aweme;

    public final Aweme LIZ() {
        return this.aweme;
    }

    public final int hashCode() {
        return Objects.hash(this.aweme);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentFriendLikeListParams:%s", this.aweme);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentFriendLikeListParams)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((CommentFriendLikeListParams) obj).aweme}, new Object[]{this.aweme});
    }
}
