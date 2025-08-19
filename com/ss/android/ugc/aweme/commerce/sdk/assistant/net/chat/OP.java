package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class OP {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OP[] $VALUES;
    public static final OP ADD;
    public static final OP REMOVE;
    public static final OP REPLACE;
    public final String value;

    public static EnumEntries<OP> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static OP[] values() {
        return (OP[]) $VALUES.clone();
    }

    static {
        OP op = new OP("ADD", 0, "add");
        ADD = op;
        OP op2 = new OP("REPLACE", 1, "replace");
        REPLACE = op2;
        OP op3 = new OP("REMOVE", 2, "remove");
        REMOVE = op3;
        OP[] opArr = {op, op2, op3};
        $VALUES = opArr;
        $ENTRIES = EnumEntriesKt.enumEntries(opArr);
    }

    public static OP valueOf(String str) {
        return (OP) Enum.valueOf(OP.class, str);
    }

    public OP(String str, int i, String str2) {
        this.value = str2;
    }
}
