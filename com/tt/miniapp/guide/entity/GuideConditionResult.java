package com.tt.miniapp.guide.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes43.dex */
public final class GuideConditionResult {
    public static final Companion Companion = new Companion();

    @SerializedName("award_conditions")
    public List<GuideCondition> awardConditions;

    @SerializedName("biz_extra")
    public String bizExtra;

    @SerializedName("guidance_interval")
    public long guidanceInterval;

    @SerializedName("real_time_interval")
    public long realTimeInterval;

    @SerializedName("remain_count")
    public long remainPopupCount = 1;

    public static final class Companion {
    }

    public final List<GuideCondition> getAwardConditions() {
        return this.awardConditions;
    }

    public final String getBizExtra() {
        return this.bizExtra;
    }

    public final long getGuidanceInterval() {
        return this.guidanceInterval;
    }

    public final long getRealTimeInterval() {
        return this.realTimeInterval;
    }

    public final long getRemainPopupCount() {
        return this.remainPopupCount;
    }

    public final void setAwardConditions(List<GuideCondition> list) {
        this.awardConditions = list;
    }

    public final void setBizExtra(String str) {
        this.bizExtra = str;
    }

    public final void setGuidanceInterval(long j) {
        this.guidanceInterval = j;
    }

    public final void setRealTimeInterval(long j) {
        this.realTimeInterval = j;
    }

    public final void setRemainPopupCount(long j) {
        this.remainPopupCount = j;
    }
}
