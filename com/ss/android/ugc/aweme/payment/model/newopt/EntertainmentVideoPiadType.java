package com.ss.android.ugc.aweme.payment.model.newopt;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class EntertainmentVideoPiadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntertainmentVideoPiadType[] $VALUES;
    public static final EntertainmentVideoPiadType Default;
    public static final EntertainmentVideoPiadType IAA;
    public static final EntertainmentVideoPiadType IAP;
    public static final EntertainmentVideoPiadType IAP_NewIAA;
    public static final EntertainmentVideoPiadType IAP_NewIAA_VIP;
    public static final EntertainmentVideoPiadType IAP_VIP;
    public static final EntertainmentVideoPiadType INSERTION_AD;
    public static final EntertainmentVideoPiadType NewIAA;
    public static final EntertainmentVideoPiadType Preaccess;
    public static final EntertainmentVideoPiadType TransFree;
    public static final EntertainmentVideoPiadType VIP;
    public final int value;

    public static EnumEntries<EntertainmentVideoPiadType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EntertainmentVideoPiadType[] values() {
        return (EntertainmentVideoPiadType[]) $VALUES.clone();
    }

    static {
        EntertainmentVideoPiadType entertainmentVideoPiadType = new EntertainmentVideoPiadType("Default", 0, 0);
        Default = entertainmentVideoPiadType;
        EntertainmentVideoPiadType entertainmentVideoPiadType2 = new EntertainmentVideoPiadType("IAP", 1, 1);
        IAP = entertainmentVideoPiadType2;
        EntertainmentVideoPiadType entertainmentVideoPiadType3 = new EntertainmentVideoPiadType("IAA", 2, 2);
        IAA = entertainmentVideoPiadType3;
        EntertainmentVideoPiadType entertainmentVideoPiadType4 = new EntertainmentVideoPiadType("VIP", 3, 3);
        VIP = entertainmentVideoPiadType4;
        EntertainmentVideoPiadType entertainmentVideoPiadType5 = new EntertainmentVideoPiadType("Preaccess", 4, 4);
        Preaccess = entertainmentVideoPiadType5;
        EntertainmentVideoPiadType entertainmentVideoPiadType6 = new EntertainmentVideoPiadType("TransFree", 5, 5);
        TransFree = entertainmentVideoPiadType6;
        EntertainmentVideoPiadType entertainmentVideoPiadType7 = new EntertainmentVideoPiadType("NewIAA", 6, 6);
        NewIAA = entertainmentVideoPiadType7;
        EntertainmentVideoPiadType entertainmentVideoPiadType8 = new EntertainmentVideoPiadType("IAP_NewIAA", 7, 7);
        IAP_NewIAA = entertainmentVideoPiadType8;
        EntertainmentVideoPiadType entertainmentVideoPiadType9 = new EntertainmentVideoPiadType("IAP_VIP", 8, 8);
        IAP_VIP = entertainmentVideoPiadType9;
        EntertainmentVideoPiadType entertainmentVideoPiadType10 = new EntertainmentVideoPiadType("IAP_NewIAA_VIP", 9, 9);
        IAP_NewIAA_VIP = entertainmentVideoPiadType10;
        EntertainmentVideoPiadType entertainmentVideoPiadType11 = new EntertainmentVideoPiadType("INSERTION_AD", 10, 13);
        INSERTION_AD = entertainmentVideoPiadType11;
        EntertainmentVideoPiadType[] entertainmentVideoPiadTypeArr = {entertainmentVideoPiadType, entertainmentVideoPiadType2, entertainmentVideoPiadType3, entertainmentVideoPiadType4, entertainmentVideoPiadType5, entertainmentVideoPiadType6, entertainmentVideoPiadType7, entertainmentVideoPiadType8, entertainmentVideoPiadType9, entertainmentVideoPiadType10, entertainmentVideoPiadType11};
        $VALUES = entertainmentVideoPiadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entertainmentVideoPiadTypeArr);
    }

    public static EntertainmentVideoPiadType valueOf(String str) {
        return (EntertainmentVideoPiadType) Enum.valueOf(EntertainmentVideoPiadType.class, str);
    }

    public EntertainmentVideoPiadType(String str, int i, int i2) {
        this.value = i2;
    }
}
