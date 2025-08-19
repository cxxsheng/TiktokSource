package com.ss.android.ugc.aweme.sticker.data;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes49.dex */
public final class MentionStruct implements Serializable, Parcelable {

    @SerializedName("avatar_thumb")
    public UrlModel avatarThumb;

    @SerializedName("follow_status")
    public int followStatus;

    @SerializedName("sec_uid")
    public String secUid;
    public String signature;

    @SerializedName("text_content")
    public String textContent;

    @SerializedName("user_id")
    public String userId;

    @SerializedName("user_name")
    public String username;
    public static final Parcelable.Creator<MentionStruct> CREATOR = new C445510HSg(MentionStruct.class);
    public static final ProtoAdapter<MentionStruct> ADAPTER = new ProtobufMentionStickerStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.userId);
        parcel.writeString(this.secUid);
        parcel.writeString(this.username);
        parcel.writeString(this.textContent);
        parcel.writeInt(this.followStatus);
        parcel.writeParcelable(this.avatarThumb, i);
        parcel.writeString(this.signature);
    }

    public UrlModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public int getFollowStatus() {
        return this.followStatus;
    }

    public String getSecUid() {
        return this.secUid;
    }

    public String getSignature() {
        return this.signature;
    }

    public String getTextContent() {
        return this.textContent;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getUsername() {
        return this.username;
    }

    public MentionStruct() {
        this.userId = "";
        this.secUid = "";
        this.username = "";
        this.textContent = "";
    }

    public void setAvatarThumb(UrlModel urlModel) {
        this.avatarThumb = urlModel;
    }

    public void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public void setSecUid(String str) {
        this.secUid = str;
    }

    public void setSignature(String str) {
        this.signature = str;
    }

    public void setTextContent(String str) {
        this.textContent = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public MentionStruct(Parcel parcel) {
        this.userId = "";
        this.secUid = "";
        this.username = "";
        this.textContent = "";
        this.userId = parcel.readString();
        this.secUid = parcel.readString();
        this.username = parcel.readString();
        this.textContent = parcel.readString();
        this.followStatus = parcel.readInt();
        this.avatarThumb = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.signature = parcel.readString();
    }

    public MentionStruct(String str, String str2, String str3, String str4, int i) {
        this.userId = str;
        this.secUid = str2;
        this.username = str3;
        this.textContent = str4;
        this.followStatus = i;
    }
}
