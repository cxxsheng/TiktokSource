package com.ss.android.ugc.aweme.property;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes10.dex */
public final class VECacheManagerConfig implements Serializable {

    @SerializedName("left_cache_len")
    public final int leftCacheLen;

    @SerializedName("right_cache_len")
    public final int rightCacheLen;

    @SerializedName("type0")
    public final int type0;

    @SerializedName("type1")
    public final int type1;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.leftCacheLen), Integer.valueOf(this.rightCacheLen), Integer.valueOf(this.type0), Integer.valueOf(this.type1)};
    }

    public final VECacheManagerConfig copy(int i, int i2, int i3, int i4) {
        return new VECacheManagerConfig(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VECacheManagerConfig) {
            return CheckNpe.checkEqual(((VECacheManagerConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VECacheManagerConfig:%s,%s,%s,%s", LIZ());
    }

    public final int getLeftCacheLen() {
        return this.leftCacheLen;
    }

    public final int getRightCacheLen() {
        return this.rightCacheLen;
    }

    public final int getType0() {
        return this.type0;
    }

    public final int getType1() {
        return this.type1;
    }

    public VECacheManagerConfig() {
        this(1, 1, 1, 3);
    }

    public VECacheManagerConfig(int i, int i2, int i3, int i4) {
        this.leftCacheLen = i;
        this.rightCacheLen = i2;
        this.type0 = i3;
        this.type1 = i4;
    }
}
