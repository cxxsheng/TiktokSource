package com.ss.android.ugc.aweme.comment.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class CommentReplyListConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<CommentReplyListConfig> CREATOR = new C445510HSg(CommentReplyListConfig.class);

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("reply_list")
    public List<Comment> replyComments;

    @SerializedName("total")
    public long total;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.cursor);
        parcel.writeLong(this.total);
        parcel.writeInt(this.hasMore);
        parcel.writeTypedList(this.replyComments);
    }

    public CommentReplyListConfig() {
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final List<Comment> getReplyComments() {
        return this.replyComments;
    }

    public final long getTotal() {
        return this.total;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }

    public final void setReplyComments(List<Comment> list) {
        this.replyComments = list;
    }

    public final void setTotal(long j) {
        this.total = j;
    }

    public CommentReplyListConfig(Parcel parcel) {
        this.cursor = parcel.readLong();
        this.total = parcel.readLong();
        this.hasMore = parcel.readInt();
        this.replyComments = parcel.createTypedArrayList(Comment.CREATOR);
    }
}
