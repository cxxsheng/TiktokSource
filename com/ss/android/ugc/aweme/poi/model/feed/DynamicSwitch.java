package com.ss.android.ugc.aweme.poi.model.feed;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class DynamicSwitch implements Serializable {

    @SerializedName("score")
    public boolean score;

    @SerializedName("score_level")
    public final boolean scoreLevel;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.score), Boolean.valueOf(this.scoreLevel)};
    }

    public final DynamicSwitch copy(boolean z, boolean z2) {
        return new DynamicSwitch(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DynamicSwitch) {
            return CheckNpe.checkEqual(((DynamicSwitch) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DynamicSwitch:%s,%s", LIZ());
    }

    public final boolean getScore() {
        return this.score;
    }

    public final boolean getScoreLevel() {
        return this.scoreLevel;
    }

    public DynamicSwitch() {
        this(false, false);
    }

    public final void setScore(boolean z) {
        this.score = z;
    }

    public DynamicSwitch(boolean z, boolean z2) {
        this.score = z;
        this.scoreLevel = z2;
    }
}
