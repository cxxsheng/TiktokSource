package com.ss.android.ugc.aweme.homepage.multitabs.ui.maintabconfig;

import X.C2208241BNz;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class DragType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DragType[] $VALUES;
    public static final C2208241BNz Companion;
    public static final DragType FIXED;
    public static final DragType FREE;
    public static final DragType LIMITED;
    public final int typeValue;

    public static EnumEntries<DragType> getEntries() {
        return $ENTRIES;
    }

    public final int getTypeValue() {
        return this.typeValue;
    }

    public static DragType[] values() {
        return (DragType[]) $VALUES.clone();
    }

    public final boolean enableDrag() {
        if (this.typeValue > FIXED.typeValue) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1BNz] */
    static {
        DragType dragType = new DragType("FIXED", 0, 0);
        FIXED = dragType;
        DragType dragType2 = new DragType("LIMITED", 1, 1);
        LIMITED = dragType2;
        DragType dragType3 = new DragType("FREE", 2, 2);
        FREE = dragType3;
        DragType[] dragTypeArr = {dragType, dragType2, dragType3};
        $VALUES = dragTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dragTypeArr);
        Companion = new Object() { // from class: X.1BNz
        };
    }

    public static DragType valueOf(String str) {
        return (DragType) Enum.valueOf(DragType.class, str);
    }

    public DragType(String str, int i, int i2) {
        this.typeValue = i2;
    }
}
