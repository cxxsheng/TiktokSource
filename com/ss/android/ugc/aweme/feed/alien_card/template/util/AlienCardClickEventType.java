package com.ss.android.ugc.aweme.feed.alien_card.template.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class AlienCardClickEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlienCardClickEventType[] $VALUES;
    public static final AlienCardClickEventType COMMON_ENTER_BUTTON;
    public static final AlienCardClickEventType COMMON_ENTER_CARD;
    public static final AlienCardClickEventType COMMON_TITLE;
    public static final AlienCardClickEventType SUBSCRIBE;
    public static final AlienCardClickEventType UN_SUBSCRIBE;
    public final int value;

    public static EnumEntries<AlienCardClickEventType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AlienCardClickEventType[] values() {
        return (AlienCardClickEventType[]) $VALUES.clone();
    }

    static {
        AlienCardClickEventType alienCardClickEventType = new AlienCardClickEventType("SUBSCRIBE", 0, 1);
        SUBSCRIBE = alienCardClickEventType;
        AlienCardClickEventType alienCardClickEventType2 = new AlienCardClickEventType("UN_SUBSCRIBE", 1, 2);
        UN_SUBSCRIBE = alienCardClickEventType2;
        AlienCardClickEventType alienCardClickEventType3 = new AlienCardClickEventType("COMMON_ENTER_BUTTON", 2, 3);
        COMMON_ENTER_BUTTON = alienCardClickEventType3;
        AlienCardClickEventType alienCardClickEventType4 = new AlienCardClickEventType("COMMON_ENTER_CARD", 3, 4);
        COMMON_ENTER_CARD = alienCardClickEventType4;
        AlienCardClickEventType alienCardClickEventType5 = new AlienCardClickEventType("COMMON_TITLE", 4, 5);
        COMMON_TITLE = alienCardClickEventType5;
        AlienCardClickEventType[] alienCardClickEventTypeArr = {alienCardClickEventType, alienCardClickEventType2, alienCardClickEventType3, alienCardClickEventType4, alienCardClickEventType5};
        $VALUES = alienCardClickEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(alienCardClickEventTypeArr);
    }

    public static AlienCardClickEventType valueOf(String str) {
        return (AlienCardClickEventType) Enum.valueOf(AlienCardClickEventType.class, str);
    }

    public AlienCardClickEventType(String str, int i, int i2) {
        this.value = i2;
    }
}
