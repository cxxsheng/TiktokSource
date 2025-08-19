package com.ss.android.ugc.aweme.shortvideo.sticker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FlashMobCreateBy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FlashMobCreateBy[] $VALUES;
    public static final FlashMobCreateBy FOLLOW;
    public static final FlashMobCreateBy MANUAL;
    public static final FlashMobCreateBy UNKNOWN;

    public static EnumEntries<FlashMobCreateBy> getEntries() {
        return $ENTRIES;
    }

    public static FlashMobCreateBy[] values() {
        return (FlashMobCreateBy[]) $VALUES.clone();
    }

    static {
        FlashMobCreateBy flashMobCreateBy = new FlashMobCreateBy("UNKNOWN", 0);
        UNKNOWN = flashMobCreateBy;
        FlashMobCreateBy flashMobCreateBy2 = new FlashMobCreateBy("FOLLOW", 1);
        FOLLOW = flashMobCreateBy2;
        FlashMobCreateBy flashMobCreateBy3 = new FlashMobCreateBy("MANUAL", 2);
        MANUAL = flashMobCreateBy3;
        FlashMobCreateBy[] flashMobCreateByArr = {flashMobCreateBy, flashMobCreateBy2, flashMobCreateBy3};
        $VALUES = flashMobCreateByArr;
        $ENTRIES = EnumEntriesKt.enumEntries(flashMobCreateByArr);
    }

    public static FlashMobCreateBy valueOf(String str) {
        return (FlashMobCreateBy) Enum.valueOf(FlashMobCreateBy.class, str);
    }

    public FlashMobCreateBy(String str, int i) {
    }
}
