package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GsTitle implements Serializable {

    @SerializedName("name")
    public final String name;

    @SerializedName("prefix_icon")
    public final String prefixIcon;

    @SerializedName("prefix_icon_v2")
    public final UrlModel prefixIconV2;

    @SerializedName("selected_background_gradient_color")
    public final GradientStruct selectedBackgroundGradientColor;

    @SerializedName("selected_icon")
    public final String selectedIcon;

    @SerializedName("selected_text_color")
    public final String selectedTextColor;

    @SerializedName("unselected_background_gradient_color")
    public final GradientStruct unselectedBackgroundGradientColor;

    @SerializedName("unselected_border_color")
    public final String unselectedBorderColor;

    @SerializedName("unselected_text_color")
    public final String unselectedTextColor;

    public final GsTitle copy(String str, String str2, String str3, String str4, String str5, UrlModel urlModel, GradientStruct gradientStruct, GradientStruct gradientStruct2, String str6) {
        return new GsTitle(str, str2, str3, str4, str5, urlModel, gradientStruct, gradientStruct2, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GsTitle)) {
            return false;
        }
        GsTitle gsTitle = (GsTitle) obj;
        return Intrinsics.areEqual(this.name, gsTitle.name) && Intrinsics.areEqual(this.selectedIcon, gsTitle.selectedIcon) && Intrinsics.areEqual(this.selectedTextColor, gsTitle.selectedTextColor) && Intrinsics.areEqual(this.unselectedTextColor, gsTitle.unselectedTextColor) && Intrinsics.areEqual(this.prefixIcon, gsTitle.prefixIcon) && Intrinsics.areEqual(this.prefixIconV2, gsTitle.prefixIconV2) && Intrinsics.areEqual(this.selectedBackgroundGradientColor, gsTitle.selectedBackgroundGradientColor) && Intrinsics.areEqual(this.unselectedBackgroundGradientColor, gsTitle.unselectedBackgroundGradientColor) && Intrinsics.areEqual(this.unselectedBorderColor, gsTitle.unselectedBorderColor);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.selectedIcon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.selectedTextColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.unselectedTextColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.prefixIcon;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        UrlModel urlModel = this.prefixIconV2;
        int iHashCode6 = (iHashCode5 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        GradientStruct gradientStruct = this.selectedBackgroundGradientColor;
        int iHashCode7 = (iHashCode6 + (gradientStruct == null ? 0 : gradientStruct.hashCode())) * 31;
        GradientStruct gradientStruct2 = this.unselectedBackgroundGradientColor;
        int iHashCode8 = (iHashCode7 + (gradientStruct2 == null ? 0 : gradientStruct2.hashCode())) * 31;
        String str6 = this.unselectedBorderColor;
        return iHashCode8 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GsTitle(name=");
        sb.append(this.name);
        sb.append(", selectedIcon=");
        sb.append(this.selectedIcon);
        sb.append(", selectedTextColor=");
        sb.append(this.selectedTextColor);
        sb.append(", unselectedTextColor=");
        sb.append(this.unselectedTextColor);
        sb.append(", prefixIcon=");
        sb.append(this.prefixIcon);
        sb.append(", prefixIconV2=");
        sb.append(this.prefixIconV2);
        sb.append(", selectedBackgroundGradientColor=");
        sb.append(this.selectedBackgroundGradientColor);
        sb.append(", unselectedBackgroundGradientColor=");
        sb.append(this.unselectedBackgroundGradientColor);
        sb.append(", unselectedBorderColor=");
        sb.append(this.unselectedBorderColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getName() {
        return this.name;
    }

    public final String getPrefixIcon() {
        return this.prefixIcon;
    }

    public final UrlModel getPrefixIconV2() {
        return this.prefixIconV2;
    }

    public final GradientStruct getSelectedBackgroundGradientColor() {
        return this.selectedBackgroundGradientColor;
    }

    public final String getSelectedIcon() {
        return this.selectedIcon;
    }

    public final String getSelectedTextColor() {
        return this.selectedTextColor;
    }

    public final GradientStruct getUnselectedBackgroundGradientColor() {
        return this.unselectedBackgroundGradientColor;
    }

    public final String getUnselectedBorderColor() {
        return this.unselectedBorderColor;
    }

    public final String getUnselectedTextColor() {
        return this.unselectedTextColor;
    }

    public GsTitle() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public GsTitle(String str, String str2, String str3, String str4, String str5, UrlModel urlModel, GradientStruct gradientStruct, GradientStruct gradientStruct2, String str6) {
        this.name = str;
        this.selectedIcon = str2;
        this.selectedTextColor = str3;
        this.unselectedTextColor = str4;
        this.prefixIcon = str5;
        this.prefixIconV2 = urlModel;
        this.selectedBackgroundGradientColor = gradientStruct;
        this.unselectedBackgroundGradientColor = gradientStruct2;
        this.unselectedBorderColor = str6;
    }
}
