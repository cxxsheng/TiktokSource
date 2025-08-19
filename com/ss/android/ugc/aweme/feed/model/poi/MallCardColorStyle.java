package com.ss.android.ugc.aweme.feed.model.poi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MallCardColorStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MallCardColorStyle[] $VALUES;
    public static final MallCardColorStyle COLOR_BLUE;
    public static final MallCardColorStyle COLOR_GREEN;
    public static final MallCardColorStyle COLOR_ORANGE;
    public static final MallCardColorStyle COLOR_PURPLE;
    public final int code;

    public static EnumEntries<MallCardColorStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static MallCardColorStyle[] values() {
        return (MallCardColorStyle[]) $VALUES.clone();
    }

    static {
        MallCardColorStyle mallCardColorStyle = new MallCardColorStyle("COLOR_ORANGE", 0, 0);
        COLOR_ORANGE = mallCardColorStyle;
        MallCardColorStyle mallCardColorStyle2 = new MallCardColorStyle("COLOR_GREEN", 1, 1);
        COLOR_GREEN = mallCardColorStyle2;
        MallCardColorStyle mallCardColorStyle3 = new MallCardColorStyle("COLOR_BLUE", 2, 2);
        COLOR_BLUE = mallCardColorStyle3;
        MallCardColorStyle mallCardColorStyle4 = new MallCardColorStyle("COLOR_PURPLE", 3, 3);
        COLOR_PURPLE = mallCardColorStyle4;
        MallCardColorStyle[] mallCardColorStyleArr = {mallCardColorStyle, mallCardColorStyle2, mallCardColorStyle3, mallCardColorStyle4};
        $VALUES = mallCardColorStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mallCardColorStyleArr);
    }

    public static MallCardColorStyle valueOf(String str) {
        return (MallCardColorStyle) Enum.valueOf(MallCardColorStyle.class, str);
    }

    public MallCardColorStyle(String str, int i, int i2) {
        this.code = i2;
    }
}
