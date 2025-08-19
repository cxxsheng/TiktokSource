package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils;

import X.C1317550kHW;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.entity.WeekDayDef;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* loaded from: classes22.dex */
public final class Platform {
    public static final Platform LIZ = new Platform();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(393));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(429));

    public static LongRange LJ(long j) {
        long time;
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        calendar.setTime(new Date(j));
        Calendar calendar2 = Calendar.getInstance();
        calendar2.clear();
        calendar2.set(calendar.get(1), calendar.get(2), calendar.get(5), 6, 0, 0);
        if (calendar.after(calendar2)) {
            time = calendar2.getTime().getTime();
        } else {
            calendar2.add(6, -1);
            time = calendar2.getTime().getTime();
        }
        return new LongRange(time, TimeUnit.HOURS.toMillis(24L) + time);
    }

    public static boolean LIZJ(long j, RemindEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        Calendar calendar2 = Calendar.getInstance(TimeZone.getDefault());
        calendar2.setTime(new Date(LJ(event.LJIIJJI()).getFirst()));
        calendar.setTime(new Date(j));
        Calendar calendar3 = Calendar.getInstance();
        calendar3.clear();
        calendar3.set(calendar2.get(1), calendar2.get(2), calendar2.get(5), 18, 0, 0);
        return calendar.after(calendar3);
    }

    public static LongRange LIZLLL(int i, long j) {
        long time;
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        calendar.setTime(new Date(j));
        Calendar calendar2 = Calendar.getInstance();
        calendar2.clear();
        calendar2.set(calendar.get(1), calendar.get(2), calendar.get(5), i, 0, 0);
        if (calendar.after(calendar2)) {
            time = calendar2.getTime().getTime();
        } else {
            calendar2.add(6, -1);
            time = calendar2.getTime().getTime();
        }
        return new LongRange(time, TimeUnit.HOURS.toMillis(24L) + time);
    }

    public static LongRange LIZ(Date date, int i) {
        Intrinsics.checkNotNullParameter(date, "date");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.clear();
        calendar2.set(calendar.get(1), calendar.get(2), calendar.get(5), (i / 1000000) % 100, (i / 10000) % 100);
        Calendar calendar3 = Calendar.getInstance();
        calendar3.clear();
        calendar3.set(calendar.get(1), calendar.get(2), calendar.get(5), (i / 100) % 100, i % 100);
        if (calendar3.after(calendar2)) {
            return new LongRange(calendar2.getTimeInMillis(), calendar3.getTimeInMillis());
        }
        if (calendar.before(calendar3)) {
            calendar2.add(6, -1);
            return new LongRange(calendar2.getTimeInMillis(), calendar3.getTimeInMillis());
        }
        calendar3.add(6, 1);
        return new LongRange(calendar2.getTimeInMillis(), calendar3.getTimeInMillis());
    }

    public static LongRange LIZIZ(Date date, int i, int i2, int i3, int i4) {
        int i5;
        Integer numLIZIZ;
        int i6;
        LongRange longRange;
        Intrinsics.checkNotNullParameter(date, "date");
        C1317550kHW c1317550kHW = WeekDayDef.Companion;
        Integer numValueOf = Integer.valueOf(i);
        c1317550kHW.getClass();
        Integer numLIZIZ2 = C1317550kHW.LIZIZ(numValueOf);
        if (numLIZIZ2 != null) {
            int iIntValue = numLIZIZ2.intValue();
            int i7 = (i2 / 100) % 100;
            if (i7 >= 0 && i7 < 24 && (i5 = i2 % 100) >= 0 && i5 < 60 && (numLIZIZ = C1317550kHW.LIZIZ(Integer.valueOf(i3))) != null) {
                int iIntValue2 = numLIZIZ.intValue();
                int i8 = (i4 / 100) % 100;
                if (i8 < 0 || i8 >= 24 || (i6 = i4 % 100) < 0 || i6 >= 60) {
                    return null;
                }
                Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
                calendar.setFirstDayOfWeek(2);
                calendar.setTime(date);
                Calendar calendar2 = Calendar.getInstance(TimeZone.getDefault());
                calendar2.clear();
                calendar2.setFirstDayOfWeek(calendar.getFirstDayOfWeek());
                calendar2.set(1, calendar.get(1));
                calendar2.set(3, calendar.get(3));
                calendar2.set(7, iIntValue);
                calendar2.set(11, i7);
                calendar2.set(12, i5);
                Calendar calendar3 = Calendar.getInstance();
                calendar3.clear();
                calendar3.setFirstDayOfWeek(calendar.getFirstDayOfWeek());
                calendar3.set(1, calendar.get(1));
                calendar3.set(3, calendar.get(3));
                calendar3.set(7, iIntValue2);
                calendar3.set(11, i8);
                calendar3.set(12, i6);
                if (calendar3.after(calendar2)) {
                    longRange = new LongRange(calendar2.getTimeInMillis(), calendar3.getTimeInMillis() - 1);
                } else if (calendar.before(calendar3)) {
                    calendar2.add(3, -1);
                    longRange = new LongRange(calendar2.getTimeInMillis(), calendar3.getTimeInMillis() - 1);
                } else {
                    calendar3.add(3, 1);
                    longRange = new LongRange(calendar2.getTimeInMillis(), calendar3.getTimeInMillis() - 1);
                }
                long first = longRange.getFirst();
                long last = longRange.getLast();
                long timeInMillis = calendar.getTimeInMillis();
                if (first <= timeInMillis && timeInMillis <= last) {
                    return longRange;
                }
            }
        }
        return null;
    }
}
