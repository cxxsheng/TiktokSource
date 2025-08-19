package com.ss.android.ugc.aweme.im.picker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LOCATION {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LOCATION[] $VALUES;
    public static final LOCATION DEFAULT;
    public static final LOCATION TOP;

    public static EnumEntries<LOCATION> getEntries() {
        return $ENTRIES;
    }

    public static LOCATION[] values() {
        return (LOCATION[]) $VALUES.clone();
    }

    static {
        LOCATION location = new LOCATION("DEFAULT", 0);
        DEFAULT = location;
        LOCATION location2 = new LOCATION("TOP", 1);
        TOP = location2;
        LOCATION[] locationArr = {location, location2};
        $VALUES = locationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(locationArr);
    }

    public static LOCATION valueOf(String str) {
        return (LOCATION) Enum.valueOf(LOCATION.class, str);
    }

    public LOCATION(String str, int i) {
    }
}
