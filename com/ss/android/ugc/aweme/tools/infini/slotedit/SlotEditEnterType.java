package com.ss.android.ugc.aweme.tools.infini.slotedit;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SlotEditEnterType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SlotEditEnterType[] $VALUES;
    public static final SlotEditEnterType MEMORIES_THEME_VIDEO;

    public static EnumEntries<SlotEditEnterType> getEntries() {
        return $ENTRIES;
    }

    public static SlotEditEnterType[] values() {
        return (SlotEditEnterType[]) $VALUES.clone();
    }

    static {
        SlotEditEnterType slotEditEnterType = new SlotEditEnterType();
        MEMORIES_THEME_VIDEO = slotEditEnterType;
        SlotEditEnterType[] slotEditEnterTypeArr = {slotEditEnterType};
        $VALUES = slotEditEnterTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(slotEditEnterTypeArr);
    }

    public static SlotEditEnterType valueOf(String str) {
        return (SlotEditEnterType) Enum.valueOf(SlotEditEnterType.class, str);
    }
}
