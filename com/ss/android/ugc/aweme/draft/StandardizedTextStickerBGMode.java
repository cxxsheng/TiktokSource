package com.ss.android.ugc.aweme.draft;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class StandardizedTextStickerBGMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StandardizedTextStickerBGMode[] $VALUES;
    public static final StandardizedTextStickerBGMode ALPHA_BACKGROUND;
    public static final StandardizedTextStickerBGMode BACKGROUND;
    public static final StandardizedTextStickerBGMode RECTANGLE_BACKGROUND;
    public static final StandardizedTextStickerBGMode STROKE;
    public static final StandardizedTextStickerBGMode TEXT;
    public final int mode;

    public static EnumEntries<StandardizedTextStickerBGMode> getEntries() {
        return $ENTRIES;
    }

    public final int getMode() {
        return this.mode;
    }

    public static StandardizedTextStickerBGMode[] values() {
        return (StandardizedTextStickerBGMode[]) $VALUES.clone();
    }

    static {
        StandardizedTextStickerBGMode standardizedTextStickerBGMode = new StandardizedTextStickerBGMode("TEXT", 0, 0);
        TEXT = standardizedTextStickerBGMode;
        StandardizedTextStickerBGMode standardizedTextStickerBGMode2 = new StandardizedTextStickerBGMode("STROKE", 1, 1);
        STROKE = standardizedTextStickerBGMode2;
        StandardizedTextStickerBGMode standardizedTextStickerBGMode3 = new StandardizedTextStickerBGMode("BACKGROUND", 2, 2);
        BACKGROUND = standardizedTextStickerBGMode3;
        StandardizedTextStickerBGMode standardizedTextStickerBGMode4 = new StandardizedTextStickerBGMode("ALPHA_BACKGROUND", 3, 3);
        ALPHA_BACKGROUND = standardizedTextStickerBGMode4;
        StandardizedTextStickerBGMode standardizedTextStickerBGMode5 = new StandardizedTextStickerBGMode("RECTANGLE_BACKGROUND", 4, 4);
        RECTANGLE_BACKGROUND = standardizedTextStickerBGMode5;
        StandardizedTextStickerBGMode[] standardizedTextStickerBGModeArr = {standardizedTextStickerBGMode, standardizedTextStickerBGMode2, standardizedTextStickerBGMode3, standardizedTextStickerBGMode4, standardizedTextStickerBGMode5};
        $VALUES = standardizedTextStickerBGModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(standardizedTextStickerBGModeArr);
    }

    public static StandardizedTextStickerBGMode valueOf(String str) {
        return (StandardizedTextStickerBGMode) Enum.valueOf(StandardizedTextStickerBGMode.class, str);
    }

    public StandardizedTextStickerBGMode(String str, int i, int i2) {
        this.mode = i2;
    }
}
