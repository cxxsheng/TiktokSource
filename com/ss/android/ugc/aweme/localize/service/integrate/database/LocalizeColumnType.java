package com.ss.android.ugc.aweme.localize.service.integrate.database;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class LocalizeColumnType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LocalizeColumnType[] $VALUES;
    public static final LocalizeColumnType Blob;
    public static final LocalizeColumnType Float;
    public static final LocalizeColumnType Integer;
    public static final LocalizeColumnType Null;
    public static final LocalizeColumnType Text;

    public static EnumEntries<LocalizeColumnType> getEntries() {
        return $ENTRIES;
    }

    public static LocalizeColumnType[] values() {
        return (LocalizeColumnType[]) $VALUES.clone();
    }

    static {
        LocalizeColumnType localizeColumnType = new LocalizeColumnType("Null", 0);
        Null = localizeColumnType;
        LocalizeColumnType localizeColumnType2 = new LocalizeColumnType("Integer", 1);
        Integer = localizeColumnType2;
        LocalizeColumnType localizeColumnType3 = new LocalizeColumnType("Float", 2);
        Float = localizeColumnType3;
        LocalizeColumnType localizeColumnType4 = new LocalizeColumnType("Text", 3);
        Text = localizeColumnType4;
        LocalizeColumnType localizeColumnType5 = new LocalizeColumnType("Blob", 4);
        Blob = localizeColumnType5;
        LocalizeColumnType[] localizeColumnTypeArr = {localizeColumnType, localizeColumnType2, localizeColumnType3, localizeColumnType4, localizeColumnType5};
        $VALUES = localizeColumnTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(localizeColumnTypeArr);
    }

    public static LocalizeColumnType valueOf(String str) {
        return (LocalizeColumnType) Enum.valueOf(LocalizeColumnType.class, str);
    }

    public LocalizeColumnType(String str, int i) {
    }
}
