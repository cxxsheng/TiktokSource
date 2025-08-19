package com.ss.android.ugc.aweme.feed.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdInteractiveMaskData implements Serializable {

    @SerializedName("action_play_duration")
    public final long actionPlayDuration;

    @SerializedName("action_play_time")
    public final long actionPlayTime;

    @SerializedName("play_over_music")
    public final UrlModel audio;

    @SerializedName("play_music")
    public final UrlModel bgm;

    @SerializedName("conversion_area")
    public final NewButtonInfo conversionArea;

    @SerializedName("guide_count")
    public final int gestureGuideCount;

    @SerializedName("round_time")
    public final long gestureGuideDuration;

    @SerializedName("hold_time")
    public final long guideWaitingDuration;

    @SerializedName("is_animation")
    public final boolean isOpenWebPageWithAnimation;

    @SerializedName("interaction_type")
    public final int maskType;

    @SerializedName("end_hold_time")
    public final long maskWaitingDuration;

    @SerializedName("interaction_material")
    public final Map<String, Material> material;

    @SerializedName("play_time")
    public final long playTime;

    @SerializedName("show_time")
    public final long showTime;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("round_count")
    public final int totalGuideCount;

    public final AdInteractiveMaskData copy(int i, Map<String, Material> map, String str, long j, long j2, UrlModel urlModel, UrlModel urlModel2, int i2, int i3, long j3, long j4, long j5, NewButtonInfo newButtonInfo, boolean z, long j6, long j7) {
        return new AdInteractiveMaskData(i, map, str, j, j2, urlModel, urlModel2, i2, i3, j3, j4, j5, newButtonInfo, z, j6, j7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdInteractiveMaskData)) {
            return false;
        }
        AdInteractiveMaskData adInteractiveMaskData = (AdInteractiveMaskData) obj;
        return this.maskType == adInteractiveMaskData.maskType && Intrinsics.areEqual(this.material, adInteractiveMaskData.material) && Intrinsics.areEqual(this.title, adInteractiveMaskData.title) && this.showTime == adInteractiveMaskData.showTime && this.playTime == adInteractiveMaskData.playTime && Intrinsics.areEqual(this.bgm, adInteractiveMaskData.bgm) && Intrinsics.areEqual(this.audio, adInteractiveMaskData.audio) && this.totalGuideCount == adInteractiveMaskData.totalGuideCount && this.gestureGuideCount == adInteractiveMaskData.gestureGuideCount && this.gestureGuideDuration == adInteractiveMaskData.gestureGuideDuration && this.guideWaitingDuration == adInteractiveMaskData.guideWaitingDuration && this.maskWaitingDuration == adInteractiveMaskData.maskWaitingDuration && Intrinsics.areEqual(this.conversionArea, adInteractiveMaskData.conversionArea) && this.isOpenWebPageWithAnimation == adInteractiveMaskData.isOpenWebPageWithAnimation && this.actionPlayDuration == adInteractiveMaskData.actionPlayDuration && this.actionPlayTime == adInteractiveMaskData.actionPlayTime;
    }

    public int hashCode() {
        int i = this.maskType * 31;
        Map<String, Material> map = this.material;
        int iHashCode = (i + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.title;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.showTime;
        int i2 = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.playTime;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        UrlModel urlModel = this.bgm;
        int iHashCode3 = (i3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.audio;
        int iHashCode4 = (((((iHashCode3 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31) + this.totalGuideCount) * 31) + this.gestureGuideCount) * 31;
        long j3 = this.gestureGuideDuration;
        int i4 = (iHashCode4 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.guideWaitingDuration;
        int i5 = (i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.maskWaitingDuration;
        int i6 = (i5 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        NewButtonInfo newButtonInfo = this.conversionArea;
        int iHashCode5 = (i6 + (newButtonInfo != null ? newButtonInfo.hashCode() : 0)) * 31;
        int i7 = this.isOpenWebPageWithAnimation ? 1231 : 1237;
        long j6 = this.actionPlayDuration;
        int i8 = (((iHashCode5 + i7) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.actionPlayTime;
        return i8 + ((int) (j7 ^ (j7 >>> 32)));
    }

    public String toString() {
        return "AdInteractiveMaskData(maskType=" + this.maskType + ", material=" + this.material + ", title=" + this.title + ", showTime=" + this.showTime + ", playTime=" + this.playTime + ", bgm=" + this.bgm + ", audio=" + this.audio + ", totalGuideCount=" + this.totalGuideCount + ", gestureGuideCount=" + this.gestureGuideCount + ", gestureGuideDuration=" + this.gestureGuideDuration + ", guideWaitingDuration=" + this.guideWaitingDuration + ", maskWaitingDuration=" + this.maskWaitingDuration + ", conversionArea=" + this.conversionArea + ", isOpenWebPageWithAnimation=" + this.isOpenWebPageWithAnimation + ", actionPlayDuration=" + this.actionPlayDuration + ", actionPlayTime=" + this.actionPlayTime + ')';
    }

    public final long getActionPlayDuration() {
        return this.actionPlayDuration;
    }

    public final long getActionPlayTime() {
        return this.actionPlayTime;
    }

    public final UrlModel getAudio() {
        return this.audio;
    }

    public final UrlModel getBgm() {
        return this.bgm;
    }

    public final NewButtonInfo getConversionArea() {
        return this.conversionArea;
    }

    public final int getGestureGuideCount() {
        return this.gestureGuideCount;
    }

    public final long getGestureGuideDuration() {
        return this.gestureGuideDuration;
    }

    public final long getGuideWaitingDuration() {
        return this.guideWaitingDuration;
    }

    public final int getMaskType() {
        return this.maskType;
    }

    public final long getMaskWaitingDuration() {
        return this.maskWaitingDuration;
    }

    public final Map<String, Material> getMaterial() {
        return this.material;
    }

    public final long getPlayTime() {
        return this.playTime;
    }

    public final long getShowTime() {
        return this.showTime;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTotalGuideCount() {
        return this.totalGuideCount;
    }

    public final boolean isOpenWebPageWithAnimation() {
        return this.isOpenWebPageWithAnimation;
    }

    public AdInteractiveMaskData() {
        this(-1, null, "", -1L, -1L, null, null, 2, 2, 2000L, 1000L, 2000L, null, false, 5000L, -1L);
    }

    public AdInteractiveMaskData(int i, Map<String, Material> map, String str, long j, long j2, UrlModel urlModel, UrlModel urlModel2, int i2, int i3, long j3, long j4, long j5, NewButtonInfo newButtonInfo, boolean z, long j6, long j7) {
        this.maskType = i;
        this.material = map;
        this.title = str;
        this.showTime = j;
        this.playTime = j2;
        this.bgm = urlModel;
        this.audio = urlModel2;
        this.totalGuideCount = i2;
        this.gestureGuideCount = i3;
        this.gestureGuideDuration = j3;
        this.guideWaitingDuration = j4;
        this.maskWaitingDuration = j5;
        this.conversionArea = newButtonInfo;
        this.isOpenWebPageWithAnimation = z;
        this.actionPlayDuration = j6;
        this.actionPlayTime = j7;
    }
}
