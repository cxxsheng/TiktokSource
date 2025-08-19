package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class PostUnreadUserInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<PostUnreadUserInfo> CREATOR = new C445510HSg(PostUnreadUserInfo.class);

    @SerializedName("avatar_url")
    public final UrlModel avatarUrl;

    @SerializedName("user_id")
    public final String userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.userId);
        parcel.writeParcelable(this.avatarUrl, i);
    }

    public PostUnreadUserInfo() {
    }

    public final UrlModel getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getUserId() {
        return this.userId;
    }

    public PostUnreadUserInfo(Parcel parcel) {
        this.userId = parcel.readString();
        this.avatarUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
