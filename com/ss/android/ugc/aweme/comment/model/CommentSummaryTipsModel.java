package com.ss.android.ugc.aweme.comment.model;

import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentSummaryTipsModel implements ICommentItem, Serializable {
    public final Aweme aweme;
    public String id;
    public final CommentHintInfo info;
    public boolean isShowInList;
    public int viewType;

    public final Aweme getAweme() {
        return this.aweme;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public String getId() {
        return this.id;
    }

    public final CommentHintInfo getInfo() {
        return this.info;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public int getViewType() {
        return this.viewType;
    }

    public final boolean isShowInList() {
        return this.isShowInList;
    }

    public CommentSummaryTipsModel() {
        this(null, null);
    }

    public final void setShowInList(boolean z) {
        this.isShowInList = z;
    }

    public void setViewType(int i) {
        this.viewType = i;
    }

    public void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public CommentSummaryTipsModel(Aweme aweme, CommentHintInfo commentHintInfo) {
        this.aweme = aweme;
        this.info = commentHintInfo;
        this.viewType = 507;
        this.id = "";
        this.isShowInList = true;
    }
}
