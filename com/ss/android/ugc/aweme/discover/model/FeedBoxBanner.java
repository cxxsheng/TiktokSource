package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class FeedBoxBanner implements Serializable {

    @SerializedName("banner_content_type")
    public final Integer bannerContentType;

    @SerializedName("img_content")
    public final ImgContent imgContent;

    @SerializedName("img_text_content")
    public final ImgTextContent imgTextContent;

    @SerializedName("insert_type")
    public final String insertType;

    @SerializedName("scene_info")
    public final FeedBoxBannerSceneInfo sceneInfo;

    public static final class BannerSceneType {
        public static final BannerSceneType INSTANCE = new BannerSceneType();
    }

    public final FeedBoxBanner copy(String str, Integer num, ImgContent imgContent, ImgTextContent imgTextContent, FeedBoxBannerSceneInfo feedBoxBannerSceneInfo) {
        return new FeedBoxBanner(str, num, imgContent, imgTextContent, feedBoxBannerSceneInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedBoxBanner)) {
            return false;
        }
        FeedBoxBanner feedBoxBanner = (FeedBoxBanner) obj;
        return Intrinsics.areEqual(this.insertType, feedBoxBanner.insertType) && Intrinsics.areEqual(this.bannerContentType, feedBoxBanner.bannerContentType) && Intrinsics.areEqual(this.imgContent, feedBoxBanner.imgContent) && Intrinsics.areEqual(this.imgTextContent, feedBoxBanner.imgTextContent) && Intrinsics.areEqual(this.sceneInfo, feedBoxBanner.sceneInfo);
    }

    public int hashCode() {
        String str = this.insertType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.bannerContentType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        ImgContent imgContent = this.imgContent;
        int iHashCode3 = (iHashCode2 + (imgContent == null ? 0 : imgContent.hashCode())) * 31;
        ImgTextContent imgTextContent = this.imgTextContent;
        int iHashCode4 = (iHashCode3 + (imgTextContent == null ? 0 : imgTextContent.hashCode())) * 31;
        FeedBoxBannerSceneInfo feedBoxBannerSceneInfo = this.sceneInfo;
        return iHashCode4 + (feedBoxBannerSceneInfo != null ? feedBoxBannerSceneInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedBoxBanner(insertType=");
        sb.append(this.insertType);
        sb.append(", bannerContentType=");
        sb.append(this.bannerContentType);
        sb.append(", imgContent=");
        sb.append(this.imgContent);
        sb.append(", imgTextContent=");
        sb.append(this.imgTextContent);
        sb.append(", sceneInfo=");
        sb.append(this.sceneInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBannerContentType() {
        return this.bannerContentType;
    }

    public final ImgContent getImgContent() {
        return this.imgContent;
    }

    public final ImgTextContent getImgTextContent() {
        return this.imgTextContent;
    }

    public final String getInsertType() {
        return this.insertType;
    }

    public final FeedBoxBannerSceneInfo getSceneInfo() {
        return this.sceneInfo;
    }

    public FeedBoxBanner() {
        this(null, null, null, null, null);
    }

    public FeedBoxBanner(String str, Integer num, ImgContent imgContent, ImgTextContent imgTextContent, FeedBoxBannerSceneInfo feedBoxBannerSceneInfo) {
        this.insertType = str;
        this.bannerContentType = num;
        this.imgContent = imgContent;
        this.imgTextContent = imgTextContent;
        this.sceneInfo = feedBoxBannerSceneInfo;
    }
}
