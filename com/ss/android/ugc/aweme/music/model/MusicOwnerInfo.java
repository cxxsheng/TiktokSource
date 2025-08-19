package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class MusicOwnerInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<MusicOwnerInfo> CREATOR = new C445510HSg(MusicOwnerInfo.class);

    @SerializedName("avatar")
    public UrlModel avatar;

    @SerializedName("enter_type")
    public int enterType;

    @SerializedName("follow_status")
    public int followStatus;

    @SerializedName("handle")
    public String handle;

    @SerializedName("nick_name")
    public String nickName;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("uid")
    public String uid;

    @SerializedName("is_verified")
    public boolean verified;

    public interface ArtistType {
        public static final Companion Companion = Companion.$$INSTANCE;

        public static final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.uid);
        parcel.writeString(this.secUid);
        parcel.writeInt(this.followStatus);
        parcel.writeString(this.nickName);
        parcel.writeString(this.handle);
        parcel.writeParcelable(this.avatar, i);
        parcel.writeByte(this.verified ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.enterType);
    }

    public MusicOwnerInfo() {
    }

    public final UrlModel getAvatar() {
        return this.avatar;
    }

    public final int getEnterType() {
        return this.enterType;
    }

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final String getHandle() {
        return this.handle;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getUid() {
        return this.uid;
    }

    public final boolean getVerified() {
        return this.verified;
    }

    public final void setAvatar(UrlModel urlModel) {
        this.avatar = urlModel;
    }

    public final void setEnterType(int i) {
        this.enterType = i;
    }

    public final void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public final void setHandle(String str) {
        this.handle = str;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void setVerified(boolean z) {
        this.verified = z;
    }

    public MusicOwnerInfo(Parcel parcel) {
        boolean z;
        this.uid = parcel.readString();
        this.secUid = parcel.readString();
        this.followStatus = parcel.readInt();
        this.nickName = parcel.readString();
        this.handle = parcel.readString();
        this.avatar = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.verified = z;
        this.enterType = parcel.readInt();
    }
}
