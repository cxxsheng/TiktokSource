package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes21.dex */
public final class ScheduleInfo {
    public List<Integer> codes;

    @SerializedName(alternate = {"c"}, value = "condition")
    public int condition;

    @SerializedName(alternate = {"n"}, value = "name")
    public String name;

    @SerializedName(alternate = {"p"}, value = "priority_info")
    public PriorityInfo priorityInfo;

    @SerializedName(alternate = {"r"}, value = "resource")
    public int resourceType;

    @SerializedName(alternate = {"s"}, value = "schedule")
    public int scheduleType;

    @SerializedName(alternate = {"st"}, value = "session_start")
    public boolean sessionStart;

    @SerializedName(alternate = {"ss"}, value = "session_strategy")
    public SessionStrategy sessionStrategy;

    public final List<Integer> getCodes() {
        return this.codes;
    }

    public final int getCondition() {
        return this.condition;
    }

    public final String getName() {
        return this.name;
    }

    public final PriorityInfo getPriorityInfo() {
        return this.priorityInfo;
    }

    public final int getResourceType() {
        return this.resourceType;
    }

    public final int getScheduleType() {
        return this.scheduleType;
    }

    public final boolean getSessionStart() {
        return this.sessionStart;
    }

    public final SessionStrategy getSessionStrategy() {
        return this.sessionStrategy;
    }

    public ScheduleInfo() {
        this(null);
    }

    public String toString() {
        String strJoinToString$default;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScheduleInfo{code=");
        List<Integer> list = this.codes;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, "_", null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        sb.append(strJoinToString$default);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", scheduleType=");
        sb.append(this.scheduleType);
        sb.append(", resourceType=");
        sb.append(this.resourceType);
        sb.append(", priorityInfo=");
        sb.append(this.priorityInfo);
        sb.append(", condition=");
        sb.append(this.condition);
        sb.append(", sessionStart=");
        sb.append(this.sessionStart);
        sb.append(", sessionStrategy=");
        sb.append(this.sessionStrategy);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setCodes(List<Integer> list) {
        this.codes = list;
    }

    public final void setCondition(int i) {
        this.condition = i;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPriorityInfo(PriorityInfo priorityInfo) {
        this.priorityInfo = priorityInfo;
    }

    public final void setResourceType(int i) {
        this.resourceType = i;
    }

    public final void setScheduleType(int i) {
        this.scheduleType = i;
    }

    public final void setSessionStart(boolean z) {
        this.sessionStart = z;
    }

    public final void setSessionStrategy(SessionStrategy sessionStrategy) {
        this.sessionStrategy = sessionStrategy;
    }

    public ScheduleInfo(ScheduleInfo scheduleInfo) {
        List<Integer> list;
        String str;
        int i;
        int i2;
        PriorityInfo priorityInfo;
        boolean z;
        if (scheduleInfo != null) {
            list = scheduleInfo.codes;
        } else {
            list = null;
        }
        this.codes = list;
        if (scheduleInfo != null) {
            str = scheduleInfo.name;
        } else {
            str = null;
        }
        this.name = str;
        if (scheduleInfo != null) {
            i = scheduleInfo.scheduleType;
        } else {
            i = -1;
        }
        this.scheduleType = i;
        if (scheduleInfo != null) {
            i2 = scheduleInfo.resourceType;
        } else {
            i2 = -1;
        }
        this.resourceType = i2;
        if (scheduleInfo != null) {
            priorityInfo = scheduleInfo.priorityInfo;
        } else {
            priorityInfo = null;
        }
        this.priorityInfo = priorityInfo;
        this.condition = scheduleInfo != null ? scheduleInfo.condition : -1;
        if (scheduleInfo != null) {
            z = scheduleInfo.sessionStart;
        } else {
            z = false;
        }
        this.sessionStart = z;
        this.sessionStrategy = scheduleInfo != null ? scheduleInfo.sessionStrategy : null;
    }
}
