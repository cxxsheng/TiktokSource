package com.bytedance.android.livesdk.revenue.sti;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class RevStiElementType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevStiElementType[] $VALUES;
    public static final RevStiElementType CNYALuckyBox;
    public static final RevStiElementType CommerceLottery;
    public static final RevStiElementType CommerceRaffleTicket;
    public static final RevStiElementType DTaskLuckyBox;
    public static final RevStiElementType GiftVote;
    public static final RevStiElementType LiveTC;
    public static final RevStiElementType Lottery;
    public static final RevStiElementType OfficialInteractiveLuckyBox;
    public static final RevStiElementType PopularCard;
    public static final RevStiElementType RegularLuckyBox;
    public static final RevStiElementType Unknown;
    public final int typeId;

    public static EnumEntries<RevStiElementType> getEntries() {
        return $ENTRIES;
    }

    public final int getTypeId() {
        return this.typeId;
    }

    public static RevStiElementType[] values() {
        return (RevStiElementType[]) $VALUES.clone();
    }

    static {
        RevStiElementType revStiElementType = new RevStiElementType("Unknown", 0, 0);
        Unknown = revStiElementType;
        RevStiElementType revStiElementType2 = new RevStiElementType("CNYALuckyBox", 1, 1);
        CNYALuckyBox = revStiElementType2;
        RevStiElementType revStiElementType3 = new RevStiElementType("DTaskLuckyBox", 2, 2);
        DTaskLuckyBox = revStiElementType3;
        RevStiElementType revStiElementType4 = new RevStiElementType("OfficialInteractiveLuckyBox", 3, 3);
        OfficialInteractiveLuckyBox = revStiElementType4;
        RevStiElementType revStiElementType5 = new RevStiElementType("RegularLuckyBox", 4, 4);
        RegularLuckyBox = revStiElementType5;
        RevStiElementType revStiElementType6 = new RevStiElementType("GiftVote", 5, 6);
        GiftVote = revStiElementType6;
        RevStiElementType revStiElementType7 = new RevStiElementType("Lottery", 6, 7);
        Lottery = revStiElementType7;
        RevStiElementType revStiElementType8 = new RevStiElementType("CommerceRaffleTicket", 7, 8);
        CommerceRaffleTicket = revStiElementType8;
        RevStiElementType revStiElementType9 = new RevStiElementType("PopularCard", 8, 10);
        PopularCard = revStiElementType9;
        RevStiElementType revStiElementType10 = new RevStiElementType("LiveTC", 9, 22);
        LiveTC = revStiElementType10;
        RevStiElementType revStiElementType11 = new RevStiElementType("CommerceLottery", 10, 27);
        CommerceLottery = revStiElementType11;
        RevStiElementType[] revStiElementTypeArr = {revStiElementType, revStiElementType2, revStiElementType3, revStiElementType4, revStiElementType5, revStiElementType6, revStiElementType7, revStiElementType8, revStiElementType9, revStiElementType10, revStiElementType11};
        $VALUES = revStiElementTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revStiElementTypeArr);
    }

    public static RevStiElementType valueOf(String str) {
        return (RevStiElementType) Enum.valueOf(RevStiElementType.class, str);
    }

    public RevStiElementType(String str, int i, int i2) {
        this.typeId = i2;
    }
}
