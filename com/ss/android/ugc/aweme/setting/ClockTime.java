package com.ss.android.ugc.aweme.setting;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ClockTime {
    public final int hour;
    public final int minute;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.hour), Integer.valueOf(this.minute)};
    }

    public final ClockTime copy(int i, int i2) {
        return new ClockTime(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ClockTime) {
            return CheckNpe.checkEqual(((ClockTime) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ClockTime:%s,%s", getObjects());
    }

    public final int getHour() {
        return this.hour;
    }

    public final int getMinute() {
        return this.minute;
    }

    public final ClockTime tomorrow() {
        return new ClockTime(this.hour + 24, this.minute);
    }

    public final int minus(ClockTime other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (((this.hour - other.hour) * 60) + this.minute) - other.minute;
    }

    public ClockTime(int i, int i2) {
        this.hour = i;
        this.minute = i2;
    }
}
