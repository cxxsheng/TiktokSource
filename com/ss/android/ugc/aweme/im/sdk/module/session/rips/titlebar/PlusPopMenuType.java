package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class PlusPopMenuType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlusPopMenuType[] $VALUES;
    public static final PlusPopMenuType ADD_FRIEND;
    public static final PlusPopMenuType CREATE_GROUP;
    public static final PlusPopMenuType CUSTOMER_SERVE;
    public static final PlusPopMenuType FANS_GROUP_ASSISTANT;
    public static final PlusPopMenuType MSG_MANAGER;
    public static final PlusPopMenuType MY_QR_CODE;
    public static final PlusPopMenuType SCAN;
    public static final PlusPopMenuType SCHEMA;
    public final int value;

    public static EnumEntries<PlusPopMenuType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PlusPopMenuType[] values() {
        return (PlusPopMenuType[]) $VALUES.clone();
    }

    static {
        PlusPopMenuType plusPopMenuType = new PlusPopMenuType("SCHEMA", 0, 1);
        SCHEMA = plusPopMenuType;
        PlusPopMenuType plusPopMenuType2 = new PlusPopMenuType("CREATE_GROUP", 1, 2);
        CREATE_GROUP = plusPopMenuType2;
        PlusPopMenuType plusPopMenuType3 = new PlusPopMenuType("FANS_GROUP_ASSISTANT", 2, 3);
        FANS_GROUP_ASSISTANT = plusPopMenuType3;
        PlusPopMenuType plusPopMenuType4 = new PlusPopMenuType("CUSTOMER_SERVE", 3, 4);
        CUSTOMER_SERVE = plusPopMenuType4;
        PlusPopMenuType plusPopMenuType5 = new PlusPopMenuType("MSG_MANAGER", 4, 5);
        MSG_MANAGER = plusPopMenuType5;
        PlusPopMenuType plusPopMenuType6 = new PlusPopMenuType("SCAN", 5, 6);
        SCAN = plusPopMenuType6;
        PlusPopMenuType plusPopMenuType7 = new PlusPopMenuType("ADD_FRIEND", 6, 7);
        ADD_FRIEND = plusPopMenuType7;
        PlusPopMenuType plusPopMenuType8 = new PlusPopMenuType("MY_QR_CODE", 7, 8);
        MY_QR_CODE = plusPopMenuType8;
        PlusPopMenuType[] plusPopMenuTypeArr = {plusPopMenuType, plusPopMenuType2, plusPopMenuType3, plusPopMenuType4, plusPopMenuType5, plusPopMenuType6, plusPopMenuType7, plusPopMenuType8};
        $VALUES = plusPopMenuTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(plusPopMenuTypeArr);
    }

    public static PlusPopMenuType valueOf(String str) {
        return (PlusPopMenuType) Enum.valueOf(PlusPopMenuType.class, str);
    }

    public PlusPopMenuType(String str, int i, int i2) {
        this.value = i2;
    }
}
