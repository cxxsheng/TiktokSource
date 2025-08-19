package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class SplitDbMigrateConfig {

    @SerializedName("version")
    public int LIZ;

    @SerializedName("max_retry_count")
    public int LIZIZ;

    @SerializedName("max_resume_count")
    public int LIZJ;

    @SerializedName("min_free_space_limit")
    public int LIZLLL;

    @SerializedName("max_db_size")
    public long LJ;

    @SerializedName("max_rollback_error_count")
    public int LJFF;

    public final Object[] LJFF() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SplitDbMigrateConfig) {
            return CheckNpe.checkEqual(((SplitDbMigrateConfig) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SplitDbMigrateConfig:%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final long LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final int LJI() {
        return this.LIZ;
    }

    public SplitDbMigrateConfig() {
        this(0, 3, 3, 3, 104857600L, 0);
    }

    public SplitDbMigrateConfig(int i, int i2, int i3, int i4, long j, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = j;
        this.LJFF = i5;
    }
}
