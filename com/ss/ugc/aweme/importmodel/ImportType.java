package com.ss.ugc.aweme.importmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class ImportType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImportType[] $VALUES;
    public static final ImportType TYPE_IMAGE;
    public static final ImportType TYPE_VIDEO;
    public final int value;

    public static EnumEntries<ImportType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ImportType[] values() {
        return (ImportType[]) $VALUES.clone();
    }

    static {
        ImportType importType = new ImportType("TYPE_VIDEO", 0, 0);
        TYPE_VIDEO = importType;
        ImportType importType2 = new ImportType("TYPE_IMAGE", 1, 1);
        TYPE_IMAGE = importType2;
        ImportType[] importTypeArr = {importType, importType2};
        $VALUES = importTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(importTypeArr);
    }

    public static ImportType valueOf(String str) {
        return (ImportType) Enum.valueOf(ImportType.class, str);
    }

    public ImportType(String str, int i, int i2) {
        this.value = i2;
    }
}
