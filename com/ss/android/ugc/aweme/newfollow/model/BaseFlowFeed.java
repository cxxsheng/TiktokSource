package com.ss.android.ugc.aweme.newfollow.model;

import X.InterfaceC1331780keT;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes15.dex */
public abstract class BaseFlowFeed extends BaseResponse implements InterfaceC1331780keT {
    public String requestId;

    public Aweme getAweme() {
        return null;
    }

    public List<Comment> getCommentList() {
        return null;
    }

    public abstract int getFeedType();

    public List<User> getLikeList() {
        return null;
    }

    public boolean needUpdateComment() {
        return false;
    }

    public void setAweme(Aweme aweme) {
    }

    public void setCommentList(List<Comment> list) {
    }

    public abstract void setFeedType(int i);

    @Override // X.InterfaceC1331780keT
    public String getRequestId() {
        return this.requestId;
    }

    public String getAwemeAuthorId() {
        if (getAweme() != null) {
            return getAweme().getAuthorUid();
        }
        return null;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }
}
