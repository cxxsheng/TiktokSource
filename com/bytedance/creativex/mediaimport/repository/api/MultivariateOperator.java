package com.bytedance.creativex.mediaimport.repository.api;

import X.InterfaceC568170MAa;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class MultivariateOperator implements InterfaceC568170MAa {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultivariateOperator[] $VALUES;
    public static final MultivariateOperator IN;
    public final String option = "IN";

    public static EnumEntries<MultivariateOperator> getEntries() {
        return $ENTRIES;
    }

    public String getOption() {
        return this.option;
    }

    public static MultivariateOperator[] values() {
        return (MultivariateOperator[]) $VALUES.clone();
    }

    static {
        MultivariateOperator multivariateOperator = new MultivariateOperator();
        IN = multivariateOperator;
        MultivariateOperator[] multivariateOperatorArr = {multivariateOperator};
        $VALUES = multivariateOperatorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multivariateOperatorArr);
    }

    public static MultivariateOperator valueOf(String str) {
        return (MultivariateOperator) Enum.valueOf(MultivariateOperator.class, str);
    }
}
