package com.ss.android.ugc.aweme.shortvideo.sticker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class FlashMobCreateFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FlashMobCreateFrom[] $VALUES;
    public static final FlashMobCreateFrom BINDING;
    public static final FlashMobCreateFrom INPUT;
    public static final FlashMobCreateFrom JOIN;
    public static final FlashMobCreateFrom SELECT;
    public static final FlashMobCreateFrom UNKNOWN;

    public static EnumEntries<FlashMobCreateFrom> getEntries() {
        return $ENTRIES;
    }

    public static FlashMobCreateFrom[] values() {
        return (FlashMobCreateFrom[]) $VALUES.clone();
    }

    static {
        FlashMobCreateFrom flashMobCreateFrom = new FlashMobCreateFrom("UNKNOWN", 0);
        UNKNOWN = flashMobCreateFrom;
        FlashMobCreateFrom flashMobCreateFrom2 = new FlashMobCreateFrom("INPUT", 1);
        INPUT = flashMobCreateFrom2;
        FlashMobCreateFrom flashMobCreateFrom3 = new FlashMobCreateFrom("JOIN", 2);
        JOIN = flashMobCreateFrom3;
        FlashMobCreateFrom flashMobCreateFrom4 = new FlashMobCreateFrom("BINDING", 3);
        BINDING = flashMobCreateFrom4;
        FlashMobCreateFrom flashMobCreateFrom5 = new FlashMobCreateFrom("SELECT", 4);
        SELECT = flashMobCreateFrom5;
        FlashMobCreateFrom[] flashMobCreateFromArr = {flashMobCreateFrom, flashMobCreateFrom2, flashMobCreateFrom3, flashMobCreateFrom4, flashMobCreateFrom5};
        $VALUES = flashMobCreateFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(flashMobCreateFromArr);
    }

    public static FlashMobCreateFrom valueOf(String str) {
        return (FlashMobCreateFrom) Enum.valueOf(FlashMobCreateFrom.class, str);
    }

    public FlashMobCreateFrom(String str, int i) {
    }
}
