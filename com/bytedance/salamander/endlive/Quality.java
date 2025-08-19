package com.bytedance.salamander.endlive;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class Quality {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Quality[] $VALUES;
    public static final Quality Hd;
    public static final Quality Ld;
    public static final Quality Origin;
    public static final Quality Sd;
    public static final Quality Uhd;
    public final String value;

    public static EnumEntries<Quality> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static Quality[] values() {
        return (Quality[]) $VALUES.clone();
    }

    static {
        Quality quality = new Quality("Origin", 0, "origin");
        Origin = quality;
        Quality quality2 = new Quality("Hd", 1, "hd");
        Hd = quality2;
        Quality quality3 = new Quality("Ld", 2, "ld");
        Ld = quality3;
        Quality quality4 = new Quality("Sd", 3, "sd");
        Sd = quality4;
        Quality quality5 = new Quality("Uhd", 4, "uhd");
        Uhd = quality5;
        Quality[] qualityArr = {quality, quality2, quality3, quality4, quality5};
        $VALUES = qualityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(qualityArr);
    }

    public static Quality valueOf(String str) {
        return (Quality) Enum.valueOf(Quality.class, str);
    }

    public Quality(String str, int i, String str2) {
        this.value = str2;
    }
}
