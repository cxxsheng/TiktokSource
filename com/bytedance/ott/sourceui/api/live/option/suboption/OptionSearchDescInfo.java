package com.bytedance.ott.sourceui.api.live.option.suboption;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class OptionSearchDescInfo {
    public final String inWifiFailedBannerDesc;
    public final String inWifiFailedBannerDescXsgOnly;
    public final String inWifiFailedOtherDesc;
    public final String inWifiFailedOtherDescXsgOnly;
    public final String inWifiSuccessBannerDesc;
    public final String inWifiSuccessBannerDescXsgOnly;
    public final String inWifiSuccessButNoXsgBannerDesc;
    public final String inWifiSuccessButNoXsgOtherDesc;
    public final String inWifiSuccessOtherDesc;
    public final String searchTextDesc;

    private Object[] getObjects() {
        return new Object[]{this.inWifiSuccessBannerDesc, this.inWifiSuccessButNoXsgBannerDesc, this.inWifiFailedBannerDesc, this.inWifiSuccessBannerDescXsgOnly, this.inWifiFailedBannerDescXsgOnly, this.inWifiSuccessOtherDesc, this.inWifiSuccessButNoXsgOtherDesc, this.inWifiFailedOtherDesc, this.inWifiFailedOtherDescXsgOnly, this.searchTextDesc};
    }

    public final OptionSearchDescInfo copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        return new OptionSearchDescInfo(str, str2, str3, str4, str5, str6, str7, str8, str9, str10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OptionSearchDescInfo) {
            return CheckNpe.checkEqual(((OptionSearchDescInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OptionSearchDescInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getInWifiFailedBannerDesc() {
        return this.inWifiFailedBannerDesc;
    }

    public final String getInWifiFailedBannerDescXsgOnly() {
        return this.inWifiFailedBannerDescXsgOnly;
    }

    public final String getInWifiFailedOtherDesc() {
        return this.inWifiFailedOtherDesc;
    }

    public final String getInWifiFailedOtherDescXsgOnly() {
        return this.inWifiFailedOtherDescXsgOnly;
    }

    public final String getInWifiSuccessBannerDesc() {
        return this.inWifiSuccessBannerDesc;
    }

    public final String getInWifiSuccessBannerDescXsgOnly() {
        return this.inWifiSuccessBannerDescXsgOnly;
    }

    public final String getInWifiSuccessButNoXsgBannerDesc() {
        return this.inWifiSuccessButNoXsgBannerDesc;
    }

    public final String getInWifiSuccessButNoXsgOtherDesc() {
        return this.inWifiSuccessButNoXsgOtherDesc;
    }

    public final String getInWifiSuccessOtherDesc() {
        return this.inWifiSuccessOtherDesc;
    }

    public final String getSearchTextDesc() {
        return this.searchTextDesc;
    }

    public OptionSearchDescInfo() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public OptionSearchDescInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.inWifiSuccessBannerDesc = str;
        this.inWifiSuccessButNoXsgBannerDesc = str2;
        this.inWifiFailedBannerDesc = str3;
        this.inWifiSuccessBannerDescXsgOnly = str4;
        this.inWifiFailedBannerDescXsgOnly = str5;
        this.inWifiSuccessOtherDesc = str6;
        this.inWifiSuccessButNoXsgOtherDesc = str7;
        this.inWifiFailedOtherDesc = str8;
        this.inWifiFailedOtherDescXsgOnly = str9;
        this.searchTextDesc = str10;
    }
}
