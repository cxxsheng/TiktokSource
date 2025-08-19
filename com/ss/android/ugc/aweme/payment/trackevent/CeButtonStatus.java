package com.ss.android.ugc.aweme.payment.trackevent;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class CeButtonStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CeButtonStatus[] $VALUES;
    public static final CeButtonStatus AUTO_SLIDE_INNER;
    public static final CeButtonStatus EMPHASIZE;
    public static final CeButtonStatus NONE;
    public static final CeButtonStatus TRANSPARENT;
    public final String value;

    public static EnumEntries<CeButtonStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CeButtonStatus[] values() {
        return (CeButtonStatus[]) $VALUES.clone();
    }

    static {
        CeButtonStatus ceButtonStatus = new CeButtonStatus("TRANSPARENT", 0, "transparent");
        TRANSPARENT = ceButtonStatus;
        CeButtonStatus ceButtonStatus2 = new CeButtonStatus("EMPHASIZE", 1, "emphasize");
        EMPHASIZE = ceButtonStatus2;
        CeButtonStatus ceButtonStatus3 = new CeButtonStatus("AUTO_SLIDE_INNER", 2, "auto_slide_inner");
        AUTO_SLIDE_INNER = ceButtonStatus3;
        CeButtonStatus ceButtonStatus4 = new CeButtonStatus("NONE", 3, "");
        NONE = ceButtonStatus4;
        CeButtonStatus[] ceButtonStatusArr = {ceButtonStatus, ceButtonStatus2, ceButtonStatus3, ceButtonStatus4};
        $VALUES = ceButtonStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ceButtonStatusArr);
    }

    public static CeButtonStatus valueOf(String str) {
        return (CeButtonStatus) Enum.valueOf(CeButtonStatus.class, str);
    }

    public CeButtonStatus(String str, int i, String str2) {
        this.value = str2;
    }
}
