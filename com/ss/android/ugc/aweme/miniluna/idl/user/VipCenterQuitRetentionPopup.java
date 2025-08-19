package com.ss.android.ugc.aweme.miniluna.idl.user;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class VipCenterQuitRetentionPopup {

    @SerializedName("btn_text")
    public String btnText;

    @SerializedName("freq_ctrl_cnt")
    public Integer frequencyControlCount;

    @SerializedName("freq_ctrl_interval_seconds")
    public Integer frequencyControlIntervalSeconds;

    @SerializedName("image")
    public UrlInfo image;

    @SerializedName("offer_id")
    public String offerID;

    public final VipCenterQuitRetentionPopup copy(UrlInfo urlInfo, String str, String str2, Integer num, Integer num2) {
        return new VipCenterQuitRetentionPopup(urlInfo, str, str2, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VipCenterQuitRetentionPopup)) {
            return false;
        }
        VipCenterQuitRetentionPopup vipCenterQuitRetentionPopup = (VipCenterQuitRetentionPopup) obj;
        return Intrinsics.areEqual(this.image, vipCenterQuitRetentionPopup.image) && Intrinsics.areEqual(this.btnText, vipCenterQuitRetentionPopup.btnText) && Intrinsics.areEqual(this.offerID, vipCenterQuitRetentionPopup.offerID) && Intrinsics.areEqual(this.frequencyControlCount, vipCenterQuitRetentionPopup.frequencyControlCount) && Intrinsics.areEqual(this.frequencyControlIntervalSeconds, vipCenterQuitRetentionPopup.frequencyControlIntervalSeconds);
    }

    public int hashCode() {
        UrlInfo urlInfo = this.image;
        int iHashCode = (urlInfo == null ? 0 : urlInfo.hashCode()) * 31;
        String str = this.btnText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.offerID;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.frequencyControlCount;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.frequencyControlIntervalSeconds;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VipCenterQuitRetentionPopup(image=");
        sb.append(this.image);
        sb.append(", btnText=");
        sb.append(this.btnText);
        sb.append(", offerID=");
        sb.append(this.offerID);
        sb.append(", frequencyControlCount=");
        sb.append(this.frequencyControlCount);
        sb.append(", frequencyControlIntervalSeconds=");
        sb.append(this.frequencyControlIntervalSeconds);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBtnText() {
        return this.btnText;
    }

    public final Integer getFrequencyControlCount() {
        return this.frequencyControlCount;
    }

    public final Integer getFrequencyControlIntervalSeconds() {
        return this.frequencyControlIntervalSeconds;
    }

    public final UrlInfo getImage() {
        return this.image;
    }

    public final String getOfferID() {
        return this.offerID;
    }

    public VipCenterQuitRetentionPopup() {
        this(null, "", "", 0, 0);
    }

    public final void setBtnText(String str) {
        this.btnText = str;
    }

    public final void setFrequencyControlCount(Integer num) {
        this.frequencyControlCount = num;
    }

    public final void setFrequencyControlIntervalSeconds(Integer num) {
        this.frequencyControlIntervalSeconds = num;
    }

    public final void setImage(UrlInfo urlInfo) {
        this.image = urlInfo;
    }

    public final void setOfferID(String str) {
        this.offerID = str;
    }

    public VipCenterQuitRetentionPopup(UrlInfo urlInfo, String str, String str2, Integer num, Integer num2) {
        this.image = urlInfo;
        this.btnText = str;
        this.offerID = str2;
        this.frequencyControlCount = num;
        this.frequencyControlIntervalSeconds = num2;
    }
}
