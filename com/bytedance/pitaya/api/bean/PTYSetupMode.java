package com.bytedance.pitaya.api.bean;

import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class PTYSetupMode implements ReflectionCall {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PTYSetupMode[] $VALUES;
    public final int code;
    public static final PTYSetupMode None = new PTYSetupMode("None", 0, 0);
    public static final PTYSetupMode Pre = new PTYSetupMode("Pre", 1, 1);
    public static final PTYSetupMode Lite = new PTYSetupMode("Lite", 2, 2);
    public static final PTYSetupMode Normal = new PTYSetupMode("Normal", 3, 3);

    public static final /* synthetic */ PTYSetupMode[] $values() {
        return new PTYSetupMode[]{None, Pre, Lite, Normal};
    }

    public static EnumEntries<PTYSetupMode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static PTYSetupMode[] values() {
        return (PTYSetupMode[]) $VALUES.clone();
    }

    static {
        PTYSetupMode[] pTYSetupModeArr$values = $values();
        $VALUES = pTYSetupModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pTYSetupModeArr$values);
    }

    public static PTYSetupMode valueOf(String str) {
        return (PTYSetupMode) Enum.valueOf(PTYSetupMode.class, str);
    }

    public PTYSetupMode(String str, int i, int i2) {
        this.code = i2;
    }
}
