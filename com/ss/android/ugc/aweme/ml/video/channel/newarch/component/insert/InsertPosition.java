package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class InsertPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InsertPosition[] $VALUES;
    public static final InsertPosition SPECIFIC_POSITION;
    public static final InsertPosition VISIBLE_BOTTOM;
    public static final InsertPosition VISIBLE_CENTER;
    public static final InsertPosition VISIBLE_TOP;
    public final String desc;

    public static EnumEntries<InsertPosition> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static InsertPosition[] values() {
        return (InsertPosition[]) $VALUES.clone();
    }

    static {
        InsertPosition insertPosition = new InsertPosition("VISIBLE_CENTER", 0, "center_position_visible_area");
        VISIBLE_CENTER = insertPosition;
        InsertPosition insertPosition2 = new InsertPosition("VISIBLE_TOP", 1, "first_position_visible_area");
        VISIBLE_TOP = insertPosition2;
        InsertPosition insertPosition3 = new InsertPosition("VISIBLE_BOTTOM", 2, "bottom_position_visible_area");
        VISIBLE_BOTTOM = insertPosition3;
        InsertPosition insertPosition4 = new InsertPosition("SPECIFIC_POSITION", 3, "specific_position");
        SPECIFIC_POSITION = insertPosition4;
        InsertPosition[] insertPositionArr = {insertPosition, insertPosition2, insertPosition3, insertPosition4};
        $VALUES = insertPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(insertPositionArr);
    }

    public static InsertPosition valueOf(String str) {
        return (InsertPosition) Enum.valueOf(InsertPosition.class, str);
    }

    public InsertPosition(String str, int i, String str2) {
        this.desc = str2;
    }
}
