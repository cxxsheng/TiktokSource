package com.bytedance.android.shopping.anchorv4.dto.elements;

import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CouponButtonElement implements Serializable {

    @SerializedName("action")
    public final Action action;

    @SerializedName("border_color")
    public final String borderColor;

    @SerializedName("border_width")
    public final float borderWidth;

    @SerializedName("divider_color")
    public final String dividerColor;

    @SerializedName("prefix")
    public final TextWithOneIconElement prefix;

    @SerializedName("radius")
    public final Radius radius;

    @SerializedName("states")
    public final List<CouponButtonElement> states;

    @SerializedName("status_id")
    public final String statusId;

    @SerializedName("suffix")
    public final TextWithOneIconElement suffix;

    @SerializedName("tag_header_icon")
    public final ImageModel tagHeaderIcon;

    public final CouponButtonElement copy(Action action, TextWithOneIconElement textWithOneIconElement, ImageModel imageModel, TextWithOneIconElement textWithOneIconElement2, Radius radius, String str, String str2, float f, String str3, List<CouponButtonElement> list) {
        return new CouponButtonElement(action, textWithOneIconElement, imageModel, textWithOneIconElement2, radius, str, str2, f, str3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponButtonElement)) {
            return false;
        }
        CouponButtonElement couponButtonElement = (CouponButtonElement) obj;
        return Intrinsics.areEqual(this.action, couponButtonElement.action) && Intrinsics.areEqual(this.prefix, couponButtonElement.prefix) && Intrinsics.areEqual(this.tagHeaderIcon, couponButtonElement.tagHeaderIcon) && Intrinsics.areEqual(this.suffix, couponButtonElement.suffix) && Intrinsics.areEqual(this.radius, couponButtonElement.radius) && Intrinsics.areEqual(this.borderColor, couponButtonElement.borderColor) && Intrinsics.areEqual(this.dividerColor, couponButtonElement.dividerColor) && Float.compare(this.borderWidth, couponButtonElement.borderWidth) == 0 && Intrinsics.areEqual(this.statusId, couponButtonElement.statusId) && Intrinsics.areEqual(this.states, couponButtonElement.states);
    }

    public int hashCode() {
        Action action = this.action;
        int iHashCode = (action == null ? 0 : action.hashCode()) * 31;
        TextWithOneIconElement textWithOneIconElement = this.prefix;
        int iHashCode2 = (iHashCode + (textWithOneIconElement == null ? 0 : textWithOneIconElement.hashCode())) * 31;
        ImageModel imageModel = this.tagHeaderIcon;
        int iHashCode3 = (iHashCode2 + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement2 = this.suffix;
        int iHashCode4 = (iHashCode3 + (textWithOneIconElement2 == null ? 0 : textWithOneIconElement2.hashCode())) * 31;
        Radius radius = this.radius;
        int iHashCode5 = (iHashCode4 + (radius == null ? 0 : radius.hashCode())) * 31;
        String str = this.borderColor;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.dividerColor;
        int iHashCode7 = (((iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31) + Float.floatToIntBits(this.borderWidth)) * 31;
        String str3 = this.statusId;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<CouponButtonElement> list = this.states;
        return iHashCode8 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponButtonElement(action=");
        sb.append(this.action);
        sb.append(", prefix=");
        sb.append(this.prefix);
        sb.append(", tagHeaderIcon=");
        sb.append(this.tagHeaderIcon);
        sb.append(", suffix=");
        sb.append(this.suffix);
        sb.append(", radius=");
        sb.append(this.radius);
        sb.append(", borderColor=");
        sb.append(this.borderColor);
        sb.append(", dividerColor=");
        sb.append(this.dividerColor);
        sb.append(", borderWidth=");
        sb.append(this.borderWidth);
        sb.append(", statusId=");
        sb.append(this.statusId);
        sb.append(", states=");
        sb.append(this.states);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Action getAction() {
        return this.action;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final float getBorderWidth() {
        return this.borderWidth;
    }

    public final String getDividerColor() {
        return this.dividerColor;
    }

    public final TextWithOneIconElement getPrefix() {
        return this.prefix;
    }

    public final Radius getRadius() {
        return this.radius;
    }

    public final List<CouponButtonElement> getStates() {
        return this.states;
    }

    public final String getStatusId() {
        return this.statusId;
    }

    public final TextWithOneIconElement getSuffix() {
        return this.suffix;
    }

    public final ImageModel getTagHeaderIcon() {
        return this.tagHeaderIcon;
    }

    public CouponButtonElement() {
        this(null, null, null, null, null, "", "", 0.5f, null, null);
    }

    public CouponButtonElement(Action action, TextWithOneIconElement textWithOneIconElement, ImageModel imageModel, TextWithOneIconElement textWithOneIconElement2, Radius radius, String str, String str2, float f, String str3, List<CouponButtonElement> list) {
        this.action = action;
        this.prefix = textWithOneIconElement;
        this.tagHeaderIcon = imageModel;
        this.suffix = textWithOneIconElement2;
        this.radius = radius;
        this.borderColor = str;
        this.dividerColor = str2;
        this.borderWidth = f;
        this.statusId = str3;
        this.states = list;
    }
}
