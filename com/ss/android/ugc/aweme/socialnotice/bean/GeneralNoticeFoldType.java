package com.ss.android.ugc.aweme.socialnotice.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class GeneralNoticeFoldType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GeneralNoticeFoldType[] $VALUES;
    public static final GeneralNoticeFoldType DISABLE;
    public static final GeneralNoticeFoldType ENABLE;
    public final int value;

    public static EnumEntries<GeneralNoticeFoldType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GeneralNoticeFoldType[] values() {
        return (GeneralNoticeFoldType[]) $VALUES.clone();
    }

    static {
        GeneralNoticeFoldType generalNoticeFoldType = new GeneralNoticeFoldType("DISABLE", 0, 0);
        DISABLE = generalNoticeFoldType;
        GeneralNoticeFoldType generalNoticeFoldType2 = new GeneralNoticeFoldType("ENABLE", 1, 1);
        ENABLE = generalNoticeFoldType2;
        GeneralNoticeFoldType[] generalNoticeFoldTypeArr = {generalNoticeFoldType, generalNoticeFoldType2};
        $VALUES = generalNoticeFoldTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(generalNoticeFoldTypeArr);
    }

    public static GeneralNoticeFoldType valueOf(String str) {
        return (GeneralNoticeFoldType) Enum.valueOf(GeneralNoticeFoldType.class, str);
    }

    public GeneralNoticeFoldType(String str, int i, int i2) {
        this.value = i2;
    }
}
