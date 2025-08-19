package com.ss.android.ugc.aweme.lego.business.dynamic;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;

/* loaded from: classes21.dex */
public final class SessionStrategyItemImpl {
    public int maxLevel = UserPublishActiveness.INVALID_VALUE;
    public int minLevel;
    public ResourceType resourceType;
    public ScheduleType scheduleType;

    public final int getMaxLevel() {
        return this.maxLevel;
    }

    public final int getMinLevel() {
        return this.minLevel;
    }

    public final ResourceType getResourceType() {
        return this.resourceType;
    }

    public final ScheduleType getScheduleType() {
        return this.scheduleType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SessionStrategyItemImpl{min=");
        sb.append(this.minLevel);
        sb.append(", max=");
        sb.append(this.maxLevel);
        sb.append(", schedule=");
        sb.append(this.scheduleType);
        sb.append(", resource=");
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

    public final void setResourceType(ResourceType resourceType) {
        this.resourceType = resourceType;
    }

    public final void setScheduleType(ScheduleType scheduleType) {
        this.scheduleType = scheduleType;
    }
}
