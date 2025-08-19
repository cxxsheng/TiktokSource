package com.ss.android.ugc.aweme.comment.model;

import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentIntentionInfo implements ICommentItem, Serializable {
    public final Comment comment;
    public final CommentIntentionStruct commentIntentionStruct;
    public String id;
    public final String triggerAction;
    public int viewType;

    public final Comment getComment() {
        return this.comment;
    }

    public final CommentIntentionStruct getCommentIntentionStruct() {
        return this.commentIntentionStruct;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public String getId() {
        return this.id;
    }

    public final String getTriggerAction() {
        return this.triggerAction;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public int getViewType() {
        return this.viewType;
    }

    public CommentIntentionInfo() {
        this(null, null, null);
    }

    public void setViewType(int i) {
        this.viewType = i;
    }

    public void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public CommentIntentionInfo(CommentIntentionStruct commentIntentionStruct, String str, Comment comment) {
        String cid;
        this.commentIntentionStruct = commentIntentionStruct;
        this.triggerAction = str;
        this.comment = comment;
        this.id = (comment == null || (cid = comment.getCid()) == null) ? "" : cid;
        this.viewType = 502;
    }
}
