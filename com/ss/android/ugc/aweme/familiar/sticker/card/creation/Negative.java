package com.ss.android.ugc.aweme.familiar.sticker.card.creation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Negative {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Negative[] $VALUES;
    public static final Negative AGGRESSIVE;
    public static final Negative PASSIVE;

    public static EnumEntries<Negative> getEntries() {
        return $ENTRIES;
    }

    public static Negative[] values() {
        return (Negative[]) $VALUES.clone();
    }

    static {
        Negative negative = new Negative("AGGRESSIVE", 0);
        AGGRESSIVE = negative;
        Negative negative2 = new Negative("PASSIVE", 1);
        PASSIVE = negative2;
        Negative[] negativeArr = {negative, negative2};
        $VALUES = negativeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(negativeArr);
    }

    public static Negative valueOf(String str) {
        return (Negative) Enum.valueOf(Negative.class, str);
    }

    public Negative(String str, int i) {
    }
}
