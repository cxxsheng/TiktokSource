package com.ss.android.ugc.aweme.feed.alien_card.template.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AlienCardControlType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlienCardControlType[] $VALUES;
    public static final AlienCardControlType FREQUENCY_CONTROL_AFTER_INSERT;
    public static final AlienCardControlType FREQUENCY_CONTROL_BEFORE_INSERT;
    public static final AlienCardControlType POWER_DEGRADE;
    public static final AlienCardControlType RECOMMEND_NOT_SHOW;
    public static final AlienCardControlType REVERSE;
    public final String value;

    public static EnumEntries<AlienCardControlType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AlienCardControlType[] values() {
        return (AlienCardControlType[]) $VALUES.clone();
    }

    static {
        AlienCardControlType alienCardControlType = new AlienCardControlType("REVERSE", 0, "reverse");
        REVERSE = alienCardControlType;
        AlienCardControlType alienCardControlType2 = new AlienCardControlType("FREQUENCY_CONTROL_BEFORE_INSERT", 1, "frequency_control_before_insert");
        FREQUENCY_CONTROL_BEFORE_INSERT = alienCardControlType2;
        AlienCardControlType alienCardControlType3 = new AlienCardControlType("FREQUENCY_CONTROL_AFTER_INSERT", 2, "frequency_control_after_insert");
        FREQUENCY_CONTROL_AFTER_INSERT = alienCardControlType3;
        AlienCardControlType alienCardControlType4 = new AlienCardControlType("RECOMMEND_NOT_SHOW", 3, "recommend_not_show");
        RECOMMEND_NOT_SHOW = alienCardControlType4;
        AlienCardControlType alienCardControlType5 = new AlienCardControlType("POWER_DEGRADE", 4, "power_degrade");
        POWER_DEGRADE = alienCardControlType5;
        AlienCardControlType[] alienCardControlTypeArr = {alienCardControlType, alienCardControlType2, alienCardControlType3, alienCardControlType4, alienCardControlType5};
        $VALUES = alienCardControlTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(alienCardControlTypeArr);
    }

    public static AlienCardControlType valueOf(String str) {
        return (AlienCardControlType) Enum.valueOf(AlienCardControlType.class, str);
    }

    public AlienCardControlType(String str, int i, String str2) {
        this.value = str2;
    }
}
