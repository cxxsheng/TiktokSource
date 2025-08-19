package com.bytedance.android.livesdkapi.paramtransfer.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class BusinessParamsType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BusinessParamsType[] $VALUES;
    public static final BusinessParamsType ECOM_LIVE_PARAMS;
    public static final BusinessParamsType LIVE_COMMUNITY_PARAMS;
    public static final BusinessParamsType LIVE_EXTRA_PARAMS;
    public static final BusinessParamsType LIVE_GAMECP_PARAMS;
    public static final BusinessParamsType LOCAL_LIFE_LIVE_PARAMS;
    public static final BusinessParamsType ROOM_ENTER_AD_PARAMS;
    public static final BusinessParamsType ROOM_ENTER_PARAMS;

    public static EnumEntries<BusinessParamsType> getEntries() {
        return $ENTRIES;
    }

    public static BusinessParamsType[] values() {
        return (BusinessParamsType[]) $VALUES.clone();
    }

    static {
        BusinessParamsType businessParamsType = new BusinessParamsType("ECOM_LIVE_PARAMS", 0);
        ECOM_LIVE_PARAMS = businessParamsType;
        BusinessParamsType businessParamsType2 = new BusinessParamsType("ROOM_ENTER_PARAMS", 1);
        ROOM_ENTER_PARAMS = businessParamsType2;
        BusinessParamsType businessParamsType3 = new BusinessParamsType("LIVE_EXTRA_PARAMS", 2);
        LIVE_EXTRA_PARAMS = businessParamsType3;
        BusinessParamsType businessParamsType4 = new BusinessParamsType("ROOM_ENTER_AD_PARAMS", 3);
        ROOM_ENTER_AD_PARAMS = businessParamsType4;
        BusinessParamsType businessParamsType5 = new BusinessParamsType("LIVE_COMMUNITY_PARAMS", 4);
        LIVE_COMMUNITY_PARAMS = businessParamsType5;
        BusinessParamsType businessParamsType6 = new BusinessParamsType("LOCAL_LIFE_LIVE_PARAMS", 5);
        LOCAL_LIFE_LIVE_PARAMS = businessParamsType6;
        BusinessParamsType businessParamsType7 = new BusinessParamsType("LIVE_GAMECP_PARAMS", 6);
        LIVE_GAMECP_PARAMS = businessParamsType7;
        BusinessParamsType[] businessParamsTypeArr = {businessParamsType, businessParamsType2, businessParamsType3, businessParamsType4, businessParamsType5, businessParamsType6, businessParamsType7};
        $VALUES = businessParamsTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(businessParamsTypeArr);
    }

    public static BusinessParamsType valueOf(String str) {
        return (BusinessParamsType) Enum.valueOf(BusinessParamsType.class, str);
    }

    public BusinessParamsType(String str, int i) {
    }
}
