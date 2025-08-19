package com.ss.android.ugc.aweme.shortvideo.tc21.def;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class RedPacketType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketType[] $VALUES;
    public static final RedPacketType ANSWER_QUESTION;
    public static final RedPacketType FLASH;
    public static final RedPacketType FRIEND;
    public final int value;

    public static EnumEntries<RedPacketType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RedPacketType[] values() {
        return (RedPacketType[]) $VALUES.clone();
    }

    static {
        RedPacketType redPacketType = new RedPacketType("FRIEND", 0, 0);
        FRIEND = redPacketType;
        RedPacketType redPacketType2 = new RedPacketType("ANSWER_QUESTION", 1, 1);
        ANSWER_QUESTION = redPacketType2;
        RedPacketType redPacketType3 = new RedPacketType("FLASH", 2, 2);
        FLASH = redPacketType3;
        RedPacketType[] redPacketTypeArr = {redPacketType, redPacketType2, redPacketType3};
        $VALUES = redPacketTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketTypeArr);
    }

    public static RedPacketType valueOf(String str) {
        return (RedPacketType) Enum.valueOf(RedPacketType.class, str);
    }

    public RedPacketType(String str, int i, int i2) {
        this.value = i2;
    }
}
