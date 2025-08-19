package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class TopFollowUnreadStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<TopFollowUnreadStruct> CREATOR = new C445510HSg(TopFollowUnreadStruct.class);

    @SerializedName("bubble_uid")
    public String authorId;

    @SerializedName("bubble_avatar")
    public UrlModel avatar;

    @SerializedName("has_unread")
    public Integer hasUnread;

    @SerializedName("bubble_nickname")
    public String nickName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.hasUnread == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.hasUnread.intValue());
        }
        parcel.writeString(this.nickName);
        parcel.writeParcelable(this.avatar, i);
        parcel.writeString(this.authorId);
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final UrlModel getAvatar() {
        return this.avatar;
    }

    public final Integer getHasUnread() {
        return this.hasUnread;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public TopFollowUnreadStruct() {
        this.hasUnread = 0;
        this.nickName = "";
        this.authorId = "";
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setAvatar(UrlModel urlModel) {
        this.avatar = urlModel;
    }

    public final void setHasUnread(Integer num) {
        this.hasUnread = num;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public TopFollowUnreadStruct(Parcel parcel) {
        Integer numValueOf;
        this.hasUnread = 0;
        this.nickName = "";
        this.authorId = "";
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.hasUnread = numValueOf;
        this.nickName = parcel.readString();
        this.avatar = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.authorId = parcel.readString();
    }
}
