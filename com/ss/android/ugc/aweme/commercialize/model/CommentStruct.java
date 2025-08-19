package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes18.dex */
public class CommentStruct extends Comment {
    public static final Parcelable.Creator<CommentStruct> CREATOR = new C445510HSg(CommentStruct.class);
    public static final long serialVersionUID = 1075399560205544614L;
    public int adType;
    public String aid;

    @SerializedName("avatar_icon")
    public UrlModel avatarIcon;

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("comment_info")
    public String commentInfo;

    @SerializedName("comment_nickname")
    public String commentNickName;

    @SerializedName("comment_style")
    public int commentStyle;

    @SerializedName("comment_time")
    public long commentTime;

    @SerializedName("font_scale_type")
    public int fontScaleType;
    public boolean isAdFake;

    @SerializedName("show_button_number")
    public int showButtonNumber;

    @SerializedName("show_comment_number")
    public int showCommentNumber;

    @SerializedName("source")
    public String source;

    @SerializedName("tag_text")
    public String tagText;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("type")
    public int type;

    @SerializedName("use_native_icon")
    public int useNativeIcon;

    public CommentStruct(Parcel parcel) {
        super(parcel);
        this.avatarIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.source = parcel.readString();
        this.title = parcel.readString();
        this.buttonText = parcel.readString();
        this.commentInfo = parcel.readString();
        this.commentTime = parcel.readLong();
        this.commentStyle = parcel.readInt();
        this.showButtonNumber = parcel.readInt();
        this.commentNickName = parcel.readString();
        this.useNativeIcon = parcel.readInt();
        this.type = parcel.readInt();
        this.tagText = parcel.readString();
        this.showCommentNumber = parcel.readInt();
        this.fontScaleType = parcel.readInt();
        this.aid = parcel.readString();
        this.isAdFake = parcel.readByte() != 0;
        this.adType = parcel.readInt();
    }

    @Override // com.ss.android.ugc.aweme.comment.model.Comment, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.comment.model.Comment, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.avatarIcon, i);
        parcel.writeString(this.source);
        parcel.writeString(this.title);
        parcel.writeString(this.buttonText);
        parcel.writeString(this.commentInfo);
        parcel.writeLong(this.commentTime);
        parcel.writeInt(this.commentStyle);
        parcel.writeInt(this.showButtonNumber);
        parcel.writeString(this.commentNickName);
        parcel.writeInt(this.useNativeIcon);
        parcel.writeInt(this.type);
        parcel.writeString(this.tagText);
        parcel.writeInt(this.showCommentNumber);
        parcel.writeInt(this.fontScaleType);
        parcel.writeString(this.aid);
        parcel.writeByte(this.isAdFake ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.adType);
    }

    public CommentStruct() {
    }

    public int getAdType() {
        return this.adType;
    }

    public String getAid() {
        return this.aid;
    }

    public UrlModel getAvatarIcon() {
        return this.avatarIcon;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public String getCommentInfo() {
        return this.commentInfo;
    }

    public String getCommentNickName() {
        return this.commentNickName;
    }

    public int getCommentStyle() {
        return this.commentStyle;
    }

    public long getCommentTime() {
        return this.commentTime;
    }

    public int getFontScaleType() {
        return this.fontScaleType;
    }

    public int getShowButtonNumber() {
        return this.showButtonNumber;
    }

    public int getShowCommentNumber() {
        return this.showCommentNumber;
    }

    public String getSource() {
        return this.source;
    }

    public String getTagText() {
        return this.tagText;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public int getUseNativeIcon() {
        return this.useNativeIcon;
    }

    public boolean isAdFake() {
        return this.isAdFake;
    }

    public boolean isUseNativeIcon() {
        if (this.useNativeIcon == 1) {
            return true;
        }
        return false;
    }

    public CommentStruct setAdFake(boolean z) {
        this.isAdFake = z;
        return this;
    }

    public void setAdType(int i) {
        this.adType = i;
    }

    public CommentStruct setAid(String str) {
        this.aid = str;
        return this;
    }

    public void setAvatarIcon(UrlModel urlModel) {
        this.avatarIcon = urlModel;
    }

    public void setButtonText(String str) {
        this.buttonText = str;
    }

    public void setCommentInfo(String str) {
        this.commentInfo = str;
    }

    public void setCommentNickName(String str) {
        this.commentNickName = str;
    }

    public void setCommentStyle(int i) {
        this.commentStyle = i;
    }

    public void setCommentTime(long j) {
        this.commentTime = j;
    }

    public void setFontScaleType(int i) {
        this.fontScaleType = i;
    }

    public void setShowButtonNumber(int i) {
        this.showButtonNumber = i;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUseNativeIcon(int i) {
        this.useNativeIcon = i;
    }
}
