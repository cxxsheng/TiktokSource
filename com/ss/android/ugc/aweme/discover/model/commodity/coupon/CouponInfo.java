package com.ss.android.ugc.aweme.discover.model.commodity.coupon;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CouponInfo implements Serializable {

    @SerializedName("background")
    public final String background;

    @SerializedName("content_text")
    public final List<CouponText> contentText;

    @SerializedName("countdown")
    public final Countdown countdown;

    @SerializedName("head_icon")
    public final CouponIcon headIcon;

    @SerializedName("head_text")
    public final CouponText headText;

    public final CouponInfo copy(String str, List<CouponText> list, Countdown countdown, CouponIcon couponIcon, CouponText couponText) {
        return new CouponInfo(str, list, countdown, couponIcon, couponText);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponInfo)) {
            return false;
        }
        CouponInfo couponInfo = (CouponInfo) obj;
        return Intrinsics.areEqual(this.background, couponInfo.background) && Intrinsics.areEqual(this.contentText, couponInfo.contentText) && Intrinsics.areEqual(this.countdown, couponInfo.countdown) && Intrinsics.areEqual(this.headIcon, couponInfo.headIcon) && Intrinsics.areEqual(this.headText, couponInfo.headText);
    }

    public int hashCode() {
        String str = this.background;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<CouponText> list = this.contentText;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Countdown countdown = this.countdown;
        int iHashCode3 = (iHashCode2 + (countdown == null ? 0 : countdown.hashCode())) * 31;
        CouponIcon couponIcon = this.headIcon;
        int iHashCode4 = (iHashCode3 + (couponIcon == null ? 0 : couponIcon.hashCode())) * 31;
        CouponText couponText = this.headText;
        return iHashCode4 + (couponText != null ? couponText.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponInfo(background=");
        sb.append(this.background);
        sb.append(", contentText=");
        sb.append(this.contentText);
        sb.append(", countdown=");
        sb.append(this.countdown);
        sb.append(", headIcon=");
        sb.append(this.headIcon);
        sb.append(", headText=");
        sb.append(this.headText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackground() {
        return this.background;
    }

    public final List<CouponText> getContentText() {
        return this.contentText;
    }

    public final Countdown getCountdown() {
        return this.countdown;
    }

    public final CouponIcon getHeadIcon() {
        return this.headIcon;
    }

    public final CouponText getHeadText() {
        return this.headText;
    }

    public CouponInfo() {
        this("", null, null, null, null);
    }

    public CouponInfo(String str, List<CouponText> list, Countdown countdown, CouponIcon couponIcon, CouponText couponText) {
        this.background = str;
        this.contentText = list;
        this.countdown = countdown;
        this.headIcon = couponIcon;
        this.headText = couponText;
    }
}
