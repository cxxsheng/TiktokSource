package com.ss.android.ugc.aweme.tools.draftui.draftbox.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class CoverLoadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoverLoadType[] $VALUES;
    public static final CoverLoadType BACKUP;
    public static final CoverLoadType FILE;
    public static final CoverLoadType NONE;
    public static final CoverLoadType VE_RENDER;
    public final int type;

    public static EnumEntries<CoverLoadType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static CoverLoadType[] values() {
        return (CoverLoadType[]) $VALUES.clone();
    }

    static {
        CoverLoadType coverLoadType = new CoverLoadType("VE_RENDER", 0, 0);
        VE_RENDER = coverLoadType;
        CoverLoadType coverLoadType2 = new CoverLoadType("FILE", 1, 1);
        FILE = coverLoadType2;
        CoverLoadType coverLoadType3 = new CoverLoadType("BACKUP", 2, 2);
        BACKUP = coverLoadType3;
        CoverLoadType coverLoadType4 = new CoverLoadType("NONE", 3, 3);
        NONE = coverLoadType4;
        CoverLoadType[] coverLoadTypeArr = {coverLoadType, coverLoadType2, coverLoadType3, coverLoadType4};
        $VALUES = coverLoadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coverLoadTypeArr);
    }

    public static CoverLoadType valueOf(String str) {
        return (CoverLoadType) Enum.valueOf(CoverLoadType.class, str);
    }

    public CoverLoadType(String str, int i, int i2) {
        this.type = i2;
    }
}
