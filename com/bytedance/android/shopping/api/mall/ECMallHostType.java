package com.bytedance.android.shopping.api.mall;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class ECMallHostType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECMallHostType[] $VALUES;
    public static final ECMallHostType TOUTIAO;
    public static final ECMallHostType XIGUA;

    public static EnumEntries<ECMallHostType> getEntries() {
        return $ENTRIES;
    }

    public static ECMallHostType[] values() {
        return (ECMallHostType[]) $VALUES.clone();
    }

    static {
        ECMallHostType eCMallHostType = new ECMallHostType("XIGUA", 0);
        XIGUA = eCMallHostType;
        ECMallHostType eCMallHostType2 = new ECMallHostType("TOUTIAO", 1);
        TOUTIAO = eCMallHostType2;
        ECMallHostType[] eCMallHostTypeArr = {eCMallHostType, eCMallHostType2};
        $VALUES = eCMallHostTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCMallHostTypeArr);
    }

    public static ECMallHostType valueOf(String str) {
        return (ECMallHostType) Enum.valueOf(ECMallHostType.class, str);
    }

    public ECMallHostType(String str, int i) {
    }
}
