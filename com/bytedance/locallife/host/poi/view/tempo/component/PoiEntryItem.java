package com.bytedance.locallife.host.poi.view.tempo.component;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiEntryItem implements Serializable {

    @SerializedName("entry_icon")
    public final String entryIcon;

    @SerializedName("entry_icon_dark")
    public final String entryIconDark;

    @SerializedName("entry_icon_height")
    public final Integer entryIconHeight;

    @SerializedName("entry_icon_width")
    public final Integer entryIconWidth;

    @SerializedName("entry_prefix")
    public final String entryPrefix;

    @SerializedName("entry_prefix_color")
    public final String entryPrefixColor;

    @SerializedName("entry_prefix_font_size")
    public final Integer entryPrefixFontSize;

    @SerializedName("entry_prefix_font_weight")
    public final Integer entryPrefixFontWeight;

    @SerializedName("entry_schema")
    public final String entrySchema;

    @SerializedName("entry_title")
    public final String entryTitle;

    @SerializedName("entry_title_color")
    public final String entryTitleColor;

    @SerializedName("entry_title_font_size")
    public final Integer entryTitleFontSize;

    @SerializedName("entry_title_font_weight")
    public final Integer entryTitleFontWeight;

    @SerializedName("priority")
    public final int priority;

    public final PoiEntryItem copy(String str, String str2, Integer num, Integer num2, String str3, String str4, String str5, int i, String str6, Integer num3, Integer num4, String str7, Integer num5, Integer num6) {
        return new PoiEntryItem(str, str2, num, num2, str3, str4, str5, i, str6, num3, num4, str7, num5, num6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiEntryItem)) {
            return false;
        }
        PoiEntryItem poiEntryItem = (PoiEntryItem) obj;
        return Intrinsics.areEqual(this.entryIcon, poiEntryItem.entryIcon) && Intrinsics.areEqual(this.entryIconDark, poiEntryItem.entryIconDark) && Intrinsics.areEqual(this.entryIconWidth, poiEntryItem.entryIconWidth) && Intrinsics.areEqual(this.entryIconHeight, poiEntryItem.entryIconHeight) && Intrinsics.areEqual(this.entryPrefix, poiEntryItem.entryPrefix) && Intrinsics.areEqual(this.entryTitle, poiEntryItem.entryTitle) && Intrinsics.areEqual(this.entrySchema, poiEntryItem.entrySchema) && this.priority == poiEntryItem.priority && Intrinsics.areEqual(this.entryTitleColor, poiEntryItem.entryTitleColor) && Intrinsics.areEqual(this.entryTitleFontSize, poiEntryItem.entryTitleFontSize) && Intrinsics.areEqual(this.entryTitleFontWeight, poiEntryItem.entryTitleFontWeight) && Intrinsics.areEqual(this.entryPrefixColor, poiEntryItem.entryPrefixColor) && Intrinsics.areEqual(this.entryPrefixFontSize, poiEntryItem.entryPrefixFontSize) && Intrinsics.areEqual(this.entryPrefixFontWeight, poiEntryItem.entryPrefixFontWeight);
    }

    public int hashCode() {
        String str = this.entryIcon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.entryIconDark;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.entryIconWidth;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.entryIconHeight;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.entryPrefix;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.entryTitle;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.entrySchema;
        int iHashCode7 = (((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.priority) * 31;
        String str6 = this.entryTitleColor;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num3 = this.entryTitleFontSize;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.entryTitleFontWeight;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str7 = this.entryPrefixColor;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num5 = this.entryPrefixFontSize;
        int iHashCode12 = (iHashCode11 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.entryPrefixFontWeight;
        return iHashCode12 + (num6 != null ? num6.hashCode() : 0);
    }

    public String toString() {
        return "PoiEntryItem(entryIcon=" + this.entryIcon + ", entryIconDark=" + this.entryIconDark + ", entryIconWidth=" + this.entryIconWidth + ", entryIconHeight=" + this.entryIconHeight + ", entryPrefix=" + this.entryPrefix + ", entryTitle=" + this.entryTitle + ", entrySchema=" + this.entrySchema + ", priority=" + this.priority + ", entryTitleColor=" + this.entryTitleColor + ", entryTitleFontSize=" + this.entryTitleFontSize + ", entryTitleFontWeight=" + this.entryTitleFontWeight + ", entryPrefixColor=" + this.entryPrefixColor + ", entryPrefixFontSize=" + this.entryPrefixFontSize + ", entryPrefixFontWeight=" + this.entryPrefixFontWeight + ')';
    }

    public final String getEntryIcon() {
        return this.entryIcon;
    }

    public final String getEntryIconDark() {
        return this.entryIconDark;
    }

    public final Integer getEntryIconHeight() {
        return this.entryIconHeight;
    }

    public final Integer getEntryIconWidth() {
        return this.entryIconWidth;
    }

    public final String getEntryPrefix() {
        return this.entryPrefix;
    }

    public final String getEntryPrefixColor() {
        return this.entryPrefixColor;
    }

    public final Integer getEntryPrefixFontSize() {
        return this.entryPrefixFontSize;
    }

    public final Integer getEntryPrefixFontWeight() {
        return this.entryPrefixFontWeight;
    }

    public final String getEntrySchema() {
        return this.entrySchema;
    }

    public final String getEntryTitle() {
        return this.entryTitle;
    }

    public final String getEntryTitleColor() {
        return this.entryTitleColor;
    }

    public final Integer getEntryTitleFontSize() {
        return this.entryTitleFontSize;
    }

    public final Integer getEntryTitleFontWeight() {
        return this.entryTitleFontWeight;
    }

    public final int getPriority() {
        return this.priority;
    }

    public PoiEntryItem(String str, String str2, Integer num, Integer num2, String str3, String str4, String str5, int i, String str6, Integer num3, Integer num4, String str7, Integer num5, Integer num6) {
        this.entryIcon = str;
        this.entryIconDark = str2;
        this.entryIconWidth = num;
        this.entryIconHeight = num2;
        this.entryPrefix = str3;
        this.entryTitle = str4;
        this.entrySchema = str5;
        this.priority = i;
        this.entryTitleColor = str6;
        this.entryTitleFontSize = num3;
        this.entryTitleFontWeight = num4;
        this.entryPrefixColor = str7;
        this.entryPrefixFontSize = num5;
        this.entryPrefixFontWeight = num6;
    }
}
