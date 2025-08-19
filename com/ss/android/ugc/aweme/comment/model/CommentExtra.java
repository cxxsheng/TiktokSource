package com.ss.android.ugc.aweme.comment.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class CommentExtra implements Serializable, Parcelable {
    public static final Parcelable.Creator<CommentExtra> CREATOR = new C445510HSg(CommentExtra.class);

    @SerializedName("hotspot_comment_info")
    public HotSpotCommentInfo hotSpotCommentInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.hotSpotCommentInfo, i);
    }

    public CommentExtra() {
    }

    public final HotSpotCommentInfo getHotSpotCommentInfo() {
        return this.hotSpotCommentInfo;
    }

    public final void setHotSpotCommentInfo(HotSpotCommentInfo hotSpotCommentInfo) {
        this.hotSpotCommentInfo = hotSpotCommentInfo;
    }

    public CommentExtra(Parcel parcel) {
        this.hotSpotCommentInfo = (HotSpotCommentInfo) parcel.readParcelable(HotSpotCommentInfo.class.getClassLoader());
    }
}
