package com.ss.android.ugc.aweme.comment.root;

import X.C10W6;
import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes18.dex */
public abstract class GroupDataAccessor<T> implements IGroupDataAccessor {
    public final T LIZ;

    @Override // com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
    public long getCommentCount(long j) {
        return j;
    }

    @Override // com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
    public User getGroupAuthor() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
    public void setCommentCount(long j) {
    }

    public final T getGroupData() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
    public boolean isSelf() {
        return C10W6.LJIL(getGroupAuthor());
    }

    public GroupDataAccessor(T t2) {
        this.LIZ = t2;
    }
}
