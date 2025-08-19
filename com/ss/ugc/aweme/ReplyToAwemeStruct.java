package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes28.dex */
public final class ReplyToAwemeStruct implements Serializable, Parcelable {

    @SerializedName("alias_comment_id")
    public String aliasCommentId;

    @SerializedName("author_avatar")
    public UrlModel authorAvatar;

    @SerializedName("author_nickname")
    public String authorNickname;

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("aweme_type")
    public Integer awemeType;

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("desc")
    public String desc;

    @SerializedName("is_available")
    public Boolean isAvailable;

    @SerializedName("playing_aweme_id")
    public String playingAwemeId;

    @SerializedName("reply_id")
    public String replyId;

    @SerializedName("reply_to_reply_id")
    public String replyToReplyId;

    @SerializedName("sec_user_id")
    public String secUserId;

    @SerializedName("type")
    public Integer type;

    @SerializedName("user_id")
    public String userId;
    public static final Parcelable.Creator<ReplyToAwemeStruct> CREATOR = new C445510HSg(ReplyToAwemeStruct.class);
    public static final ProtoAdapter<ReplyToAwemeStruct> ADAPTER = new ProtobufReplyToAwemeStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.playingAwemeId);
        parcel.writeString(this.replyId);
        parcel.writeString(this.replyToReplyId);
        parcel.writeString(this.userId);
        parcel.writeString(this.awemeId);
        parcel.writeString(this.desc);
        parcel.writeString(this.authorNickname);
        parcel.writeParcelable(this.cover, i);
        parcel.writeString(this.secUserId);
        parcel.writeString(this.aliasCommentId);
        if (this.awemeType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.awemeType.intValue());
        }
        if (this.isAvailable == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isAvailable.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.authorAvatar, i);
        if (this.type == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.type.intValue());
        }
    }

    public ReplyToAwemeStruct() {
    }

    public ReplyToAwemeStruct(Parcel parcel) {
        boolean z;
        this.playingAwemeId = parcel.readString();
        this.replyId = parcel.readString();
        this.replyToReplyId = parcel.readString();
        this.userId = parcel.readString();
        this.awemeId = parcel.readString();
        this.desc = parcel.readString();
        this.authorNickname = parcel.readString();
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.secUserId = parcel.readString();
        this.aliasCommentId = parcel.readString();
        if (parcel.readByte() == 0) {
            this.awemeType = null;
        } else {
            this.awemeType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.isAvailable = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.isAvailable = Boolean.valueOf(z);
        }
        this.authorAvatar = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.type = null;
        } else {
            this.type = Integer.valueOf(parcel.readInt());
        }
    }
}
