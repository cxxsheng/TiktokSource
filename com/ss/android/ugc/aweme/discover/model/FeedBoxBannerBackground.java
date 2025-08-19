package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FeedBoxBannerBackground implements Serializable {

    @SerializedName("background_color")
    public final String backgroundColor;

    @SerializedName("background_gradient_color")
    public final GradientStruct backgroundGradientColor;

    @SerializedName("double_background_img")
    public final UrlStruct doubleBackgroundImg;

    @SerializedName("single_background_img")
    public final UrlStruct singleBackgroundImg;

    public final FeedBoxBannerBackground copy(UrlStruct urlStruct, UrlStruct urlStruct2, String str, GradientStruct gradientStruct) {
        return new FeedBoxBannerBackground(urlStruct, urlStruct2, str, gradientStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedBoxBannerBackground)) {
            return false;
        }
        FeedBoxBannerBackground feedBoxBannerBackground = (FeedBoxBannerBackground) obj;
        return Intrinsics.areEqual(this.singleBackgroundImg, feedBoxBannerBackground.singleBackgroundImg) && Intrinsics.areEqual(this.doubleBackgroundImg, feedBoxBannerBackground.doubleBackgroundImg) && Intrinsics.areEqual(this.backgroundColor, feedBoxBannerBackground.backgroundColor) && Intrinsics.areEqual(this.backgroundGradientColor, feedBoxBannerBackground.backgroundGradientColor);
    }

    public int hashCode() {
        UrlStruct urlStruct = this.singleBackgroundImg;
        int iHashCode = (urlStruct == null ? 0 : urlStruct.hashCode()) * 31;
        UrlStruct urlStruct2 = this.doubleBackgroundImg;
        int iHashCode2 = (iHashCode + (urlStruct2 == null ? 0 : urlStruct2.hashCode())) * 31;
        String str = this.backgroundColor;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        GradientStruct gradientStruct = this.backgroundGradientColor;
        return iHashCode3 + (gradientStruct != null ? gradientStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedBoxBannerBackground(singleBackgroundImg=");
        sb.append(this.singleBackgroundImg);
        sb.append(", doubleBackgroundImg=");
        sb.append(this.doubleBackgroundImg);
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

    public final UrlStruct getDoubleBackgroundImg() {
        return this.doubleBackgroundImg;
    }

    public final UrlStruct getSingleBackgroundImg() {
        return this.singleBackgroundImg;
    }

    public FeedBoxBannerBackground() {
        this(null, null, null, null);
    }

    public FeedBoxBannerBackground(UrlStruct urlStruct, UrlStruct urlStruct2, String str, GradientStruct gradientStruct) {
        this.singleBackgroundImg = urlStruct;
        this.doubleBackgroundImg = urlStruct2;
        this.backgroundColor = str;
        this.backgroundGradientColor = gradientStruct;
    }
}
