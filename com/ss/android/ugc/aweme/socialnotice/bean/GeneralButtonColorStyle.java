package com.ss.android.ugc.aweme.socialnotice.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GeneralButtonColorStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GeneralButtonColorStyle[] $VALUES;
    public static final GeneralButtonColorStyle GRAY;
    public static final GeneralButtonColorStyle RED;
    public final int style;

    public static EnumEntries<GeneralButtonColorStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getStyle() {
        return this.style;
    }

    public static GeneralButtonColorStyle[] values() {
        return (GeneralButtonColorStyle[]) $VALUES.clone();
    }

    static {
        GeneralButtonColorStyle generalButtonColorStyle = new GeneralButtonColorStyle("RED", 0, 0);
        RED = generalButtonColorStyle;
        GeneralButtonColorStyle generalButtonColorStyle2 = new GeneralButtonColorStyle("GRAY", 1, 1);
        GRAY = generalButtonColorStyle2;
        GeneralButtonColorStyle[] generalButtonColorStyleArr = {generalButtonColorStyle, generalButtonColorStyle2};
        $VALUES = generalButtonColorStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(generalButtonColorStyleArr);
    }

    public static GeneralButtonColorStyle valueOf(String str) {
        return (GeneralButtonColorStyle) Enum.valueOf(GeneralButtonColorStyle.class, str);
    }

    public GeneralButtonColorStyle(String str, int i, int i2) {
        this.style = i2;
    }
}
