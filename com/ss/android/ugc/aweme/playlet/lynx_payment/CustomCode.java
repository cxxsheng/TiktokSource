package com.ss.android.ugc.aweme.playlet.lynx_payment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class CustomCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CustomCode[] $VALUES;
    public static final CustomCode ERROR_101;
    public static final CustomCode ERROR_102;
    public static final CustomCode ERROR_103;
    public static final CustomCode SUCCESS;
    public final String key;
    public final String value;

    public static EnumEntries<CustomCode> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getValue() {
        return this.value;
    }

    public static CustomCode[] values() {
        return (CustomCode[]) $VALUES.clone();
    }

    static {
        CustomCode customCode = new CustomCode("SUCCESS", 0, "0", "success");
        SUCCESS = customCode;
        CustomCode customCode2 = new CustomCode("ERROR_101", 1, "payseries_101", "refresh failed, charge_strategy.total_price ≠ 0 ");
        ERROR_101 = customCode2;
        CustomCode customCode3 = new CustomCode("ERROR_102", 2, "payseries_102", "refresh failed, series_paid_status = ");
        ERROR_102 = customCode3;
        CustomCode customCode4 = new CustomCode("ERROR_103", 3, "payseries_103", "refresh failed, player_access_key = null");
        ERROR_103 = customCode4;
        CustomCode[] customCodeArr = {customCode, customCode2, customCode3, customCode4};
        $VALUES = customCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(customCodeArr);
    }

    public static CustomCode valueOf(String str) {
        return (CustomCode) Enum.valueOf(CustomCode.class, str);
    }

    public CustomCode(String str, int i, String str2, String str3) {
        this.key = str2;
        this.value = str3;
    }
}
