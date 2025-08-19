package com.bytedance.android.shopping.slice.action;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MenuParams implements Serializable {

    @SerializedName("icon")
    public final String icon;

    @SerializedName("icon_height")
    public final Double iconHeight;

    @SerializedName("icon_position")
    public final String iconPosition;

    @SerializedName("icon_width")
    public final Double iconWidth;

    @SerializedName("space")
    public final Double space;

    @SerializedName("text")
    public final String text;

    public final MenuParams copy(String str, Double d, Double d2, String str2, Double d3, String str3) {
        return new MenuParams(str, d, d2, str2, d3, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MenuParams)) {
            return false;
        }
        MenuParams menuParams = (MenuParams) obj;
        return Intrinsics.areEqual(this.icon, menuParams.icon) && Intrinsics.areEqual((Object) this.iconHeight, (Object) menuParams.iconHeight) && Intrinsics.areEqual((Object) this.iconWidth, (Object) menuParams.iconWidth) && Intrinsics.areEqual(this.iconPosition, menuParams.iconPosition) && Intrinsics.areEqual((Object) this.space, (Object) menuParams.space) && Intrinsics.areEqual(this.text, menuParams.text);
    }

    public int hashCode() {
        String str = this.icon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d = this.iconHeight;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.iconWidth;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str2 = this.iconPosition;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d3 = this.space;
        int iHashCode5 = (iHashCode4 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str3 = this.text;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MenuParams(icon=");
        sb.append(this.icon);
        sb.append(", iconHeight=");
        sb.append(this.iconHeight);
        sb.append(", iconWidth=");
        sb.append(this.iconWidth);
        sb.append(", iconPosition=");
        sb.append(this.iconPosition);
        sb.append(", space=");
        sb.append(this.space);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getIcon() {
        return this.icon;
    }

    public final Double getIconHeight() {
        return this.iconHeight;
    }

    public final String getIconPosition() {
        return this.iconPosition;
    }

    public final Double getIconWidth() {
        return this.iconWidth;
    }

    public final Double getSpace() {
        return this.space;
    }

    public final String getText() {
        return this.text;
    }

    public MenuParams() {
        this(null, null, null, null, null, null);
    }

    public MenuParams(String str, Double d, Double d2, String str2, Double d3, String str3) {
        this.icon = str;
        this.iconHeight = d;
        this.iconWidth = d2;
        this.iconPosition = str2;
        this.space = d3;
        this.text = str3;
    }
}
