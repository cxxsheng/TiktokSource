package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentPublishTipsItem implements ICommentItem {
    public final Comment comment;
    public final CommentRoot<?> commentRoot;
    public String id;
    public final Integer leftQuota;
    public final String successToastMsg;
    public final Integer toastType;
    public final ToolTipInfoStruct toolTipInfoStruct;
    public int viewType;

    public final int hashCode() {
        Comment comment = this.comment;
        int iHashCode = (comment == null ? 0 : comment.hashCode()) * 31;
        ToolTipInfoStruct toolTipInfoStruct = this.toolTipInfoStruct;
        int iHashCode2 = (iHashCode + (toolTipInfoStruct == null ? 0 : toolTipInfoStruct.hashCode())) * 31;
        CommentRoot<?> commentRoot = this.commentRoot;
        int iHashCode3 = (iHashCode2 + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        Integer num = this.toastType;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.leftQuota;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.successToastMsg;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentPublishTipsItem(comment=");
        sb.append(this.comment);
        sb.append(", toolTipInfoStruct=");
        sb.append(this.toolTipInfoStruct);
        sb.append(", commentRoot=");
        sb.append(this.commentRoot);
        sb.append(", toastType=");
        sb.append(this.toastType);
        sb.append(", leftQuota=");
        sb.append(this.leftQuota);
        sb.append(", successToastMsg=");
        sb.append(this.successToastMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Comment LIZ() {
        return this.comment;
    }

    public final CommentRoot<?> LIZIZ() {
        return this.commentRoot;
    }

    public final Integer LIZJ() {
        return this.leftQuota;
    }

    public final String LIZLLL() {
        return this.successToastMsg;
    }

    public final Integer LJ() {
        return this.toastType;
    }

    public final ToolTipInfoStruct LJFF() {
        return this.toolTipInfoStruct;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public final String getId() {
        return this.id;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public final int getViewType() {
        return this.viewType;
    }

    public CommentPublishTipsItem() {
        this(null, null, null, null, null, null);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(CommentPublishTipsItem.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.model.CommentPublishTipsItem");
        if (Intrinsics.areEqual(this.comment, ((CommentPublishTipsItem) obj).comment)) {
            return true;
        }
        return false;
    }

    public CommentPublishTipsItem(Comment comment, ToolTipInfoStruct toolTipInfoStruct, CommentRoot<?> commentRoot, Integer num, Integer num2, String str) {
        this.comment = comment;
        this.toolTipInfoStruct = toolTipInfoStruct;
        this.commentRoot = commentRoot;
        this.toastType = num;
        this.leftQuota = num2;
        this.successToastMsg = str;
        this.viewType = 508;
        this.id = "";
    }
}
