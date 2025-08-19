package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TabIcon {

    @SerializedName("dark_icon")
    public final String darkIcon;

    @SerializedName("height")
    public final Long height;

    @SerializedName("light_icon")
    public final String lightIcon;

    @SerializedName("selected_dark_icon")
    public final String selectedDarkIcon;

    @SerializedName("selected_light_icon")
    public final String selectedLightIcon;

    @SerializedName("selected_toolbar_dark_color")
    public final String selectedToolbarDarkColor;

    @SerializedName("selected_toolbar_light_color")
    public final String selectedToolbarLightColor;

    @SerializedName("width")
    public final Long width;

    public final TabIcon copy(Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6) {
        return new TabIcon(l, l2, str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TabIcon)) {
            return false;
        }
        TabIcon tabIcon = (TabIcon) obj;
        return Intrinsics.areEqual(this.width, tabIcon.width) && Intrinsics.areEqual(this.height, tabIcon.height) && Intrinsics.areEqual(this.lightIcon, tabIcon.lightIcon) && Intrinsics.areEqual(this.darkIcon, tabIcon.darkIcon) && Intrinsics.areEqual(this.selectedLightIcon, tabIcon.selectedLightIcon) && Intrinsics.areEqual(this.selectedDarkIcon, tabIcon.selectedDarkIcon) && Intrinsics.areEqual(this.selectedToolbarLightColor, tabIcon.selectedToolbarLightColor) && Intrinsics.areEqual(this.selectedToolbarDarkColor, tabIcon.selectedToolbarDarkColor);
    }

    public int hashCode() {
        Long l = this.width;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.height;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.lightIcon;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.darkIcon;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.selectedLightIcon;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.selectedDarkIcon;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.selectedToolbarLightColor;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.selectedToolbarDarkColor;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabIcon(width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", lightIcon=");
        sb.append(this.lightIcon);
        sb.append(", darkIcon=");
        sb.append(this.darkIcon);
        sb.append(", selectedLightIcon=");
        sb.append(this.selectedLightIcon);
        sb.append(", selectedDarkIcon=");
        sb.append(this.selectedDarkIcon);
        sb.append(", selectedToolbarLightColor=");
        sb.append(this.selectedToolbarLightColor);
        sb.append(", selectedToolbarDarkColor=");
        sb.append(this.selectedToolbarDarkColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDarkIcon() {
        return this.darkIcon;
    }

    public final Long getHeight() {
        return this.height;
    }

    public final String getLightIcon() {
        return this.lightIcon;
    }

    public final String getSelectedDarkIcon() {
        return this.selectedDarkIcon;
    }

    public final String getSelectedLightIcon() {
        return this.selectedLightIcon;
    }

    public final String getSelectedToolbarDarkColor() {
        return this.selectedToolbarDarkColor;
    }

    public final String getSelectedToolbarLightColor() {
        return this.selectedToolbarLightColor;
    }

    public final Long getWidth() {
        return this.width;
    }

    public TabIcon() {
        this(null, null, null, null, null, null, null, null);
    }

    public TabIcon(Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6) {
        this.width = l;
        this.height = l2;
        this.lightIcon = str;
        this.darkIcon = str2;
        this.selectedLightIcon = str3;
        this.selectedDarkIcon = str4;
        this.selectedToolbarLightColor = str5;
        this.selectedToolbarDarkColor = str6;
    }
}
