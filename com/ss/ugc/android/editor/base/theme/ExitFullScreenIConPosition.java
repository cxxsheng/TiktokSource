package com.ss.ugc.android.editor.base.theme;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class ExitFullScreenIConPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExitFullScreenIConPosition[] $VALUES;
    public static final ExitFullScreenIConPosition Left;
    public static final ExitFullScreenIConPosition None;
    public static final ExitFullScreenIConPosition Right;

    public static EnumEntries<ExitFullScreenIConPosition> getEntries() {
        return $ENTRIES;
    }

    public static ExitFullScreenIConPosition[] values() {
        return (ExitFullScreenIConPosition[]) $VALUES.clone();
    }

    static {
        ExitFullScreenIConPosition exitFullScreenIConPosition = new ExitFullScreenIConPosition("Left", 0);
        Left = exitFullScreenIConPosition;
        ExitFullScreenIConPosition exitFullScreenIConPosition2 = new ExitFullScreenIConPosition("Right", 1);
        Right = exitFullScreenIConPosition2;
        ExitFullScreenIConPosition exitFullScreenIConPosition3 = new ExitFullScreenIConPosition("None", 2);
        None = exitFullScreenIConPosition3;
        ExitFullScreenIConPosition[] exitFullScreenIConPositionArr = {exitFullScreenIConPosition, exitFullScreenIConPosition2, exitFullScreenIConPosition3};
        $VALUES = exitFullScreenIConPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exitFullScreenIConPositionArr);
    }

    public static ExitFullScreenIConPosition valueOf(String str) {
        return (ExitFullScreenIConPosition) Enum.valueOf(ExitFullScreenIConPosition.class, str);
    }

    public ExitFullScreenIConPosition(String str, int i) {
    }
}
