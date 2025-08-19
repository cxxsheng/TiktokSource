package com.ss.android.ugc.aweme.pad_impl.channel.child.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GridVajraInteractType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GridVajraInteractType[] $VALUES;
    public static final GridVajraInteractType HORIZONTAL_SCROLL;
    public static final GridVajraInteractType NESTED_GRID;

    public static EnumEntries<GridVajraInteractType> getEntries() {
        return $ENTRIES;
    }

    public static GridVajraInteractType[] values() {
        return (GridVajraInteractType[]) $VALUES.clone();
    }

    static {
        GridVajraInteractType gridVajraInteractType = new GridVajraInteractType("HORIZONTAL_SCROLL", 0);
        HORIZONTAL_SCROLL = gridVajraInteractType;
        GridVajraInteractType gridVajraInteractType2 = new GridVajraInteractType("NESTED_GRID", 1);
        NESTED_GRID = gridVajraInteractType2;
        GridVajraInteractType[] gridVajraInteractTypeArr = {gridVajraInteractType, gridVajraInteractType2};
        $VALUES = gridVajraInteractTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gridVajraInteractTypeArr);
    }

    public static GridVajraInteractType valueOf(String str) {
        return (GridVajraInteractType) Enum.valueOf(GridVajraInteractType.class, str);
    }

    public GridVajraInteractType(String str, int i) {
    }
}
