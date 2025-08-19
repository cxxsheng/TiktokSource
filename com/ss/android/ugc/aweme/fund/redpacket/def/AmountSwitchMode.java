package com.ss.android.ugc.aweme.fund.redpacket.def;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AmountSwitchMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AmountSwitchMode[] $VALUES;
    public static final AmountSwitchMode SWITCH_AMOUNT;
    public static final AmountSwitchMode SWITCH_AMOUNT_COVER;
    public final int value;

    public static EnumEntries<AmountSwitchMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AmountSwitchMode[] values() {
        return (AmountSwitchMode[]) $VALUES.clone();
    }

    static {
        AmountSwitchMode amountSwitchMode = new AmountSwitchMode("SWITCH_AMOUNT", 0, 0);
        SWITCH_AMOUNT = amountSwitchMode;
        AmountSwitchMode amountSwitchMode2 = new AmountSwitchMode("SWITCH_AMOUNT_COVER", 1, 1);
        SWITCH_AMOUNT_COVER = amountSwitchMode2;
        AmountSwitchMode[] amountSwitchModeArr = {amountSwitchMode, amountSwitchMode2};
        $VALUES = amountSwitchModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(amountSwitchModeArr);
    }

    public static AmountSwitchMode valueOf(String str) {
        return (AmountSwitchMode) Enum.valueOf(AmountSwitchMode.class, str);
    }

    public AmountSwitchMode(String str, int i, int i2) {
        this.value = i2;
    }
}
