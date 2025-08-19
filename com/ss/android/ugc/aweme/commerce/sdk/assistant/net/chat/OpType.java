package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class OpType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpType[] $VALUES;
    public static final OpType DEFAULT;
    public static final OpType GIFT;
    public final int value;

    public static EnumEntries<OpType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static OpType[] values() {
        return (OpType[]) $VALUES.clone();
    }

    static {
        OpType opType = new OpType("DEFAULT", 0, 1);
        DEFAULT = opType;
        OpType opType2 = new OpType("GIFT", 1, 2);
        GIFT = opType2;
        OpType[] opTypeArr = {opType, opType2};
        $VALUES = opTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(opTypeArr);
    }

    public static OpType valueOf(String str) {
        return (OpType) Enum.valueOf(OpType.class, str);
    }

    public OpType(String str, int i, int i2) {
        this.value = i2;
    }
}
