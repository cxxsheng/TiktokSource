package com.ss.android.ugc.aweme.fund.redpacket.def;

import X.C1AYX;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class RedPacketType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketType[] $VALUES;
    public static final C1AYX Companion;
    public static final RedPacketType EXCHANGE_GROUP_RP;
    public static final RedPacketType EXCHANGE_SINGLE_RP;
    public static final RedPacketType GROUP_COMMAND_PITAYA;
    public static final RedPacketType GROUP_EXCLUSIVE;
    public static final RedPacketType GROUP_FIXED;
    public static final RedPacketType GROUP_RANDOM;
    public static final RedPacketType GROUP_WISH_MANGO;
    public static final RedPacketType LIVE_RANDOM;
    public static final RedPacketType SHARE_C2C_RP;
    public static final RedPacketType SINGLE_COMMAND_PITAYA;
    public static final RedPacketType SINGLE_F2F_PITAYA;
    public static final RedPacketType SINGLE_FIXED;
    public static final RedPacketType SINGLE_WISH_MANGO;
    public static final RedPacketType SPECIAL;
    public static final RedPacketType VIDEO_FIX;
    public static final RedPacketType VIDEO_RANDOM;
    public static final RedPacketType WISH_GROUP_PITAYA;
    public static final RedPacketType WISH_SINGLE_FIXED_PITAYA;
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
        RedPacketType redPacketType = new RedPacketType("GROUP_RANDOM", 0, 0);
        GROUP_RANDOM = redPacketType;
        RedPacketType redPacketType2 = new RedPacketType("GROUP_FIXED", 1, 1);
        GROUP_FIXED = redPacketType2;
        RedPacketType redPacketType3 = new RedPacketType("EXCHANGE_GROUP_RP", 2, 66);
        EXCHANGE_GROUP_RP = redPacketType3;
        RedPacketType redPacketType4 = new RedPacketType("EXCHANGE_SINGLE_RP", 3, 67);
        EXCHANGE_SINGLE_RP = redPacketType4;
        RedPacketType redPacketType5 = new RedPacketType("SINGLE_FIXED", 4, 99);
        SINGLE_FIXED = redPacketType5;
        RedPacketType redPacketType6 = new RedPacketType("VIDEO_RANDOM", 5, 101);
        VIDEO_RANDOM = redPacketType6;
        RedPacketType redPacketType7 = new RedPacketType("VIDEO_FIX", 6, 102);
        VIDEO_FIX = redPacketType7;
        RedPacketType redPacketType8 = new RedPacketType("LIVE_RANDOM", 7, 103);
        LIVE_RANDOM = redPacketType8;
        RedPacketType redPacketType9 = new RedPacketType("SHARE_C2C_RP", 8, 104);
        SHARE_C2C_RP = redPacketType9;
        RedPacketType redPacketType10 = new RedPacketType("SPECIAL", 9, 105);
        SPECIAL = redPacketType10;
        RedPacketType redPacketType11 = new RedPacketType("WISH_GROUP_PITAYA", 10, 2);
        WISH_GROUP_PITAYA = redPacketType11;
        RedPacketType redPacketType12 = new RedPacketType("GROUP_COMMAND_PITAYA", 11, 3);
        GROUP_COMMAND_PITAYA = redPacketType12;
        RedPacketType redPacketType13 = new RedPacketType("WISH_SINGLE_FIXED_PITAYA", 12, 5);
        WISH_SINGLE_FIXED_PITAYA = redPacketType13;
        RedPacketType redPacketType14 = new RedPacketType("SINGLE_COMMAND_PITAYA", 13, 6);
        SINGLE_COMMAND_PITAYA = redPacketType14;
        RedPacketType redPacketType15 = new RedPacketType("SINGLE_F2F_PITAYA", 14, 7);
        SINGLE_F2F_PITAYA = redPacketType15;
        RedPacketType redPacketType16 = new RedPacketType("GROUP_EXCLUSIVE", 15, 107);
        GROUP_EXCLUSIVE = redPacketType16;
        RedPacketType redPacketType17 = new RedPacketType("GROUP_WISH_MANGO", 16, 68);
        GROUP_WISH_MANGO = redPacketType17;
        RedPacketType redPacketType18 = new RedPacketType("SINGLE_WISH_MANGO", 17, 69);
        SINGLE_WISH_MANGO = redPacketType18;
        RedPacketType[] redPacketTypeArr = {redPacketType, redPacketType2, redPacketType3, redPacketType4, redPacketType5, redPacketType6, redPacketType7, redPacketType8, redPacketType9, redPacketType10, redPacketType11, redPacketType12, redPacketType13, redPacketType14, redPacketType15, redPacketType16, redPacketType17, redPacketType18};
        $VALUES = redPacketTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketTypeArr);
        Companion = new C1AYX();
    }

    public static RedPacketType valueOf(String str) {
        return (RedPacketType) Enum.valueOf(RedPacketType.class, str);
    }

    public RedPacketType(String str, int i, int i2) {
        this.value = i2;
    }
}
