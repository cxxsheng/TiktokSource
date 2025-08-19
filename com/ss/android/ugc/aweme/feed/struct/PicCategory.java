package com.ss.android.ugc.aweme.feed.struct;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class PicCategory {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PicCategory[] $VALUES;
    public static final PicCategory PIC_POI;
    public static final PicCategory PIC_POI_BG;
    public static final PicCategory PIC_POI_HEADER;
    public final String value;

    public static EnumEntries<PicCategory> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PicCategory[] values() {
        return (PicCategory[]) $VALUES.clone();
    }

    static {
        PicCategory picCategory = new PicCategory("PIC_POI_HEADER", 0, "header");
        PIC_POI_HEADER = picCategory;
        PicCategory picCategory2 = new PicCategory("PIC_POI_BG", 1, "bg");
        PIC_POI_BG = picCategory2;
        PicCategory picCategory3 = new PicCategory("PIC_POI", 2, "poi");
        PIC_POI = picCategory3;
        PicCategory[] picCategoryArr = {picCategory, picCategory2, picCategory3};
        $VALUES = picCategoryArr;
        $ENTRIES = EnumEntriesKt.enumEntries(picCategoryArr);
    }

    public static PicCategory valueOf(String str) {
        return (PicCategory) Enum.valueOf(PicCategory.class, str);
    }

    public PicCategory(String str, int i, String str2) {
        this.value = str2;
    }
}
