package com.ss.android.ugc.aweme.experiment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class ThinMemoryOptType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ThinMemoryOptType[] $VALUES;
    public static final ThinMemoryOptType Activity;
    public static final ThinMemoryOptType AsyncInflater;
    public static final ThinMemoryOptType CustomLifecycle;
    public static final ThinMemoryOptType Data;
    public static final ThinMemoryOptType Enable;
    public static final ThinMemoryOptType Fragment;
    public static final ThinMemoryOptType Lifecycle;
    public static final ThinMemoryOptType ScrollState;
    public static final ThinMemoryOptType View;
    public static final ThinMemoryOptType ViewModel;
    public static final ThinMemoryOptType ViewTree;
    public final int value;

    public static EnumEntries<ThinMemoryOptType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ThinMemoryOptType[] values() {
        return (ThinMemoryOptType[]) $VALUES.clone();
    }

    static {
        ThinMemoryOptType thinMemoryOptType = new ThinMemoryOptType("Enable", 0, 1);
        Enable = thinMemoryOptType;
        ThinMemoryOptType thinMemoryOptType2 = new ThinMemoryOptType("Activity", 1, 2);
        Activity = thinMemoryOptType2;
        ThinMemoryOptType thinMemoryOptType3 = new ThinMemoryOptType("Fragment", 2, 4);
        Fragment = thinMemoryOptType3;
        ThinMemoryOptType thinMemoryOptType4 = new ThinMemoryOptType("View", 3, 8);
        View = thinMemoryOptType4;
        ThinMemoryOptType thinMemoryOptType5 = new ThinMemoryOptType("Lifecycle", 4, 16);
        Lifecycle = thinMemoryOptType5;
        ThinMemoryOptType thinMemoryOptType6 = new ThinMemoryOptType("ViewModel", 5, 32);
        ViewModel = thinMemoryOptType6;
        ThinMemoryOptType thinMemoryOptType7 = new ThinMemoryOptType("CustomLifecycle", 6, 64);
        CustomLifecycle = thinMemoryOptType7;
        ThinMemoryOptType thinMemoryOptType8 = new ThinMemoryOptType("ViewTree", 7, 128);
        ViewTree = thinMemoryOptType8;
        ThinMemoryOptType thinMemoryOptType9 = new ThinMemoryOptType("AsyncInflater", 8, 256);
        AsyncInflater = thinMemoryOptType9;
        ThinMemoryOptType thinMemoryOptType10 = new ThinMemoryOptType("ScrollState", 9, 512);
        ScrollState = thinMemoryOptType10;
        ThinMemoryOptType thinMemoryOptType11 = new ThinMemoryOptType("Data", 10, 1024);
        Data = thinMemoryOptType11;
        ThinMemoryOptType[] thinMemoryOptTypeArr = {thinMemoryOptType, thinMemoryOptType2, thinMemoryOptType3, thinMemoryOptType4, thinMemoryOptType5, thinMemoryOptType6, thinMemoryOptType7, thinMemoryOptType8, thinMemoryOptType9, thinMemoryOptType10, thinMemoryOptType11};
        $VALUES = thinMemoryOptTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(thinMemoryOptTypeArr);
    }

    public static ThinMemoryOptType valueOf(String str) {
        return (ThinMemoryOptType) Enum.valueOf(ThinMemoryOptType.class, str);
    }

    public ThinMemoryOptType(String str, int i, int i2) {
        this.value = i2;
    }
}
