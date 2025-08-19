package com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class BtnUnitType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BtnUnitType[] $VALUES;
    public static final BtnUnitType CUSTOM;
    public static final BtnUnitType LEFT_OF_DOUBLE;
    public static final BtnUnitType RIGHT_OF_DOUBLE;
    public static final BtnUnitType SINGLE;

    public static EnumEntries<BtnUnitType> getEntries() {
        return $ENTRIES;
    }

    public static BtnUnitType[] values() {
        return (BtnUnitType[]) $VALUES.clone();
    }

    static {
        BtnUnitType btnUnitType = new BtnUnitType("SINGLE", 0);
        SINGLE = btnUnitType;
        BtnUnitType btnUnitType2 = new BtnUnitType("LEFT_OF_DOUBLE", 1);
        LEFT_OF_DOUBLE = btnUnitType2;
        BtnUnitType btnUnitType3 = new BtnUnitType("RIGHT_OF_DOUBLE", 2);
        RIGHT_OF_DOUBLE = btnUnitType3;
        BtnUnitType btnUnitType4 = new BtnUnitType("CUSTOM", 3);
        CUSTOM = btnUnitType4;
        BtnUnitType[] btnUnitTypeArr = {btnUnitType, btnUnitType2, btnUnitType3, btnUnitType4};
        $VALUES = btnUnitTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(btnUnitTypeArr);
    }

    public static BtnUnitType valueOf(String str) {
        return (BtnUnitType) Enum.valueOf(BtnUnitType.class, str);
    }

    public BtnUnitType(String str, int i) {
    }
}
