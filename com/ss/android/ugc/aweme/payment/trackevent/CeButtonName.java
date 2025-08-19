package com.ss.android.ugc.aweme.payment.trackevent;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class CeButtonName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CeButtonName[] $VALUES;
    public static final CeButtonName CANCEL;
    public static final CeButtonName CHOOSE;
    public final String value;

    public static EnumEntries<CeButtonName> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CeButtonName[] values() {
        return (CeButtonName[]) $VALUES.clone();
    }

    static {
        CeButtonName ceButtonName = new CeButtonName("CHOOSE", 0, "choose");
        CHOOSE = ceButtonName;
        CeButtonName ceButtonName2 = new CeButtonName("CANCEL", 1, "cancel");
        CANCEL = ceButtonName2;
        CeButtonName[] ceButtonNameArr = {ceButtonName, ceButtonName2};
        $VALUES = ceButtonNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ceButtonNameArr);
    }

    public static CeButtonName valueOf(String str) {
        return (CeButtonName) Enum.valueOf(CeButtonName.class, str);
    }

    public CeButtonName(String str, int i, String str2) {
        this.value = str2;
    }
}
