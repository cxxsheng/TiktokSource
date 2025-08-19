package com.bytedance.ies.ugc.aweme.dito.core.update;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Op {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Op[] $VALUES;
    public static final Op ADD;
    public static final Op REMOVE;
    public static final Op UPDATE;

    public static EnumEntries<Op> getEntries() {
        return $ENTRIES;
    }

    public static Op[] values() {
        return (Op[]) $VALUES.clone();
    }

    static {
        Op op = new Op("UPDATE", 0);
        UPDATE = op;
        Op op2 = new Op("REMOVE", 1);
        REMOVE = op2;
        Op op3 = new Op("ADD", 2);
        ADD = op3;
        Op[] opArr = {op, op2, op3};
        $VALUES = opArr;
        $ENTRIES = EnumEntriesKt.enumEntries(opArr);
    }

    public static Op valueOf(String str) {
        return (Op) Enum.valueOf(Op.class, str);
    }

    public Op(String str, int i) {
    }
}
