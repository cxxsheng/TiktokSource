package com.ss.android.ugc.aweme.comment.model;

import com.ss.android.ugc.aweme.comment.api.ICommentItem;

/* loaded from: classes18.dex */
public final class CommentLoginButtonStruct implements ICommentItem {
    public String id = "";
    public int viewType = 1000;

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public final String getId() {
        return this.id;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public final int getViewType() {
        return this.viewType;
    }
}
