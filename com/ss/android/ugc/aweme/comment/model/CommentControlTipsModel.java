package com.ss.android.ugc.aweme.comment.model;

import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.vivo.push.BuildConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentControlTipsModel implements ICommentItem, Serializable {
    public final CommentControlInfo cmtControlInfo;
    public String id;
    public boolean isShowInList;
    public int viewType;

    public final CommentControlInfo getCmtControlInfo() {
        return this.cmtControlInfo;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public String getId() {
        return this.id;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public int getViewType() {
        return this.viewType;
    }

    public final boolean isShowInList() {
        return this.isShowInList;
    }

    public CommentControlTipsModel() {
        this(null);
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

    public CommentControlTipsModel(CommentControlInfo commentControlInfo) {
        this.cmtControlInfo = commentControlInfo;
        this.isShowInList = true;
        this.viewType = BuildConfig.VERSION_CODE;
        this.id = "";
    }
}
