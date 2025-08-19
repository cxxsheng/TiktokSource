package com.bytedance.helios.api.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes21.dex */
public final class ApiStatistics {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("is_block_list")
    public final boolean LIZIZ;

    @SerializedName("apis")
    public final List<Integer> LIZJ;

    @SerializedName("items")
    public final List<String> LIZLLL;

    @SerializedName("session_interval_time")
    public final long LJ;

    @SerializedName("cached")
    public final boolean LJFF;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, Long.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ApiStatistics) {
            return CheckNpe.checkEqual(((ApiStatistics) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ApiStatistics:%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final List<Integer> LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final List<String> LIZJ() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final boolean LJI() {
        return this.LIZIZ;
    }

    public ApiStatistics() {
        this("api", false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), 60000L, false);
    }

    public ApiStatistics(String str, boolean z, List<Integer> list, List<String> list2, long j, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = j;
        this.LJFF = z2;
    }
}
