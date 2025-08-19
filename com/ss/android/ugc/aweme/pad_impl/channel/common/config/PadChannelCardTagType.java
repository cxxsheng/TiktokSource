package com.ss.android.ugc.aweme.pad_impl.channel.common.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class PadChannelCardTagType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadChannelCardTagType[] $VALUES;
    public static final PadChannelCardTagType CHARGE;
    public static final PadChannelCardTagType EXCLUSIVE;
    public static final PadChannelCardTagType LIMITED_TIME_FREE;
    public static final PadChannelCardTagType NO_TAG;
    public static final PadChannelCardTagType OTHER;
    public static final PadChannelCardTagType VIP;
    public final int value;

    public static EnumEntries<PadChannelCardTagType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PadChannelCardTagType[] values() {
        return (PadChannelCardTagType[]) $VALUES.clone();
    }

    static {
        PadChannelCardTagType padChannelCardTagType = new PadChannelCardTagType("NO_TAG", 0, -1);
        NO_TAG = padChannelCardTagType;
        PadChannelCardTagType padChannelCardTagType2 = new PadChannelCardTagType("VIP", 1, 0);
        VIP = padChannelCardTagType2;
        PadChannelCardTagType padChannelCardTagType3 = new PadChannelCardTagType("EXCLUSIVE", 2, 1);
        EXCLUSIVE = padChannelCardTagType3;
        PadChannelCardTagType padChannelCardTagType4 = new PadChannelCardTagType("CHARGE", 3, 2);
        CHARGE = padChannelCardTagType4;
        PadChannelCardTagType padChannelCardTagType5 = new PadChannelCardTagType("LIMITED_TIME_FREE", 4, 3);
        LIMITED_TIME_FREE = padChannelCardTagType5;
        PadChannelCardTagType padChannelCardTagType6 = new PadChannelCardTagType("OTHER", 5, 4);
        OTHER = padChannelCardTagType6;
        PadChannelCardTagType[] padChannelCardTagTypeArr = {padChannelCardTagType, padChannelCardTagType2, padChannelCardTagType3, padChannelCardTagType4, padChannelCardTagType5, padChannelCardTagType6};
        $VALUES = padChannelCardTagTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padChannelCardTagTypeArr);
    }

    public static PadChannelCardTagType valueOf(String str) {
        return (PadChannelCardTagType) Enum.valueOf(PadChannelCardTagType.class, str);
    }

    public PadChannelCardTagType(String str, int i, int i2) {
        this.value = i2;
    }
}
