package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TagLabel implements Serializable {

    @SerializedName("business_info")
    public final LabelBusinessInfo LabelBusinessInfo;

    @SerializedName("dark_icon_url")
    public final String darkIconUrl;

    @SerializedName("height")
    public final int height;

    @SerializedName("icon_text")
    public final IconText iconText;

    @SerializedName("position")
    public final LabelPosition labelPosition;

    @SerializedName("light_icon_url")
    public final String lightIconUrl;

    @SerializedName("log_info")
    public final Map<String, Object> logInfo;

    @SerializedName("main_picture_label")
    public final String mainPictureLabel;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("tag_icon")
    public final TagIcon tagIcon;

    @SerializedName("tag_type")
    public final String tagType;

    @SerializedName("text")
    public final String text;

    @SerializedName("width")
    public final int width;

    public final TagLabel copy(String str, String str2, int i, int i2, LabelPosition labelPosition, String str3, Map<String, ? extends Object> map, LabelBusinessInfo labelBusinessInfo, String str4, String str5, TagIcon tagIcon, IconText iconText, String str6) {
        return new TagLabel(str, str2, i, i2, labelPosition, str3, map, labelBusinessInfo, str4, str5, tagIcon, iconText, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagLabel)) {
            return false;
        }
        TagLabel tagLabel = (TagLabel) obj;
        return Intrinsics.areEqual(this.lightIconUrl, tagLabel.lightIconUrl) && Intrinsics.areEqual(this.darkIconUrl, tagLabel.darkIconUrl) && this.height == tagLabel.height && this.width == tagLabel.width && Intrinsics.areEqual(this.labelPosition, tagLabel.labelPosition) && Intrinsics.areEqual(this.text, tagLabel.text) && Intrinsics.areEqual(this.logInfo, tagLabel.logInfo) && Intrinsics.areEqual(this.LabelBusinessInfo, tagLabel.LabelBusinessInfo) && Intrinsics.areEqual(this.mainPictureLabel, tagLabel.mainPictureLabel) && Intrinsics.areEqual(this.tagType, tagLabel.tagType) && Intrinsics.areEqual(this.tagIcon, tagLabel.tagIcon) && Intrinsics.areEqual(this.iconText, tagLabel.iconText) && Intrinsics.areEqual(this.schema, tagLabel.schema);
    }

    public int hashCode() {
        String str = this.lightIconUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.darkIconUrl;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.height) * 31) + this.width) * 31;
        LabelPosition labelPosition = this.labelPosition;
        int iHashCode3 = (iHashCode2 + (labelPosition == null ? 0 : labelPosition.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, Object> map = this.logInfo;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        LabelBusinessInfo labelBusinessInfo = this.LabelBusinessInfo;
        int iHashCode6 = (iHashCode5 + (labelBusinessInfo == null ? 0 : labelBusinessInfo.hashCode())) * 31;
        String str4 = this.mainPictureLabel;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tagType;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        TagIcon tagIcon = this.tagIcon;
        int iHashCode9 = (iHashCode8 + (tagIcon == null ? 0 : tagIcon.hashCode())) * 31;
        IconText iconText = this.iconText;
        int iHashCode10 = (iHashCode9 + (iconText == null ? 0 : iconText.hashCode())) * 31;
        String str6 = this.schema;
        return iHashCode10 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "TagLabel(lightIconUrl=" + this.lightIconUrl + ", darkIconUrl=" + this.darkIconUrl + ", height=" + this.height + ", width=" + this.width + ", labelPosition=" + this.labelPosition + ", text=" + this.text + ", logInfo=" + this.logInfo + ", LabelBusinessInfo=" + this.LabelBusinessInfo + ", mainPictureLabel=" + this.mainPictureLabel + ", tagType=" + this.tagType + ", tagIcon=" + this.tagIcon + ", iconText=" + this.iconText + ", schema=" + this.schema + ')';
    }

    public final String getDarkIconUrl() {
        return this.darkIconUrl;
    }

    public final int getHeight() {
        return this.height;
    }

    public final IconText getIconText() {
        return this.iconText;
    }

    public final LabelBusinessInfo getLabelBusinessInfo() {
        return this.LabelBusinessInfo;
    }

    public final LabelPosition getLabelPosition() {
        return this.labelPosition;
    }

    public final String getLightIconUrl() {
        return this.lightIconUrl;
    }

    public final Map<String, Object> getLogInfo() {
        return this.logInfo;
    }

    public final String getMainPictureLabel() {
        return this.mainPictureLabel;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final TagIcon getTagIcon() {
        return this.tagIcon;
    }

    public final String getTagType() {
        return this.tagType;
    }

    public final String getText() {
        return this.text;
    }

    public final int getWidth() {
        return this.width;
    }

    public TagLabel() {
        this("", "", 0, 0, null, "", null, null, null, null, null, null, null);
    }

    public TagLabel(String str, String str2, int i, int i2, LabelPosition labelPosition, String str3, Map<String, ? extends Object> map, LabelBusinessInfo labelBusinessInfo, String str4, String str5, TagIcon tagIcon, IconText iconText, String str6) {
        this.lightIconUrl = str;
        this.darkIconUrl = str2;
        this.height = i;
        this.width = i2;
        this.labelPosition = labelPosition;
        this.text = str3;
        this.logInfo = map;
        this.LabelBusinessInfo = labelBusinessInfo;
        this.mainPictureLabel = str4;
        this.tagType = str5;
        this.tagIcon = tagIcon;
        this.iconText = iconText;
        this.schema = str6;
    }
}
