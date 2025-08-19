package com.ss.android.ugc.aweme.payment.trackevent;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class EntRightType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntRightType[] $VALUES;
    public static final EntRightType AD_CHARGE;
    public static final EntRightType CHARGE;
    public static final EntRightType FRIENT_GIFT;
    public static final EntRightType IAA_PERSONAL_FREE;
    public static final EntRightType IAP_PERSONAL_FREE;
    public static final EntRightType IAP_VIP_MEMBER;
    public static final EntRightType LIMITED_FREE;
    public static final EntRightType LONG_VIDEO_VIP;
    public static final EntRightType NEW_IAA_CLICK_FREE_WATCH_BTN;
    public static final EntRightType NEW_IAA_FREE;
    public static final EntRightType OPEN_GIFT;
    public static final EntRightType OWNER;
    public static final EntRightType PREACCESS;
    public static final EntRightType SERIES_VIP;
    public static final EntRightType SYNCHYSIS_IAAFREE;
    public static final EntRightType UNKNOWN;
    public static final EntRightType WATCHFORFREE;
    public final int value;

    public static EnumEntries<EntRightType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EntRightType[] values() {
        return (EntRightType[]) $VALUES.clone();
    }

    static {
        EntRightType entRightType = new EntRightType("UNKNOWN", 0, 0);
        UNKNOWN = entRightType;
        EntRightType entRightType2 = new EntRightType("AD_CHARGE", 1, 1);
        AD_CHARGE = entRightType2;
        EntRightType entRightType3 = new EntRightType("SERIES_VIP", 2, 2);
        SERIES_VIP = entRightType3;
        EntRightType entRightType4 = new EntRightType("CHARGE", 3, 3);
        CHARGE = entRightType4;
        EntRightType entRightType5 = new EntRightType("OWNER", 4, 4);
        OWNER = entRightType5;
        EntRightType entRightType6 = new EntRightType("PREACCESS", 5, 5);
        PREACCESS = entRightType6;
        EntRightType entRightType7 = new EntRightType("WATCHFORFREE", 6, 6);
        WATCHFORFREE = entRightType7;
        EntRightType entRightType8 = new EntRightType("IAA_PERSONAL_FREE", 7, 7);
        IAA_PERSONAL_FREE = entRightType8;
        EntRightType entRightType9 = new EntRightType("IAP_PERSONAL_FREE", 8, 8);
        IAP_PERSONAL_FREE = entRightType9;
        EntRightType entRightType10 = new EntRightType("NEW_IAA_FREE", 9, 9);
        NEW_IAA_FREE = entRightType10;
        EntRightType entRightType11 = new EntRightType("NEW_IAA_CLICK_FREE_WATCH_BTN", 10, 10);
        NEW_IAA_CLICK_FREE_WATCH_BTN = entRightType11;
        EntRightType entRightType12 = new EntRightType("IAP_VIP_MEMBER", 11, 11);
        IAP_VIP_MEMBER = entRightType12;
        EntRightType entRightType13 = new EntRightType("SYNCHYSIS_IAAFREE", 12, 12);
        SYNCHYSIS_IAAFREE = entRightType13;
        EntRightType entRightType14 = new EntRightType("FRIENT_GIFT", 13, 13);
        FRIENT_GIFT = entRightType14;
        EntRightType entRightType15 = new EntRightType("OPEN_GIFT", 14, 14);
        OPEN_GIFT = entRightType15;
        EntRightType entRightType16 = new EntRightType("LIMITED_FREE", 15, 15);
        LIMITED_FREE = entRightType16;
        EntRightType entRightType17 = new EntRightType("LONG_VIDEO_VIP", 16, 16);
        LONG_VIDEO_VIP = entRightType17;
        EntRightType[] entRightTypeArr = {entRightType, entRightType2, entRightType3, entRightType4, entRightType5, entRightType6, entRightType7, entRightType8, entRightType9, entRightType10, entRightType11, entRightType12, entRightType13, entRightType14, entRightType15, entRightType16, entRightType17};
        $VALUES = entRightTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entRightTypeArr);
    }

    public static EntRightType valueOf(String str) {
        return (EntRightType) Enum.valueOf(EntRightType.class, str);
    }

    public EntRightType(String str, int i, int i2) {
        this.value = i2;
    }
}
