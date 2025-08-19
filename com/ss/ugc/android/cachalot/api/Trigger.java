package com.ss.ugc.android.cachalot.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class Trigger {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Trigger[] $VALUES;
    public static final Trigger DATA_UPDATED;
    public static final Trigger FIRST_SCREEN_END;
    public static final Trigger OFF_SCREEN_FORECAST;
    public static final Trigger ON_SET_DATA;
    public static final Trigger ON_SET_DATA_AFTER_LOAD_MORE;
    public static final Trigger PARALLEL_REFRESH;
    public static final Trigger PREDICTION;
    public static final Trigger SCROLL;
    public static final Trigger SCROLL_STOP;
    public static final Trigger SERIAL_PRELOADER;
    public final int value;

    public static EnumEntries<Trigger> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static Trigger[] values() {
        return (Trigger[]) $VALUES.clone();
    }

    static {
        Trigger trigger = new Trigger("SCROLL", 0, 0);
        SCROLL = trigger;
        Trigger trigger2 = new Trigger("SCROLL_STOP", 1, 1);
        SCROLL_STOP = trigger2;
        Trigger trigger3 = new Trigger("FIRST_SCREEN_END", 2, 2);
        FIRST_SCREEN_END = trigger3;
        Trigger trigger4 = new Trigger("PARALLEL_REFRESH", 3, 3);
        PARALLEL_REFRESH = trigger4;
        Trigger trigger5 = new Trigger("PREDICTION", 4, 4);
        PREDICTION = trigger5;
        Trigger trigger6 = new Trigger("SERIAL_PRELOADER", 5, 5);
        SERIAL_PRELOADER = trigger6;
        Trigger trigger7 = new Trigger("ON_SET_DATA", 6, 6);
        ON_SET_DATA = trigger7;
        Trigger trigger8 = new Trigger("ON_SET_DATA_AFTER_LOAD_MORE", 7, 7);
        ON_SET_DATA_AFTER_LOAD_MORE = trigger8;
        Trigger trigger9 = new Trigger("OFF_SCREEN_FORECAST", 8, 8);
        OFF_SCREEN_FORECAST = trigger9;
        Trigger trigger10 = new Trigger("DATA_UPDATED", 9, 9);
        DATA_UPDATED = trigger10;
        Trigger[] triggerArr = {trigger, trigger2, trigger3, trigger4, trigger5, trigger6, trigger7, trigger8, trigger9, trigger10};
        $VALUES = triggerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerArr);
    }

    public static Trigger valueOf(String str) {
        return (Trigger) Enum.valueOf(Trigger.class, str);
    }

    public Trigger(String str, int i, int i2) {
        this.value = i2;
    }
}
