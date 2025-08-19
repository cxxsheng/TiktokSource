package com.ss.android.ugc.aweme.feed.alien_card.template.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AlienCardInsertType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlienCardInsertType[] $VALUES;
    public static final AlienCardInsertType FEED;
    public static final AlienCardInsertType FETCH_AND_INSERT;
    public static final AlienCardInsertType LOCAL_INSERT;
    public final String value;

    public static EnumEntries<AlienCardInsertType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AlienCardInsertType[] values() {
        return (AlienCardInsertType[]) $VALUES.clone();
    }

    static {
        AlienCardInsertType alienCardInsertType = new AlienCardInsertType("FEED", 0, "feed");
        FEED = alienCardInsertType;
        AlienCardInsertType alienCardInsertType2 = new AlienCardInsertType("FETCH_AND_INSERT", 1, "fetch_and_insert");
        FETCH_AND_INSERT = alienCardInsertType2;
        AlienCardInsertType alienCardInsertType3 = new AlienCardInsertType("LOCAL_INSERT", 2, "local_insert");
        LOCAL_INSERT = alienCardInsertType3;
        AlienCardInsertType[] alienCardInsertTypeArr = {alienCardInsertType, alienCardInsertType2, alienCardInsertType3};
        $VALUES = alienCardInsertTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(alienCardInsertTypeArr);
    }

    public static AlienCardInsertType valueOf(String str) {
        return (AlienCardInsertType) Enum.valueOf(AlienCardInsertType.class, str);
    }

    public AlienCardInsertType(String str, int i, String str2) {
        this.value = str2;
    }
}
