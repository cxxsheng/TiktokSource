package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.ugc.aweme.creative.CommentModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class CommentModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<CommentModel> CREATOR = new Parcelable.Creator<CommentModel>() { // from class: X.0FtI
        @Override // android.os.Parcelable.Creator
        public final CommentModel[] newArray(int i) {
            return new CommentModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CommentModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Integer numValueOf2;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            int i = parcel.readInt();
            String string8 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            float f3 = parcel.readFloat();
            float f4 = parcel.readFloat();
            int i4 = parcel.readInt();
            int i5 = parcel.readInt();
            int i6 = parcel.readInt();
            int i7 = parcel.readInt();
            int i8 = parcel.readInt();
            Boolean boolValueOf = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string9 = parcel.readString();
            UrlModel urlModel = (UrlModel) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new CommentModel(string, string2, arrayListCreateStringArrayList, string3, string4, string5, string6, string7, i, string8, arrayListCreateStringArrayList2, i2, i3, f, f2, f3, f4, i4, i5, i6, i7, i8, numValueOf, string9, urlModel, numValueOf2, boolValueOf);
        }
    };

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("aweme_type")
    public Integer awemeType;

    @SerializedName("channel_id")
    public int channelId;

    @SerializedName("comment_id")
    public String commentId;

    @SerializedName("comment_msg")
    public String commentMsg;

    @SerializedName("cover_image")
    public UrlModel coverImage;

    @SerializedName("emoji")
    public List<String> emoji;

    @SerializedName("emoji_height")
    public int emojiHeight;

    @SerializedName("emoji_width")
    public int emojiWidth;

    @SerializedName("enter_method")
    public String enterMethod;

    @SerializedName("follow_status")
    public int followStatus;

    @SerializedName("follower_status")
    public int followerStatus;

    @SerializedName("is_author")
    public int isAuthor;

    @SerializedName("is_deleted")
    public int isDeleted;

    @SerializedName("publish_in_comment_panel")
    public Boolean publishInCommentPanel;

    @SerializedName("relation_tag")
    public int relationTag;

    @SerializedName("reply_id")
    public String replyId;

    @SerializedName("reply_to_reply_id")
    public String replyToReplyId;

    @SerializedName("rotate")
    public float rotate;

    @SerializedName("scale")
    public float scale;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("type")
    public Integer type;

    @SerializedName("user_avatar")
    public List<String> userAvatar;

    @SerializedName("user_id")
    public String userId;

    @SerializedName("user_name")
    public String userName;

    @SerializedName("x")
    public float x;

    @SerializedName("y")
    public float y;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.userId);
        dest.writeString(this.userName);
        dest.writeStringList(this.userAvatar);
        dest.writeString(this.commentMsg);
        dest.writeString(this.commentId);
        dest.writeString(this.awemeId);
        dest.writeString(this.replyId);
        dest.writeString(this.replyToReplyId);
        dest.writeInt(this.channelId);
        dest.writeString(this.enterMethod);
        dest.writeStringList(this.emoji);
        dest.writeInt(this.emojiWidth);
        dest.writeInt(this.emojiHeight);
        dest.writeFloat(this.x);
        dest.writeFloat(this.y);
        dest.writeFloat(this.rotate);
        dest.writeFloat(this.scale);
        dest.writeInt(this.relationTag);
        dest.writeInt(this.isAuthor);
        dest.writeInt(this.isDeleted);
        dest.writeInt(this.followStatus);
        dest.writeInt(this.followerStatus);
        Integer num = this.type;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.title);
        dest.writeSerializable(this.coverImage);
        Integer num2 = this.awemeType;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Boolean bool = this.publishInCommentPanel;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final Integer getAwemeType() {
        return this.awemeType;
    }

    public final int getChannelId() {
        return this.channelId;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final String getCommentMsg() {
        return this.commentMsg;
    }

    public final UrlModel getCoverImage() {
        return this.coverImage;
    }

    public final List<String> getEmoji() {
        return this.emoji;
    }

    public final int getEmojiHeight() {
        return this.emojiHeight;
    }

    public final int getEmojiWidth() {
        return this.emojiWidth;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final int getFollowerStatus() {
        return this.followerStatus;
    }

    public final Boolean getPublishInCommentPanel() {
        return this.publishInCommentPanel;
    }

    public final int getRelationTag() {
        return this.relationTag;
    }

    public final String getReplyId() {
        return this.replyId;
    }

    public final String getReplyToReplyId() {
        return this.replyToReplyId;
    }

    public final float getRotate() {
        return this.rotate;
    }

    public final float getScale() {
        return this.scale;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getType() {
        return this.type;
    }

    public final List<String> getUserAvatar() {
        return this.userAvatar;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final int isAuthor() {
        return this.isAuthor;
    }

    public final int isDeleted() {
        return this.isDeleted;
    }

    public CommentModel() {
        this(null, null, new ArrayList(), null, null, null, null, "", 0, null, new ArrayList(), 0, 0, -1.0f, -1.0f, 0.0f, 1.0f, 0, 0, 0, 0, 0, null, null, null, null, null);
    }

    public final void setAuthor(int i) {
        this.isAuthor = i;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setAwemeType(Integer num) {
        this.awemeType = num;
    }

    public final void setChannelId(int i) {
        this.channelId = i;
    }

    public final void setCommentId(String str) {
        this.commentId = str;
    }

    public final void setCommentMsg(String str) {
        this.commentMsg = str;
    }

    public final void setCoverImage(UrlModel urlModel) {
        this.coverImage = urlModel;
    }

    public final void setDeleted(int i) {
        this.isDeleted = i;
    }

    public final void setEmojiHeight(int i) {
        this.emojiHeight = i;
    }

    public final void setEmojiWidth(int i) {
        this.emojiWidth = i;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public final void setFollowerStatus(int i) {
        this.followerStatus = i;
    }

    public final void setPublishInCommentPanel(Boolean bool) {
        this.publishInCommentPanel = bool;
    }

    public final void setRelationTag(int i) {
        this.relationTag = i;
    }

    public final void setReplyId(String str) {
        this.replyId = str;
    }

    public final void setRotate(float f) {
        this.rotate = f;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public final void setUserName(String str) {
        this.userName = str;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public final void setEmoji(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.emoji = list;
    }

    public final void setReplyToReplyId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.replyToReplyId = str;
    }

    public final void setUserAvatar(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.userAvatar = list;
    }

    public CommentModel(String str, String str2, List<String> userAvatar, String str3, String str4, String str5, String str6, String replyToReplyId, int i, String str7, List<String> emoji, int i2, int i3, float f, float f2, float f3, float f4, int i4, int i5, int i6, int i7, int i8, Integer num, String str8, UrlModel urlModel, Integer num2, Boolean bool) {
        Intrinsics.checkNotNullParameter(userAvatar, "userAvatar");
        Intrinsics.checkNotNullParameter(replyToReplyId, "replyToReplyId");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        this.userId = str;
        this.userName = str2;
        this.userAvatar = userAvatar;
        this.commentMsg = str3;
        this.commentId = str4;
        this.awemeId = str5;
        this.replyId = str6;
        this.replyToReplyId = replyToReplyId;
        this.channelId = i;
        this.enterMethod = str7;
        this.emoji = emoji;
        this.emojiWidth = i2;
        this.emojiHeight = i3;
        this.x = f;
        this.y = f2;
        this.rotate = f3;
        this.scale = f4;
        this.relationTag = i4;
        this.isAuthor = i5;
        this.isDeleted = i6;
        this.followStatus = i7;
        this.followerStatus = i8;
        this.type = num;
        this.title = str8;
        this.coverImage = urlModel;
        this.awemeType = num2;
        this.publishInCommentPanel = bool;
    }
}
