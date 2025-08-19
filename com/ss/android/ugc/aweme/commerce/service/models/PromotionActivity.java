package com.ss.android.ugc.aweme.commerce.service.models;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionActivity implements Serializable {

    @SerializedName("card_image")
    public String cardImage;

    @SerializedName("detail_text")
    public String detailText;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("icon")
    public String icon;

    @SerializedName("logo")
    public String logo;

    @SerializedName("server_time")
    public long serverTime;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName("text")
    public String text;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("url")
    public String url;

    public final PromotionActivity copy(String str, String str2, String str3, String str4, String str5, long j, long j2, long j3, String str6, String str7) {
        return new PromotionActivity(str, str2, str3, str4, str5, j, j2, j3, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionActivity)) {
            return false;
        }
        PromotionActivity promotionActivity = (PromotionActivity) obj;
        return Intrinsics.areEqual(this.text, promotionActivity.text) && Intrinsics.areEqual(this.icon, promotionActivity.icon) && Intrinsics.areEqual(this.url, promotionActivity.url) && Intrinsics.areEqual(this.detailText, promotionActivity.detailText) && Intrinsics.areEqual(this.title, promotionActivity.title) && this.startTime == promotionActivity.startTime && this.endTime == promotionActivity.endTime && this.serverTime == promotionActivity.serverTime && Intrinsics.areEqual(this.cardImage, promotionActivity.cardImage) && Intrinsics.areEqual(this.logo, promotionActivity.logo);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.icon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.detailText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode5 = str5 == null ? 0 : str5.hashCode();
        long j = this.startTime;
        int i = (((iHashCode4 + iHashCode5) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.endTime;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.serverTime;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str6 = this.cardImage;
        int iHashCode6 = (i3 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.logo;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionActivity(text=");
        sb.append(this.text);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", detailText=");
        sb.append(this.detailText);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", serverTime=");
        sb.append(this.serverTime);
        sb.append(", cardImage=");
        sb.append(this.cardImage);
        sb.append(", logo=");
        sb.append(this.logo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCardImage() {
        return this.cardImage;
    }

    public final String getDetailText() {
        return this.detailText;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final long getServerTime() {
        return this.serverTime;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public PromotionActivity() {
        this("", "", "", "", "", 0L, 0L, 0L, "", "");
    }

    public final void setCardImage(String str) {
        this.cardImage = str;
    }

    public final void setDetailText(String str) {
        this.detailText = str;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setLogo(String str) {
        this.logo = str;
    }

    public final void setServerTime(long j) {
        this.serverTime = j;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public PromotionActivity(String str, String str2, String str3, String str4, String str5, long j, long j2, long j3, String str6, String str7) {
        this.text = str;
        this.icon = str2;
        this.url = str3;
        this.detailText = str4;
        this.title = str5;
        this.startTime = j;
        this.endTime = j2;
        this.serverTime = j3;
        this.cardImage = str6;
        this.logo = str7;
    }
}
