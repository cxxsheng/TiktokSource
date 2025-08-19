package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallCategoryTabAnimation {

    @SerializedName("animation_type")
    public final Integer animationType;

    @SerializedName("carousel_times")
    public final Integer carouselTimes;

    @SerializedName("dark_lottie")
    public final String darkLottie;

    @SerializedName("light_lottie")
    public final String lightLottie;

    @SerializedName("priority")
    public final Integer priority;

    @SerializedName("rate_seconds")
    public final Long rateSeconds;

    @SerializedName("rate_times")
    public final Integer rateTimes;

    public final MallCategoryTabAnimation copy(Integer num, Integer num2, String str, String str2, Long l, Integer num3, Integer num4) {
        return new MallCategoryTabAnimation(num, num2, str, str2, l, num3, num4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MallCategoryTabAnimation)) {
            return false;
        }
        MallCategoryTabAnimation mallCategoryTabAnimation = (MallCategoryTabAnimation) obj;
        return Intrinsics.areEqual(this.animationType, mallCategoryTabAnimation.animationType) && Intrinsics.areEqual(this.carouselTimes, mallCategoryTabAnimation.carouselTimes) && Intrinsics.areEqual(this.lightLottie, mallCategoryTabAnimation.lightLottie) && Intrinsics.areEqual(this.darkLottie, mallCategoryTabAnimation.darkLottie) && Intrinsics.areEqual(this.rateSeconds, mallCategoryTabAnimation.rateSeconds) && Intrinsics.areEqual(this.rateTimes, mallCategoryTabAnimation.rateTimes) && Intrinsics.areEqual(this.priority, mallCategoryTabAnimation.priority);
    }

    public int hashCode() {
        Integer num = this.animationType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.carouselTimes;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.lightLottie;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.darkLottie;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.rateSeconds;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num3 = this.rateTimes;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.priority;
        return iHashCode6 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallCategoryTabAnimation(animationType=");
        sb.append(this.animationType);
        sb.append(", carouselTimes=");
        sb.append(this.carouselTimes);
        sb.append(", lightLottie=");
        sb.append(this.lightLottie);
        sb.append(", darkLottie=");
        sb.append(this.darkLottie);
        sb.append(", rateSeconds=");
        sb.append(this.rateSeconds);
        sb.append(", rateTimes=");
        sb.append(this.rateTimes);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAnimationType() {
        return this.animationType;
    }

    public final Integer getCarouselTimes() {
        return this.carouselTimes;
    }

    public final String getDarkLottie() {
        return this.darkLottie;
    }

    public final String getLightLottie() {
        return this.lightLottie;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final Long getRateSeconds() {
        return this.rateSeconds;
    }

    public final Integer getRateTimes() {
        return this.rateTimes;
    }

    public MallCategoryTabAnimation() {
        this(null, null, null, null, null, null, null);
    }

    public MallCategoryTabAnimation(Integer num, Integer num2, String str, String str2, Long l, Integer num3, Integer num4) {
        this.animationType = num;
        this.carouselTimes = num2;
        this.lightLottie = str;
        this.darkLottie = str2;
        this.rateSeconds = l;
        this.rateTimes = num3;
        this.priority = num4;
    }
}
