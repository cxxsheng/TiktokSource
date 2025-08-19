package com.ss.android.ugc.aweme.fund.redpacket.def;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class RedPacketSourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketSourceType[] $VALUES;
    public static final RedPacketSourceType SOURCE_COMMAND;
    public static final RedPacketSourceType SOURCE_EXCLUSIVE;
    public static final RedPacketSourceType SOURCE_LIVE;
    public static final RedPacketSourceType SOURCE_MANGO_WISH;
    public static final RedPacketSourceType SOURCE_NORMAL;
    public static final RedPacketSourceType SOURCE_PACE_TO_FACE;
    public static final RedPacketSourceType SOURCE_PHOTO;
    public static final RedPacketSourceType SOURCE_RANDOM;
    public static final RedPacketSourceType SOURCE_WISH;
    public final String value;

    public static EnumEntries<RedPacketSourceType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RedPacketSourceType[] values() {
        return (RedPacketSourceType[]) $VALUES.clone();
    }

    static {
        RedPacketSourceType redPacketSourceType = new RedPacketSourceType("SOURCE_RANDOM", 0, "随机红包");
        SOURCE_RANDOM = redPacketSourceType;
        RedPacketSourceType redPacketSourceType2 = new RedPacketSourceType("SOURCE_NORMAL", 1, "普通红包");
        SOURCE_NORMAL = redPacketSourceType2;
        RedPacketSourceType redPacketSourceType3 = new RedPacketSourceType("SOURCE_COMMAND", 2, "口令红包");
        SOURCE_COMMAND = redPacketSourceType3;
        RedPacketSourceType redPacketSourceType4 = new RedPacketSourceType("SOURCE_WISH", 3, "祝福红包");
        SOURCE_WISH = redPacketSourceType4;
        RedPacketSourceType redPacketSourceType5 = new RedPacketSourceType("SOURCE_PHOTO", 4, "拍照红包");
        SOURCE_PHOTO = redPacketSourceType5;
        RedPacketSourceType redPacketSourceType6 = new RedPacketSourceType("SOURCE_PACE_TO_FACE", 5, "面对面免费红包");
        SOURCE_PACE_TO_FACE = redPacketSourceType6;
        RedPacketSourceType redPacketSourceType7 = new RedPacketSourceType("SOURCE_EXCLUSIVE", 6, "专属红包");
        SOURCE_EXCLUSIVE = redPacketSourceType7;
        RedPacketSourceType redPacketSourceType8 = new RedPacketSourceType("SOURCE_LIVE", 7, "直播红包");
        SOURCE_LIVE = redPacketSourceType8;
        RedPacketSourceType redPacketSourceType9 = new RedPacketSourceType("SOURCE_MANGO_WISH", 8, "春节祝福红包");
        SOURCE_MANGO_WISH = redPacketSourceType9;
        RedPacketSourceType[] redPacketSourceTypeArr = {redPacketSourceType, redPacketSourceType2, redPacketSourceType3, redPacketSourceType4, redPacketSourceType5, redPacketSourceType6, redPacketSourceType7, redPacketSourceType8, redPacketSourceType9};
        $VALUES = redPacketSourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketSourceTypeArr);
    }

    public static RedPacketSourceType valueOf(String str) {
        return (RedPacketSourceType) Enum.valueOf(RedPacketSourceType.class, str);
    }

    public RedPacketSourceType(String str, int i, String str2) {
        this.value = str2;
    }
}
