package com.ss.android.ugc.aweme.poi.experiment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InsertAwemeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InsertAwemeType[] $VALUES;
    public static final InsertAwemeType GOODS;
    public static final InsertAwemeType POI;
    public final int id;

    public static EnumEntries<InsertAwemeType> getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }

    public static InsertAwemeType[] values() {
        return (InsertAwemeType[]) $VALUES.clone();
    }

    static {
        InsertAwemeType insertAwemeType = new InsertAwemeType("GOODS", 0, 3);
        GOODS = insertAwemeType;
        InsertAwemeType insertAwemeType2 = new InsertAwemeType("POI", 1, 4);
        POI = insertAwemeType2;
        InsertAwemeType[] insertAwemeTypeArr = {insertAwemeType, insertAwemeType2};
        $VALUES = insertAwemeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(insertAwemeTypeArr);
    }

    public static InsertAwemeType valueOf(String str) {
        return (InsertAwemeType) Enum.valueOf(InsertAwemeType.class, str);
    }

    public InsertAwemeType(String str, int i, int i2) {
        this.id = i2;
    }
}
