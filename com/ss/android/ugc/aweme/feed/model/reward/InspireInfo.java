package com.ss.android.ugc.aweme.feed.model.reward;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes40.dex */
public class InspireInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<InspireInfo> CREATOR = new C445510HSg(InspireInfo.class);

    @SerializedName("_component_data")
    public FeedAdRewardComponentData componentData;

    @SerializedName("enable_mask_guide")
    public boolean enableMaskGuide;

    @SerializedName("inspire_num")
    public int inspireNum;

    @SerializedName("inspire_time")
    public int inspireTime;

    @SerializedName("log_id")
    public String logId;

    @SerializedName("mask_guide_sub_text")
    public String maskGuideSubText;

    @SerializedName("mask_guide_text")
    public String maskGuideText;

    @SerializedName("pendant_capsule_text")
    public final String pendantCapsuleText;

    @SerializedName("pendant_center_countdown_text")
    public final String pendantCenterCountdownText;

    @SerializedName("pendant_center_finish_text")
    public final String pendantCenterFinishText;

    @SerializedName("pendant_center_init_text")
    public final String pendantCenterInitText;

    @SerializedName("pendant_extend_finish_sub_text")
    public final String pendantExtendFinishSubText;

    @SerializedName("pendant_extend_finish_text")
    public final String pendantExtendFinishText;

    @SerializedName("pendant_extend_show_seconds")
    public final int pendantExtendShowSeconds;

    @SerializedName("pendant_main_text")
    public final String pendantMainText;

    @SerializedName("pendant_open_url")
    public final String pendantOpenUrl;

    @SerializedName("pendant_sub_text")
    public final String pendantSubText;

    @SerializedName("_raw_data_str")
    public String rawDataStr;

    @SerializedName("style_type")
    public int styleType;

    @SerializedName("_template_url")
    public String templateUrl;

    public static final class StyleType {
        public static final StyleType INSTANCE = new StyleType();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.inspireTime);
        parcel.writeInt(this.inspireNum);
        parcel.writeString(this.logId);
        parcel.writeInt(this.styleType);
        parcel.writeByte(this.enableMaskGuide ? (byte) 1 : (byte) 0);
        parcel.writeString(this.maskGuideText);
        parcel.writeString(this.maskGuideSubText);
        parcel.writeString(this.pendantMainText);
        parcel.writeString(this.pendantSubText);
        parcel.writeString(this.pendantExtendFinishText);
        parcel.writeString(this.pendantExtendFinishSubText);
        parcel.writeInt(this.pendantExtendShowSeconds);
        parcel.writeString(this.pendantOpenUrl);
        parcel.writeString(this.pendantCenterInitText);
        parcel.writeString(this.pendantCenterCountdownText);
        parcel.writeString(this.pendantCenterFinishText);
        parcel.writeString(this.pendantCapsuleText);
        parcel.writeString(this.rawDataStr);
        parcel.writeString(this.templateUrl);
        parcel.writeParcelable(this.componentData, i);
    }

    public final FeedAdRewardComponentData getComponentData() {
        return this.componentData;
    }

    public final boolean getEnableMaskGuide() {
        return this.enableMaskGuide;
    }

    public final int getInspireNum() {
        return this.inspireNum;
    }

    public final int getInspireTime() {
        return this.inspireTime;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final String getMaskGuideSubText() {
        return this.maskGuideSubText;
    }

    public final String getMaskGuideText() {
        return this.maskGuideText;
    }

    public final String getPendantCapsuleText() {
        return this.pendantCapsuleText;
    }

    public final String getPendantCenterCountdownText() {
        return this.pendantCenterCountdownText;
    }

    public final String getPendantCenterFinishText() {
        return this.pendantCenterFinishText;
    }

    public final String getPendantCenterInitText() {
        return this.pendantCenterInitText;
    }

    public final String getPendantExtendFinishSubText() {
        return this.pendantExtendFinishSubText;
    }

    public final String getPendantExtendFinishText() {
        return this.pendantExtendFinishText;
    }

    public final int getPendantExtendShowSeconds() {
        return this.pendantExtendShowSeconds;
    }

    public final String getPendantMainText() {
        return this.pendantMainText;
    }

    public final String getPendantOpenUrl() {
        return this.pendantOpenUrl;
    }

    public final String getPendantSubText() {
        return this.pendantSubText;
    }

    public final String getRawDataStr() {
        return this.rawDataStr;
    }

    public final int getStyleType() {
        return this.styleType;
    }

    public final String getTemplateUrl() {
        return this.templateUrl;
    }

    public final boolean isValid() {
        if (!isNativePendantStyle() && !isLynxPendantStyle()) {
            return false;
        }
        return true;
    }

    public InspireInfo() {
        this(0, 0, null, 1, true, null, null, null, null, null, null, 3, null, null, null, null, null);
    }

    public final boolean isLynxPendantStyle() {
        String str;
        FeedAdRewardComponentData feedAdRewardComponentData;
        if (this.styleType != 4 || (str = this.templateUrl) == null || str.length() <= 0 || (feedAdRewardComponentData = this.componentData) == null || !feedAdRewardComponentData.isValid()) {
            return false;
        }
        return true;
    }

    public final boolean isNativePendantStyle() {
        String str;
        int i = this.styleType;
        if ((i != 1 && i != 3) || this.inspireTime <= 0 || (str = this.logId) == null || str.length() == 0 || this.inspireNum <= 0) {
            return false;
        }
        return true;
    }

    public final void setComponentData(FeedAdRewardComponentData feedAdRewardComponentData) {
        this.componentData = feedAdRewardComponentData;
    }

    public final void setEnableMaskGuide(boolean z) {
        this.enableMaskGuide = z;
    }

    public final void setInspireNum(int i) {
        this.inspireNum = i;
    }

    public final void setInspireTime(int i) {
        this.inspireTime = i;
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public final void setMaskGuideSubText(String str) {
        this.maskGuideSubText = str;
    }

    public final void setMaskGuideText(String str) {
        this.maskGuideText = str;
    }

    public final void setRawDataStr(String str) {
        this.rawDataStr = str;
    }

    public final void setStyleType(int i) {
        this.styleType = i;
    }

    public final void setTemplateUrl(String str) {
        this.templateUrl = str;
    }

    public InspireInfo(Parcel parcel) {
        boolean z;
        this(0, 0, null, 1, true, null, null, null, null, null, null, 3, null, null, null, null, null);
        this.inspireTime = parcel.readInt();
        this.inspireNum = parcel.readInt();
        this.logId = parcel.readString();
        this.styleType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enableMaskGuide = z;
        this.maskGuideText = parcel.readString();
        this.maskGuideSubText = parcel.readString();
        this.pendantMainText = parcel.readString();
        this.pendantSubText = parcel.readString();
        this.pendantExtendFinishText = parcel.readString();
        this.pendantExtendFinishSubText = parcel.readString();
        this.pendantExtendShowSeconds = parcel.readInt();
        this.pendantOpenUrl = parcel.readString();
        this.pendantCenterInitText = parcel.readString();
        this.pendantCenterCountdownText = parcel.readString();
        this.pendantCenterFinishText = parcel.readString();
        this.pendantCapsuleText = parcel.readString();
        this.rawDataStr = parcel.readString();
        this.templateUrl = parcel.readString();
        this.componentData = (FeedAdRewardComponentData) parcel.readParcelable(FeedAdRewardComponentData.class.getClassLoader());
    }

    public InspireInfo(int i, int i2, String str, int i3, boolean z, String str2, String str3, String str4, String str5, String str6, String str7, int i4, String str8, String str9, String str10, String str11, String str12) {
        this.inspireTime = i;
        this.inspireNum = i2;
        this.logId = str;
        this.styleType = i3;
        this.enableMaskGuide = z;
        this.maskGuideText = str2;
        this.maskGuideSubText = str3;
        this.pendantMainText = str4;
        this.pendantSubText = str5;
        this.pendantExtendFinishText = str6;
        this.pendantExtendFinishSubText = str7;
        this.pendantExtendShowSeconds = i4;
        this.pendantOpenUrl = str8;
        this.pendantCenterInitText = str9;
        this.pendantCenterCountdownText = str10;
        this.pendantCenterFinishText = str11;
        this.pendantCapsuleText = str12;
    }
}
