package com.ss.android.ugc.aweme.payment.trackevent;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CeContentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CeContentType[] $VALUES;
    public static final CeContentType LVIDEO;
    public static final CeContentType MIX;
    public static final CeContentType SERIES;
    public final String value;

    public static EnumEntries<CeContentType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CeContentType[] values() {
        return (CeContentType[]) $VALUES.clone();
    }

    static {
        CeContentType ceContentType = new CeContentType("SERIES", 0, "playlet");
        SERIES = ceContentType;
        CeContentType ceContentType2 = new CeContentType("MIX", 1, "compilation");
        MIX = ceContentType2;
        CeContentType ceContentType3 = new CeContentType("LVIDEO", 2, "long_video");
        LVIDEO = ceContentType3;
        CeContentType[] ceContentTypeArr = {ceContentType, ceContentType2, ceContentType3};
        $VALUES = ceContentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ceContentTypeArr);
    }

    public static CeContentType valueOf(String str) {
        return (CeContentType) Enum.valueOf(CeContentType.class, str);
    }

    public CeContentType(String str, int i, String str2) {
        this.value = str2;
    }
}
