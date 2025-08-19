package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes44.dex */
public class RelationLabelUser implements Serializable, Parcelable {

    @SerializedName("avatar")
    public UrlModel avatarLarger;

    @SerializedName("avatar_thumb")
    public UrlModel avatarThumb;

    @SerializedName("follow_status")
    public int followStatus;

    @SerializedName("nickname")
    public String nickName;

    @SerializedName("remark_name")
    public String remarkName;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("uid")
    public long uid;
    public static final Parcelable.Creator<RelationLabelUser> CREATOR = new C445510HSg(RelationLabelUser.class);
    public static final ProtoAdapter<RelationLabelUser> ADAPTER = new ProtobufRelativeUserStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.uid);
        parcel.writeString(this.secUid);
        parcel.writeString(this.nickName);
        parcel.writeString(this.remarkName);
        parcel.writeParcelable(this.avatarLarger, i);
        parcel.writeParcelable(this.avatarThumb, i);
        parcel.writeInt(this.followStatus);
    }

    public UrlModel getAvatarLarger() {
        return this.avatarLarger;
    }

    public UrlModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public int getFollowStatus() {
        return this.followStatus;
    }

    public String getNickName() {
        return this.nickName;
    }

    public String getRemarkName() {
        return this.remarkName;
    }

    public String getSecUid() {
        return this.secUid;
    }

    public long getUid() {
        return this.uid;
    }

    public RelationLabelUser() {
        this.secUid = "";
        this.nickName = "";
        this.remarkName = "";
    }

    public void setAvatarLarger(UrlModel urlModel) {
        this.avatarLarger = urlModel;
    }

    public void setAvatarThumb(UrlModel urlModel) {
        this.avatarThumb = urlModel;
    }

    public void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public void setRemarkName(String str) {
        this.remarkName = str;
    }

    public void setSecUid(String str) {
        this.secUid = str;
    }

    public void setUid(long j) {
        this.uid = j;
    }

    public RelationLabelUser(Parcel parcel) {
        this.secUid = "";
        this.nickName = "";
        this.remarkName = "";
        this.uid = parcel.readLong();
        this.secUid = parcel.readString();
        this.nickName = parcel.readString();
        this.remarkName = parcel.readString();
        this.avatarLarger = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.avatarThumb = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.followStatus = parcel.readInt();
    }

    public RelationLabelUser(long j, String str, String str2, UrlModel urlModel, UrlModel urlModel2, int i) {
        this.secUid = "";
        this.uid = j;
        this.nickName = str;
        this.remarkName = str2;
        this.avatarLarger = urlModel;
        this.avatarThumb = urlModel2;
        this.followStatus = i;
    }
}
