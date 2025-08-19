package com.bytedance.ies.ugc.aweme.book.book.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.model.CommonResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BookUserCommentResponse extends CommonResponse {

    @SerializedName("user_comment")
    public BookUserCommentStruct userComment;

    public final BookUserCommentResponse copy(BookUserCommentStruct bookUserCommentStruct) {
        return new BookUserCommentResponse(bookUserCommentStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BookUserCommentResponse) && Intrinsics.areEqual(this.userComment, ((BookUserCommentResponse) obj).userComment);
    }

    public int hashCode() {
        BookUserCommentStruct bookUserCommentStruct = this.userComment;
        if (bookUserCommentStruct == null) {
            return 0;
        }
        return bookUserCommentStruct.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BookUserCommentResponse(userComment=");
        sb.append(this.userComment);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BookUserCommentStruct getUserComment() {
        return this.userComment;
    }

    public BookUserCommentResponse() {
        this(null);
    }

    public final void setUserComment(BookUserCommentStruct bookUserCommentStruct) {
        this.userComment = bookUserCommentStruct;
    }

    public BookUserCommentResponse(BookUserCommentStruct bookUserCommentStruct) {
        this.userComment = bookUserCommentStruct;
    }
}
