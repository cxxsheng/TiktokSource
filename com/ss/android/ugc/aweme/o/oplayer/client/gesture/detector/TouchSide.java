package com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class TouchSide {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TouchSide[] $VALUES;
    public static final TouchSide DEFAULT;
    public static final TouchSide LEFT;
    public static final TouchSide RIGHT;

    public static EnumEntries<TouchSide> getEntries() {
        return $ENTRIES;
    }

    public static TouchSide[] values() {
        return (TouchSide[]) $VALUES.clone();
    }

    static {
        TouchSide touchSide = new TouchSide("LEFT", 0);
        LEFT = touchSide;
        TouchSide touchSide2 = new TouchSide("RIGHT", 1);
        RIGHT = touchSide2;
        TouchSide touchSide3 = new TouchSide("DEFAULT", 2);
        DEFAULT = touchSide3;
        TouchSide[] touchSideArr = {touchSide, touchSide2, touchSide3};
        $VALUES = touchSideArr;
        $ENTRIES = EnumEntriesKt.enumEntries(touchSideArr);
    }

    public static TouchSide valueOf(String str) {
        return (TouchSide) Enum.valueOf(TouchSide.class, str);
    }

    public TouchSide(String str, int i) {
    }
}
