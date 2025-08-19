package com.bytedance.ott.sourceui.api.live.option;

import com.bytedance.ott.sourceui.api.live.option.suboption.OptionBannerInfo;
import com.bytedance.ott.sourceui.api.live.option.suboption.OptionDeviceSelectedUIInfo;
import com.bytedance.ott.sourceui.api.live.option.suboption.OptionInstallXsgGuideInfo;
import com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo;
import com.bytedance.ott.sourceui.api.live.option.suboption.OptionSearchDescInfo;
import com.bytedance.ott.sourceui.api.live.option.suboption.OptionSearchTimeoutInfo;
import com.bytedance.ott.sourceui.api.live.option.suboption.OptionViewBackgroundInfo;
import com.bytedance.ott.sourceui.api.live.option.suboption.OptionXsgDeviceBackgroundInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* loaded from: classes48.dex */
public final class OptionSearchViewInfo {
    public final List<OptionBannerInfo> bannerInfoListInMobile;
    public final List<OptionBannerInfo> bannerInfoListInMobileXsgOnly;
    public final List<OptionBannerInfo> bannerInfoListInWifi;
    public final List<OptionBannerInfo> bannerInfoListInWifiXsgOnly;
    public final String castIconUrl;
    public final String feedbackUrl;
    public final String helpUrl;
    public final OptionInstallXsgGuideInfo installXsgGuideInfo;
    public final Boolean isShowFeedback;
    public final OptionDeviceSelectedUIInfo landscapeDeviceSelectedInfo;
    public final OptionViewBackgroundInfo landscapeSearchViewBackgroundInfo;
    public final OptionXsgDeviceBackgroundInfo landscapeXsgDeviceBackgroundInfo;
    public final OptionDeviceSelectedUIInfo portraitDeviceSelectedInfo;
    public final OptionViewBackgroundInfo portraitSearchViewBackgroundInfo;
    public final OptionXsgDeviceBackgroundInfo portraitXsgDeviceBackgroundInfo;
    public final OptionSearchDescInfo searchDescInfo;
    public final OptionSearchTimeoutInfo searchTimeoutInfo;
    public final List<OptionLabelInfo> xsgDeviceLabelInfoList;
    public final List<OptionLabelInfo> xsgOnlyXsgDeviceLabelInfoList;

    private Object[] getObjects() {
        return new Object[]{this.portraitSearchViewBackgroundInfo, this.landscapeSearchViewBackgroundInfo, this.portraitDeviceSelectedInfo, this.landscapeDeviceSelectedInfo, this.portraitXsgDeviceBackgroundInfo, this.landscapeXsgDeviceBackgroundInfo, this.xsgDeviceLabelInfoList, this.xsgOnlyXsgDeviceLabelInfoList, this.bannerInfoListInWifi, this.bannerInfoListInWifiXsgOnly, this.bannerInfoListInMobile, this.bannerInfoListInMobileXsgOnly, this.installXsgGuideInfo, this.searchTimeoutInfo, this.searchDescInfo, this.castIconUrl, this.helpUrl, this.feedbackUrl, this.isShowFeedback};
    }

