package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class ItemDetail implements Serializable, Parcelable {
    public static final Parcelable.Creator<ItemDetail> CREATOR = new C445510HSg(ItemDetail.class);

    @SerializedName("content_label")
    public String contentLabel;

    @SerializedName("like_count")
    public long likeCount;

    @SerializedName("static_cover")
    public UrlModel staticCover;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.staticCover, i);
        parcel.writeString(this.contentLabel);
        parcel.writeLong(this.likeCount);
    }

    public final String getContentLabel() {
        return this.contentLabel;
    }

    public final long getLikeCount() {
        return this.likeCount;
    }

    public final UrlModel getStaticCover() {
        return this.staticCover;
    }

    public ItemDetail() {
        this(null, null, 0L);
    }

    public final void setContentLabel(String str) {
        this.contentLabel = str;
    }

    public final void setLikeCount(long j) {
        this.likeCount = j;
    }

    public final void setStaticCover(UrlModel urlModel) {
        this.staticCover = urlModel;
    }

    public ItemDetail(Parcel parcel) {
        this(null, null, 0L);
        this.staticCover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.contentLabel = parcel.readString();
        this.likeCount = parcel.readLong();
    }

    public ItemDetail(UrlModel urlModel, String str, long j) {
        this.staticCover = urlModel;
        this.contentLabel = str;
        this.likeCount = j;
    }
}
