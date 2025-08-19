package com.ss.android.ugc.aweme.playlet.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ForceInsertType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ForceInsertType[] $VALUES;
    public static final ForceInsertType InsertTypeGuide;
    public static final ForceInsertType InsertTypeQATest;
    public static final ForceInsertType InsertTypeReCreation;
    public final int value;

    public static EnumEntries<ForceInsertType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ForceInsertType[] values() {
        return (ForceInsertType[]) $VALUES.clone();
    }

    static {
        ForceInsertType forceInsertType = new ForceInsertType("InsertTypeQATest", 0, 0);
        InsertTypeQATest = forceInsertType;
        ForceInsertType forceInsertType2 = new ForceInsertType("InsertTypeGuide", 1, 1);
        InsertTypeGuide = forceInsertType2;
        ForceInsertType forceInsertType3 = new ForceInsertType("InsertTypeReCreation", 2, 2);
        InsertTypeReCreation = forceInsertType3;
        ForceInsertType[] forceInsertTypeArr = {forceInsertType, forceInsertType2, forceInsertType3};
        $VALUES = forceInsertTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(forceInsertTypeArr);
    }

    public static ForceInsertType valueOf(String str) {
        return (ForceInsertType) Enum.valueOf(ForceInsertType.class, str);
    }

    public ForceInsertType(String str, int i, int i2) {
        this.value = i2;
    }
}
