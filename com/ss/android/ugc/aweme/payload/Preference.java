package com.ss.android.ugc.aweme.payload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class Preference {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Preference[] $VALUES;
    public static final Preference PREF_CPU;
    public static final Preference PREF_MAIN;
    public static final Preference PREF_MEMORY;
    public static final Preference PREF_NET;
    public static final Preference PREF_POWER;

    public static EnumEntries<Preference> getEntries() {
        return $ENTRIES;
    }

    public static Preference[] values() {
        return (Preference[]) $VALUES.clone();
    }

    static {
        Preference preference = new Preference("PREF_NET", 0);
        PREF_NET = preference;
        Preference preference2 = new Preference("PREF_CPU", 1);
        PREF_CPU = preference2;
        Preference preference3 = new Preference("PREF_POWER", 2);
        PREF_POWER = preference3;
        Preference preference4 = new Preference("PREF_MEMORY", 3);
        PREF_MEMORY = preference4;
        Preference preference5 = new Preference("PREF_MAIN", 4);
        PREF_MAIN = preference5;
        Preference[] preferenceArr = {preference, preference2, preference3, preference4, preference5};
        $VALUES = preferenceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preferenceArr);
    }

    public static Preference valueOf(String str) {
        return (Preference) Enum.valueOf(Preference.class, str);
    }

    public Preference(String str, int i) {
    }
}
