package com.ss.android.ugc.aweme.payment.trackevent;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class CeButtonClickType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CeButtonClickType[] $VALUES;
    public static final CeButtonClickType AUTO;
    public static final CeButtonClickType CLICK;
    public final String value;

    public static EnumEntries<CeButtonClickType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CeButtonClickType[] values() {
        return (CeButtonClickType[]) $VALUES.clone();
    }

    static {
        CeButtonClickType ceButtonClickType = new CeButtonClickType("CLICK", 0, "click");
        CLICK = ceButtonClickType;
        CeButtonClickType ceButtonClickType2 = new CeButtonClickType("AUTO", 1, "auto");
        AUTO = ceButtonClickType2;
        CeButtonClickType[] ceButtonClickTypeArr = {ceButtonClickType, ceButtonClickType2};
        $VALUES = ceButtonClickTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ceButtonClickTypeArr);
    }

    public static CeButtonClickType valueOf(String str) {
        return (CeButtonClickType) Enum.valueOf(CeButtonClickType.class, str);
    }

    public CeButtonClickType(String str, int i, String str2) {
        this.value = str2;
    }
}
