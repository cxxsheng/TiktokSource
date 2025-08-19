package com.bytedance.pitaya.api.bean;

import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class PTYApplogEventType implements ReflectionCall {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PTYApplogEventType[] $VALUES;
    public final int code;
    public static final PTYApplogEventType NORMAL = new PTYApplogEventType("NORMAL", 0, 0);
    public static final PTYApplogEventType COLD_START = new PTYApplogEventType("COLD_START", 1, 1);

    public static final /* synthetic */ PTYApplogEventType[] $values() {
        return new PTYApplogEventType[]{NORMAL, COLD_START};
    }

    public static EnumEntries<PTYApplogEventType> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static PTYApplogEventType[] values() {
        return (PTYApplogEventType[]) $VALUES.clone();
    }

    static {
        PTYApplogEventType[] pTYApplogEventTypeArr$values = $values();
        $VALUES = pTYApplogEventTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pTYApplogEventTypeArr$values);
    }

    public static PTYApplogEventType valueOf(String str) {
        return (PTYApplogEventType) Enum.valueOf(PTYApplogEventType.class, str);
    }

    public PTYApplogEventType(String str, int i, int i2) {
        this.code = i2;
    }
}
