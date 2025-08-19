package com.bytedance.ies.ugc.aweme.learning.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.CommentStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BookCommentResp extends CommonResponse {
    public String clickUidForFe;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public final CommentStruct comment;

    @SerializedName("second_verify_type")
    public final String decision_type;

    public final BookCommentResp copy(CommentStruct commentStruct, String decision_type, String str) {
        Intrinsics.checkNotNullParameter(decision_type, "decision_type");
        return new BookCommentResp(commentStruct, decision_type, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BookCommentResp)) {
            return false;
        }
        BookCommentResp bookCommentResp = (BookCommentResp) obj;
        return Intrinsics.areEqual(this.comment, bookCommentResp.comment) && Intrinsics.areEqual(this.decision_type, bookCommentResp.decision_type) && Intrinsics.areEqual(this.clickUidForFe, bookCommentResp.clickUidForFe);
    }

    public int hashCode() {
        CommentStruct commentStruct = this.comment;
        int iHashCode = (((commentStruct == null ? 0 : commentStruct.hashCode()) * 31) + this.decision_type.hashCode()) * 31;
        String str = this.clickUidForFe;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BookCommentResp(comment=");
        sb.append(this.comment);
        sb.append(", decision_type=");
        sb.append(this.decision_type);
        sb.append(", clickUidForFe=");
        sb.append(this.clickUidForFe);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getClickUidForFe() {
        return this.clickUidForFe;
    }

    public final CommentStruct getComment() {
        return this.comment;
    }

    public final String getDecision_type() {
        return this.decision_type;
    }

    public BookCommentResp() {
        this(null, "", "");
    }

    public final void setClickUidForFe(String str) {
        this.clickUidForFe = str;
    }

    public BookCommentResp(CommentStruct commentStruct, String decision_type, String str) {
        Intrinsics.checkNotNullParameter(decision_type, "decision_type");
        this.comment = commentStruct;
        this.decision_type = decision_type;
        this.clickUidForFe = str;
    }
}
