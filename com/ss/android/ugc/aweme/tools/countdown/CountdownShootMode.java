package com.ss.android.ugc.aweme.tools.countdown;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class CountdownShootMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CountdownShootMode[] $VALUES;
    public static final CountdownShootMode INITIAL;
    public static final CountdownShootMode PHOTO;
    public static final CountdownShootMode RECORD;

    public static EnumEntries<CountdownShootMode> getEntries() {
        return $ENTRIES;
    }

    public static CountdownShootMode[] values() {
        return (CountdownShootMode[]) $VALUES.clone();
    }

    static {
        CountdownShootMode countdownShootMode = new CountdownShootMode("INITIAL", 0);
        INITIAL = countdownShootMode;
        CountdownShootMode countdownShootMode2 = new CountdownShootMode("PHOTO", 1);
        PHOTO = countdownShootMode2;
        CountdownShootMode countdownShootMode3 = new CountdownShootMode("RECORD", 2);
        RECORD = countdownShootMode3;
        CountdownShootMode[] countdownShootModeArr = {countdownShootMode, countdownShootMode2, countdownShootMode3};
        $VALUES = countdownShootModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(countdownShootModeArr);
    }

    public static CountdownShootMode valueOf(String str) {
        return (CountdownShootMode) Enum.valueOf(CountdownShootMode.class, str);
    }

    public CountdownShootMode(String str, int i) {
    }
}
