package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes40.dex */
public class LinkData implements Serializable, Parcelable {
    public static final Parcelable.Creator<LinkData> CREATOR = new C445510HSg(LinkData.class);

    @SerializedName("avatar_icon")
    public UrlModel avatarIcon;

    @SerializedName("background_type")
    public int backgroundType;

    @SerializedName("button_style")
    public int buttonStyle;

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("click_track_url_list")
    public UrlModel clickTrackUrlList;

    @SerializedName("comment_area")
    public CommentStruct commentArea;

    @SerializedName("component_id")
    public Long componentId;

    @SerializedName("creative_id")
    public String creativeId;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("download_url")
    public String downloadUrl;

    @SerializedName("feed_show_type")
    public int feedShowType;
    public boolean hasDislike;

    @SerializedName("image_list")
    public List<UrlModel> imageList;

    @SerializedName("is_preview")
    public boolean isPreview;

    @SerializedName("label")
    public String label;

    @SerializedName("label_type")
    public int labelType;
    public int linkType;

    @SerializedName("log_extra")
    public String logExtra;
    public User mUser;

    @SerializedName("mp_url")
    public String mpUrl;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("package")
    public String packageName;

    @SerializedName("report_enable")
    public boolean reportEnabled;

    @SerializedName("saiyan_link_icons_light")
    public String[] saiyanLinkIcon;

    @SerializedName("saiyan_link_name")
    public String saiyanLinkName;

    @SerializedName("saiyan_link_type")
    public int saiyanLinkType;

    @SerializedName("show_close_tips")
    public boolean showCloseTips;

    @SerializedName("show_type")
    public int showType;

    @SerializedName("source")
    public String source;

    @SerializedName("tips_schema")
    public String tipsSchema;

    @SerializedName("tips_text")
    public String tipsText;

    @SerializedName("tips_type")
    public int tipsType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("track_url_list")
    public UrlModel trackUrlList;

    @SerializedName("type")
    public String type;

    @SerializedName("web_title")
    public String webTitle;

    @SerializedName("web_url")
    public String webUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.creativeId);
        parcel.writeString(this.type);
        parcel.writeString(this.webTitle);
        parcel.writeString(this.packageName);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.mpUrl);
        parcel.writeInt(this.feedShowType);
        parcel.writeByte(this.showCloseTips ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.imageList);
        parcel.writeString(this.openUrl);
        parcel.writeParcelable(this.avatarIcon, i);
        parcel.writeString(this.logExtra);
        parcel.writeInt(this.showType);
        parcel.writeParcelable(this.commentArea, i);
        parcel.writeByte(this.isPreview ? (byte) 1 : (byte) 0);
        parcel.writeString(this.title);
        parcel.writeString(this.label);
        parcel.writeInt(this.labelType);
        parcel.writeInt(this.linkType);
        parcel.writeInt(this.saiyanLinkType);
        parcel.writeString(this.saiyanLinkName);
        parcel.writeStringArray(this.saiyanLinkIcon);
        parcel.writeParcelable(this.clickTrackUrlList, i);
        parcel.writeParcelable(this.trackUrlList, i);
        parcel.writeString(this.buttonText);
        parcel.writeString(this.source);
        parcel.writeByte(this.reportEnabled ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.tipsType);
        parcel.writeString(this.tipsText);
        parcel.writeString(this.tipsSchema);
        parcel.writeString(this.downloadUrl);
        parcel.writeInt(this.backgroundType);
        parcel.writeInt(this.buttonStyle);
        parcel.writeString(this.description);
        if (this.componentId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.componentId.longValue());
        }
        parcel.writeByte(this.hasDislike ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.mUser, i);
    }

    /* loaded from: classes2.dex */
    public static class CommentStruct implements Serializable, Parcelable {
        public static final Parcelable.Creator<CommentStruct> CREATOR = new C445510HSg(CommentStruct.class);

        @SerializedName("avatar_icon")
        public UrlModel avatarIcon;

        @SerializedName("feature_label")
        public String featureLabel;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String title;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.title);
            parcel.writeString(this.featureLabel);
            parcel.writeParcelable(this.avatarIcon, i);
        }

        public CommentStruct() {
        }

        public CommentStruct(Parcel parcel) {
            this.title = parcel.readString();
            this.featureLabel = parcel.readString();
            this.avatarIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        }
    }

    public UrlModel getClickTrackUrlList() {
        return this.clickTrackUrlList;
    }

    public List<UrlModel> getImageList() {
        return this.imageList;
    }

    public int getLinkType() {
        return this.linkType;
    }

    public UrlModel getTrackUrlList() {
        return this.trackUrlList;
    }

    public User getUser() {
        return this.mUser;
    }

    public boolean isHasDislike() {
        return this.hasDislike;
    }

    public LinkData() {
        this.reportEnabled = true;
    }

    public UrlModel getCommentAvatarIcon() {
        UrlModel urlModel;
        CommentStruct commentStruct = this.commentArea;
        if (commentStruct != null && (urlModel = commentStruct.avatarIcon) != null) {
            return urlModel;
        }
        return this.avatarIcon;
    }

    public boolean showOnFeed() {
        int i = this.showType;
        if (i == 0 || i == 1) {
            return true;
        }
        return false;
    }

    public boolean showOnComment() {
        CommentStruct commentStruct;
        int i = this.showType;
        if ((i == 0 || i == 2) && (commentStruct = this.commentArea) != null && commentStruct.title != null && commentStruct.featureLabel != null) {
            return true;
        }
        return false;
    }

    public void setClickTrackUrlList(UrlModel urlModel) {
        this.clickTrackUrlList = urlModel;
    }

    public void setHasDislike(boolean z) {
        this.hasDislike = z;
    }

    public void setLinkType(int i) {
        this.linkType = i;
    }

    public void setTrackUrlList(UrlModel urlModel) {
        this.trackUrlList = urlModel;
    }

    public void setUser(User user) {
        this.mUser = user;
    }

    public LinkData(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        Long lValueOf;
        this.reportEnabled = true;
        this.creativeId = parcel.readString();
        this.type = parcel.readString();
        this.webTitle = parcel.readString();
        this.packageName = parcel.readString();
        this.webUrl = parcel.readString();
        this.mpUrl = parcel.readString();
        this.feedShowType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showCloseTips = z;
        this.imageList = parcel.createTypedArrayList(UrlModel.CREATOR);
        this.openUrl = parcel.readString();
        this.avatarIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.logExtra = parcel.readString();
        this.showType = parcel.readInt();
        this.commentArea = (CommentStruct) parcel.readParcelable(CommentStruct.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isPreview = z2;
        this.title = parcel.readString();
        this.label = parcel.readString();
        this.labelType = parcel.readInt();
        this.linkType = parcel.readInt();
        this.saiyanLinkType = parcel.readInt();
        this.saiyanLinkName = parcel.readString();
        this.saiyanLinkIcon = parcel.createStringArray();
        this.clickTrackUrlList = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.trackUrlList = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.buttonText = parcel.readString();
        this.source = parcel.readString();
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.reportEnabled = z3;
        this.tipsType = parcel.readInt();
        this.tipsText = parcel.readString();
        this.tipsSchema = parcel.readString();
        this.downloadUrl = parcel.readString();
        this.backgroundType = parcel.readInt();
        this.buttonStyle = parcel.readInt();
        this.description = parcel.readString();
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.componentId = lValueOf;
        this.hasDislike = parcel.readByte() != 0;
        this.mUser = (User) parcel.readParcelable(User.class.getClassLoader());
    }
}
