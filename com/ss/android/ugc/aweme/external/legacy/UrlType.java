package com.ss.android.ugc.aweme.external.legacy;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class UrlType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UrlType[] $VALUES;
    public static final UrlType Illegal;
    public static final UrlType Undefined;
    public static final UrlType Valid;
    public final int value;

    public static EnumEntries<UrlType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static UrlType[] values() {
        return (UrlType[]) $VALUES.clone();
    }

    static {
        UrlType urlType = new UrlType("Illegal", 0, 0);
        Illegal = urlType;
        UrlType urlType2 = new UrlType("Valid", 1, 1);
        Valid = urlType2;
        UrlType urlType3 = new UrlType("Undefined", 2, 2);
        Undefined = urlType3;
        UrlType[] urlTypeArr = {urlType, urlType2, urlType3};
        $VALUES = urlTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(urlTypeArr);
    }

    public static UrlType valueOf(String str) {
        return (UrlType) Enum.valueOf(UrlType.class, str);
    }

    public UrlType(String str, int i, int i2) {
        this.value = i2;
    }
}
