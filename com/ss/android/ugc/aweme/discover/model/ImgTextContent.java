package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ImgTextContent implements Serializable {

    @SerializedName("background")
    public final FeedBoxBannerBackground background;

    @SerializedName("banner_schema")
    public final String bannerSchema;

    @SerializedName("button")
    public final BannerTagStruct button;

    @SerializedName("double_column_banner_img")
    public final UrlStruct doubleColumnBannerImg;

    @SerializedName("icon")
    public final BannerTagStruct icon;

    @SerializedName("icon_tail")
    public final BannerTagStruct iconTail;

    @SerializedName("main_title")
    public final BannerTagStruct mainTitle;

    @SerializedName("single_column_banner_img")
    public final UrlStruct singleColumnBannerImg;

    @SerializedName("sub_title")
    public final BannerTagStruct subTitle;

    public final ImgTextContent copy(UrlStruct urlStruct, UrlStruct urlStruct2, FeedBoxBannerBackground feedBoxBannerBackground, BannerTagStruct bannerTagStruct, BannerTagStruct bannerTagStruct2, BannerTagStruct bannerTagStruct3, BannerTagStruct bannerTagStruct4, BannerTagStruct bannerTagStruct5, String str) {
        return new ImgTextContent(urlStruct, urlStruct2, feedBoxBannerBackground, bannerTagStruct, bannerTagStruct2, bannerTagStruct3, bannerTagStruct4, bannerTagStruct5, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImgTextContent)) {
            return false;
        }
        ImgTextContent imgTextContent = (ImgTextContent) obj;
        return Intrinsics.areEqual(this.singleColumnBannerImg, imgTextContent.singleColumnBannerImg) && Intrinsics.areEqual(this.doubleColumnBannerImg, imgTextContent.doubleColumnBannerImg) && Intrinsics.areEqual(this.background, imgTextContent.background) && Intrinsics.areEqual(this.icon, imgTextContent.icon) && Intrinsics.areEqual(this.iconTail, imgTextContent.iconTail) && Intrinsics.areEqual(this.mainTitle, imgTextContent.mainTitle) && Intrinsics.areEqual(this.subTitle, imgTextContent.subTitle) && Intrinsics.areEqual(this.button, imgTextContent.button) && Intrinsics.areEqual(this.bannerSchema, imgTextContent.bannerSchema);
    }

    public int hashCode() {
        UrlStruct urlStruct = this.singleColumnBannerImg;
        int iHashCode = (urlStruct == null ? 0 : urlStruct.hashCode()) * 31;
        UrlStruct urlStruct2 = this.doubleColumnBannerImg;
        int iHashCode2 = (iHashCode + (urlStruct2 == null ? 0 : urlStruct2.hashCode())) * 31;
        FeedBoxBannerBackground feedBoxBannerBackground = this.background;
        int iHashCode3 = (iHashCode2 + (feedBoxBannerBackground == null ? 0 : feedBoxBannerBackground.hashCode())) * 31;
        BannerTagStruct bannerTagStruct = this.icon;
        int iHashCode4 = (iHashCode3 + (bannerTagStruct == null ? 0 : bannerTagStruct.hashCode())) * 31;
        BannerTagStruct bannerTagStruct2 = this.iconTail;
        int iHashCode5 = (iHashCode4 + (bannerTagStruct2 == null ? 0 : bannerTagStruct2.hashCode())) * 31;
        BannerTagStruct bannerTagStruct3 = this.mainTitle;
        int iHashCode6 = (iHashCode5 + (bannerTagStruct3 == null ? 0 : bannerTagStruct3.hashCode())) * 31;
        BannerTagStruct bannerTagStruct4 = this.subTitle;
        int iHashCode7 = (iHashCode6 + (bannerTagStruct4 == null ? 0 : bannerTagStruct4.hashCode())) * 31;
        BannerTagStruct bannerTagStruct5 = this.button;
        int iHashCode8 = (iHashCode7 + (bannerTagStruct5 == null ? 0 : bannerTagStruct5.hashCode())) * 31;
        String str = this.bannerSchema;
        return iHashCode8 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImgTextContent(singleColumnBannerImg=");
        sb.append(this.singleColumnBannerImg);
        sb.append(", doubleColumnBannerImg=");
        sb.append(this.doubleColumnBannerImg);
        sb.append(", background=");
        sb.append(this.background);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", iconTail=");
        sb.append(this.iconTail);
        sb.append(", mainTitle=");
        sb.append(this.mainTitle);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(", button=");
        sb.append(this.button);
        sb.append(", bannerSchema=");
        sb.append(this.bannerSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FeedBoxBannerBackground getBackground() {
        return this.background;
    }

    public final String getBannerSchema() {
        return this.bannerSchema;
    }

    public final BannerTagStruct getButton() {
        return this.button;
    }

    public final UrlStruct getDoubleColumnBannerImg() {
        return this.doubleColumnBannerImg;
    }

    public final BannerTagStruct getIcon() {
        return this.icon;
    }

    public final BannerTagStruct getIconTail() {
        return this.iconTail;
    }

    public final BannerTagStruct getMainTitle() {
        return this.mainTitle;
    }

    public final UrlStruct getSingleColumnBannerImg() {
        return this.singleColumnBannerImg;
    }

    public final BannerTagStruct getSubTitle() {
        return this.subTitle;
    }

    public ImgTextContent() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public ImgTextContent(UrlStruct urlStruct, UrlStruct urlStruct2, FeedBoxBannerBackground feedBoxBannerBackground, BannerTagStruct bannerTagStruct, BannerTagStruct bannerTagStruct2, BannerTagStruct bannerTagStruct3, BannerTagStruct bannerTagStruct4, BannerTagStruct bannerTagStruct5, String str) {
        this.singleColumnBannerImg = urlStruct;
        this.doubleColumnBannerImg = urlStruct2;
        this.background = feedBoxBannerBackground;
        this.icon = bannerTagStruct;
        this.iconTail = bannerTagStruct2;
        this.mainTitle = bannerTagStruct3;
        this.subTitle = bannerTagStruct4;
        this.button = bannerTagStruct5;
        this.bannerSchema = str;
    }
}
