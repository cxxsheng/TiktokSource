package com.bytedance.android.shopping.anchorv4.voavhs.base.elements;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class KolReviewStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KolReviewStyle[] $VALUES;
    public static final KolReviewStyle STYLE_SPLIT;
    public static final KolReviewStyle STYLE_WHOLE;
    public final long type;

    public static EnumEntries<KolReviewStyle> getEntries() {
        return $ENTRIES;
    }

    public final long getType() {
        return this.type;
    }

    public static KolReviewStyle[] values() {
        return (KolReviewStyle[]) $VALUES.clone();
    }

    static {
        KolReviewStyle kolReviewStyle = new KolReviewStyle("STYLE_SPLIT", 0, 0L);
        STYLE_SPLIT = kolReviewStyle;
        KolReviewStyle kolReviewStyle2 = new KolReviewStyle("STYLE_WHOLE", 1, 1L);
        STYLE_WHOLE = kolReviewStyle2;
        KolReviewStyle[] kolReviewStyleArr = {kolReviewStyle, kolReviewStyle2};
        $VALUES = kolReviewStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(kolReviewStyleArr);
    }

    public static KolReviewStyle valueOf(String str) {
        return (KolReviewStyle) Enum.valueOf(KolReviewStyle.class, str);
    }

    public KolReviewStyle(String str, int i, long j) {
        this.type = j;
    }
}
