package com.bytedance.sweep.tools.model;

import X.C1990907kG;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MemoryInfo {

    @SerializedName("app_summary")
    public C1990907kG appMemorySummary;

    @SerializedName("objects_info")
    public ObjectsInfo objectsInfo;

    @SerializedName("pid_memory")
    public C1990907kG pidMemorySummary;

    @SerializedName("sql_memory_info")
    public SQLMemoryInfo sqlMemoryInfo;

    public final MemoryInfo copy(C1990907kG c1990907kG, C1990907kG c1990907kG2, ObjectsInfo objectsInfo, SQLMemoryInfo sQLMemoryInfo) {
        return new MemoryInfo(c1990907kG, c1990907kG2, objectsInfo, sQLMemoryInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemoryInfo)) {
            return false;
        }
        MemoryInfo memoryInfo = (MemoryInfo) obj;
        return Intrinsics.areEqual(this.pidMemorySummary, memoryInfo.pidMemorySummary) && Intrinsics.areEqual(this.appMemorySummary, memoryInfo.appMemorySummary) && Intrinsics.areEqual(this.objectsInfo, memoryInfo.objectsInfo) && Intrinsics.areEqual(this.sqlMemoryInfo, memoryInfo.sqlMemoryInfo);
    }

    public int hashCode() {
        C1990907kG c1990907kG = this.pidMemorySummary;
        int iHashCode = (c1990907kG == null ? 0 : c1990907kG.hashCode()) * 31;
        C1990907kG c1990907kG2 = this.appMemorySummary;
        int iHashCode2 = (iHashCode + (c1990907kG2 == null ? 0 : c1990907kG2.hashCode())) * 31;
        ObjectsInfo objectsInfo = this.objectsInfo;
        int iHashCode3 = (iHashCode2 + (objectsInfo == null ? 0 : objectsInfo.hashCode())) * 31;
        SQLMemoryInfo sQLMemoryInfo = this.sqlMemoryInfo;
        return iHashCode3 + (sQLMemoryInfo != null ? sQLMemoryInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoryInfo(pidMemorySummary=");
        sb.append(this.pidMemorySummary);
        sb.append(", appMemorySummary=");
        sb.append(this.appMemorySummary);
        sb.append(", objectsInfo=");
        sb.append(this.objectsInfo);
        sb.append(", sqlMemoryInfo=");
        sb.append(this.sqlMemoryInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1990907kG getAppMemorySummary() {
        return this.appMemorySummary;
    }

    public final ObjectsInfo getObjectsInfo() {
        return this.objectsInfo;
    }

    public final C1990907kG getPidMemorySummary() {
        return this.pidMemorySummary;
    }

    public final SQLMemoryInfo getSqlMemoryInfo() {
        return this.sqlMemoryInfo;
    }

    public MemoryInfo() {
        this(null, null, null, null);
    }

    public final void setAppMemorySummary(C1990907kG c1990907kG) {
        this.appMemorySummary = c1990907kG;
    }

    public final void setObjectsInfo(ObjectsInfo objectsInfo) {
        this.objectsInfo = objectsInfo;
    }

    public final void setPidMemorySummary(C1990907kG c1990907kG) {
        this.pidMemorySummary = c1990907kG;
    }

    public final void setSqlMemoryInfo(SQLMemoryInfo sQLMemoryInfo) {
        this.sqlMemoryInfo = sQLMemoryInfo;
    }

    public MemoryInfo(C1990907kG c1990907kG, C1990907kG c1990907kG2, ObjectsInfo objectsInfo, SQLMemoryInfo sQLMemoryInfo) {
        this.pidMemorySummary = c1990907kG;
        this.appMemorySummary = c1990907kG2;
        this.objectsInfo = objectsInfo;
        this.sqlMemoryInfo = sQLMemoryInfo;
    }
}
