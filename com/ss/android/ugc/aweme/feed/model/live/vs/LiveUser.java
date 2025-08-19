package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class LiveUser implements Serializable, Cloneable, Parcelable {
    public static final Parcelable.Creator<LiveUser> CREATOR = new C445510HSg(LiveUser.class);

    @SerializedName("avatar_large")
    public UrlModel avatarLarge;

    @SerializedName("avatar_medium")
    public UrlModel avatarMedium;

    @SerializedName("avatar_thumb")
    public UrlModel avatarThumb;

    @SerializedName("follow_info")
    public FollowInfo followInfo;

    @SerializedName("id")
    public long id;

    @SerializedName("nickname")
    public String nickname;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("secret")
    public long secret;

    @SerializedName("short_id")
    public long shortId;

    @SerializedName("display_id")
    public String uniqueId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.secUid);
        parcel.writeLong(this.shortId);
        parcel.writeString(this.nickname);
        parcel.writeParcelable(this.avatarLarge, i);
        parcel.writeParcelable(this.avatarMedium, i);
        parcel.writeParcelable(this.avatarThumb, i);
        parcel.writeParcelable(this.followInfo, i);
        parcel.writeString(this.uniqueId);
        parcel.writeLong(this.secret);
    }

    public LiveUser() {
    }

    public String getSecUid() {
        return this.secUid;
    }

    public void setSecUid(String str) {
        this.secUid = str;
    }

    public LiveUser(Parcel parcel) {
        this.id = parcel.readLong();
        this.secUid = parcel.readString();
        this.shortId = parcel.readLong();
        this.nickname = parcel.readString();
        this.avatarLarge = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.avatarMedium = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.avatarThumb = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.followInfo = (FollowInfo) parcel.readParcelable(FollowInfo.class.getClassLoader());
        this.uniqueId = parcel.readString();
        this.secret = parcel.readLong();
    }
}
