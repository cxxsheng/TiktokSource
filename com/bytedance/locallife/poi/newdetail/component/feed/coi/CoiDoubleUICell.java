package com.bytedance.locallife.poi.newdetail.component.feed.coi;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CoiDoubleUICell implements Serializable {

    @SerializedName("background_color")
    public final String backgroundColor;

    @SerializedName("border_color")
    public final String borderColor;

    @SerializedName("border_width")
    public final Float borderWidth;

    @SerializedName("corner_radius")
    public final Integer cornerRadius;

    @SerializedName("font_color")
    public final String fontColor;

    @SerializedName("font_size")
    public final Integer fontSize;

    @SerializedName("font_weight")
    public final String fontWeight;

    @SerializedName("gravity")
    public final String gravity;

    @SerializedName(alternate = {"icon_height"}, value = "height")
    public final Integer iconHeight;

    @SerializedName(alternate = {"icon_width"}, value = "width")
    public final Integer iconWidth;

    @SerializedName("is_circle")
    public final Boolean isCircle;

    @SerializedName("margin_left")
    public final Integer marginLeft;

    @SerializedName("style_type")
    public final String styleType;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String textContent;

    public final CoiDoubleUICell copy(String str, String str2, String str3, Integer num, String str4, Integer num2, String str5, String str6, Integer num3, Integer num4, Integer num5, String str7, Float f, Boolean bool) {
        return new CoiDoubleUICell(str, str2, str3, num, str4, num2, str5, str6, num3, num4, num5, str7, f, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoiDoubleUICell)) {
            return false;
        }
        CoiDoubleUICell coiDoubleUICell = (CoiDoubleUICell) obj;
        return Intrinsics.areEqual(this.styleType, coiDoubleUICell.styleType) && Intrinsics.areEqual(this.textContent, coiDoubleUICell.textContent) && Intrinsics.areEqual(this.fontColor, coiDoubleUICell.fontColor) && Intrinsics.areEqual(this.fontSize, coiDoubleUICell.fontSize) && Intrinsics.areEqual(this.fontWeight, coiDoubleUICell.fontWeight) && Intrinsics.areEqual(this.marginLeft, coiDoubleUICell.marginLeft) && Intrinsics.areEqual(this.gravity, coiDoubleUICell.gravity) && Intrinsics.areEqual(this.backgroundColor, coiDoubleUICell.backgroundColor) && Intrinsics.areEqual(this.cornerRadius, coiDoubleUICell.cornerRadius) && Intrinsics.areEqual(this.iconWidth, coiDoubleUICell.iconWidth) && Intrinsics.areEqual(this.iconHeight, coiDoubleUICell.iconHeight) && Intrinsics.areEqual(this.borderColor, coiDoubleUICell.borderColor) && Intrinsics.areEqual((Object) this.borderWidth, (Object) coiDoubleUICell.borderWidth) && Intrinsics.areEqual(this.isCircle, coiDoubleUICell.isCircle);
    }

    public int hashCode() {
        String str = this.styleType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textContent;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fontColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.fontSize;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.fontWeight;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.marginLeft;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.gravity;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.backgroundColor;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num3 = this.cornerRadius;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.iconWidth;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.iconHeight;
        int iHashCode11 = (iHashCode10 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str7 = this.borderColor;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Float f = this.borderWidth;
        int iHashCode13 = (iHashCode12 + (f == null ? 0 : f.hashCode())) * 31;
        Boolean bool = this.isCircle;
        return iHashCode13 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "CoiDoubleUICell(styleType=" + this.styleType + ", textContent=" + this.textContent + ", fontColor=" + this.fontColor + ", fontSize=" + this.fontSize + ", fontWeight=" + this.fontWeight + ", marginLeft=" + this.marginLeft + ", gravity=" + this.gravity + ", backgroundColor=" + this.backgroundColor + ", cornerRadius=" + this.cornerRadius + ", iconWidth=" + this.iconWidth + ", iconHeight=" + this.iconHeight + ", borderColor=" + this.borderColor + ", borderWidth=" + this.borderWidth + ", isCircle=" + this.isCircle + ')';
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final Float getBorderWidth() {
        return this.borderWidth;
    }

    public final Integer getCornerRadius() {
        return this.cornerRadius;
    }

    public final String getFontColor() {
        return this.fontColor;
    }

    public final Integer getFontSize() {
        return this.fontSize;
    }

    public final String getFontWeight() {
        return this.fontWeight;
    }

    public final String getGravity() {
        return this.gravity;
    }

    public final Integer getIconHeight() {
        return this.iconHeight;
    }

    public final Integer getIconWidth() {
        return this.iconWidth;
    }

    public final Integer getMarginLeft() {
        return this.marginLeft;
    }

    public final String getStyleType() {
        return this.styleType;
    }

    public final String getTextContent() {
        return this.textContent;
    }

    public final Boolean isCircle() {
        return this.isCircle;
    }

    public CoiDoubleUICell() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public CoiDoubleUICell(String str, String str2, String str3, Integer num, String str4, Integer num2, String str5, String str6, Integer num3, Integer num4, Integer num5, String str7, Float f, Boolean bool) {
        this.styleType = str;
        this.textContent = str2;
        this.fontColor = str3;
        this.fontSize = num;
        this.fontWeight = str4;
        this.marginLeft = num2;
        this.gravity = str5;
        this.backgroundColor = str6;
        this.cornerRadius = num3;
        this.iconWidth = num4;
        this.iconHeight = num5;
        this.borderColor = str7;
        this.borderWidth = f;
        this.isCircle = bool;
    }
}
