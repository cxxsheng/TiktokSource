package com.ss.android.ugc.aweme.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class TargetTimerange implements Serializable {

    @SerializedName("duration")
    public final int duration;

    @SerializedName("start")
    public final int start;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.duration), Integer.valueOf(this.start)};
    }

    public final TargetTimerange copy(int i, int i2) {
        return new TargetTimerange(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TargetTimerange) {
            return CheckNpe.checkEqual(((TargetTimerange) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TargetTimerange:%s,%s", getObjects());
    }

    public final int getDuration() {
        return this.duration;
    }

    public final int getStart() {
        return this.start;
    }

    public TargetTimerange(int i, int i2) {
        this.duration = i;
        this.start = i2;
    }
}
