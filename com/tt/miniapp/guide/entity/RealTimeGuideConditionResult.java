package com.tt.miniapp.guide.entity;

import com.google.gson.annotations.SerializedName;
import com.tt.miniapp.guide.entity.GuideCondition;
import java.util.List;

/* loaded from: classes43.dex */
public final class RealTimeGuideConditionResult {

    @SerializedName("biz_extra")
    public String bizExtra;

    @SerializedName("next_request_interval")
    public long nextRequestInterval;

    @SerializedName("trigger_check")
    public List<GuideCondition.TriggerConditionStruct> triggerCheck;

    public final String getBizExtra() {
        return this.bizExtra;
    }

    public final long getNextRequestInterval() {
        return this.nextRequestInterval;
    }

    public final List<GuideCondition.TriggerConditionStruct> getTriggerCheck() {
        return this.triggerCheck;
    }

    public final void setBizExtra(String str) {
        this.bizExtra = str;
    }

    public final void setNextRequestInterval(long j) {
        this.nextRequestInterval = j;
    }

    public final void setTriggerCheck(List<GuideCondition.TriggerConditionStruct> list) {
        this.triggerCheck = list;
    }
}
