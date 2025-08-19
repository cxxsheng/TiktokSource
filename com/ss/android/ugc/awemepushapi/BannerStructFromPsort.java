package com.ss.android.ugc.awemepushapi;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class BannerStructFromPsort {

    @SerializedName("image_url")
    public String imageUrl;

    @SerializedName("incentive_show_remain")
    public String incentiveShowRemain;

    @SerializedName("incentive_task_expire_time")
    public Long incentiveTaskExpireTime;

    @SerializedName("incentive_task_token")
    public String incentiveTaskToken;

    @SerializedName("incentive_type")
    public String incentiveType;

    @SerializedName("negative_btn_text")
    public String leftBtnText;

    @SerializedName("push_banner_opt_ui_strategy")
    public Integer optStrategy;

    @SerializedName("positive_btn_text")
    public String rightBtnText;

    @SerializedName("setting_actions")
    public List<SettingAction> settingActions;

    @SerializedName("text")
    public String text;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final BannerStructFromPsort copy(String str, String str2, String str3, String str4, String str5, String str6, List<SettingAction> list, Long l, String str7, String str8, Integer num) {
        return new BannerStructFromPsort(str, str2, str3, str4, str5, str6, list, l, str7, str8, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BannerStructFromPsort)) {
            return false;
        }
        BannerStructFromPsort bannerStructFromPsort = (BannerStructFromPsort) obj;
        return Intrinsics.areEqual(this.imageUrl, bannerStructFromPsort.imageUrl) && Intrinsics.areEqual(this.text, bannerStructFromPsort.text) && Intrinsics.areEqual(this.title, bannerStructFromPsort.title) && Intrinsics.areEqual(this.incentiveType, bannerStructFromPsort.incentiveType) && Intrinsics.areEqual(this.leftBtnText, bannerStructFromPsort.leftBtnText) && Intrinsics.areEqual(this.rightBtnText, bannerStructFromPsort.rightBtnText) && Intrinsics.areEqual(this.settingActions, bannerStructFromPsort.settingActions) && Intrinsics.areEqual(this.incentiveTaskExpireTime, bannerStructFromPsort.incentiveTaskExpireTime) && Intrinsics.areEqual(this.incentiveTaskToken, bannerStructFromPsort.incentiveTaskToken) && Intrinsics.areEqual(this.incentiveShowRemain, bannerStructFromPsort.incentiveShowRemain) && Intrinsics.areEqual(this.optStrategy, bannerStructFromPsort.optStrategy);
    }

    public int hashCode() {
        String str = this.imageUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.incentiveType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.leftBtnText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.rightBtnText;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<SettingAction> list = this.settingActions;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.incentiveTaskExpireTime;
        int iHashCode8 = (iHashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        String str7 = this.incentiveTaskToken;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.incentiveShowRemain;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.optStrategy;
        return iHashCode10 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "BannerStructFromPsort(imageUrl=" + this.imageUrl + ", text=" + this.text + ", title=" + this.title + ", incentiveType=" + this.incentiveType + ", leftBtnText=" + this.leftBtnText + ", rightBtnText=" + this.rightBtnText + ", settingActions=" + this.settingActions + ", incentiveTaskExpireTime=" + this.incentiveTaskExpireTime + ", incentiveTaskToken=" + this.incentiveTaskToken + ", incentiveShowRemain=" + this.incentiveShowRemain + ", optStrategy=" + this.optStrategy + ')';
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getIncentiveShowRemain() {
        return this.incentiveShowRemain;
    }

    public final Long getIncentiveTaskExpireTime() {
        return this.incentiveTaskExpireTime;
    }

    public final String getIncentiveTaskToken() {
        return this.incentiveTaskToken;
    }

    public final String getIncentiveType() {
        return this.incentiveType;
    }

    public final String getLeftBtnText() {
        return this.leftBtnText;
    }

    public final Integer getOptStrategy() {
        return this.optStrategy;
    }

    public final String getRightBtnText() {
        return this.rightBtnText;
    }

    public final List<SettingAction> getSettingActions() {
        return this.settingActions;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public BannerStructFromPsort() {
        this("", "", "", "", "", "", null, 0L, "", "", null);
    }

    public final BannerStruct convertToBannerStruct() throws NumberFormatException {
        Integer numValueOf;
        int i;
        BannerStruct bannerStruct = new BannerStruct();
        bannerStruct.setBannerTitle(this.title);
        bannerStruct.setBannerContent(this.text);
        bannerStruct.setLeftBtnText(this.leftBtnText);
        bannerStruct.setRightBtnText(this.rightBtnText);
        bannerStruct.setIconUrl(this.imageUrl);
        bannerStruct.setSettingActions(this.settingActions);
        bannerStruct.setIncentiveTaskExpireTime(this.incentiveTaskExpireTime);
        bannerStruct.setIncentiveTaskToken(this.incentiveTaskToken);
        bannerStruct.setIncentiveType(this.incentiveType);
        String str = this.incentiveShowRemain;
        if (str != null && str.length() == 0) {
            i = -1;
        } else {
            String str2 = this.incentiveShowRemain;
            if (str2 != null) {
                i = Integer.parseInt(str2);
            } else {
                numValueOf = null;
                bannerStruct.setIncentiveShowRemain(numValueOf);
                return bannerStruct;
            }
        }
        numValueOf = Integer.valueOf(i);
        bannerStruct.setIncentiveShowRemain(numValueOf);
        return bannerStruct;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setIncentiveShowRemain(String str) {
        this.incentiveShowRemain = str;
    }

    public final void setIncentiveTaskExpireTime(Long l) {
        this.incentiveTaskExpireTime = l;
    }

    public final void setIncentiveTaskToken(String str) {
        this.incentiveTaskToken = str;
    }

    public final void setIncentiveType(String str) {
        this.incentiveType = str;
    }

    public final void setLeftBtnText(String str) {
        this.leftBtnText = str;
    }

    public final void setOptStrategy(Integer num) {
        this.optStrategy = num;
    }

    public final void setRightBtnText(String str) {
        this.rightBtnText = str;
    }

    public final void setSettingActions(List<SettingAction> list) {
        this.settingActions = list;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public BannerStructFromPsort(String str, String str2, String str3, String str4, String str5, String str6, List<SettingAction> list, Long l, String str7, String str8, Integer num) {
        this.imageUrl = str;
        this.text = str2;
        this.title = str3;
        this.incentiveType = str4;
        this.leftBtnText = str5;
        this.rightBtnText = str6;
        this.settingActions = list;
        this.incentiveTaskExpireTime = l;
        this.incentiveTaskToken = str7;
        this.incentiveShowRemain = str8;
        this.optStrategy = num;
    }
}
