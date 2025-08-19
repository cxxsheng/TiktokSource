package com.bytedance.sweep.tools.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SQLDBStat {

    @SerializedName("cache_hits")
    public int cacheHits;

    @SerializedName("cache_misses")
    public int cacheMisses;

    @SerializedName("cache_size")
    public int cacheSize;

    @SerializedName("db_name")
    public String dbName;

    @SerializedName("db_size")
    public long dbSize;

    @SerializedName("lookasize")
    public int lookaside;

    @SerializedName("page_size")
    public long pageSize;

    private Object[] getObjects() {
        return new Object[]{this.dbName, Long.valueOf(this.pageSize), Long.valueOf(this.dbSize), Integer.valueOf(this.lookaside), Integer.valueOf(this.cacheHits), Integer.valueOf(this.cacheMisses), Integer.valueOf(this.cacheSize)};
    }

    public final SQLDBStat copy(String dbName, long j, long j2, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        return new SQLDBStat(dbName, j, j2, i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SQLDBStat) {
            return CheckNpe.checkEqual(((SQLDBStat) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SQLDBStat:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getCacheHits() {
        return this.cacheHits;
    }

    public final int getCacheMisses() {
        return this.cacheMisses;
    }

    public final int getCacheSize() {
        return this.cacheSize;
    }

    public final String getDbName() {
        return this.dbName;
    }

    public final long getDbSize() {
        return this.dbSize;
    }

    public final int getLookaside() {
        return this.lookaside;
    }

    public final long getPageSize() {
        return this.pageSize;
    }

    public SQLDBStat() {
        this("", -1L, -1L, -1, -1, -1, -1);
    }

    public final void setCacheHits(int i) {
        this.cacheHits = i;
    }

    public final void setCacheMisses(int i) {
        this.cacheMisses = i;
    }

    public final void setCacheSize(int i) {
        this.cacheSize = i;
    }

    public final void setDbSize(long j) {
        this.dbSize = j;
    }

    public final void setLookaside(int i) {
        this.lookaside = i;
    }

    public final void setPageSize(long j) {
        this.pageSize = j;
    }

    public final void setDbName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dbName = str;
    }

    public SQLDBStat(String dbName, long j, long j2, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        this.dbName = dbName;
        this.pageSize = j;
        this.dbSize = j2;
        this.lookaside = i;
        this.cacheHits = i2;
        this.cacheMisses = i3;
        this.cacheSize = i4;
    }
}
