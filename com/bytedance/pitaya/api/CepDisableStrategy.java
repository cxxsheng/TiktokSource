package com.bytedance.pitaya.api;

import X.C596690NLs;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class CepDisableStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CepDisableStrategy[] $VALUES;
    public static final CepDisableStrategy CLEAN;
    public static final C596690NLs Companion;
    public static final CepDisableStrategy PREVENT_INPUT;
    public static final CepDisableStrategy STOP;
    public final int code;

    public static EnumEntries<CepDisableStrategy> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static CepDisableStrategy[] values() {
        return (CepDisableStrategy[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0NLs] */
    static {
        CepDisableStrategy cepDisableStrategy = new CepDisableStrategy("PREVENT_INPUT", 0, 0);
        PREVENT_INPUT = cepDisableStrategy;
        CepDisableStrategy cepDisableStrategy2 = new CepDisableStrategy("STOP", 1, 1);
        STOP = cepDisableStrategy2;
        CepDisableStrategy cepDisableStrategy3 = new CepDisableStrategy("CLEAN", 2, 2);
        CLEAN = cepDisableStrategy3;
        CepDisableStrategy[] cepDisableStrategyArr = {cepDisableStrategy, cepDisableStrategy2, cepDisableStrategy3};
        $VALUES = cepDisableStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cepDisableStrategyArr);
        Companion = new Object() { // from class: X.0NLs
        };
    }

    public static CepDisableStrategy valueOf(String str) {
        return (CepDisableStrategy) Enum.valueOf(CepDisableStrategy.class, str);
    }

    public CepDisableStrategy(String str, int i, int i2) {
        this.code = i2;
    }
}
