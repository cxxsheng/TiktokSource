package com.bytedance.ies.beat.api;

/* loaded from: classes44.dex */
public enum BeatTimeUnit {
    CALENDAR_DAY,
    DAYS,
    HOURS,
    SECONDS;

    public final boolean isTimeDiff$beat_release() {
        if (this != CALENDAR_DAY) {
            return true;
        }
        return false;
    }
}
