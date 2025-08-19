package com.bytedance.android.shopping.abscontainer.commonbiz.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class PopupCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PopupCode[] $VALUES;
    public static final PopupCode PAY_SWITCH_CARD_POPUP;
    public static final PopupCode PRICE_DETAIL_CARD;
    public final String code;

    public static EnumEntries<PopupCode> getEntries() {
        return $ENTRIES;
    }

    public final String getCode() {
        return this.code;
    }

    public static PopupCode[] values() {
        return (PopupCode[]) $VALUES.clone();
    }

    static {
        PopupCode popupCode = new PopupCode("PAY_SWITCH_CARD_POPUP", 0, "PAY_SWITCH_CARD_POPUP");
        PAY_SWITCH_CARD_POPUP = popupCode;
        PopupCode popupCode2 = new PopupCode("PRICE_DETAIL_CARD", 1, "PRICE_DETAIL_CARD");
        PRICE_DETAIL_CARD = popupCode2;
        PopupCode[] popupCodeArr = {popupCode, popupCode2};
        $VALUES = popupCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(popupCodeArr);
    }

    public static PopupCode valueOf(String str) {
        return (PopupCode) Enum.valueOf(PopupCode.class, str);
    }

    public PopupCode(String str, int i, String str2) {
        this.code = str2;
    }
}
