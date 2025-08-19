package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes18.dex */
public final class CommentStruct implements Serializable, Parcelable {
    public static final long serialVersionUID = 0;

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("cid")
    public String cid;

    @SerializedName("content_type")
    public int contentType;

    @SerializedName("create_time")
    public long createTime;

    @SerializedName("digg_count")
    public int diggCount;

    @SerializedName("forward_id")
    public String forwardId;

    @SerializedName("is_author_digged")
    public boolean isAuthorDigged;

    @SerializedName("label_text")
    public String labelText;

    @SerializedName("label_type")
    public int labelType;

    @SerializedName("rating")
    public String rating;

    @SerializedName("relation_label")
    public RelationDynamicLabel relationLabel;

    @SerializedName("reply_comment")
    public List<CommentStruct> replyComment;

    @SerializedName("reply_comment_total")
    public long replyCommentTotal;

    @SerializedName("reply_id")
    public String replyId;

    @SerializedName("reply_to_reply_id")
    public String replyToReplyId;

    @SerializedName("reply_to_userid")
    public String replyToUserid;

    @SerializedName("reply_to_username")
    public String replyToUsername;

    @SerializedName("status")
    public int status;

    @SerializedName("text")
    public String text;

    @SerializedName("text_extra")
    public List<TextExtraStruct> textExtra;

    @SerializedName("user")
    public User user;

    @SerializedName("user_digged")
    public int userDigged;

    @SerializedName("user_id")
    public long userId;
    public static final Parcelable.Creator<CommentStruct> CREATOR = new C445510HSg(CommentStruct.class);
    public static final ProtoAdapter<CommentStruct> ADAPTER = new ProtobufCommentStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.rating);
        parcel.writeString(this.cid);
        parcel.writeString(this.text);
        parcel.writeString(this.awemeId);
        parcel.writeLong(this.createTime);
        parcel.writeInt(this.diggCount);
        parcel.writeInt(this.status);
        parcel.writeParcelable(this.user, i);
        parcel.writeString(this.replyId);
        parcel.writeInt(this.userDigged);
        parcel.writeTypedList(this.replyComment);
        parcel.writeTypedList(this.textExtra);
        parcel.writeString(this.labelText);
        parcel.writeInt(this.labelType);
        parcel.writeParcelable(this.relationLabel, i);
        parcel.writeString(this.forwardId);
        parcel.writeLong(this.replyCommentTotal);
        parcel.writeString(this.replyToReplyId);
        parcel.writeString(this.replyToUsername);
        parcel.writeString(this.replyToUserid);
        parcel.writeByte(this.isAuthorDigged ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.userId);
        parcel.writeInt(this.contentType);
    }

    public CommentStruct() {
    }

    public String getRating() {
        return this.rating;
    }

    public CommentStruct(Parcel parcel) {
        boolean z;
        this.rating = parcel.readString();
        this.cid = parcel.readString();
        this.text = parcel.readString();
        this.awemeId = parcel.readString();
        this.createTime = parcel.readLong();
        this.diggCount = parcel.readInt();
        this.status = parcel.readInt();
        this.user = (User) parcel.readParcelable(User.class.getClassLoader());
        this.replyId = parcel.readString();
        this.userDigged = parcel.readInt();
        this.replyComment = parcel.createTypedArrayList(CREATOR);
        this.textExtra = parcel.createTypedArrayList(TextExtraStruct.CREATOR);
        this.labelText = parcel.readString();
        this.labelType = parcel.readInt();
        this.relationLabel = (RelationDynamicLabel) parcel.readParcelable(RelationDynamicLabel.class.getClassLoader());
        this.forwardId = parcel.readString();
        this.replyCommentTotal = parcel.readLong();
        this.replyToReplyId = parcel.readString();
        this.replyToUsername = parcel.readString();
        this.replyToUserid = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isAuthorDigged = z;
        this.userId = parcel.readLong();
        this.contentType = parcel.readInt();
    }
}
