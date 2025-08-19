package com.ss.android.ugc.aweme.setting;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ThemeTimeManager {
    public static final ThemeTimeManager INSTANCE;
    public static final Lazy keva$delegate;
    public static ClockTime sunriseTime;
    public static ClockTime sunsetTime;

    private final Keva getKeva() {
        return (Keva) keva$delegate.getValue();
    }

    public final boolean isNight() {
        Calendar calendar = Calendar.getInstance();
        return !calTimeRange(calendar.get(11), calendar.get(12));
    }

    public final int[] getTimeRange() {
        return new int[]{sunriseTime.getHour(), sunriseTime.getMinute(), sunsetTime.getHour(), sunsetTime.getMinute()};
    }

    static {
        ThemeTimeManager themeTimeManager = new ThemeTimeManager();
        INSTANCE = themeTimeManager;
        keva$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(572));
        sunriseTime = new ClockTime(themeTimeManager.getKeva().getInt("sunrise_hour", 6), themeTimeManager.getKeva().getInt("sunrise_minute", 0));
        sunsetTime = new ClockTime(themeTimeManager.getKeva().getInt("sunset_hour", 19), themeTimeManager.getKeva().getInt("sunset_minute", 0));
    }

    private final void setSunriseTime(ClockTime clockTime) {
        sunriseTime = clockTime;
        getKeva().storeInt("sunrise_hour", clockTime.getHour());
        getKeva().storeInt("sunrise_minute", clockTime.getMinute());
    }

    private final void setSunsetTime(ClockTime clockTime) {
        sunsetTime = clockTime;
        getKeva().storeInt("sunset_hour", clockTime.getHour());
        getKeva().storeInt("sunset_minute", clockTime.getMinute());
    }

    public final void setSunrise(int i, int i2) {
        setSunriseTime(new ClockTime(i, i2));
    }

    public final void setSunset(int i, int i2) {
        setSunsetTime(new ClockTime(i, i2));
    }

    private final boolean calTimeRange(int i, int i2) {
        int hour = sunsetTime.getHour();
        int hour2 = sunriseTime.getHour();
        int minute = sunriseTime.getMinute();
        int minute2 = sunsetTime.getMinute();
        if (hour >= 0 && hour < 24) {
            if (hour2 >= 0 && hour2 < 24) {
                if (minute >= 0 && minute < 60 && minute2 >= 0 && minute2 < 60) {
                    if (sunriseTime.minus(sunsetTime) == 0) {
                        if (new ClockTime(i, i2).minus(sunsetTime) != 0) {
                            return true;
                        }
                        return false;
                    }
                    return isInTimeRange(i, i2, hour2, minute, hour, minute2);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sunrise minute ");
                sb.append(sunriseTime.getMinute());
                sb.append(" / sunset minute ");
                sb.append(sunsetTime.getMinute());
                sb.append(" must be within 0~59");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start time ");
            sb2.append(sunriseTime.getHour());
            sb2.append(" must be within 0~23");
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("sunset time ");
        sb3.append(sunsetTime.getHour());
        sb3.append(" must be within 0~23 ");
        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
    }

    public final boolean timeRangeChanged(int i, int i2, int i3, int i4) {
        if (Intrinsics.areEqual(sunriseTime, new ClockTime(i, i2)) && Intrinsics.areEqual(sunsetTime, new ClockTime(i3, i4))) {
            return false;
        }
        return true;
    }

    public final void setTimeRange(int i, int i2, int i3, int i4) {
        if (i3 >= 0 && i3 < 24 && i >= 0 && i < 24 && i2 >= 0 && i2 < 60 && i4 >= 0 && i4 < 60) {
            setSunrise(i, i2);
            setSunset(i3, i4);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid time range! ");
        sb.append(i);
        sb.append(':');
        sb.append(i2);
        sb.append(" - ");
        sb.append(i3);
        sb.append(':');
        sb.append(i4);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final boolean isInTimeRange(int i, int i2, int i3, int i4, int i5, int i6) {
        ClockTime clockTime = new ClockTime(i, i2);
        ClockTime clockTime2 = new ClockTime(i3, i4);
        ClockTime clockTime3 = new ClockTime(i5, i6);
        if (i < i3) {
            clockTime = clockTime.tomorrow();
        }
        if (i5 < i3) {
            clockTime3 = clockTime3.tomorrow();
        }
        if (clockTime3.minus(clockTime2) < 0) {
            clockTime3 = clockTime3.tomorrow();
        }
        if (clockTime.minus(clockTime2) >= 0 && clockTime3.minus(clockTime) > 0) {
            return true;
        }
        return false;
    }
}
