package com.ss.android.ugc.aweme.feed.danmaku.blocking;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class ShieldPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShieldPosition[] $VALUES;
    public static final ShieldPosition BOTTOM;
    public static final ShieldPosition MIDDLE;
    public static final ShieldPosition SOLO;
    public static final ShieldPosition TOP;

    public static EnumEntries<ShieldPosition> getEntries() {
        return $ENTRIES;
    }

    public static ShieldPosition[] values() {
        return (ShieldPosition[]) $VALUES.clone();
    }

    static {
        ShieldPosition shieldPosition = new ShieldPosition("TOP", 0);
        TOP = shieldPosition;
        ShieldPosition shieldPosition2 = new ShieldPosition("MIDDLE", 1);
        MIDDLE = shieldPosition2;
        ShieldPosition shieldPosition3 = new ShieldPosition("BOTTOM", 2);
        BOTTOM = shieldPosition3;
        ShieldPosition shieldPosition4 = new ShieldPosition("SOLO", 3);
        SOLO = shieldPosition4;
        ShieldPosition[] shieldPositionArr = {shieldPosition, shieldPosition2, shieldPosition3, shieldPosition4};
        $VALUES = shieldPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shieldPositionArr);
    }

    public static ShieldPosition valueOf(String str) {
        return (ShieldPosition) Enum.valueOf(ShieldPosition.class, str);
    }

    public ShieldPosition(String str, int i) {
    }
}
