package com.ss.android.ugc.aweme.im.business.huolongguo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class HuolongguoTaskListApi$GuideTask {

    @SerializedName("task_data")
    public final String taskData;

    @SerializedName("version")
    public final Long version;

    public final HuolongguoTaskListApi$GuideTask copy(Long l, String str) {
        return new HuolongguoTaskListApi$GuideTask(l, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HuolongguoTaskListApi$GuideTask)) {
            return false;
        }
        HuolongguoTaskListApi$GuideTask huolongguoTaskListApi$GuideTask = (HuolongguoTaskListApi$GuideTask) obj;
        return Intrinsics.areEqual(this.version, huolongguoTaskListApi$GuideTask.version) && Intrinsics.areEqual(this.taskData, huolongguoTaskListApi$GuideTask.taskData);
    }

    public int hashCode() {
        Long l = this.version;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.taskData;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideTask(version=");
        sb.append(this.version);
        sb.append(", taskData=");
        sb.append(this.taskData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTaskData() {
        return this.taskData;
    }

    public final Long getVersion() {
        return this.version;
    }

    public HuolongguoTaskListApi$GuideTask() {
        this(null, null);
    }

    public HuolongguoTaskListApi$GuideTask(Long l, String str) {
        this.version = l;
        this.taskData = str;
    }
}
