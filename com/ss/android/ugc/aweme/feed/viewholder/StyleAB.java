package com.ss.android.ugc.aweme.feed.viewholder;

import X.C928010a9E;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class StyleAB {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StyleAB[] $VALUES;
    public static final StyleAB AB_1;
    public static final StyleAB AB_2;
    public static final StyleAB AB_3;
    public static final C928010a9E Companion;
    public final int style;

    public static EnumEntries<StyleAB> getEntries() {
        return $ENTRIES;
    }

    public final int getStyle() {
        return this.style;
    }

    public static StyleAB[] values() {
        return (StyleAB[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0a9E] */
    static {
        StyleAB styleAB = new StyleAB("AB_1", 0, 1);
        AB_1 = styleAB;
        StyleAB styleAB2 = new StyleAB("AB_2", 1, 2);
        AB_2 = styleAB2;
        StyleAB styleAB3 = new StyleAB("AB_3", 2, 3);
        AB_3 = styleAB3;
        StyleAB[] styleABArr = {styleAB, styleAB2, styleAB3};
        $VALUES = styleABArr;
        $ENTRIES = EnumEntriesKt.enumEntries(styleABArr);
        Companion = new Object() { // from class: X.0a9E
        };
    }

    public static StyleAB valueOf(String str) {
        return (StyleAB) Enum.valueOf(StyleAB.class, str);
    }

    public StyleAB(String str, int i, int i2) {
        this.style = i2;
    }
}
