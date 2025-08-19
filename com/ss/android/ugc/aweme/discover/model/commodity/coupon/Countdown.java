package com.ss.android.ugc.aweme.discover.model.commodity.coupon;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class Countdown implements Serializable {

    @SerializedName("countdown_background_color")
    public final String countdownBackgroundColor;

    @SerializedName("countdown_end_text")
    public final CouponText countdownEndText;

    @SerializedName("countdown_text_color")
    public final String countdownTextColor;

    @SerializedName("end_time")
    public final Long endTime;

    @SerializedName("head_text")
    public final CouponText headText;

    @SerializedName("tail_text")
    public final CouponText tailText;

    public final Countdown copy(String str, CouponText couponText, String str2, Long l, CouponText couponText2, CouponText couponText3) {
        return new Countdown(str, couponText, str2, l, couponText2, couponText3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Countdown)) {
            return false;
        }
        Countdown countdown = (Countdown) obj;
        return Intrinsics.areEqual(this.countdownBackgroundColor, countdown.countdownBackgroundColor) && Intrinsics.areEqual(this.countdownEndText, countdown.countdownEndText) && Intrinsics.areEqual(this.countdownTextColor, countdown.countdownTextColor) && Intrinsics.areEqual(this.endTime, countdown.endTime) && Intrinsics.areEqual(this.headText, countdown.headText) && Intrinsics.areEqual(this.tailText, countdown.tailText);
    }

    public int hashCode() {
        String str = this.countdownBackgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CouponText couponText = this.countdownEndText;
        int iHashCode2 = (iHashCode + (couponText == null ? 0 : couponText.hashCode())) * 31;
        String str2 = this.countdownTextColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.endTime;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        CouponText couponText2 = this.headText;
        int iHashCode5 = (iHashCode4 + (couponText2 == null ? 0 : couponText2.hashCode())) * 31;
        CouponText couponText3 = this.tailText;
        return iHashCode5 + (couponText3 != null ? couponText3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Countdown(countdownBackgroundColor=");
        sb.append(this.countdownBackgroundColor);
        sb.append(", countdownEndText=");
        sb.append(this.countdownEndText);
        sb.append(", countdownTextColor=");
        sb.append(this.countdownTextColor);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", headText=");
        sb.append(this.headText);
        sb.append(", tailText=");
        sb.append(this.tailText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCountdownBackgroundColor() {
        return this.countdownBackgroundColor;
    }

    public final CouponText getCountdownEndText() {
        return this.countdownEndText;
    }

    public final String getCountdownTextColor() {
        return this.countdownTextColor;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final CouponText getHeadText() {
        return this.headText;
    }

    public final CouponText getTailText() {
        return this.tailText;
    }

    public Countdown() {
        this("", null, "", 0L, null, null);
    }

    public Countdown(String str, CouponText couponText, String str2, Long l, CouponText couponText2, CouponText couponText3) {
        this.countdownBackgroundColor = str;
        this.countdownEndText = couponText;
        this.countdownTextColor = str2;
        this.endTime = l;
        this.headText = couponText2;
        this.tailText = couponText3;
    }
}
