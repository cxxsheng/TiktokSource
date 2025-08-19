package com.bytedance.multi.rpc.annotation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class SerializeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SerializeType[] $VALUES;
    public static final SerializeType FORM;
    public static final SerializeType JSON;
    public static final SerializeType PB;

    public static EnumEntries<SerializeType> getEntries() {
        return $ENTRIES;
    }

    public static SerializeType[] values() {
        return (SerializeType[]) $VALUES.clone();
    }

    static {
        SerializeType serializeType = new SerializeType("JSON", 0);
        JSON = serializeType;
        SerializeType serializeType2 = new SerializeType("PB", 1);
        PB = serializeType2;
        SerializeType serializeType3 = new SerializeType("FORM", 2);
        FORM = serializeType3;
        SerializeType[] serializeTypeArr = {serializeType, serializeType2, serializeType3};
        $VALUES = serializeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(serializeTypeArr);
    }

    public static SerializeType valueOf(String str) {
        return (SerializeType) Enum.valueOf(SerializeType.class, str);
    }

    public SerializeType(String str, int i) {
    }
}
