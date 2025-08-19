package com.ss.android.ugc.aweme.entertainment.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class EntertainmentConst$EntRightType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntertainmentConst$EntRightType[] $VALUES;
    public static final EntertainmentConst$EntRightType FREE;
    public static final EntertainmentConst$EntRightType IAA;
    public static final EntertainmentConst$EntRightType IAA_PERSONAL_FREE;
    public static final EntertainmentConst$EntRightType IAP;
    public static final EntertainmentConst$EntRightType IAP_PERSONAL_FREE;
    public static final EntertainmentConst$EntRightType IAP_VIP_MEMBER;
    public static final EntertainmentConst$EntRightType NEW_IAA_CLICK_FREE_WATCH_BTN;
    public static final EntertainmentConst$EntRightType NEW_IAA_FREE;
    public static final EntertainmentConst$EntRightType PLAY_AHEAD;
    public static final EntertainmentConst$EntRightType SYNCHYSIS_IAAFREE;
    public static final EntertainmentConst$EntRightType UNKNOWN;
    public static final EntertainmentConst$EntRightType VMEMBER;
    public static final EntertainmentConst$EntRightType WATCH_FOR_FREE;
    public final int value;

    public static EnumEntries<EntertainmentConst$EntRightType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EntertainmentConst$EntRightType[] values() {
        return (EntertainmentConst$EntRightType[]) $VALUES.clone();
    }

    static {
        EntertainmentConst$EntRightType entertainmentConst$EntRightType = new EntertainmentConst$EntRightType("UNKNOWN", 0, 0);
        UNKNOWN = entertainmentConst$EntRightType;
        EntertainmentConst$EntRightType entertainmentConst$EntRightType2 = new EntertainmentConst$EntRightType("IAA", 1, 1);
        IAA = entertainmentConst$EntRightType2;
        EntertainmentConst$EntRightType entertainmentConst$EntRightType3 = new EntertainmentConst$EntRightType("VMEMBER", 2, 2);
        VMEMBER = entertainmentConst$EntRightType3;
        EntertainmentConst$EntRightType entertainmentConst$EntRightType4 = new EntertainmentConst$EntRightType("IAP", 3, 3);
        IAP = entertainmentConst$EntRightType4;
        EntertainmentConst$EntRightType entertainmentConst$EntRightType5 = new EntertainmentConst$EntRightType("FREE", 4, 4);
        FREE = entertainmentConst$EntRightType5;
        EntertainmentConst$EntRightType entertainmentConst$EntRightType6 = new EntertainmentConst$EntRightType("PLAY_AHEAD", 5, 5);
        PLAY_AHEAD = entertainmentConst$EntRightType6;
        EntertainmentConst$EntRightType entertainmentConst$EntRightType7 = new EntertainmentConst$EntRightType("WATCH_FOR_FREE", 6, 6);
        WATCH_FOR_FREE = entertainmentConst$EntRightType7;
        EntertainmentConst$EntRightType entertainmentConst$EntRightType8 = new EntertainmentConst$EntRightType("IAA_PERSONAL_FREE", 7, 7);
        IAA_PERSONAL_FREE = entertainmentConst$EntRightType8;
        EntertainmentConst$EntRightType entertainmentConst$EntRightType9 = new EntertainmentConst$EntRightType("IAP_PERSONAL_FREE", 8, 8);
        IAP_PERSONAL_FREE = entertainmentConst$EntRightType9;
        EntertainmentConst$EntRightType entertainmentConst$EntRightType10 = new EntertainmentConst$EntRightType("NEW_IAA_FREE", 9, 9);
        NEW_IAA_FREE = entertainmentConst$EntRightType10;
        EntertainmentConst$EntRightType entertainmentConst$EntRightType11 = new EntertainmentConst$EntRightType("NEW_IAA_CLICK_FREE_WATCH_BTN", 10, 10);
        NEW_IAA_CLICK_FREE_WATCH_BTN = entertainmentConst$EntRightType11;
        EntertainmentConst$EntRightType entertainmentConst$EntRightType12 = new EntertainmentConst$EntRightType("IAP_VIP_MEMBER", 11, 11);
        IAP_VIP_MEMBER = entertainmentConst$EntRightType12;
        EntertainmentConst$EntRightType entertainmentConst$EntRightType13 = new EntertainmentConst$EntRightType("SYNCHYSIS_IAAFREE", 12, 12);
        SYNCHYSIS_IAAFREE = entertainmentConst$EntRightType13;
        EntertainmentConst$EntRightType[] entertainmentConst$EntRightTypeArr = {entertainmentConst$EntRightType, entertainmentConst$EntRightType2, entertainmentConst$EntRightType3, entertainmentConst$EntRightType4, entertainmentConst$EntRightType5, entertainmentConst$EntRightType6, entertainmentConst$EntRightType7, entertainmentConst$EntRightType8, entertainmentConst$EntRightType9, entertainmentConst$EntRightType10, entertainmentConst$EntRightType11, entertainmentConst$EntRightType12, entertainmentConst$EntRightType13};
        $VALUES = entertainmentConst$EntRightTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entertainmentConst$EntRightTypeArr);
    }

    public static EntertainmentConst$EntRightType valueOf(String str) {
        return (EntertainmentConst$EntRightType) Enum.valueOf(EntertainmentConst$EntRightType.class, str);
    }

    public EntertainmentConst$EntRightType(String str, int i, int i2) {
        this.value = i2;
    }
}
