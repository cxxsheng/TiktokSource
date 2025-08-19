package com.ss.android.ugc.aweme.shortvideo.preview;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ArrowLocation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ArrowLocation[] $VALUES;
    public static final ArrowLocation LEFT;
    public static final ArrowLocation MIDDLE;
    public static final ArrowLocation RIGHT;

    public static EnumEntries<ArrowLocation> getEntries() {
        return $ENTRIES;
    }

    public static ArrowLocation[] values() {
        return (ArrowLocation[]) $VALUES.clone();
    }

    static {
        ArrowLocation arrowLocation = new ArrowLocation("LEFT", 0);
        LEFT = arrowLocation;
        ArrowLocation arrowLocation2 = new ArrowLocation("MIDDLE", 1);
        MIDDLE = arrowLocation2;
        ArrowLocation arrowLocation3 = new ArrowLocation("RIGHT", 2);
        RIGHT = arrowLocation3;
        ArrowLocation[] arrowLocationArr = {arrowLocation, arrowLocation2, arrowLocation3};
        $VALUES = arrowLocationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(arrowLocationArr);
    }

    public static ArrowLocation valueOf(String str) {
        return (ArrowLocation) Enum.valueOf(ArrowLocation.class, str);
    }

    public ArrowLocation(String str, int i) {
    }
}
