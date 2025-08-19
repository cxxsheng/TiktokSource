package com.ss.android.ugc.tools.sticker.boundingbox;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class BoundingBoxActionPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BoundingBoxActionPosition[] $VALUES;
    public static final BoundingBoxActionPosition BL;
    public static final BoundingBoxActionPosition BR;
    public static final BoundingBoxActionPosition CUSTOM;
    public static final BoundingBoxActionPosition TL;
    public static final BoundingBoxActionPosition TR;

    public static EnumEntries<BoundingBoxActionPosition> getEntries() {
        return $ENTRIES;
    }

    public static BoundingBoxActionPosition[] values() {
        return (BoundingBoxActionPosition[]) $VALUES.clone();
    }

    static {
        BoundingBoxActionPosition boundingBoxActionPosition = new BoundingBoxActionPosition("TL", 0);
        TL = boundingBoxActionPosition;
        BoundingBoxActionPosition boundingBoxActionPosition2 = new BoundingBoxActionPosition("TR", 1);
        TR = boundingBoxActionPosition2;
        BoundingBoxActionPosition boundingBoxActionPosition3 = new BoundingBoxActionPosition("BL", 2);
        BL = boundingBoxActionPosition3;
        BoundingBoxActionPosition boundingBoxActionPosition4 = new BoundingBoxActionPosition("BR", 3);
        BR = boundingBoxActionPosition4;
        BoundingBoxActionPosition boundingBoxActionPosition5 = new BoundingBoxActionPosition("CUSTOM", 4);
        CUSTOM = boundingBoxActionPosition5;
        BoundingBoxActionPosition[] boundingBoxActionPositionArr = {boundingBoxActionPosition, boundingBoxActionPosition2, boundingBoxActionPosition3, boundingBoxActionPosition4, boundingBoxActionPosition5};
        $VALUES = boundingBoxActionPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(boundingBoxActionPositionArr);
    }

    public static BoundingBoxActionPosition valueOf(String str) {
        return (BoundingBoxActionPosition) Enum.valueOf(BoundingBoxActionPosition.class, str);
    }

    public BoundingBoxActionPosition(String str, int i) {
    }
}
