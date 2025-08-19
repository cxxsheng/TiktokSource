package com.bytedance.pitaya.api.bean;

import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class PTYCepMode implements ReflectionCall {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PTYCepMode[] $VALUES;
    public final int code;
    public static final PTYCepMode Independent = new PTYCepMode("Independent", 0, 0);
    public static final PTYCepMode Dependent = new PTYCepMode("Dependent", 1, 1);

    public static final /* synthetic */ PTYCepMode[] $values() {
        return new PTYCepMode[]{Independent, Dependent};
    }

    public static EnumEntries<PTYCepMode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static PTYCepMode[] values() {
        return (PTYCepMode[]) $VALUES.clone();
    }

    static {
        PTYCepMode[] pTYCepModeArr$values = $values();
        $VALUES = pTYCepModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pTYCepModeArr$values);
    }

    public static PTYCepMode valueOf(String str) {
        return (PTYCepMode) Enum.valueOf(PTYCepMode.class, str);
    }

    public PTYCepMode(String str, int i, int i2) {
        this.code = i2;
    }
}
