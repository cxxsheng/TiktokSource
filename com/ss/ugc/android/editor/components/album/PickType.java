package com.ss.ugc.android.editor.components.album;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PickType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PickType[] $VALUES;
    public static final PickType ADD;
    public static final PickType REPLACE;
    public static final PickType SELECT;
    public final String type;

    public static EnumEntries<PickType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static PickType[] values() {
        return (PickType[]) $VALUES.clone();
    }

    static {
        PickType pickType = new PickType("SELECT", 0, "select");
        SELECT = pickType;
        PickType pickType2 = new PickType("ADD", 1, "add");
        ADD = pickType2;
        PickType pickType3 = new PickType("REPLACE", 2, "replace");
        REPLACE = pickType3;
        PickType[] pickTypeArr = {pickType, pickType2, pickType3};
        $VALUES = pickTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pickTypeArr);
    }

    public static PickType valueOf(String str) {
        return (PickType) Enum.valueOf(PickType.class, str);
    }

    public PickType(String str, int i, String str2) {
        this.type = str2;
    }
}
