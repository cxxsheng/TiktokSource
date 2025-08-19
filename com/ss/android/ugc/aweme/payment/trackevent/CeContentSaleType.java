package com.ss.android.ugc.aweme.payment.trackevent;

import com.coremedia.iso.boxes.FreeBox;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class CeContentSaleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CeContentSaleType[] $VALUES;
    public static final CeContentSaleType FREE;
    public static final CeContentSaleType IAA;
    public static final CeContentSaleType IAP;
    public static final CeContentSaleType PLAY_AHEAD;
    public static final CeContentSaleType SERIES_VIP;
    public final String value;

    public static EnumEntries<CeContentSaleType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CeContentSaleType[] values() {
        return (CeContentSaleType[]) $VALUES.clone();
    }

    static {
        CeContentSaleType ceContentSaleType = new CeContentSaleType("FREE", 0, FreeBox.TYPE);
        FREE = ceContentSaleType;
        CeContentSaleType ceContentSaleType2 = new CeContentSaleType("IAA", 1, "iaa");
        IAA = ceContentSaleType2;
        CeContentSaleType ceContentSaleType3 = new CeContentSaleType("IAP", 2, "iap");
        IAP = ceContentSaleType3;
        CeContentSaleType ceContentSaleType4 = new CeContentSaleType("SERIES_VIP", 3, "vmember");
        SERIES_VIP = ceContentSaleType4;
        CeContentSaleType ceContentSaleType5 = new CeContentSaleType("PLAY_AHEAD", 4, "play_ahead");
        PLAY_AHEAD = ceContentSaleType5;
        CeContentSaleType[] ceContentSaleTypeArr = {ceContentSaleType, ceContentSaleType2, ceContentSaleType3, ceContentSaleType4, ceContentSaleType5};
        $VALUES = ceContentSaleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ceContentSaleTypeArr);
    }

    public static CeContentSaleType valueOf(String str) {
        return (CeContentSaleType) Enum.valueOf(CeContentSaleType.class, str);
    }

    public CeContentSaleType(String str, int i, String str2) {
        this.value = str2;
    }
}
