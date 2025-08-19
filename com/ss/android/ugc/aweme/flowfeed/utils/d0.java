package com.ss.android.ugc.aweme.flowfeed.utils;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes15.dex */
public final class d0 {

    @SerializedName("active_region_top")
    public final float LIZ;

    @SerializedName("active_region_bottom")
    public final float LIZIZ;

    @SerializedName("should_active_minheight")
    public final int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d0) {
            return CheckNpe.checkEqual(((d0) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchAutoPlayConfig:%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public final float LIZLLL() {
        return this.LIZ;
    }

    public d0() {
        this(0.0f, 1.0f, 150);
    }

    public d0(float f, float f2, int i) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = i;
    }
}
