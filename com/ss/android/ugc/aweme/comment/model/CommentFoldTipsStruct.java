package com.ss.android.ugc.aweme.comment.model;

import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFoldTipsStruct implements ICommentItem, Serializable {
    public static final Companion Companion = new Companion();
    public Integer commentFoldTipsStatus;
    public int foldedCommentCount;
    public int viewType = 505;
    public String id = "";
    public boolean isShowInList = true;
    public boolean showDivider = true;

    public static final class Companion {
    }

    public final Integer getCommentFoldTipsStatus() {
        return this.commentFoldTipsStatus;
    }

    public final int getFoldedCommentCount() {
        return this.foldedCommentCount;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public String getId() {
        return this.id;
    }

    public final boolean getShowDivider() {
        return this.showDivider;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public int getViewType() {
        return this.viewType;
    }

    public final boolean isShowInList() {
        return this.isShowInList;
    }

    public final void setCommentFoldTipsStatus(Integer num) {
        this.commentFoldTipsStatus = num;
    }

    public final void setFoldedCommentCount(int i) {
        this.foldedCommentCount = i;
    }

    public final void setShowDivider(boolean z) {
        this.showDivider = z;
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
}
