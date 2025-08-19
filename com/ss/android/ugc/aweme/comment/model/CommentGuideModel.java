package com.ss.android.ugc.aweme.comment.model;

import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentGuideModel implements ICommentItem, Serializable {
    public final Aweme aweme;
    public final CommentGuideInfo cmtGuideInfo;
    public String id;
    public boolean isShowInList;
    public int viewType;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final CommentGuideInfo getCmtGuideInfo() {
        return this.cmtGuideInfo;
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

    public CommentGuideModel() {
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

    public CommentGuideModel(CommentGuideInfo commentGuideInfo, Aweme aweme) {
        this.cmtGuideInfo = commentGuideInfo;
        this.aweme = aweme;
        this.viewType = 506;
        this.id = "";
        this.isShowInList = true;
    }
}
