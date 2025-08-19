package com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RedPacketRecvCondition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketRecvCondition[] $VALUES;
    public static final RedPacketRecvCondition ALL;
    public static final RedPacketRecvCondition FANS_AND_DIGG;
    public static final RedPacketRecvCondition FOLLOW_FEW_DAYS;
    public static final RedPacketRecvCondition ONLY_FANS;
    public final int value;

    public static EnumEntries<RedPacketRecvCondition> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RedPacketRecvCondition[] values() {
        return (RedPacketRecvCondition[]) $VALUES.clone();
    }

    static {
        RedPacketRecvCondition redPacketRecvCondition = new RedPacketRecvCondition("ONLY_FANS", 0, 1);
        ONLY_FANS = redPacketRecvCondition;
        RedPacketRecvCondition redPacketRecvCondition2 = new RedPacketRecvCondition("FANS_AND_DIGG", 1, 2);
        FANS_AND_DIGG = redPacketRecvCondition2;
        RedPacketRecvCondition redPacketRecvCondition3 = new RedPacketRecvCondition("FOLLOW_FEW_DAYS", 2, 3);
        FOLLOW_FEW_DAYS = redPacketRecvCondition3;
        RedPacketRecvCondition redPacketRecvCondition4 = new RedPacketRecvCondition("ALL", 3, 4);
        ALL = redPacketRecvCondition4;
        RedPacketRecvCondition[] redPacketRecvConditionArr = {redPacketRecvCondition, redPacketRecvCondition2, redPacketRecvCondition3, redPacketRecvCondition4};
        $VALUES = redPacketRecvConditionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketRecvConditionArr);
    }

    public static RedPacketRecvCondition valueOf(String str) {
        return (RedPacketRecvCondition) Enum.valueOf(RedPacketRecvCondition.class, str);
    }

    public RedPacketRecvCondition(String str, int i, int i2) {
        this.value = i2;
    }
}
