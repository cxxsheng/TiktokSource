package com.ss.android.ugc.aweme.draft;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class NLETextStickerAlign {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NLETextStickerAlign[] $VALUES;
    public static final NLETextStickerAlign BOTTOM;
    public static final NLETextStickerAlign CENTER;
    public static final NLETextStickerAlign LEFT;
    public static final NLETextStickerAlign RIGHT;
    public static final NLETextStickerAlign TOP;
    public final int align;

    public static EnumEntries<NLETextStickerAlign> getEntries() {
        return $ENTRIES;
    }

    public final int getAlign() {
        return this.align;
    }

    public static NLETextStickerAlign[] values() {
        return (NLETextStickerAlign[]) $VALUES.clone();
    }

    static {
        NLETextStickerAlign nLETextStickerAlign = new NLETextStickerAlign("LEFT", 0, 0);
        LEFT = nLETextStickerAlign;
        NLETextStickerAlign nLETextStickerAlign2 = new NLETextStickerAlign("CENTER", 1, 1);
        CENTER = nLETextStickerAlign2;
        NLETextStickerAlign nLETextStickerAlign3 = new NLETextStickerAlign("RIGHT", 2, 2);
        RIGHT = nLETextStickerAlign3;
        NLETextStickerAlign nLETextStickerAlign4 = new NLETextStickerAlign("TOP", 3, 3);
        TOP = nLETextStickerAlign4;
        NLETextStickerAlign nLETextStickerAlign5 = new NLETextStickerAlign("BOTTOM", 4, 4);
        BOTTOM = nLETextStickerAlign5;
        NLETextStickerAlign[] nLETextStickerAlignArr = {nLETextStickerAlign, nLETextStickerAlign2, nLETextStickerAlign3, nLETextStickerAlign4, nLETextStickerAlign5};
        $VALUES = nLETextStickerAlignArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nLETextStickerAlignArr);
    }

    public static NLETextStickerAlign valueOf(String str) {
        return (NLETextStickerAlign) Enum.valueOf(NLETextStickerAlign.class, str);
    }

    public NLETextStickerAlign(String str, int i, int i2) {
        this.align = i2;
    }
}
