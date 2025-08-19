package com.ss.android.ugc.aweme.feed.activities;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class PreviewActivitiesConfigType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewActivitiesConfigType[] $VALUES;
    public static final PreviewActivitiesConfigType COMMENT;
    public static final PreviewActivitiesConfigType FANS_RED_PACKET;
    public static final PreviewActivitiesConfigType LUCKY_BAG;
    public static final PreviewActivitiesConfigType PK;
    public static final PreviewActivitiesConfigType POKE;
    public static final PreviewActivitiesConfigType RED_PACKET;

    public static EnumEntries<PreviewActivitiesConfigType> getEntries() {
        return $ENTRIES;
    }

    public static PreviewActivitiesConfigType[] values() {
        return (PreviewActivitiesConfigType[]) $VALUES.clone();
    }

    static {
        PreviewActivitiesConfigType previewActivitiesConfigType = new PreviewActivitiesConfigType("LUCKY_BAG", 0);
        LUCKY_BAG = previewActivitiesConfigType;
        PreviewActivitiesConfigType previewActivitiesConfigType2 = new PreviewActivitiesConfigType("RED_PACKET", 1);
        RED_PACKET = previewActivitiesConfigType2;
        PreviewActivitiesConfigType previewActivitiesConfigType3 = new PreviewActivitiesConfigType("COMMENT", 2);
        COMMENT = previewActivitiesConfigType3;
        PreviewActivitiesConfigType previewActivitiesConfigType4 = new PreviewActivitiesConfigType("PK", 3);
        PK = previewActivitiesConfigType4;
        PreviewActivitiesConfigType previewActivitiesConfigType5 = new PreviewActivitiesConfigType("FANS_RED_PACKET", 4);
        FANS_RED_PACKET = previewActivitiesConfigType5;
        PreviewActivitiesConfigType previewActivitiesConfigType6 = new PreviewActivitiesConfigType("POKE", 5);
        POKE = previewActivitiesConfigType6;
        PreviewActivitiesConfigType[] previewActivitiesConfigTypeArr = {previewActivitiesConfigType, previewActivitiesConfigType2, previewActivitiesConfigType3, previewActivitiesConfigType4, previewActivitiesConfigType5, previewActivitiesConfigType6};
        $VALUES = previewActivitiesConfigTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewActivitiesConfigTypeArr);
    }

    public static PreviewActivitiesConfigType valueOf(String str) {
        return (PreviewActivitiesConfigType) Enum.valueOf(PreviewActivitiesConfigType.class, str);
    }

    public PreviewActivitiesConfigType(String str, int i) {
    }
}
