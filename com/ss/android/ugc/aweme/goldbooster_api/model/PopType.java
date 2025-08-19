package com.ss.android.ugc.aweme.goldbooster_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class PopType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PopType[] $VALUES;
    public static final PopType POP_TYPE_DYNAMIC;
    public static final PopType POP_TYPE_NATIVE;
    public static final PopType POP_TYPE_NO_DATA;
    public final int value;

    public static EnumEntries<PopType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PopType[] values() {
        return (PopType[]) $VALUES.clone();
    }

    static {
        PopType popType = new PopType("POP_TYPE_NO_DATA", 0, -1);
        POP_TYPE_NO_DATA = popType;
        PopType popType2 = new PopType("POP_TYPE_DYNAMIC", 1, 0);
        POP_TYPE_DYNAMIC = popType2;
        PopType popType3 = new PopType("POP_TYPE_NATIVE", 2, 1);
        POP_TYPE_NATIVE = popType3;
        PopType[] popTypeArr = {popType, popType2, popType3};
        $VALUES = popTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(popTypeArr);
    }

    public static PopType valueOf(String str) {
        return (PopType) Enum.valueOf(PopType.class, str);
    }

    public PopType(String str, int i, int i2) {
        this.value = i2;
    }
}
