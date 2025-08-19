package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CustomizedMallBgSkin {

    @SerializedName("bg_skin_style")
    public final Integer bgSkinStyle;

    @SerializedName("is_customized")
    public final Boolean isCustomized;

    @SerializedName("page_background_image")
    public final String pageBackgroundImage;

    public final CustomizedMallBgSkin copy(Boolean bool, Integer num, String str) {
        return new CustomizedMallBgSkin(bool, num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomizedMallBgSkin)) {
            return false;
        }
        CustomizedMallBgSkin customizedMallBgSkin = (CustomizedMallBgSkin) obj;
        return Intrinsics.areEqual(this.isCustomized, customizedMallBgSkin.isCustomized) && Intrinsics.areEqual(this.bgSkinStyle, customizedMallBgSkin.bgSkinStyle) && Intrinsics.areEqual(this.pageBackgroundImage, customizedMallBgSkin.pageBackgroundImage);
    }

    public int hashCode() {
        Boolean bool = this.isCustomized;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.bgSkinStyle;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.pageBackgroundImage;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomizedMallBgSkin(isCustomized=");
        sb.append(this.isCustomized);
        sb.append(", bgSkinStyle=");
        sb.append(this.bgSkinStyle);
        sb.append(", pageBackgroundImage=");
        sb.append(this.pageBackgroundImage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBgSkinStyle() {
        return this.bgSkinStyle;
    }

    public final String getPageBackgroundImage() {
        return this.pageBackgroundImage;
    }

    public final Boolean isCustomized() {
        return this.isCustomized;
    }

    public CustomizedMallBgSkin() {
        this(null, null, null);
    }

    public final Boolean isDarkTheme() {
        Integer num;
        Boolean bool = this.isCustomized;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2) && (num = this.bgSkinStyle) != null) {
            if (num.intValue() != 2) {
                if (num.intValue() == 1) {
                    return Boolean.FALSE;
                }
            } else {
                return bool2;
            }
        }
        return null;
    }

    public CustomizedMallBgSkin(Boolean bool, Integer num, String str) {
        this.isCustomized = bool;
        this.bgSkinStyle = num;
        this.pageBackgroundImage = str;
    }
}
