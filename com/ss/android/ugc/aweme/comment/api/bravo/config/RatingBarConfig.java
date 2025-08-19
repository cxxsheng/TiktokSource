package com.ss.android.ugc.aweme.comment.api.bravo.config;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class RatingBarConfig implements Serializable {
    public boolean ratingDisableHalfPoint;
    public boolean ratingDisablePan;
    public List<String> ratingPointDes;
    public String ratingTitle;

    public final Object[] LIZ() {
        return new Object[]{this.ratingTitle, Boolean.valueOf(this.ratingDisablePan), Boolean.valueOf(this.ratingDisableHalfPoint), this.ratingPointDes};
    }

    public final RatingBarConfig copy(String ratingTitle, boolean z, boolean z2, List<String> ratingPointDes) {
        Intrinsics.checkNotNullParameter(ratingTitle, "ratingTitle");
        Intrinsics.checkNotNullParameter(ratingPointDes, "ratingPointDes");
        return new RatingBarConfig(ratingTitle, z, z2, ratingPointDes);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RatingBarConfig) {
            return CheckNpe.checkEqual(((RatingBarConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RatingBarConfig:%s,%s,%s,%s", LIZ());
    }

    public final boolean getRatingDisableHalfPoint() {
        return this.ratingDisableHalfPoint;
    }

    public final boolean getRatingDisablePan() {
        return this.ratingDisablePan;
    }

    public final List<String> getRatingPointDes() {
        return this.ratingPointDes;
    }

    public final String getRatingTitle() {
        return this.ratingTitle;
    }

    public final void setRatingDisableHalfPoint(boolean z) {
        this.ratingDisableHalfPoint = z;
    }

    public final void setRatingDisablePan(boolean z) {
        this.ratingDisablePan = z;
    }

    public final void setRatingPointDes(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.ratingPointDes = list;
    }

    public final void setRatingTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ratingTitle = str;
    }

    public RatingBarConfig(String ratingTitle, boolean z, boolean z2, List<String> ratingPointDes) {
        Intrinsics.checkNotNullParameter(ratingTitle, "ratingTitle");
        Intrinsics.checkNotNullParameter(ratingPointDes, "ratingPointDes");
        this.ratingTitle = ratingTitle;
        this.ratingDisablePan = z;
        this.ratingDisableHalfPoint = z2;
        this.ratingPointDes = ratingPointDes;
    }
}
