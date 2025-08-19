package com.bytedance.sweep.tools.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SQLMemoryInfo {

    @SerializedName("db_stats")
    public List<SQLDBStat> dbStats;

    @SerializedName("malloc_size")
    public int mallocSize;

    @SerializedName("memory_used")
    public int memoryUsed;

    @SerializedName("page_cache_over_flow")
    public int pageCacheOverFlow;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.memoryUsed), Integer.valueOf(this.pageCacheOverFlow), Integer.valueOf(this.mallocSize), this.dbStats};
    }

    public final SQLMemoryInfo copy(int i, int i2, int i3, List<SQLDBStat> dbStats) {
        Intrinsics.checkNotNullParameter(dbStats, "dbStats");
        return new SQLMemoryInfo(i, i2, i3, dbStats);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SQLMemoryInfo) {
            return CheckNpe.checkEqual(((SQLMemoryInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SQLMemoryInfo:%s,%s,%s,%s", getObjects());
    }

    public final List<SQLDBStat> getDbStats() {
        return this.dbStats;
    }

    public final int getMallocSize() {
        return this.mallocSize;
    }

    public final int getMemoryUsed() {
        return this.memoryUsed;
    }

    public final int getPageCacheOverFlow() {
        return this.pageCacheOverFlow;
    }

    public SQLMemoryInfo() {
        this(-1, -1, -1, new ArrayList());
    }

    public final void setMallocSize(int i) {
        this.mallocSize = i;
    }

    public final void setMemoryUsed(int i) {
        this.memoryUsed = i;
    }

    public final void setPageCacheOverFlow(int i) {
        this.pageCacheOverFlow = i;
    }

    public final void setDbStats(List<SQLDBStat> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dbStats = list;
    }

    public SQLMemoryInfo(int i, int i2, int i3, List<SQLDBStat> dbStats) {
        Intrinsics.checkNotNullParameter(dbStats, "dbStats");
        this.memoryUsed = i;
        this.pageCacheOverFlow = i2;
        this.mallocSize = i3;
        this.dbStats = dbStats;
    }
}
