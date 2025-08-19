package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class FlashbackSubtype {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FlashbackSubtype[] $VALUES;
    public static final Companion Companion;
    public final int subtype;
    public static final FlashbackSubtype ACTIVITY = new FlashbackSubtype("ACTIVITY", 0, 1);
    public static final FlashbackSubtype PROMOTE = new FlashbackSubtype("PROMOTE", 1, 2);
    public static final FlashbackSubtype FLASHBACK = new FlashbackSubtype("FLASHBACK", 2, 3);
    public static final FlashbackSubtype LOCAL = new FlashbackSubtype("LOCAL", 3, 4);
    public static final FlashbackSubtype MONTH_RECALL = new FlashbackSubtype("MONTH_RECALL", 4, 5);
    public static final FlashbackSubtype RANDOM_DAY = new FlashbackSubtype("RANDOM_DAY", 5, 6);
    public static final FlashbackSubtype SPECIFIC_MEMORY = new FlashbackSubtype("SPECIFIC_MEMORY", 6, 7);

    public static final /* synthetic */ FlashbackSubtype[] $values() {
        return new FlashbackSubtype[]{ACTIVITY, PROMOTE, FLASHBACK, LOCAL, MONTH_RECALL, RANDOM_DAY, SPECIFIC_MEMORY};
    }

    public static EnumEntries<FlashbackSubtype> getEntries() {
        return $ENTRIES;
    }

    public final int getSubtype() {
        return this.subtype;
    }

    public static FlashbackSubtype[] values() {
        return (FlashbackSubtype[]) $VALUES.clone();
    }

    static {
        FlashbackSubtype[] flashbackSubtypeArr$values = $values();
        $VALUES = flashbackSubtypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(flashbackSubtypeArr$values);
        Companion = new Companion();
    }

    public static FlashbackSubtype valueOf(String str) {
        return (FlashbackSubtype) Enum.valueOf(FlashbackSubtype.class, str);
    }

    public static final class Companion {
        public final FlashbackSubtype fromInt(Integer num) {
            for (FlashbackSubtype flashbackSubtype : FlashbackSubtype.values()) {
                int subtype = flashbackSubtype.getSubtype();
                if (num != null && subtype == num.intValue()) {
                    return flashbackSubtype;
                }
            }
            return null;
        }
    }

    public FlashbackSubtype(String str, int i, int i2) {
        this.subtype = i2;
    }
}
