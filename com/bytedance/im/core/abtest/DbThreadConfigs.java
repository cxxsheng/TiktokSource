package com.bytedance.im.core.abtest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DbThreadConfigs {

    @SerializedName("msg")
    public final DBThreadConfig LIZ;

    @SerializedName("conv")
    public final DBThreadConfig LIZIZ;

    @SerializedName("fts")
    public final DBThreadConfig LIZJ;

    @SerializedName("kv")
    public final DBThreadConfig LIZLLL;

    @SerializedName("csb")
    public final DBThreadConfig LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DbThreadConfigs)) {
            return false;
        }
        DbThreadConfigs dbThreadConfigs = (DbThreadConfigs) obj;
        return Intrinsics.areEqual(this.LIZ, dbThreadConfigs.LIZ) && Intrinsics.areEqual(this.LIZIZ, dbThreadConfigs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, dbThreadConfigs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, dbThreadConfigs.LIZLLL) && Intrinsics.areEqual(this.LJ, dbThreadConfigs.LJ);
    }

    public final int hashCode() {
        DBThreadConfig dBThreadConfig = this.LIZ;
        int iHashCode = (dBThreadConfig == null ? 0 : dBThreadConfig.hashCode()) * 31;
        DBThreadConfig dBThreadConfig2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (dBThreadConfig2 == null ? 0 : dBThreadConfig2.hashCode())) * 31;
        DBThreadConfig dBThreadConfig3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (dBThreadConfig3 == null ? 0 : dBThreadConfig3.hashCode())) * 31;
        DBThreadConfig dBThreadConfig4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (dBThreadConfig4 == null ? 0 : dBThreadConfig4.hashCode())) * 31;
        DBThreadConfig dBThreadConfig5 = this.LJ;
        return iHashCode4 + (dBThreadConfig5 != null ? dBThreadConfig5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DbThreadConfigs(msg=");
        sb.append(this.LIZ);
        sb.append(", conv=");
        sb.append(this.LIZIZ);
        sb.append(", fts=");
        sb.append(this.LIZJ);
        sb.append(", kv=");
        sb.append(this.LIZLLL);
        sb.append(", csb=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final DBThreadConfig LIZ() {
        return this.LIZIZ;
    }

    public final DBThreadConfig LIZIZ() {
        return this.LJ;
    }

    public final DBThreadConfig LIZJ() {
        return this.LIZJ;
    }

    public final DBThreadConfig LIZLLL() {
        return this.LIZLLL;
    }

    public final DBThreadConfig LJ() {
        return this.LIZ;
    }

    public DbThreadConfigs() {
        this(new DBThreadConfig(false, false, -1, -1), new DBThreadConfig(false, false, -1, -1), new DBThreadConfig(false, true, 4, 4), new DBThreadConfig(false, true, 4, 4), new DBThreadConfig(false, true, 4, 4));
    }

    public DbThreadConfigs(DBThreadConfig dBThreadConfig, DBThreadConfig dBThreadConfig2, DBThreadConfig dBThreadConfig3, DBThreadConfig dBThreadConfig4, DBThreadConfig dBThreadConfig5) {
        this.LIZ = dBThreadConfig;
        this.LIZIZ = dBThreadConfig2;
        this.LIZJ = dBThreadConfig3;
        this.LIZLLL = dBThreadConfig4;
        this.LJ = dBThreadConfig5;
    }
}
