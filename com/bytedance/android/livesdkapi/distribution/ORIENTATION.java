package com.bytedance.android.livesdkapi.distribution;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class ORIENTATION {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ORIENTATION[] $VALUES;
    public static final ORIENTATION LANDSCAPE;
    public static final ORIENTATION PORTRAIT;

    public static EnumEntries<ORIENTATION> getEntries() {
        return $ENTRIES;
    }

    public static ORIENTATION[] values() {
        return (ORIENTATION[]) $VALUES.clone();
    }

    static {
        ORIENTATION orientation = new ORIENTATION("PORTRAIT", 0);
        PORTRAIT = orientation;
        ORIENTATION orientation2 = new ORIENTATION("LANDSCAPE", 1);
        LANDSCAPE = orientation2;
        ORIENTATION[] orientationArr = {orientation, orientation2};
        $VALUES = orientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(orientationArr);
    }

    public static ORIENTATION valueOf(String str) {
        return (ORIENTATION) Enum.valueOf(ORIENTATION.class, str);
    }

    public ORIENTATION(String str, int i) {
    }
}
