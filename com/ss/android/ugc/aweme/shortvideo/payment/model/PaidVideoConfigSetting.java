package com.ss.android.ugc.aweme.shortvideo.payment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class PaidVideoConfigSetting {

    @SerializedName("paid_mode")
    public Integer payMode;

    @SerializedName("price")
    public long price;

    @SerializedName("product_title")
    public String productTitle;

    @SerializedName("trial_start_time")
    public long trialStartTime;

    @SerializedName("trial_time")
    public long trialTime;

    public final PaidVideoConfigSetting copy(long j, long j2, long j3, String str, Integer num) {
        return new PaidVideoConfigSetting(j, j2, j3, str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaidVideoConfigSetting)) {
            return false;
        }
        PaidVideoConfigSetting paidVideoConfigSetting = (PaidVideoConfigSetting) obj;
        return this.trialStartTime == paidVideoConfigSetting.trialStartTime && this.trialTime == paidVideoConfigSetting.trialTime && this.price == paidVideoConfigSetting.price && Intrinsics.areEqual(this.productTitle, paidVideoConfigSetting.productTitle) && Intrinsics.areEqual(this.payMode, paidVideoConfigSetting.payMode);
    }

    public int hashCode() {
        long j = this.trialStartTime;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.trialTime;
        long j3 = this.price;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        String str = this.productTitle;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.payMode;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidVideoConfigSetting(trialStartTime=");
        sb.append(this.trialStartTime);
        sb.append(", trialTime=");
        sb.append(this.trialTime);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(", productTitle=");
        sb.append(this.productTitle);
        sb.append(", payMode=");
        sb.append(this.payMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getPayMode() {
        return this.payMode;
    }

    public final long getPrice() {
        return this.price;
    }

    public final String getProductTitle() {
        return this.productTitle;
    }

    public final long getTrialStartTime() {
        return this.trialStartTime;
    }

    public final long getTrialTime() {
        return this.trialTime;
    }

    public PaidVideoConfigSetting() {
        this(0L, 0L, 0L, null, 0);
    }

    public final void setPayMode(Integer num) {
        this.payMode = num;
    }

    public final void setPrice(long j) {
        this.price = j;
    }

    public final void setProductTitle(String str) {
        this.productTitle = str;
    }

    public final void setTrialStartTime(long j) {
        this.trialStartTime = j;
    }

    public final void setTrialTime(long j) {
        this.trialTime = j;
    }

    public PaidVideoConfigSetting(long j, long j2, long j3, String str, Integer num) {
        this.trialStartTime = j;
        this.trialTime = j2;
        this.price = j3;
        this.productTitle = str;
        this.payMode = num;
    }
}
