package com.ss.android.ugc.aweme.comment.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class ReplyRequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReplyRequestType[] $VALUES;
    public static final ReplyRequestType EARLY_TOUCH;
    public static final ReplyRequestType FIRST_CARRY;
    public static final ReplyRequestType NORMAL;
    public static final ReplyRequestType PRE_LOAD;
    public final Integer value;

    public static EnumEntries<ReplyRequestType> getEntries() {
        return $ENTRIES;
    }

    public final Integer getValue() {
        return this.value;
    }

    public static ReplyRequestType[] values() {
        return (ReplyRequestType[]) $VALUES.clone();
    }

    static {
        ReplyRequestType replyRequestType = new ReplyRequestType(0, null, "NORMAL");
        NORMAL = replyRequestType;
        ReplyRequestType replyRequestType2 = new ReplyRequestType(1, 1, "PRE_LOAD");
        PRE_LOAD = replyRequestType2;
        ReplyRequestType replyRequestType3 = new ReplyRequestType(2, 2, "EARLY_TOUCH");
        EARLY_TOUCH = replyRequestType3;
        ReplyRequestType replyRequestType4 = new ReplyRequestType(3, 3, "FIRST_CARRY");
        FIRST_CARRY = replyRequestType4;
        ReplyRequestType[] replyRequestTypeArr = {replyRequestType, replyRequestType2, replyRequestType3, replyRequestType4};
        $VALUES = replyRequestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(replyRequestTypeArr);
    }

    public static ReplyRequestType valueOf(String str) {
        return (ReplyRequestType) Enum.valueOf(ReplyRequestType.class, str);
    }

    public ReplyRequestType(int i, Integer num, String str) {
        this.value = num;
    }
}
