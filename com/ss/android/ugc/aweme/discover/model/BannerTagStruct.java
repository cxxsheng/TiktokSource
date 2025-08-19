package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class BannerTagStruct implements Serializable {

    @SerializedName("background_color")
    public final String backgroundColor;

    @SerializedName("background_gradient_color")
    public final GradientStruct backgroundGradientColor;

    @SerializedName("icon_img")
    public final UrlStruct iconImg;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_color")
    public final String textColor;

    public final BannerTagStruct copy(String str, String str2, UrlStruct urlStruct, String str3, GradientStruct gradientStruct) {
        return new BannerTagStruct(str, str2, urlStruct, str3, gradientStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BannerTagStruct)) {
            return false;
        }
        BannerTagStruct bannerTagStruct = (BannerTagStruct) obj;
        return Intrinsics.areEqual(this.text, bannerTagStruct.text) && Intrinsics.areEqual(this.textColor, bannerTagStruct.textColor) && Intrinsics.areEqual(this.iconImg, bannerTagStruct.iconImg) && Intrinsics.areEqual(this.backgroundColor, bannerTagStruct.backgroundColor) && Intrinsics.areEqual(this.backgroundGradientColor, bannerTagStruct.backgroundGradientColor);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlStruct urlStruct = this.iconImg;
        int iHashCode3 = (iHashCode2 + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        String str3 = this.backgroundColor;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        GradientStruct gradientStruct = this.backgroundGradientColor;
        return iHashCode4 + (gradientStruct != null ? gradientStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BannerTagStruct(text=");
        sb.append(this.text);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", iconImg=");
        sb.append(this.iconImg);
        sb.append(", backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", backgroundGradientColor=");
        sb.append(this.backgroundGradientColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final GradientStruct getBackgroundGradientColor() {
        return this.backgroundGradientColor;
    }

    public final UrlStruct getIconImg() {
        return this.iconImg;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public BannerTagStruct() {
        this(null, null, null, null, null);
    }

    public BannerTagStruct(String str, String str2, UrlStruct urlStruct, String str3, GradientStruct gradientStruct) {
        this.text = str;
        this.textColor = str2;
        this.iconImg = urlStruct;
        this.backgroundColor = str3;
        this.backgroundGradientColor = gradientStruct;
    }
}
