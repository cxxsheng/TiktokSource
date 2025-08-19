package com.ss.android.ugc.aweme.comment.root;

import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes18.dex */
public interface IGroupDataAccessor {
    long getCommentCount(long j);

    User getGroupAuthor();

    boolean isSelf();

    void setCommentCount(long j);
}
