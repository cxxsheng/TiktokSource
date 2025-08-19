package com.ss.android.ugc.aweme.poi.model.feed;

import X.C1909350zg2;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes32.dex */
public final class SameUserRate implements Serializable {
    public static final C1909350zg2 Companion = new Object() { // from class: X.0zg2
    };
    public static final long serialVersionUID = 1;

    @SerializedName("has_same_user_rate")
    public final boolean hasSameUserRate;

    @SerializedName("is_same_user_rate")
    public final boolean isSameUserRate;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.hasSameUserRate), Boolean.valueOf(this.isSameUserRate)};
    }

    public final SameUserRate copy(boolean z, boolean z2) {
        return new SameUserRate(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SameUserRate) {
            return CheckNpe.checkEqual(((SameUserRate) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SameUserRate:%s,%s", LIZ());
    }

    public final boolean getHasSameUserRate() {
        return this.hasSameUserRate;
    }

    public final boolean isSameUserRate() {
        return this.isSameUserRate;
    }

    public SameUserRate() {
        this(false, false);
    }

    public SameUserRate(boolean z, boolean z2) {
        this.hasSameUserRate = z;
        this.isSameUserRate = z2;
    }
}
