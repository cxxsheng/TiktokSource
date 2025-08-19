package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes28.dex */
public class VideoReplyStruct implements Serializable, Parcelable {

    @SerializedName("alias_comment_id")
    public long aliasCommentId;

    @SerializedName("aweme_id")
    public long awemeId;

    @SerializedName("comment_id")
    public long commentId;

    @SerializedName("reply_aweme_version")
    public int replyAwemeVersion;

    @SerializedName("reply_type")
    public Integer replyType;

    @SerializedName("reply_user_id")
    public long replyUserId;
    public static final Parcelable.Creator<VideoReplyStruct> CREATOR = new C445510HSg(VideoReplyStruct.class);
    public static final ProtoAdapter<VideoReplyStruct> ADAPTER = new ProtobufVideoReplyStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.awemeId);
        parcel.writeLong(this.commentId);
        parcel.writeLong(this.aliasCommentId);
        if (this.replyType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.replyType.intValue());
        }
        parcel.writeLong(this.replyUserId);
        parcel.writeInt(this.replyAwemeVersion);
    }

    public VideoReplyStruct() {
    }

    public long getAliasCommentId() {
        return this.aliasCommentId;
    }

    public long getAwemeId() {
        return this.awemeId;
    }

    public long getCommentId() {
        return this.commentId;
    }

    public void setAliasCommentId(long j) {
        this.aliasCommentId = j;
    }

    public void setAwemeId(long j) {
        this.awemeId = j;
    }

    public void setCommentId(long j) {
        this.commentId = j;
    }

    public VideoReplyStruct(Parcel parcel) {
        Integer numValueOf;
        this.awemeId = parcel.readLong();
        this.commentId = parcel.readLong();
        this.aliasCommentId = parcel.readLong();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.replyType = numValueOf;
        this.replyUserId = parcel.readLong();
        this.replyAwemeVersion = parcel.readInt();
    }
}
