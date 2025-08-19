package com.ss.android.ugc.aweme.discover.hitrank;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class HitTaskInfo implements Serializable {

    @SerializedName("compeleted_task_cnt")
    public int compeletedTaskCnt;

    @SerializedName("total_task_cnt")
    public int totalTaskCnt;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.compeletedTaskCnt), Integer.valueOf(this.totalTaskCnt)};
    }

    public final HitTaskInfo copy(int i, int i2) {
        return new HitTaskInfo(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HitTaskInfo) {
            return CheckNpe.checkEqual(((HitTaskInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("HitTaskInfo:%s,%s", LIZ());
    }

    public final int getCompeletedTaskCnt() {
        return this.compeletedTaskCnt;
    }

    public final int getTotalTaskCnt() {
        return this.totalTaskCnt;
    }

    public final void setCompeletedTaskCnt(int i) {
        this.compeletedTaskCnt = i;
    }

    public final void setTotalTaskCnt(int i) {
        this.totalTaskCnt = i;
    }

    public HitTaskInfo(int i, int i2) {
        this.compeletedTaskCnt = i;
        this.totalTaskCnt = i2;
    }
}