    public final OptionSearchViewInfo copy(OptionViewBackgroundInfo optionViewBackgroundInfo, OptionViewBackgroundInfo optionViewBackgroundInfo2, OptionDeviceSelectedUIInfo optionDeviceSelectedUIInfo, OptionDeviceSelectedUIInfo optionDeviceSelectedUIInfo2, OptionXsgDeviceBackgroundInfo optionXsgDeviceBackgroundInfo, OptionXsgDeviceBackgroundInfo optionXsgDeviceBackgroundInfo2, List<OptionLabelInfo> list, List<OptionLabelInfo> list2, List<OptionBannerInfo> list3, List<OptionBannerInfo> list4, List<OptionBannerInfo> list5, List<OptionBannerInfo> list6, OptionInstallXsgGuideInfo optionInstallXsgGuideInfo, OptionSearchTimeoutInfo optionSearchTimeoutInfo, OptionSearchDescInfo optionSearchDescInfo, String str, String str2, String str3, Boolean bool) {
        return new OptionSearchViewInfo(optionViewBackgroundInfo, optionViewBackgroundInfo2, optionDeviceSelectedUIInfo, optionDeviceSelectedUIInfo2, optionXsgDeviceBackgroundInfo, optionXsgDeviceBackgroundInfo2, list, list2, list3, list4, list5, list6, optionInstallXsgGuideInfo, optionSearchTimeoutInfo, optionSearchDescInfo, str, str2, str3, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OptionSearchViewInfo) {
            return CheckNpe.checkEqual(((OptionSearchViewInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OptionSearchViewInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final List<OptionBannerInfo> getBannerInfoListInMobile() {
        return this.bannerInfoListInMobile;
    }

    public final List<OptionBannerInfo> getBannerInfoListInMobileXsgOnly() {
        return this.bannerInfoListInMobileXsgOnly;
    }

    public final List<OptionBannerInfo> getBannerInfoListInWifi() {
        return this.bannerInfoListInWifi;
    }

    public final List<OptionBannerInfo> getBannerInfoListInWifiXsgOnly() {
        return this.bannerInfoListInWifiXsgOnly;
    }

    public final String getCastIconUrl() {
        return this.castIconUrl;
    }

    public final String getFeedbackUrl() {
        return this.feedbackUrl;
    }

    public final String getHelpUrl() {
        return this.helpUrl;
    }

    public final OptionInstallXsgGuideInfo getInstallXsgGuideInfo() {
        return this.installXsgGuideInfo;
    }

    public final OptionDeviceSelectedUIInfo getLandscapeDeviceSelectedInfo() {
        return this.landscapeDeviceSelectedInfo;
    }

    public final OptionViewBackgroundInfo getLandscapeSearchViewBackgroundInfo() {
        return this.landscapeSearchViewBackgroundInfo;
    }

    public final OptionXsgDeviceBackgroundInfo getLandscapeXsgDeviceBackgroundInfo() {
        return this.landscapeXsgDeviceBackgroundInfo;
    }

    public final OptionDeviceSelectedUIInfo getPortraitDeviceSelectedInfo() {
        return this.portraitDeviceSelectedInfo;
    }

    public final OptionViewBackgroundInfo getPortraitSearchViewBackgroundInfo() {
        return this.portraitSearchViewBackgroundInfo;
    }

    public final OptionXsgDeviceBackgroundInfo getPortraitXsgDeviceBackgroundInfo() {
        return this.portraitXsgDeviceBackgroundInfo;
    }

    public final OptionSearchDescInfo getSearchDescInfo() {
        return this.searchDescInfo;
    }

    public final OptionSearchTimeoutInfo getSearchTimeoutInfo() {
        return this.searchTimeoutInfo;
    }

    public final List<OptionLabelInfo> getXsgDeviceLabelInfoList() {
        return this.xsgDeviceLabelInfoList;
    }

    public final List<OptionLabelInfo> getXsgOnlyXsgDeviceLabelInfoList() {
        return this.xsgOnlyXsgDeviceLabelInfoList;
    }

    public final Boolean isShowFeedback() {
        return this.isShowFeedback;
    }

    public OptionSearchViewInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public OptionSearchViewInfo(OptionViewBackgroundInfo optionViewBackgroundInfo, OptionViewBackgroundInfo optionViewBackgroundInfo2, OptionDeviceSelectedUIInfo optionDeviceSelectedUIInfo, OptionDeviceSelectedUIInfo optionDeviceSelectedUIInfo2, OptionXsgDeviceBackgroundInfo optionXsgDeviceBackgroundInfo, OptionXsgDeviceBackgroundInfo optionXsgDeviceBackgroundInfo2, List<OptionLabelInfo> list, List<OptionLabelInfo> list2, List<OptionBannerInfo> list3, List<OptionBannerInfo> list4, List<OptionBannerInfo> list5, List<OptionBannerInfo> list6, OptionInstallXsgGuideInfo optionInstallXsgGuideInfo, OptionSearchTimeoutInfo optionSearchTimeoutInfo, OptionSearchDescInfo optionSearchDescInfo, String str, String str2, String str3, Boolean bool) {
        this.portraitSearchViewBackgroundInfo = optionViewBackgroundInfo;
        this.landscapeSearchViewBackgroundInfo = optionViewBackgroundInfo2;
        this.portraitDeviceSelectedInfo = optionDeviceSelectedUIInfo;
        this.landscapeDeviceSelectedInfo = optionDeviceSelectedUIInfo2;
        this.portraitXsgDeviceBackgroundInfo = optionXsgDeviceBackgroundInfo;
        this.landscapeXsgDeviceBackgroundInfo = optionXsgDeviceBackgroundInfo2;
        this.xsgDeviceLabelInfoList = list;
        this.xsgOnlyXsgDeviceLabelInfoList = list2;
        this.bannerInfoListInWifi = list3;
        this.bannerInfoListInWifiXsgOnly = list4;
        this.bannerInfoListInMobile = list5;
        this.bannerInfoListInMobileXsgOnly = list6;
        this.installXsgGuideInfo = optionInstallXsgGuideInfo;
        this.searchTimeoutInfo = optionSearchTimeoutInfo;
        this.searchDescInfo = optionSearchDescInfo;
        this.castIconUrl = str;
        this.helpUrl = str2;
        this.feedbackUrl = str3;
        this.isShowFeedback = bool;
    }
}
