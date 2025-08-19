package com.bytedance.dux.panel.pad;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class Location {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Location[] $VALUES;
    public static final Location BOTTOM;
    public static final Location CENTER;
    public static final Location CORNER;

    public static EnumEntries<Location> getEntries() {
        return $ENTRIES;
    }

    public static Location[] values() {
        return (Location[]) $VALUES.clone();
    }

    static {
        Location location = new Location("BOTTOM", 0);
        BOTTOM = location;
        Location location2 = new Location("CORNER", 1);
        CORNER = location2;
        Location location3 = new Location("CENTER", 2);
        CENTER = location3;
        Location[] locationArr = {location, location2, location3};
        $VALUES = locationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(locationArr);
    }

    public static Location valueOf(String str) {
        return (Location) Enum.valueOf(Location.class, str);
    }

    public Location(String str, int i) {
    }
}
