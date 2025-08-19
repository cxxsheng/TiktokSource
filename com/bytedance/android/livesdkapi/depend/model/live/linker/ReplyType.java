package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C08H3;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ReplyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReplyType[] $VALUES;
    public static final ReplyType AGREE;
    public static final C08H3 Companion;
    public static final ReplyType REJECT;
    public static final ReplyType UNKNOWN;
    public final int value;

    public static EnumEntries<ReplyType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ReplyType[] values() {
        return (ReplyType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.08H3] */
    static {
        ReplyType replyType = new ReplyType("UNKNOWN", 0, 0);
        UNKNOWN = replyType;
        ReplyType replyType2 = new ReplyType("AGREE", 1, 1);
        AGREE = replyType2;
        ReplyType replyType3 = new ReplyType("REJECT", 2, 2);
        REJECT = replyType3;
        ReplyType[] replyTypeArr = {replyType, replyType2, replyType3};
        $VALUES = replyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(replyTypeArr);
        Companion = new Object() { // from class: X.08H3
        };
    }

    public static ReplyType valueOf(String str) {
        return (ReplyType) Enum.valueOf(ReplyType.class, str);
    }

    public ReplyType(String str, int i, int i2) {
        this.value = i2;
    }
}
