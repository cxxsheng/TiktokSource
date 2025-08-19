package com.ss.android.ugc.aweme.miniluna.share;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ShareInfo {

    @SerializedName("common_desc")
    public final String commonDesc;

    @SerializedName("share_cover")
    public final UrlInfo shareCover;

    @SerializedName("share_desc")
    public final String shareDesc;

    @SerializedName("share_douyin_info")
    public final ShareDouyinInfo shareDouyinInfo;

    @SerializedName("share_douyin_title")
    public final String shareDouyinTitle;

    @SerializedName("share_link")
    public final String shareLink;

    @SerializedName("share_link_desc")
    public final String shareLinkDesc;

    @SerializedName("share_title")
    public final String shareTitle;

    @SerializedName("share_weibo_desc")
    public final String shareWeiboDesc;

    @SerializedName("short_share_link")
    public final String shortShareLink;

    @SerializedName("system_share_link")
    public final String systemShareLink;

    public final ShareInfo copy(String str, String str2, String str3, String str4, UrlInfo urlInfo, String str5, String str6, ShareDouyinInfo shareDouyinInfo, String str7, String str8, String str9) {
        return new ShareInfo(str, str2, str3, str4, urlInfo, str5, str6, shareDouyinInfo, str7, str8, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareInfo)) {
            return false;
        }
        ShareInfo shareInfo = (ShareInfo) obj;
        return Intrinsics.areEqual(this.shareTitle, shareInfo.shareTitle) && Intrinsics.areEqual(this.shareDouyinTitle, shareInfo.shareDouyinTitle) && Intrinsics.areEqual(this.shareDesc, shareInfo.shareDesc) && Intrinsics.areEqual(this.shareLink, shareInfo.shareLink) && Intrinsics.areEqual(this.shareCover, shareInfo.shareCover) && Intrinsics.areEqual(this.shareWeiboDesc, shareInfo.shareWeiboDesc) && Intrinsics.areEqual(this.shareLinkDesc, shareInfo.shareLinkDesc) && Intrinsics.areEqual(this.shareDouyinInfo, shareInfo.shareDouyinInfo) && Intrinsics.areEqual(this.systemShareLink, shareInfo.systemShareLink) && Intrinsics.areEqual(this.shortShareLink, shareInfo.shortShareLink) && Intrinsics.areEqual(this.commonDesc, shareInfo.commonDesc);
    }

    public int hashCode() {
        String str = this.shareTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shareDouyinTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shareDesc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.shareLink;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        UrlInfo urlInfo = this.shareCover;
        int iHashCode5 = (iHashCode4 + (urlInfo == null ? 0 : urlInfo.hashCode())) * 31;
        String str5 = this.shareWeiboDesc;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.shareLinkDesc;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        ShareDouyinInfo shareDouyinInfo = this.shareDouyinInfo;
        int iHashCode8 = (iHashCode7 + (shareDouyinInfo == null ? 0 : shareDouyinInfo.hashCode())) * 31;
        String str7 = this.systemShareLink;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.shortShareLink;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.commonDesc;
        return iHashCode10 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "ShareInfo(shareTitle=" + this.shareTitle + ", shareDouyinTitle=" + this.shareDouyinTitle + ", shareDesc=" + this.shareDesc + ", shareLink=" + this.shareLink + ", shareCover=" + this.shareCover + ", shareWeiboDesc=" + this.shareWeiboDesc + ", shareLinkDesc=" + this.shareLinkDesc + ", shareDouyinInfo=" + this.shareDouyinInfo + ", systemShareLink=" + this.systemShareLink + ", shortShareLink=" + this.shortShareLink + ", commonDesc=" + this.commonDesc + ')';
    }

    public final String getCommonDesc() {
        return this.commonDesc;
    }

    public final UrlInfo getShareCover() {
        return this.shareCover;
    }

    public final String getShareDesc() {
        return this.shareDesc;
    }

    public final ShareDouyinInfo getShareDouyinInfo() {
        return this.shareDouyinInfo;
    }

    public final String getShareDouyinTitle() {
        return this.shareDouyinTitle;
    }

    public final String getShareLink() {
        return this.shareLink;
    }

    public final String getShareLinkDesc() {
        return this.shareLinkDesc;
    }

    public final String getShareTitle() {
        return this.shareTitle;
    }

    public final String getShareWeiboDesc() {
        return this.shareWeiboDesc;
    }

    public final String getShortShareLink() {
        return this.shortShareLink;
    }

    public final String getSystemShareLink() {
        return this.systemShareLink;
    }

    public ShareInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public ShareInfo(String str, String str2, String str3, String str4, UrlInfo urlInfo, String str5, String str6, ShareDouyinInfo shareDouyinInfo, String str7, String str8, String str9) {
        this.shareTitle = str;
        this.shareDouyinTitle = str2;
        this.shareDesc = str3;
        this.shareLink = str4;
        this.shareCover = urlInfo;
        this.shareWeiboDesc = str5;
        this.shareLinkDesc = str6;
        this.shareDouyinInfo = shareDouyinInfo;
        this.systemShareLink = str7;
        this.shortShareLink = str8;
        this.commonDesc = str9;
    }
}
