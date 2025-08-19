package com.bytedance.android.livesdk.revenue.room;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class RevPadOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevPadOrientation[] $VALUES;
    public static final RevPadOrientation LANDSCAPE;
    public static final RevPadOrientation PORTRAIT;

    public static EnumEntries<RevPadOrientation> getEntries() {
        return $ENTRIES;
    }

    public static RevPadOrientation[] values() {
        return (RevPadOrientation[]) $VALUES.clone();
    }

    static {
        RevPadOrientation revPadOrientation = new RevPadOrientation("PORTRAIT", 0);
        PORTRAIT = revPadOrientation;
        RevPadOrientation revPadOrientation2 = new RevPadOrientation("LANDSCAPE", 1);
        LANDSCAPE = revPadOrientation2;
        RevPadOrientation[] revPadOrientationArr = {revPadOrientation, revPadOrientation2};
        $VALUES = revPadOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revPadOrientationArr);
    }

    public static RevPadOrientation valueOf(String str) {
        return (RevPadOrientation) Enum.valueOf(RevPadOrientation.class, str);
    }

    public RevPadOrientation(String str, int i) {
    }
}
