package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class InsertType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InsertType[] $VALUES;
    public static final InsertType LOCAL;
    public static final InsertType SERVER;

    public static EnumEntries<InsertType> getEntries() {
        return $ENTRIES;
    }

    public static InsertType[] values() {
        return (InsertType[]) $VALUES.clone();
    }

    static {
        InsertType insertType = new InsertType("LOCAL", 0);
        LOCAL = insertType;
        InsertType insertType2 = new InsertType("SERVER", 1);
        SERVER = insertType2;
        InsertType[] insertTypeArr = {insertType, insertType2};
        $VALUES = insertTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(insertTypeArr);
    }

    public static InsertType valueOf(String str) {
        return (InsertType) Enum.valueOf(InsertType.class, str);
    }

    public InsertType(String str, int i) {
    }
}
