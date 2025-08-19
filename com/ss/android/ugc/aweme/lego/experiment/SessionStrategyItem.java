package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class SessionStrategyItem {

    @SerializedName(alternate = {"max"}, value = "max_level")
    public int maxLevel;

    @SerializedName(alternate = {"min"}, value = "min_level")
    public int minLevel;

    @SerializedName(alternate = {"s"}, value = "schedule")
    public int scheduleType = -1;

    @SerializedName(alternate = {"r"}, value = "resource")
    public int resourceType = -1;

    public final int getMaxLevel() {
        return this.maxLevel;
    }

    public final int getMinLevel() {
        return this.minLevel;
    }

    public final int getResourceType() {
        return this.resourceType;
    }

    public final int getScheduleType() {
        return this.scheduleType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SessionStrategyItem{minLevel=");
        sb.append(this.minLevel);
        sb.append(", maxLevel=");
        sb.append(this.maxLevel);
        sb.append(", scheduleType=");
        sb.append(this.scheduleType);
        sb.append(", resourceType=");
        sb.append(this.resourceType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setMaxLevel(int i) {
        this.maxLevel = i;
    }

    public final void setMinLevel(int i) {
        this.minLevel = i;
    }

    public final void setResourceType(int i) {
        this.resourceType = i;
    }

    public final void setScheduleType(int i) {
        this.scheduleType = i;
    }
}
