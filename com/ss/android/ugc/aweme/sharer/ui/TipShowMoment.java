package com.ss.android.ugc.aweme.sharer.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class TipShowMoment {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TipShowMoment[] $VALUES;
    public final int value;
    public static final TipShowMoment ON_SHARE_START = new TipShowMoment("ON_SHARE_START", 0, 0);
    public static final TipShowMoment SHARE_SUCCESS_OR_FAIL_WITH_USER = new TipShowMoment("SHARE_SUCCESS_OR_FAIL_WITH_USER", 1, 1);
    public static final TipShowMoment SEND_AFTER = new TipShowMoment("SEND_AFTER", 2, 2);

    public static final /* synthetic */ TipShowMoment[] $values() {
        return new TipShowMoment[]{ON_SHARE_START, SHARE_SUCCESS_OR_FAIL_WITH_USER, SEND_AFTER};
    }

    public static EnumEntries<TipShowMoment> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TipShowMoment[] values() {
        return (TipShowMoment[]) $VALUES.clone();
    }

    static {
        TipShowMoment[] tipShowMomentArr$values = $values();
        $VALUES = tipShowMomentArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(tipShowMomentArr$values);
    }

    public static TipShowMoment valueOf(String str) {
        return (TipShowMoment) Enum.valueOf(TipShowMoment.class, str);
    }

    public TipShowMoment(String str, int i, int i2) {
        this.value = i2;
    }
}
