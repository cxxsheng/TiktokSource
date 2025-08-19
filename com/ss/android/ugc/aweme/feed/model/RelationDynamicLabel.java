package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.ss.ugc.aweme.IconsStruct;
import com.ss.ugc.aweme.LabelCommentStruct;
import com.ss.ugc.aweme.LabelIconStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes44.dex */
public class RelationDynamicLabel implements Serializable, Parcelable {
    public transient int a;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public LabelCommentStruct comment;

    @SerializedName("comment_id")
    public long commentId;

    @SerializedName("count")
    public int count;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @JsonAdapter(StringJsonAdapterFactory.class)
    public RelationLabelExtra extra;

    @SerializedName("icon")
    public LabelIconStruct icon;

    @SerializedName("icon_list")
    public IconsStruct iconList;
    public boolean isBlocked;

    @SerializedName("label_info")
    public String labelInfo;

    @SerializedName("label_info_background_color")
    public String labelInfoBackgroundColor;

    @SerializedName("label_info_background_img")
    public UrlModel labelInfoBackgroundImage;

    @SerializedName("label_info_background_img_stretch_position")
    public String labelInfoBackgroundImgStretchPosition;

    @SerializedName("label_info_color")
    public String labelInfoColor;

    @SerializedName("label_tag")
    public String labelTag;

    @SerializedName("label_type")
    public String labelType;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("nickname")
    public String nickname;

    @SerializedName("schema")
    public String schema;

    @SerializedName("show_arrow")
    public boolean showArrow;

    @SerializedName("show_type")
    public int showType;

    @SerializedName("sub_type")
    public int subType;

    @SerializedName("tab_label_info_background_color")
    public String tabLabelInfoBackgroundColor;

    @SerializedName("tab_label_info_color")
    public String tabLabelInfoColor;

    @SerializedName("tab_label_info")
    public String tabText;

    @SerializedName("tag_id")
    public Long tagId;

    @SerializedName("type")
    public int type;

    @SerializedName("user_id")
    public String userId;

