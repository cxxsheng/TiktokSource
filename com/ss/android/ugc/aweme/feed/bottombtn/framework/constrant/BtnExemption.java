package com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class BtnExemption {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BtnExemption[] $VALUES;
    public static final BtnExemption EXIT;
    public static final BtnExemption FREQUENT;
    public final int value;

    public static EnumEntries<BtnExemption> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static BtnExemption[] values() {
        return (BtnExemption[]) $VALUES.clone();
    }

    static {
        BtnExemption btnExemption = new BtnExemption("FREQUENT", 0, 1);
        FREQUENT = btnExemption;
        BtnExemption btnExemption2 = new BtnExemption("EXIT", 1, 2);
        EXIT = btnExemption2;
        BtnExemption[] btnExemptionArr = {btnExemption, btnExemption2};
        $VALUES = btnExemptionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(btnExemptionArr);
    }

    public static BtnExemption valueOf(String str) {
        return (BtnExemption) Enum.valueOf(BtnExemption.class, str);
    }

    public BtnExemption(String str, int i, int i2) {
        this.value = i2;
    }
}
