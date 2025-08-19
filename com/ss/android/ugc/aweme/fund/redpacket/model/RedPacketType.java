package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class RedPacketType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketType[] $VALUES;
    public static final RedPacketType NORMAL;
    public static final RedPacketType RANDOM;
    public final String value;

    public static EnumEntries<RedPacketType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RedPacketType[] values() {
        return (RedPacketType[]) $VALUES.clone();
    }

    static {
        RedPacketType redPacketType = new RedPacketType("NORMAL", 0, LiveAudienceAvatarConfig.DEFAULT);
        NORMAL = redPacketType;
        RedPacketType redPacketType2 = new RedPacketType("RANDOM", 1, "random");
        RANDOM = redPacketType2;
        RedPacketType[] redPacketTypeArr = {redPacketType, redPacketType2};
        $VALUES = redPacketTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketTypeArr);
    }

    public static RedPacketType valueOf(String str) {
        return (RedPacketType) Enum.valueOf(RedPacketType.class, str);
    }

    public RedPacketType(String str, int i, String str2) {
        this.value = str2;
    }
}
