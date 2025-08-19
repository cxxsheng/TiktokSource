package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ImgContent implements Serializable {

    @SerializedName("banner_schema")
    public final String bannerSchema;

    @SerializedName("double_column_banner_img")
    public final UrlStruct doubleColumnBannerImg;

    @SerializedName("single_column_banner_img")
    public final UrlStruct singleColumnBannerImg;

    public final ImgContent copy(UrlStruct urlStruct, UrlStruct urlStruct2, String str) {
        return new ImgContent(urlStruct, urlStruct2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImgContent)) {
            return false;
        }
        ImgContent imgContent = (ImgContent) obj;
        return Intrinsics.areEqual(this.singleColumnBannerImg, imgContent.singleColumnBannerImg) && Intrinsics.areEqual(this.doubleColumnBannerImg, imgContent.doubleColumnBannerImg) && Intrinsics.areEqual(this.bannerSchema, imgContent.bannerSchema);
    }

    public int hashCode() {
        UrlStruct urlStruct = this.singleColumnBannerImg;
        int iHashCode = (urlStruct == null ? 0 : urlStruct.hashCode()) * 31;
        UrlStruct urlStruct2 = this.doubleColumnBannerImg;
        int iHashCode2 = (iHashCode + (urlStruct2 == null ? 0 : urlStruct2.hashCode())) * 31;
        String str = this.bannerSchema;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImgContent(singleColumnBannerImg=");
        sb.append(this.singleColumnBannerImg);
        sb.append(", doubleColumnBannerImg=");
        sb.append(this.doubleColumnBannerImg);
        sb.append(", bannerSchema=");
        sb.append(this.bannerSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBannerSchema() {
        return this.bannerSchema;
    }

    public final UrlStruct getDoubleColumnBannerImg() {
        return this.doubleColumnBannerImg;
    }

    public final UrlStruct getSingleColumnBannerImg() {
        return this.singleColumnBannerImg;
    }

    public ImgContent() {
        this(null, null, null);
    }

    public ImgContent(UrlStruct urlStruct, UrlStruct urlStruct2, String str) {
        this.singleColumnBannerImg = urlStruct;
        this.doubleColumnBannerImg = urlStruct2;
        this.bannerSchema = str;
    }
}
