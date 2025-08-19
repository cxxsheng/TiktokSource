package com.huawei.hms.kit.awareness.barrier;

import com.huawei.hms.kit.awareness.barrier.internal.a.f.a;
import com.huawei.hms.kit.awareness.barrier.internal.a.f.b;
import com.huawei.hms.kit.awareness.barrier.internal.a.f.c;
import com.huawei.hms.kit.awareness.barrier.internal.a.f.d;
import com.huawei.hms.kit.awareness.barrier.internal.a.f.e;
import java.util.TimeZone;

/* loaded from: classes43.dex */
public final class TimeBarrier {
    public static AwarenessBarrier duringPeriodOfDay(TimeZone timeZone, long j, long j2) {
        a aVarA = a.a(timeZone, j, j2);
        if (aVarA.j()) {
            return aVarA;
        }
        throw new IllegalArgumentException();
    }

    public static AwarenessBarrier duringPeriodOfWeek(int i, TimeZone timeZone, long j, long j2) {
        b bVarA = b.a(i, timeZone, j, j2);
        if (bVarA.j()) {
            return bVarA;
        }
        throw new IllegalArgumentException();
    }

    public static AwarenessBarrier duringTimePeriod(long j, long j2) {
        c cVarA = c.a(j, j2);
        if (cVarA.j()) {
            return cVarA;
        }
        throw new IllegalArgumentException();
    }

    public static AwarenessBarrier inSunriseOrSunsetPeriod(int i, long j, long j2) {
        d dVarA = d.a(i, j, j2);
        if (dVarA.j()) {
            return dVarA;
        }
        throw new IllegalArgumentException();
    }

    public static AwarenessBarrier inTimeCategory(int i) {
        e eVarA = e.a(i);
        if (eVarA.j()) {
            return eVarA;
        }
        throw new IllegalArgumentException();
    }
}
