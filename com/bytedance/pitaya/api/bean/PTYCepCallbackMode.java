package com.bytedance.pitaya.api.bean;

import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class PTYCepCallbackMode implements ReflectionCall {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PTYCepCallbackMode[] $VALUES;
    public final int code;
    public static final PTYCepCallbackMode SUCCESS_AND_ERROR = new PTYCepCallbackMode("SUCCESS_AND_ERROR", 0, 1);
    public static final PTYCepCallbackMode ALWAYS = new PTYCepCallbackMode("ALWAYS", 1, 2);

    public static final /* synthetic */ PTYCepCallbackMode[] $values() {
        return new PTYCepCallbackMode[]{SUCCESS_AND_ERROR, ALWAYS};
    }

    public static EnumEntries<PTYCepCallbackMode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static PTYCepCallbackMode[] values() {
        return (PTYCepCallbackMode[]) $VALUES.clone();
    }

    static {
        PTYCepCallbackMode[] pTYCepCallbackModeArr$values = $values();
        $VALUES = pTYCepCallbackModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pTYCepCallbackModeArr$values);
    }

    public static PTYCepCallbackMode valueOf(String str) {
        return (PTYCepCallbackMode) Enum.valueOf(PTYCepCallbackMode.class, str);
    }

    public PTYCepCallbackMode(String str, int i, int i2) {
        this.code = i2;
    }
}
