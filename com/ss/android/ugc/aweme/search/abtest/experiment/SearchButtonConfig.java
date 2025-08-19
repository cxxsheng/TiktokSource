package com.ss.android.ugc.aweme.search.abtest.experiment;

import X.C1167740gNt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchButtonConfig implements Serializable {
    public static final C1167740gNt Companion = new Object() { // from class: X.0gNt
    };

    @SerializedName("bg_color_dark")
    public final String bgColorDark;

    @SerializedName("bg_color_light")
    public final String bgColorLight;

    @SerializedName("bg_radius")
    public final int bgRadius;

    @SerializedName("height")
    public final int height;

    @SerializedName("show")
    public final boolean show;

    @SerializedName("text_color_dark")
    public final String textColorDark;

    @SerializedName("text_color_light")
    public final String textColorLight;

    @SerializedName("text_size")
    public final int textSize;

    @SerializedName("width")
    public final int width;

    public final SearchButtonConfig copy(boolean z, int i, int i2, String str, String str2, int i3, int i4, String str3, String str4) {
        return new SearchButtonConfig(z, i, i2, str, str2, i3, i4, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchButtonConfig)) {
            return false;
        }
        SearchButtonConfig searchButtonConfig = (SearchButtonConfig) obj;
        return this.show == searchButtonConfig.show && this.width == searchButtonConfig.width && this.height == searchButtonConfig.height && Intrinsics.areEqual(this.bgColorLight, searchButtonConfig.bgColorLight) && Intrinsics.areEqual(this.bgColorDark, searchButtonConfig.bgColorDark) && this.bgRadius == searchButtonConfig.bgRadius && this.textSize == searchButtonConfig.textSize && Intrinsics.areEqual(this.textColorLight, searchButtonConfig.textColorLight) && Intrinsics.areEqual(this.textColorDark, searchButtonConfig.textColorDark);
    }

    public int hashCode() {
        int i = (((((this.show ? 1231 : 1237) * 31) + this.width) * 31) + this.height) * 31;
        String str = this.bgColorLight;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bgColorDark;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.bgRadius) * 31) + this.textSize) * 31;
        String str3 = this.textColorLight;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.textColorDark;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchButtonConfig(show=");
        sb.append(this.show);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", bgColorLight=");
        sb.append(this.bgColorLight);
        sb.append(", bgColorDark=");
        sb.append(this.bgColorDark);
        sb.append(", bgRadius=");
        sb.append(this.bgRadius);
        sb.append(", textSize=");
        sb.append(this.textSize);
        sb.append(", textColorLight=");
        sb.append(this.textColorLight);
        sb.append(", textColorDark=");
        sb.append(this.textColorDark);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBgColorDark() {
        return this.bgColorDark;
    }

    public final String getBgColorLight() {
        return this.bgColorLight;
    }

    public final int getBgRadius() {
        return this.bgRadius;
    }

    public final int getHeight() {
        return this.height;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final String getTextColorDark() {
        return this.textColorDark;
    }

    public final String getTextColorLight() {
        return this.textColorLight;
    }

    public final int getTextSize() {
        return this.textSize;
    }

    public final int getWidth() {
        return this.width;
    }

    public SearchButtonConfig() {
        this(true, -1, -1, "#00FFFFFF", "#00FFFFFF", 0, 15, "#FF161823", "#E5FFFFFF");
    }

    public SearchButtonConfig(boolean z, int i, int i2, String str, String str2, int i3, int i4, String str3, String str4) {
        this.show = z;
        this.width = i;
        this.height = i2;
        this.bgColorLight = str;
        this.bgColorDark = str2;
        this.bgRadius = i3;
        this.textSize = i4;
        this.textColorLight = str3;
        this.textColorDark = str4;
    }
}
