package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class LabelBusinessInfo implements Serializable {

    @SerializedName("not_displayed_during_play")
    public final boolean notDisplayedDuringPlay;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.notDisplayedDuringPlay)};
    }

    public final LabelBusinessInfo copy(boolean z) {
        return new LabelBusinessInfo(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LabelBusinessInfo) {
            return CheckNpe.checkEqual(((LabelBusinessInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LabelBusinessInfo:%s", LIZ());
    }

    public final boolean getNotDisplayedDuringPlay() {
        return this.notDisplayedDuringPlay;
    }

    public LabelBusinessInfo() {
        this(false);
    }

    public LabelBusinessInfo(boolean z) {
        this.notDisplayedDuringPlay = z;
    }
}
