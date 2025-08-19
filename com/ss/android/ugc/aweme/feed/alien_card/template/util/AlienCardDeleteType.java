package com.ss.android.ugc.aweme.feed.alien_card.template.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AlienCardDeleteType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlienCardDeleteType[] $VALUES;
    public static final AlienCardDeleteType DELETE;
    public static final AlienCardDeleteType FREQUENCY_CONTROL_AFTER_INSERT;
    public final String value;

    public static EnumEntries<AlienCardDeleteType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AlienCardDeleteType[] values() {
        return (AlienCardDeleteType[]) $VALUES.clone();
    }

    static {
        AlienCardDeleteType alienCardDeleteType = new AlienCardDeleteType("DELETE", 0, "delete");
        DELETE = alienCardDeleteType;
        AlienCardDeleteType alienCardDeleteType2 = new AlienCardDeleteType("FREQUENCY_CONTROL_AFTER_INSERT", 1, "frequency_control_after_insert");
        FREQUENCY_CONTROL_AFTER_INSERT = alienCardDeleteType2;
        AlienCardDeleteType[] alienCardDeleteTypeArr = {alienCardDeleteType, alienCardDeleteType2};
        $VALUES = alienCardDeleteTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(alienCardDeleteTypeArr);
    }

    public static AlienCardDeleteType valueOf(String str) {
        return (AlienCardDeleteType) Enum.valueOf(AlienCardDeleteType.class, str);
    }

    public AlienCardDeleteType(String str, int i, String str2) {
        this.value = str2;
    }
}
