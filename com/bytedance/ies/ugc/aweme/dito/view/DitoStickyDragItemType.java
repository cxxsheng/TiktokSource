package com.bytedance.ies.ugc.aweme.dito.view;

import X.C1913160zmB;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class DitoStickyDragItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DitoStickyDragItemType[] $VALUES;
    public static final C1913160zmB Companion;
    public static final DitoStickyDragItemType DitoStickyDragItemTypeAll;
    public static final DitoStickyDragItemType DitoStickyDragItemTypeEnd;
    public static final DitoStickyDragItemType DitoStickyDragItemTypeIllegal;
    public static final DitoStickyDragItemType DitoStickyDragItemTypeStart;
    public final int code;

    public static EnumEntries<DitoStickyDragItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static DitoStickyDragItemType[] values() {
        return (DitoStickyDragItemType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0zmB] */
    static {
        DitoStickyDragItemType ditoStickyDragItemType = new DitoStickyDragItemType("DitoStickyDragItemTypeIllegal", 0, -1);
        DitoStickyDragItemTypeIllegal = ditoStickyDragItemType;
        DitoStickyDragItemType ditoStickyDragItemType2 = new DitoStickyDragItemType("DitoStickyDragItemTypeAll", 1, 0);
        DitoStickyDragItemTypeAll = ditoStickyDragItemType2;
        DitoStickyDragItemType ditoStickyDragItemType3 = new DitoStickyDragItemType("DitoStickyDragItemTypeStart", 2, 1);
        DitoStickyDragItemTypeStart = ditoStickyDragItemType3;
        DitoStickyDragItemType ditoStickyDragItemType4 = new DitoStickyDragItemType("DitoStickyDragItemTypeEnd", 3, 2);
        DitoStickyDragItemTypeEnd = ditoStickyDragItemType4;
        DitoStickyDragItemType[] ditoStickyDragItemTypeArr = {ditoStickyDragItemType, ditoStickyDragItemType2, ditoStickyDragItemType3, ditoStickyDragItemType4};
        $VALUES = ditoStickyDragItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ditoStickyDragItemTypeArr);
        Companion = new Object() { // from class: X.0zmB
        };
    }

    public static DitoStickyDragItemType valueOf(String str) {
        return (DitoStickyDragItemType) Enum.valueOf(DitoStickyDragItemType.class, str);
    }

    public DitoStickyDragItemType(String str, int i, int i2) {
        this.code = i2;
    }
}
