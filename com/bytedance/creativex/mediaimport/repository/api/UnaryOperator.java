package com.bytedance.creativex.mediaimport.repository.api;

import X.InterfaceC568170MAa;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class UnaryOperator implements InterfaceC568170MAa {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UnaryOperator[] $VALUES;
    public static final UnaryOperator EQUAL;
    public static final UnaryOperator GOE;
    public static final UnaryOperator GREATER;
    public static final UnaryOperator LESS;
    public static final UnaryOperator LIKE;
    public static final UnaryOperator LOE;
    public final String option;

    public static EnumEntries<UnaryOperator> getEntries() {
        return $ENTRIES;
    }

    public String getOption() {
        return this.option;
    }

    public static UnaryOperator[] values() {
        return (UnaryOperator[]) $VALUES.clone();
    }

    static {
        UnaryOperator unaryOperator = new UnaryOperator("EQUAL", 0, "=");
        EQUAL = unaryOperator;
        UnaryOperator unaryOperator2 = new UnaryOperator("GREATER", 1, ">");
        GREATER = unaryOperator2;
        UnaryOperator unaryOperator3 = new UnaryOperator("LESS", 2, "<");
        LESS = unaryOperator3;
        UnaryOperator unaryOperator4 = new UnaryOperator("GOE", 3, ">=");
        GOE = unaryOperator4;
        UnaryOperator unaryOperator5 = new UnaryOperator("LOE", 4, "<=");
        LOE = unaryOperator5;
        UnaryOperator unaryOperator6 = new UnaryOperator("LIKE", 5, "LIKE");
        LIKE = unaryOperator6;
        UnaryOperator[] unaryOperatorArr = {unaryOperator, unaryOperator2, unaryOperator3, unaryOperator4, unaryOperator5, unaryOperator6};
        $VALUES = unaryOperatorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(unaryOperatorArr);
    }

    public static UnaryOperator valueOf(String str) {
        return (UnaryOperator) Enum.valueOf(UnaryOperator.class, str);
    }

    public UnaryOperator(String str, int i, String str2) {
        this.option = str2;
    }
}
