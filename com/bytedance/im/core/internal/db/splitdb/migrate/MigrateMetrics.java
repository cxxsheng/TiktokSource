package com.bytedance.im.core.internal.db.splitdb.migrate;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MigrateMetrics implements Serializable {
    public String errorMsg;
    public boolean isSuccess;
    public long migrateConvCost;
    public long migrateFtsCost;
    public long migrateInfoCost;
    public long migrateMsgCost;
    public long migrateStartTime;

    public final MigrateMetrics copy(boolean z, String str, long j, long j2, long j3, long j4, long j5) {
        return new MigrateMetrics(z, str, j, j2, j3, j4, j5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MigrateMetrics)) {
            return false;
        }
        MigrateMetrics migrateMetrics = (MigrateMetrics) obj;
        return this.isSuccess == migrateMetrics.isSuccess && Intrinsics.areEqual(this.errorMsg, migrateMetrics.errorMsg) && this.migrateStartTime == migrateMetrics.migrateStartTime && this.migrateConvCost == migrateMetrics.migrateConvCost && this.migrateInfoCost == migrateMetrics.migrateInfoCost && this.migrateMsgCost == migrateMetrics.migrateMsgCost && this.migrateFtsCost == migrateMetrics.migrateFtsCost;
    }

    public int hashCode() {
        int i = (this.isSuccess ? 1231 : 1237) * 31;
        String str = this.errorMsg;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.migrateStartTime;
        int i2 = (((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.migrateConvCost;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.migrateInfoCost;
        int i4 = (i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.migrateMsgCost;
        int i5 = (i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.migrateFtsCost;
        return i5 + ((int) (j5 ^ (j5 >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MigrateMetrics(isSuccess=");
        sb.append(this.isSuccess);
        sb.append(", errorMsg=");
        sb.append(this.errorMsg);
        sb.append(", migrateStartTime=");
        sb.append(this.migrateStartTime);
        sb.append(", migrateConvCost=");
        sb.append(this.migrateConvCost);
        sb.append(", migrateInfoCost=");
        sb.append(this.migrateInfoCost);
        sb.append(", migrateMsgCost=");
        sb.append(this.migrateMsgCost);
        sb.append(", migrateFtsCost=");
        sb.append(this.migrateFtsCost);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final long getMigrateConvCost() {
        return this.migrateConvCost;
    }

    public final long getMigrateFtsCost() {
        return this.migrateFtsCost;
    }

    public final long getMigrateInfoCost() {
        return this.migrateInfoCost;
    }

    public final long getMigrateMsgCost() {
        return this.migrateMsgCost;
    }

    public final long getMigrateStartTime() {
        return this.migrateStartTime;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public final void setMigrateConvCost(long j) {
        this.migrateConvCost = j;
    }

    public final void setMigrateFtsCost(long j) {
        this.migrateFtsCost = j;
    }

    public final void setMigrateInfoCost(long j) {
        this.migrateInfoCost = j;
    }

    public final void setMigrateMsgCost(long j) {
        this.migrateMsgCost = j;
    }

    public final void setMigrateStartTime(long j) {
        this.migrateStartTime = j;
    }

    public final void setSuccess(boolean z) {
        this.isSuccess = z;
    }

    public MigrateMetrics(boolean z, String str, long j, long j2, long j3, long j4, long j5) {
        this.isSuccess = z;
        this.errorMsg = str;
        this.migrateStartTime = j;
        this.migrateConvCost = j2;
        this.migrateInfoCost = j3;
        this.migrateMsgCost = j4;
        this.migrateFtsCost = j5;
    }
}
