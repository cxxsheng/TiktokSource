package com.ss.android.ugc.aweme.ad.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class ConvertPageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConvertPageType[] $VALUES;
    public static final ConvertPageType AD_PROFILE_PAGE;
    public static final ConvertPageType CHAT_ROOM;
    public static final ConvertPageType GOODS_DETAIL_PAGE;
    public static final ConvertPageType LANDING_PAGE;
    public static final ConvertPageType LIVE_PAGE;
    public static final ConvertPageType OTHER_APP_PAGE;
    public static final ConvertPageType PERSONAL_PAGE;
    public static final ConvertPageType POI_PAGE;
    public static final ConvertPageType SKU_PAGE;

    public static EnumEntries<ConvertPageType> getEntries() {
        return $ENTRIES;
    }

    public static ConvertPageType[] values() {
        return (ConvertPageType[]) $VALUES.clone();
    }

    static {
        ConvertPageType convertPageType = new ConvertPageType("LIVE_PAGE", 0);
        LIVE_PAGE = convertPageType;
        ConvertPageType convertPageType2 = new ConvertPageType("LANDING_PAGE", 1);
        LANDING_PAGE = convertPageType2;
        ConvertPageType convertPageType3 = new ConvertPageType("AD_PROFILE_PAGE", 2);
        AD_PROFILE_PAGE = convertPageType3;
        ConvertPageType convertPageType4 = new ConvertPageType("PERSONAL_PAGE", 3);
        PERSONAL_PAGE = convertPageType4;
        ConvertPageType convertPageType5 = new ConvertPageType("GOODS_DETAIL_PAGE", 4);
        GOODS_DETAIL_PAGE = convertPageType5;
        ConvertPageType convertPageType6 = new ConvertPageType("OTHER_APP_PAGE", 5);
        OTHER_APP_PAGE = convertPageType6;
        ConvertPageType convertPageType7 = new ConvertPageType("CHAT_ROOM", 6);
        CHAT_ROOM = convertPageType7;
        ConvertPageType convertPageType8 = new ConvertPageType("POI_PAGE", 7);
        POI_PAGE = convertPageType8;
        ConvertPageType convertPageType9 = new ConvertPageType("SKU_PAGE", 8);
        SKU_PAGE = convertPageType9;
        ConvertPageType[] convertPageTypeArr = {convertPageType, convertPageType2, convertPageType3, convertPageType4, convertPageType5, convertPageType6, convertPageType7, convertPageType8, convertPageType9};
        $VALUES = convertPageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(convertPageTypeArr);
    }

    public static ConvertPageType valueOf(String str) {
        return (ConvertPageType) Enum.valueOf(ConvertPageType.class, str);
    }

    public ConvertPageType(String str, int i) {
    }
}
