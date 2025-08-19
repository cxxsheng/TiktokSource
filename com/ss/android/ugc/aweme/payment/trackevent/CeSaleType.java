package com.ss.android.ugc.aweme.payment.trackevent;

import com.coremedia.iso.boxes.FreeBox;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class CeSaleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CeSaleType[] $VALUES;
    public static final CeSaleType FREE;
    public static final CeSaleType IAA;
    public static final CeSaleType IAP;
    public static final CeSaleType IAP2IAA;
    public static final CeSaleType PLAY_AHEAD;
    public static final CeSaleType SERIES_VIP;
    public final String value;

    public static EnumEntries<CeSaleType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CeSaleType[] values() {
        return (CeSaleType[]) $VALUES.clone();
    }

    static {
        CeSaleType ceSaleType = new CeSaleType("IAP", 0, "iap");
        IAP = ceSaleType;
        CeSaleType ceSaleType2 = new CeSaleType("IAA", 1, "iaa");
        IAA = ceSaleType2;
        CeSaleType ceSaleType3 = new CeSaleType("IAP2IAA", 2, "iap_iaa");
        IAP2IAA = ceSaleType3;
        CeSaleType ceSaleType4 = new CeSaleType("FREE", 3, FreeBox.TYPE);
        FREE = ceSaleType4;
        CeSaleType ceSaleType5 = new CeSaleType("SERIES_VIP", 4, "vmember");
        SERIES_VIP = ceSaleType5;
        CeSaleType ceSaleType6 = new CeSaleType("PLAY_AHEAD", 5, "play_ahead");
        PLAY_AHEAD = ceSaleType6;
        CeSaleType[] ceSaleTypeArr = {ceSaleType, ceSaleType2, ceSaleType3, ceSaleType4, ceSaleType5, ceSaleType6};
        $VALUES = ceSaleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ceSaleTypeArr);
    }

    public static CeSaleType valueOf(String str) {
        return (CeSaleType) Enum.valueOf(CeSaleType.class, str);
    }

    public CeSaleType(String str, int i, String str2) {
        this.value = str2;
    }
}
