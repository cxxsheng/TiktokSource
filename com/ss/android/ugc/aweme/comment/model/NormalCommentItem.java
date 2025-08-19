package com.ss.android.ugc.aweme.comment.model;

import com.ss.android.ugc.aweme.comment.api.ICommentItem;

/* loaded from: classes18.dex */
public final class NormalCommentItem implements ICommentItem {
    public int viewType = -1;
    public String id = "";

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public final String getId() {
        return this.id;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public final int getViewType() {
        return this.viewType;
    }

    public final void LIZ(int i) {
        this.viewType = i;
    }
}
