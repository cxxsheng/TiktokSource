package com.ss.android.ugc.aweme.comment.model;

import com.ss.android.ugc.aweme.comment.api.ICommentItem;

/* loaded from: classes18.dex */
public final class CommentAllReplyItem implements ICommentItem {
    public String text;
    public int viewType = 302;
    public String id = "";

    public final String LIZ() {
        return this.text;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public final String getId() {
        return this.id;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public final int getViewType() {
        return this.viewType;
    }

    public final void LIZIZ(String str) {
        this.text = str;
    }

    public final void LIZJ(int i) {
        this.viewType = 302;
    }
}
