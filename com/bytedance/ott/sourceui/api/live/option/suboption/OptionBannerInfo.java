package com.bytedance.ott.sourceui.api.live.option.suboption;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class OptionBannerInfo {
    public final int bannerType;
    public final Integer defaultLandscapeImageRes;
    public final String defaultLandscapeJumpUrl;
    public final Integer defaultPortraitImageRes;
    public final String defaultPortraitJumpUrl;
    public final String landscapeBannerJumpUrl;
    public final String landscapeGifUrl;
    public final String landscapeImageUrl;
    public final String portraitBannerJumpUrl;
    public final String portraitGifUrl;
    public final String portraitImageUrl;

    private Object[] getObjects() {
        return new Object[]{this.portraitImageUrl, this.portraitGifUrl, this.portraitBannerJumpUrl, this.landscapeImageUrl, this.landscapeGifUrl, this.landscapeBannerJumpUrl, this.defaultPortraitImageRes, this.defaultPortraitJumpUrl, this.defaultLandscapeImageRes, this.defaultLandscapeJumpUrl, Integer.valueOf(this.bannerType)};
    }

    public final OptionBannerInfo copy(String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, Integer num2, String str8, int i) {
        return new OptionBannerInfo(str, str2, str3, str4, str5, str6, num, str7, num2, str8, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OptionBannerInfo) {
            return CheckNpe.checkEqual(((OptionBannerInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OptionBannerInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getBannerType() {
        return this.bannerType;
    }

    public final Integer getDefaultLandscapeImageRes() {
        return this.defaultLandscapeImageRes;
    }

    public final String getDefaultLandscapeJumpUrl() {
        return this.defaultLandscapeJumpUrl;
    }

    public final Integer getDefaultPortraitImageRes() {
        return this.defaultPortraitImageRes;
    }

    public final String getDefaultPortraitJumpUrl() {
        return this.defaultPortraitJumpUrl;
    }

    public final String getLandscapeBannerJumpUrl() {
        return this.landscapeBannerJumpUrl;
    }

    public final String getLandscapeGifUrl() {
        return this.landscapeGifUrl;
    }

    public final String getLandscapeImageUrl() {
        return this.landscapeImageUrl;
    }

    public final String getPortraitBannerJumpUrl() {
        return this.portraitBannerJumpUrl;
    }

    public final String getPortraitGifUrl() {
        return this.portraitGifUrl;
    }

    public final String getPortraitImageUrl() {
        return this.portraitImageUrl;
    }

    public OptionBannerInfo() {
        this(null, null, null, null, null, null, null, null, null, null, 0);
    }

    public OptionBannerInfo(String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, Integer num2, String str8, int i) {
        this.portraitImageUrl = str;
        this.portraitGifUrl = str2;
        this.portraitBannerJumpUrl = str3;
        this.landscapeImageUrl = str4;
        this.landscapeGifUrl = str5;
        this.landscapeBannerJumpUrl = str6;
        this.defaultPortraitImageRes = num;
        this.defaultPortraitJumpUrl = str7;
        this.defaultLandscapeImageRes = num2;
        this.defaultLandscapeJumpUrl = str8;
        this.bannerType = i;
    }
}