    @SerializedName("user_list")
    public List<RelationLabelUser> userList;
    public static final Parcelable.Creator<RelationDynamicLabel> CREATOR = new C445510HSg(RelationDynamicLabel.class);
    public static final ProtoAdapter<RelationDynamicLabel> ADAPTER = new ProtobufRelationDynamicLableStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.nickname);
        parcel.writeString(this.labelInfo);
        parcel.writeString(this.userId);
        parcel.writeInt(this.count);
        parcel.writeInt(this.type);
        parcel.writeString(this.tabText);
        parcel.writeInt(this.showType);
        parcel.writeString(this.labelInfoColor);
        parcel.writeString(this.labelInfoBackgroundColor);
        parcel.writeString(this.tabLabelInfoColor);
        parcel.writeString(this.tabLabelInfoBackgroundColor);
        parcel.writeParcelable(this.labelInfoBackgroundImage, i);
        parcel.writeString(this.schema);
        parcel.writeLong(this.commentId);
        parcel.writeTypedList(this.userList);
        parcel.writeParcelable(this.extra, i);
        parcel.writeByte(this.isBlocked ? (byte) 1 : (byte) 0);
        parcel.writeString(this.labelInfoBackgroundImgStretchPosition);
        parcel.writeString(this.labelTag);
        parcel.writeString(this.labelType);
        if (this.tagId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.tagId.longValue());
        }
        parcel.writeString(this.logExtra);
        parcel.writeInt(this.subType);
        parcel.writeParcelable(this.icon, i);
        parcel.writeParcelable(this.comment, i);
        parcel.writeParcelable(this.iconList, i);
        parcel.writeByte(this.showArrow ? (byte) 1 : (byte) 0);
    }

    public RelationDynamicLabel() {
    }

    public long getCommentId() {
        return this.commentId;
    }

    public int getCount() {
        return this.count;
    }

    public RelationLabelExtra getExtra() {
        return this.extra;
    }

    public String getLabelInfo() {
        return this.labelInfo;
    }

    public String getLabelInfoBackgroundColor() {
        return this.labelInfoBackgroundColor;
    }

    public UrlModel getLabelInfoBackgroundImage() {
        return this.labelInfoBackgroundImage;
    }

    public String getLabelInfoColor() {
        return this.labelInfoColor;
    }

    public int getMarkFriendLabelStatus() {
        return this.a;
    }

    public String getNickname() {
        return this.nickname;
    }

    public LabelCommentStruct getRelationLabelCommentStruct() {
        return this.comment;
    }

    public String getSchema() {
        return this.schema;
    }

    public int getShowType() {
        return this.showType;
    }

    public String getTabLabelInfoBackgroundColor() {
        return this.tabLabelInfoBackgroundColor;
    }

    public String getTabLabelInfoColor() {
        return this.tabLabelInfoColor;
    }

    public String getTabText() {
        return this.tabText;
    }

    public int getType() {
        return this.type;
    }

    public String getUserId() {
        return this.userId;
    }

    public List<RelationLabelUser> getUserList() {
        return this.userList;
    }

    public boolean isBlocked() {
        return this.isBlocked;
    }

    public boolean isValid() {
        if (!TextUtils.isEmpty(this.labelInfo) && this.a != -1) {
            return true;
        }
        return false;
    }

    public void setBlocked(boolean z) {
        this.isBlocked = z;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public void setExtra(RelationLabelExtra relationLabelExtra) {
        this.extra = relationLabelExtra;
    }

    public void setLabelInfo(String str) {
        this.labelInfo = str;
    }

    public void setLabelInfoBackgroundColor(String str) {
        this.labelInfoBackgroundColor = str;
    }

    public void setLabelInfoBackgroundImage(UrlModel urlModel) {
        this.labelInfoBackgroundImage = urlModel;
    }

    public void setLabelInfoColor(String str) {
        this.labelInfoColor = str;
    }

    public void setMarkFriendLabelStatus(int i) {
        this.a = i;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setSchema(String str) {
        this.schema = str;
    }

    public void setShowType(int i) {
        this.showType = i;
    }

    public void setTabLabelInfoBackgroundColor(String str) {
        this.tabLabelInfoBackgroundColor = str;
    }

    public void setTabLabelInfoColor(String str) {
        this.tabLabelInfoColor = str;
    }

    public void setTabText(String str) {
        this.tabText = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public RelationDynamicLabel setUserId(String str) {
        this.userId = str;
        return this;
    }

    public void setUserList(List<RelationLabelUser> list) {
        this.userList = list;
    }

    public void setCommentId(Long l) {
        this.commentId = l.longValue();
    }

    public RelationDynamicLabel(Parcel parcel) {
        boolean z;
        Long lValueOf;
        this.nickname = parcel.readString();
        this.labelInfo = parcel.readString();
        this.userId = parcel.readString();
        this.count = parcel.readInt();
        this.type = parcel.readInt();
        this.tabText = parcel.readString();
        this.showType = parcel.readInt();
        this.labelInfoColor = parcel.readString();
        this.labelInfoBackgroundColor = parcel.readString();
        this.tabLabelInfoColor = parcel.readString();
        this.tabLabelInfoBackgroundColor = parcel.readString();
        this.labelInfoBackgroundImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.schema = parcel.readString();
        this.commentId = parcel.readLong();
        this.userList = parcel.createTypedArrayList(RelationLabelUser.CREATOR);
        this.extra = (RelationLabelExtra) parcel.readParcelable(RelationLabelExtra.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isBlocked = z;
        this.labelInfoBackgroundImgStretchPosition = parcel.readString();
        this.labelTag = parcel.readString();
        this.labelType = parcel.readString();
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.tagId = lValueOf;
        this.logExtra = parcel.readString();
        this.subType = parcel.readInt();
        this.icon = (LabelIconStruct) parcel.readParcelable(LabelIconStruct.class.getClassLoader());
        this.comment = (LabelCommentStruct) parcel.readParcelable(LabelCommentStruct.class.getClassLoader());
        this.iconList = (IconsStruct) parcel.readParcelable(IconsStruct.class.getClassLoader());
        this.showArrow = parcel.readByte() != 0;
    }
}
