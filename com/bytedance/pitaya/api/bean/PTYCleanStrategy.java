package com.bytedance.pitaya.api.bean;

import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class PTYCleanStrategy implements ReflectionCall {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PTYCleanStrategy[] $VALUES;
    public final int code;
    public static final PTYCleanStrategy Normal = new PTYCleanStrategy("Normal", 0, 0);
    public static final PTYCleanStrategy Moderate = new PTYCleanStrategy("Moderate", 1, 1);
    public static final PTYCleanStrategy Low = new PTYCleanStrategy("Low", 2, 2);
    public static final PTYCleanStrategy Critical = new PTYCleanStrategy("Critical", 3, 3);

    public static final /* synthetic */ PTYCleanStrategy[] $values() {
        return new PTYCleanStrategy[]{Normal, Moderate, Low, Critical};
    }

    public static EnumEntries<PTYCleanStrategy> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static PTYCleanStrategy[] values() {
        return (PTYCleanStrategy[]) $VALUES.clone();
    }

    static {
        PTYCleanStrategy[] pTYCleanStrategyArr$values = $values();
        $VALUES = pTYCleanStrategyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pTYCleanStrategyArr$values);
    }

    public static PTYCleanStrategy valueOf(String str) {
        return (PTYCleanStrategy) Enum.valueOf(PTYCleanStrategy.class, str);
    }

    public PTYCleanStrategy(String str, int i, int i2) {
        this.code = i2;
    }
}
