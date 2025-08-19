package com.bytedance.creativex.mediaimport.repository.api;

import X.InterfaceC568170MAa;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class BinaryOperator implements InterfaceC568170MAa {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BinaryOperator[] $VALUES;
    public static final BinaryOperator BETWEEN;
    public final String option = "BETWEEN";

    public static EnumEntries<BinaryOperator> getEntries() {
        return $ENTRIES;
    }

    public String getOption() {
        return this.option;
    }

    public static BinaryOperator[] values() {
        return (BinaryOperator[]) $VALUES.clone();
    }

    static {
        BinaryOperator binaryOperator = new BinaryOperator();
        BETWEEN = binaryOperator;
        BinaryOperator[] binaryOperatorArr = {binaryOperator};
        $VALUES = binaryOperatorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(binaryOperatorArr);
    }

    public static BinaryOperator valueOf(String str) {
        return (BinaryOperator) Enum.valueOf(BinaryOperator.class, str);
    }
}
